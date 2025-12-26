package lat.pam.smartpantry

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import lat.pam.smartpantry.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding

    // Ambil semua ViewModel
    private val userViewModel: UserViewModel by activityViewModels()
    private val pantryViewModel: PantryViewModel by activityViewModels()
    private val recipeViewModel: RecipeViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupObservers()
        setupListeners()
    }

    private fun setupObservers() {
        // 1. Update Nama & Email
        userViewModel.name.observe(viewLifecycleOwner) { name ->
            binding.tvProfileName.text = name
        }
        userViewModel.email.observe(viewLifecycleOwner) { email ->
            binding.tvProfileEmail.text = email
        }

        // 2. Update Jumlah Pantry (Total Bahan)
        pantryViewModel.pantryItems.observe(viewLifecycleOwner) { items ->
            binding.tvCountPantry.text = items.size.toString()
        }

        // 3. Update Jumlah Resep (Total Resep)
        recipeViewModel.displayedRecipes.observe(viewLifecycleOwner) { recipes ->
            // Kita ambil dari semua resep, atau filter hanya 'isUserCreated' jika mau
            val userRecipesCount = recipes.count { it.isUserCreated }
            // Jika ingin menghitung semua (termasuk rekomendasi), hapus filter di atas
            binding.tvCountRecipe.text = userRecipesCount.toString()
        }
    }

    private fun setupListeners() {
        // Klik Icon Profile -> Buka Edit Dialog
        binding.profileContainer.setOnClickListener {
            EditProfileDialog().show(parentFragmentManager, "EditProfile")
        }

        // Klik Tombol Keluar -> Kembali ke Login
        binding.btnLogout.setOnClickListener {
            val intent = Intent(requireContext(), LoginActivity::class.java)
            // Hapus stack activity agar tidak bisa di-back
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}