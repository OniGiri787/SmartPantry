package lat.pam.smartpantry

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PantryViewModel : ViewModel() {

    // List untuk menyimpan data pantry sementara
    private val _pantryItems = MutableLiveData<MutableList<PantryItem>>(mutableListOf())
    val pantryItems: LiveData<MutableList<PantryItem>> get() = _pantryItems

    // Fungsi untuk menambah item baru
    fun addPantryItem(item: PantryItem) {
        val currentList = _pantryItems.value ?: mutableListOf()
        currentList.add(0, item) // Tambah ke urutan teratas
        _pantryItems.value = currentList // Trigger update ke UI
    }

    // Fungsi cek apakah pantry kosong
    fun isPantryEmpty(): Boolean {
        return _pantryItems.value.isNullOrEmpty()
    }
}