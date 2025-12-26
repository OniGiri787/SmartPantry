package lat.pam.smartpantry

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import lat.pam.smartpantry.databinding.DialogEditProfileBinding

class EditProfileDialog : DialogFragment() {

    private lateinit var binding: DialogEditProfileBinding
    private val userViewModel: UserViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DialogEditProfileBinding.inflate(inflater, container, false)
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog?.window?.requestFeature(Window.FEATURE_NO_TITLE)
        return binding.root
    }

    // --- TAMBAHKAN FUNGSI INI AGAR DIALOG LEBAR ---
    override fun onStart() {
        super.onStart()
        // Mengatur lebar dialog menjadi 90% dari lebar layar HP
        val width = (resources.displayMetrics.widthPixels * 0.90).toInt()
        dialog?.window?.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT)
    }
    // ----------------------------------------------

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.etEditName.setText(userViewModel.name.value)
        binding.etEditEmail.setText(userViewModel.email.value)

        binding.btnSaveProfile.setOnClickListener {
            val newName = binding.etEditName.text.toString()
            val newEmail = binding.etEditEmail.text.toString()

            userViewModel.updateUser(newName, newEmail)
            dismiss()
        }
    }
}