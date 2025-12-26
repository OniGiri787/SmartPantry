package lat.pam.smartpantry

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import lat.pam.smartpantry.databinding.ItemRecipeCardBinding

class RecipeAdapter(private val onItemClick: (Recipe) -> Unit) : RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    private var items = listOf<Recipe>()

    fun submitList(newItems: List<Recipe>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class RecipeViewHolder(val binding: ItemRecipeCardBinding) : RecyclerView.ViewHolder(binding.root) {
        // Di dalam class RecipeViewHolder, function bind:

        fun bind(recipe: Recipe) {
            binding.tvRecipeName.text = recipe.name
            binding.tvRecipeCategory.text = recipe.category

            // LOGIKA GAMBAR BARU
            if (recipe.imageUri != null) {
                // Jika user upload foto, pakai URI
                binding.imgRecipe.setImageURI(android.net.Uri.parse(recipe.imageUri))
            } else if (recipe.imageResId != null) {
                // Jika rekomendasi developer, pakai Drawable ID
                binding.imgRecipe.setImageResource(recipe.imageResId)
            } else {
                // Placeholder default
                binding.imgRecipe.setImageResource(R.drawable.ic_launcher_background)
            }

            itemView.setOnClickListener { onItemClick(recipe) }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val binding = ItemRecipeCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RecipeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}