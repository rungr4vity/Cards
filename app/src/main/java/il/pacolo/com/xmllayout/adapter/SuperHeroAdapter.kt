package il.pacolo.com.xmllayout.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import il.pacolo.com.xmllayout.databinding.ItemExampleBinding

class SuperHeroAdapter(private val items: List<String>): RecyclerView.Adapter<SuperViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup,viewType: Int): SuperViewHolder {
        val binding = ItemExampleBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return SuperViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SuperViewHolder,position: Int) {
        holder.binding.textView.text = items[position]
    }

    override fun getItemCount(): Int = items.size

}