package il.pacolo.com.xmllayout.presentation


import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import il.pacolo.com.xmllayout.R
import il.pacolo.com.xmllayout.databinding.FragmentCardsBinding


class CardsFragment : Fragment(R.layout.fragment_cards) {

     private lateinit var binding: FragmentCardsBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentCardsBinding.bind(view)


    }


}