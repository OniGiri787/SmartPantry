package lat.pam.smartpantry

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import lat.pam.smartpantry.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Memanggil fungsi logika
        setupExpiryItems()
        setupRandomRecommendations()
    }

    private fun setupExpiryItems() {
        val expiryText = "1. Ikan\n2. Tomat\n3. Kangkung"
        // Pastikan ID di XML fragment_home.xml adalah tvExpiryList
        binding.tvExpiryList.text = expiryText
    }

    private fun setupRandomRecommendations() {
        val allRecipes = listOf(
            "Ikan Goreng", "Sayur Sop", "Tumis Kangkung",
            "Ayam Bakar", "Nasi Goreng", "Soto Ayam",
            "Rendang", "Gado-gado", "Sate Ayam"
        )

        val randomThree = allRecipes.shuffled().take(3)
        val formattedText = StringBuilder()
        randomThree.forEachIndexed { index, recipe ->
            formattedText.append("${index + 1}. $recipe\n")
        }

        // Pastikan ID di XML fragment_home.xml adalah tvRecommendationList
        binding.tvRecommendationList.text = formattedText.toString().trim()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}