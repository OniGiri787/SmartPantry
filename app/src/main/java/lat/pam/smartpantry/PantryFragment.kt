package lat.pam.smartpantry

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import lat.pam.smartpantry.databinding.FragmentPantryBinding

class PantryFragment : Fragment() {

    private var _binding: FragmentPantryBinding? = null
    private val binding get() = _binding!!

    // Gunakan activityViewModels untuk berbagi data dengan Dialog
    private val viewModel: PantryViewModel by activityViewModels()
    private lateinit var pantryAdapter: PantryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPantryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObservers()
        setupListeners()
    }

    private fun setupRecyclerView() {
        pantryAdapter = PantryAdapter()
        binding.rvPantryGrid.apply {
            // Grid 2 kolom
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = pantryAdapter
        }
    }

    private fun setupObservers() {
        // Mengamati perubahan data di ViewModel
        viewModel.pantryItems.observe(viewLifecycleOwner) { items ->
            if (items.isNullOrEmpty()) {
                // Jika kosong, tampilkan Empty State, sembunyikan Grid
                binding.emptyStateView.visibility = View.VISIBLE
                binding.rvPantryGrid.visibility = View.GONE
            } else {
                // Jika ada isi, sembunyikan Empty State, tampilkan Grid
                binding.emptyStateView.visibility = View.GONE
                binding.rvPantryGrid.visibility = View.VISIBLE
                // Update data ke adapter
                pantryAdapter.submitList(items)
            }
        }
    }

    private fun setupListeners() {
        // Tombol "Tambah" di tampilan kosong
        binding.btnTambahPantryKosong.setOnClickListener {
            showAddPantryDialog()
        }

        // Jika nanti ada tombol tambah di tampilan isi (Floating Action Button), tambahkan listenernya di sini juga
    }

    private fun showAddPantryDialog() {
        // Memunculkan DialogFragment
        AddPantryDialog().show(parentFragmentManager, "AddPantryDialog")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}