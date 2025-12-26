package lat.pam.smartpantry

import java.util.UUID

// Model data untuk satu item pantry
data class PantryItem(
    val id: String = UUID.randomUUID().toString(), // ID unik
    val name: String,
    val category: String,
    val quantity: String,
    val unit: String,
    val price: String,
    val expiryDate: String
)