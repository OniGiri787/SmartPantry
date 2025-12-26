package lat.pam.smartpantry

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import lat.pam.smartpantry.databinding.FragmentRecipeBinding

class RecipeFragment : Fragment() {

    private lateinit var binding: FragmentRecipeBinding
    private val recipeViewModel: RecipeViewModel by activityViewModels()
    private val pantryViewModel: PantryViewModel by activityViewModels() // Untuk cek bahan
    private lateinit var adapter: RecipeAdapter

    // State Filter
    private var isReadyToCook = false
    private var selectedCategory = "Semua Kategori"
    private var selectedSource = "Semua Resep" // atau "Resep Saya", "Rekomendasi"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRecipeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupAdapter()
        setupFilters()
        setupObservers()

        binding.btnTambahResepKosong.setOnClickListener {
            AddRecipeDialog().show(parentFragmentManager, "AddRecipe")
        }
    }

    private fun setupAdapter() {
        adapter = RecipeAdapter { recipe ->
            // Klik item -> Buka Detail
            val intent = Intent(requireContext(), RecipeDetailActivity::class.java)
            intent.putExtra("EXTRA_RECIPE", recipe)
            startActivity(intent)
        }
        binding.rvRecipeGrid.layoutManager = GridLayoutManager(context, 2)
        binding.rvRecipeGrid.adapter = adapter
    }

    private fun setupFilters() {
        // 1. Filter Dropdown Kategori
        val categories = listOf("Semua Kategori", "Appetizer", "Main Course", "Dessert", "Side Dish")
        val catAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories)
        binding.spinnerCategoryFilter.adapter = catAdapter

        binding.spinnerCategoryFilter.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, pos: Int, p3: Long) {
                selectedCategory = categories[pos]
                applyFilter()
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {}
        }

        // 2. Filter Dropdown Sumber (Resep Saya / Rekomendasi)
        val sources = listOf("Semua Resep", "Resep Saya", "Rekomendasi")
        val srcAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, sources)
        binding.spinnerSourceFilter.adapter = srcAdapter

        binding.spinnerSourceFilter.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, pos: Int, p3: Long) {
                selectedSource = sources[pos]
                applyFilter()
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {}
        }

        // 3. Tombol Toggle "Semua" vs "Siap Masak"
        binding.btnFilterAll.setOnClickListener {
            isReadyToCook = false
            updateFilterButtonsUI()
            applyFilter()
        }
        binding.btnFilterReady.setOnClickListener {
            isReadyToCook = true
            updateFilterButtonsUI()
            applyFilter()
        }
    }

    private fun updateFilterButtonsUI() {
        if (isReadyToCook) {
            binding.btnFilterAll.background.setTint(Color.parseColor("#E0E0E0")) // Abu
            binding.btnFilterReady.background.setTint(Color.WHITE) // Putih aktif
        } else {
            binding.btnFilterAll.background.setTint(Color.WHITE)
            binding.btnFilterReady.background.setTint(Color.parseColor("#E0E0E0"))
        }
    }

    private fun applyFilter() {
        // Panggil fungsi filter di ViewModel dengan parameter saat ini
        val currentPantry = pantryViewModel.pantryItems.value ?: emptyList()
        recipeViewModel.filterRecipes(selectedSource, selectedCategory, isReadyToCook, currentPantry)
    }

    private fun setupObservers() {
        recipeViewModel.displayedRecipes.observe(viewLifecycleOwner) { recipes ->
            if (recipes.isEmpty()) {
                binding.emptyRecipeView.visibility = View.VISIBLE
                binding.rvRecipeGrid.visibility = View.GONE
            } else {
                binding.emptyRecipeView.visibility = View.GONE
                binding.rvRecipeGrid.visibility = View.VISIBLE
                adapter.submitList(recipes)
            }
        }
    }
}