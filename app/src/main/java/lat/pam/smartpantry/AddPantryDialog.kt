package lat.pam.smartpantry

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import lat.pam.smartpantry.databinding.DialogAddPantryBinding

class AddPantryDialog : DialogFragment() {

    private var _binding: DialogAddPantryBinding? = null
    private val binding get() = _binding!!

    // Menggunakan activityViewModels agar instance ViewModel sama dengan Activity/Fragment induk
    private val viewModel: PantryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddPantryBinding.inflate(inflater, container, false)
        // Agar background dialog transparan dan mengikuti bentuk CardView
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog?.window?.requestFeature(Window.FEATURE_NO_TITLE)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupCategoryDropdown()
        setupListeners()
    }

    override fun onStart() {
        super.onStart()
        // Agar dialog lebar memenuhi layar (opsional, sesuaikan desain)
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun setupCategoryDropdown() {
        val categories = listOf(
            "Biji-Bijian", "Buah", "Bumbu & Saus", "Mineral",
            "Produk Susu", "Protein", "Rempah", "Sayuran"
        )
        // Menggunakan layout bawaan Android untuk item dropdown
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
        binding.actvCategory.setAdapter(adapter)
    }

    private fun setupListeners() {
        binding.btnCloseDialog.setOnClickListener { dismiss() }

        // Logika Expand/Collapse "+ Bahan baru"
        binding.btnToggleNewItem.setOnClickListener {
            if (binding.inputContainer.visibility == View.VISIBLE) {
                binding.inputContainer.visibility = View.GONE
                binding.btnToggleNewItem.alpha = 1.0f
            } else {
                binding.inputContainer.visibility = View.VISIBLE
                // Sedikit memudarkan tombol "+ Bahan baru" saat form terbuka (opsional)
                binding.btnToggleNewItem.alpha = 0.5f
            }
        }

        binding.btnSubmitPantry.setOnClickListener {
            savePantryItem()
        }
    }

    private fun savePantryItem() {
        val name = binding.etInputName.text.toString()
        val category = binding.actvCategory.text.toString()
        val quantity = binding.etInputQuantity.text.toString()
        val unit = binding.etInputUnit.text.toString()
        val price = binding.etInputPrice.text.toString()
        val expiry = binding.etInputExpiry.text.toString()

        // Validasi sederhana
        if (name.isEmpty() || category == "Pilih kategori" || quantity.isEmpty()) {
            Toast.makeText(requireContext(), "Mohon lengkapi Nama, Kategori, dan Jumlah", Toast.LENGTH_SHORT).show()
            return
        }

        // Buat objek PantryItem baru
        val newItem = PantryItem(
            name = name,
            category = category,
            quantity = quantity,
            unit = unit,
            price = price,
            expiryDate = expiry
        )

        // Simpan ke ViewModel
        viewModel.addPantryItem(newItem)
        Toast.makeText(requireContext(), "$name ditambahkan!", Toast.LENGTH_SHORT).show()
        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}