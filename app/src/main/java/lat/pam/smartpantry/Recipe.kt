package lat.pam.smartpantry

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class Recipe(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val category: String,
    val time: String,
    val portions: String,
    val ingredients: String,
    val instructions: String,
    val imageResId: Int? = null, // Untuk gambar statis (Rekomendasi)
    val imageUri: String? = null, // BARU: Untuk gambar dari galeri user
    val isUserCreated: Boolean = true
) : Parcelable