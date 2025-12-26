package lat.pam.smartpantry

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import lat.pam.smartpantry.databinding.ActivityRecipeDetailBinding

// ... imports ...

class RecipeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecipeDetailBinding
    private var currentRecipe: Recipe? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecipeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data (Kode compatible Android lama & baru)
        currentRecipe = if (android.os.Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_RECIPE", Recipe::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Recipe>("EXTRA_RECIPE")
        }

        setupUI()
    }

    private fun setupUI() {
        val recipe = currentRecipe ?: return

        binding.tvDetailName.text = recipe.name
        binding.tvDetailCategory.text = recipe.category
        binding.tvDetailIngredients.text = recipe.ingredients
        binding.tvDetailSteps.text = recipe.instructions

        // Tampilkan Gambar
        if (recipe.imageUri != null) {
            binding.imgDetailRecipe.setImageURI(android.net.Uri.parse(recipe.imageUri))
        } else if (recipe.imageResId != null) {
            binding.imgDetailRecipe.setImageResource(recipe.imageResId)
        }

        // Logic Tombol Edit/Delete
        if (recipe.isUserCreated) {
            binding.btnEdit.visibility = View.VISIBLE
            binding.btnDelete.visibility = View.VISIBLE
        } else {
            binding.btnEdit.visibility = View.GONE
            binding.btnDelete.visibility = View.GONE
        }

        binding.btnCloseDetail.setOnClickListener { finish() }

        // LOGIC DELETE
        binding.btnDelete.setOnClickListener {
            // Kirim sinyal ke Fragment untuk menghapus
            val resultIntent = android.content.Intent()
            resultIntent.putExtra("DELETED_RECIPE_ID", recipe.id)
            setResult(RESULT_OK, resultIntent)
            finish() // Tutup halaman detail
        }

        // LOGIC EDIT (Sederhana: Hapus dulu, nanti user buat baru - Solusi cepat tanpa Database)
        binding.btnEdit.setOnClickListener {
            Toast.makeText(this, "Fitur Edit: Silakan hapus & buat baru (Pengembangan lanjut butuh DB)", Toast.LENGTH_SHORT).show()
        }
    }
}