package lat.pam.smartpantry

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import lat.pam.smartpantry.databinding.ItemPantryCardBinding

class PantryAdapter : RecyclerView.Adapter<PantryAdapter.PantryViewHolder>() {

    private var items: List<PantryItem> = emptyList()

    fun submitList(newItems: List<PantryItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class PantryViewHolder(val binding: ItemPantryCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PantryViewHolder {
        val binding = ItemPantryCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PantryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PantryViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvPantryName.text = item.name
        holder.binding.tvPantryDetails.text = "${item.quantity} ${item.unit}"

        // LOGIKA PEMILIHAN GAMBAR BERDASARKAN KATEGORI
        val imageResId = when (item.category) {
            "Biji-Bijian" -> R.drawable.img_cat_grains
            "Buah" -> R.drawable.img_cat_fruits
            "Bumbu & Saus" -> R.drawable.img_cat_sauces
            "Mineral" -> R.drawable.img_cat_mineral
            "Produk Susu" -> R.drawable.img_cat_dairy
            "Protein" -> R.drawable.img_cat_protein
            "Rempah" -> R.drawable.img_cat_spices
            "Sayuran" -> R.drawable.img_cat_vegetables
            else -> R.drawable.img_cat_default // Gambar default jika kategori tidak dikenal
        }

        // Pastikan Anda sudah menyiapkan file gambar di res/drawable dengan nama di atas!
        // Jika belum, baris ini akan error merah.
        try {
            holder.binding.imgPantryItem.setImageResource(imageResId)
        } catch (e: Exception) {
            // Fallback jika gambar belum disiapkan agar tidak crash
            holder.binding.imgPantryItem.setImageResource(R.drawable.ic_launcher_foreground)
        }
    }

    override fun getItemCount(): Int = items.size
}