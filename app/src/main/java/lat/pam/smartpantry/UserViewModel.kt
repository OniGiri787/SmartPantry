package lat.pam.smartpantry

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {
    // Data default
    private val _name = MutableLiveData("Mr. Fadli Haidar N")
    val name: LiveData<String> = _name

    private val _email = MutableLiveData("fadleh56@gmail.com")
    val email: LiveData<String> = _email

    fun updateUser(newName: String, newEmail: String) {
        _name.value = newName
        _email.value = newEmail
    }
}