package com.example.todsproject.fragments

import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.get
import androidx.navigation.fragment.findNavController
import com.example.todsproject.R
import com.example.todsproject.ViewModel.UserViewModel
import com.example.todsproject.ViewModel.UserViewModelFactory
import com.example.todsproject.data.User
import com.example.todsproject.databinding.AddFragmentBinding
import com.example.todsproject.databinding.ListFragmentBinding

class AddFragment: Fragment() {
    private lateinit var mViewModel: UserViewModel
    private var bindingFr: AddFragmentBinding? = null
    private val binding get() = bindingFr!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        bindingFr = AddFragmentBinding.inflate(inflater, container, false)
        val factory = UserViewModelFactory(requireActivity().application)
        mViewModel = ViewModelProvider(this, factory).get(UserViewModel::class.java)
        binding.btnToCreateNewTodo.setOnClickListener {
             insertDataToDatabase()
        }
        return binding.root
    }

    private fun insertDataToDatabase(){
        val nameOfTodo = binding.namejst.text.toString()
        val descriptionOfTodo = binding.descrJst.text.toString()

        if (inputCheck(nameOfTodo, descriptionOfTodo)){
            val user = User(0, nameOfTodo, descriptionOfTodo)
            mViewModel.addUser(user)
            findNavController().navigate(R.id.action_addFragment2_to_listFragment)

        }

    }

    private fun inputCheck(nameOfTodo: String, descriptionOfTodo: String): Boolean{
        return !(TextUtils.isEmpty(nameOfTodo) && TextUtils.isEmpty(descriptionOfTodo))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        bindingFr = null
    }
}