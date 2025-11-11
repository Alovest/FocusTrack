package com.example.todsproject.Adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.todsproject.R
import com.example.todsproject.data.User

class UserListAdapter: RecyclerView.Adapter<UserListAdapter.MyViewHolder>() {

    private var userList  = emptyList<User>()

    inner class MyViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val id: TextView = itemView.findViewById(R.id.id_txt)
        val nameOfTodo: TextView = itemView.findViewById(R.id.nameOfTheTodo)
        val description: TextView = itemView.findViewById(R.id.descrOfRow)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.custom_row, parent, false)
        return MyViewHolder(itemView)
    }

    override fun getItemCount(): Int = userList.size

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = userList[position]
        holder.id.text = currentItem.id.toString()
        holder.nameOfTodo.text = currentItem.NameOfTodo
        holder.description.text = currentItem.descriptionOfTodo

    }

    fun setData(user: List<User>){
        this.userList = user
        notifyDataSetChanged()
    }

}