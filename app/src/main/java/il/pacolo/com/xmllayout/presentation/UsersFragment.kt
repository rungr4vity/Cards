package il.pacolo.com.xmllayout.presentation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import il.pacolo.com.xmllayout.R
import il.pacolo.com.xmllayout.adapter.SuperHeroAdapter
import il.pacolo.com.xmllayout.databinding.FragmentUsersBinding

class UsersFragment : Fragment(R.layout.fragment_users) {

    private var _binding: FragmentUsersBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentUsersBinding.bind(view)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = SuperHeroAdapter(listOf("One", "Two"))
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}
