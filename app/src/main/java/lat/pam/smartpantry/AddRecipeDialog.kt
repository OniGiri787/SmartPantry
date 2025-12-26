package lat.pam.smartpantry

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import lat.pam.smartpantry.databinding.DialogAddRecipeBinding
import androidx.fragment.app.activityViewModels

class AddRecipeDialog : BottomSheetDialogFragment() {

    private lateinit var binding: DialogAddRecipeBinding
    private val viewModel: RecipeViewModel by activityViewModels()

    // Variabel untuk menyimpan URI gambar sementara
    private var currentImageUri: Uri? = null

    // Launcher untuk membuka galeri
    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            currentImageUri = uri
            binding.imgRecipePreview.setImageURI(uri)
            binding.btnAddPhoto.alpha = 0f // Sembunyikan tombol tambah agar foto terlihat jelas
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DialogAddRecipeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDropdown()

        // Listener Tombol Tambah Foto
        binding.btnAddPhoto.setOnClickListener {
            // Membuka galeri hanya untuk gambar
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        // Listener Klik Gambar (untuk ganti foto)
        binding.imgRecipePreview.setOnClickListener {
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        binding.btnSaveRecipe.setOnClickListener {
            saveRecipe()
        }
    }

    private fun setupDropdown() {
        val categories = listOf("Appetizer", "Main Course", "Side Dish", "Dessert")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories)
        binding.spRecipeCategory.adapter = adapter
    }

    private fun saveRecipe() {
        val name = binding.etRecipeName.text.toString()
        val category = binding.spRecipeCategory.selectedItem.toString()

        if (name.isEmpty()) {
            Toast.makeText(context, "Nama resep wajib diisi", Toast.LENGTH_SHORT).show()
            return
        }

        val newRecipe = Recipe(
            name = name,
            description = binding.etRecipeDesc.text.toString(),
            category = category,
            time = binding.etRecipeTime.text.toString() + " menit",
            portions = binding.etRecipePortion.text.toString() + " orang",
            ingredients = binding.etRecipeIngredients.text.toString(),
            instructions = binding.etRecipeSteps.text.toString(),
            imageUri = currentImageUri?.toString(), // Simpan URI sebagai String
            isUserCreated = true
        )

        viewModel.addUserRecipe(newRecipe)
        Toast.makeText(context, "Resep Berhasil Disimpan!", Toast.LENGTH_SHORT).show()
        dismiss()
    }
}