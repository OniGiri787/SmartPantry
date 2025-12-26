package lat.pam.smartpantry

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class RecipeViewModel : ViewModel() {

    // Sumber data mentah (Semua resep: User + Rekomendasi)
    private val allRecipesList = mutableListOf<Recipe>()

    // Data yang ditampilkan di UI (sudah terfilter)
    private val _displayedRecipes = MutableLiveData<List<Recipe>>()
    val displayedRecipes: LiveData<List<Recipe>> get() = _displayedRecipes

    init {
        // 1. Tambahkan Data Dummy (Rekomendasi Developer)
        addRecommendationData()
        updateList()
    }

    private fun addRecommendationData() {
        allRecipesList.add(Recipe(
            name = "Nasi Goreng Spesial",
            description = "Nasi goreng enak ala abang-abang.",
            category = "Main Course",
            time = "15 menit",
            portions = "2 Porsi",
            ingredients = "Nasi, Telur, Kecap, Bawang",
            instructions = "1. Tumis bumbu.\n2. Masukkan nasi.\n3. Sajikan.",
            imageResId = R.drawable.ic_launcher_background, // Ganti dengan gambar makanan jika ada
            isUserCreated = false
        ))
        allRecipesList.add(Recipe(
            name = "Pudding Coklat",
            description = "Pudding manis penutup makan malam.",
            category = "Dessert",
            time = "30 menit",
            portions = "4 Porsi",
            ingredients = "Agar-agar, Coklat bubuk, Gula, Susu",
            instructions = "1. Rebus semua bahan.\n2. Dinginkan.",
            imageResId = R.drawable.ic_launcher_background,
            isUserCreated = false
        ))
    }

    fun addUserRecipe(recipe: Recipe) {
        allRecipesList.add(0, recipe) // Tambah ke paling atas
        updateList()
    }

    // Fungsi Filter Utama
    fun filterRecipes(
        sourceType: String, // "Resep Saya" vs "Rekomendasi" vs "Semua"
        category: String,   // "Semua Kategori" vs "Main Course", dll
        readyToCook: Boolean, // Filter "Siap Masak"
        pantryItems: List<PantryItem> // Butuh data pantry untuk cek "Siap Masak"
    ) {
        var filtered = allRecipesList.toList()

        // 1. Filter Sumber (Resep Saya / Rekomendasi)
        if (sourceType == "Resep Saya") {
            filtered = filtered.filter { it.isUserCreated }
        } else if (sourceType == "Rekomendasi") {
            filtered = filtered.filter { !it.isUserCreated }
        }

        // 2. Filter Kategori
        if (category != "Semua Kategori") {
            filtered = filtered.filter { it.category.equals(category, ignoreCase = true) }
        }

        // 3. Filter "Siap Masak" (Logika Sederhana: Cek apakah nama bahan ada di pantry)
        if (readyToCook) {
            filtered = filtered.filter { recipe ->
                // Cek apakah SALAH SATU bahan di resep ada di pantry (Logika simplified)
                // Idealnya: Cek apakah SEMUA bahan ada. Tapi untuk tugas ini, kita cek ketersediaan parsial saja.
                pantryItems.any { pantryItem ->
                    recipe.ingredients.contains(pantryItem.name, ignoreCase = true)
                }
            }
        }

        _displayedRecipes.value = filtered
    }

    // Helper untuk memicu update default
    fun updateList() {
        _displayedRecipes.value = allRecipesList
    }

    // Tambahkan di dalam RecipeViewModel
    fun deleteRecipeById(recipeId: String) {
        val item = allRecipesList.find { it.id == recipeId }
        if (item != null) {
            allRecipesList.remove(item)
            updateList()
        }
    }
}