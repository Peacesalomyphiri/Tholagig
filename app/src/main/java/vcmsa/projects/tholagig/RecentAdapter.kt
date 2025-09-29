package vcmsa.projects.tholagig

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import vcmsa.projects.tholagig.databinding.ItemUpdateBinding

class UpdateAdapter(private val updates: List<String>) :
    RecyclerView.Adapter<UpdateAdapter.RecentViewHolder>() {

    inner class RecentViewHolder(val binding: ItemUpdateBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecentViewHolder {
        val binding = ItemUpdateBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RecentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecentViewHolder, position: Int) {
        holder.binding.tvUpdate.text = updates[position]
    }

    override fun getItemCount() = updates.size
}
