package lat.pam.smartpantry

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import lat.pam.smartpantry.databinding.DialogChooseActionBinding

class ChooseActionDialog : DialogFragment() {

    private lateinit var binding: DialogChooseActionBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DialogChooseActionBinding.inflate(inflater, container, false)

        // Membuat background dialog transparan agar radius CardView terlihat
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog?.window?.requestFeature(Window.FEATURE_NO_TITLE)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Aksi Tambah Pantry
        binding.btnActionAddPantry.setOnClickListener {
            dismiss() // Tutup dialog pilihan
            // Buka Dialog Tambah Pantry
            AddPantryDialog().show(parentFragmentManager, "AddPantryDialog")
        }

        // 2. Aksi Tambah Resep
        binding.btnActionAddRecipe.setOnClickListener {
            dismiss() // Tutup dialog pilihan
            // Buka Dialog Tambah Resep
            AddRecipeDialog().show(parentFragmentManager, "AddRecipeDialog")
        }
    }
}