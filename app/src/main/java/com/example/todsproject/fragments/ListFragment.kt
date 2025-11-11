package com.example.todsproject.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todsproject.Adapters.UserListAdapter
import com.example.todsproject.R
import com.example.todsproject.ViewModel.UserViewModel
import com.example.todsproject.ViewModel.UserViewModelFactory
import com.example.todsproject.databinding.ListFragmentBinding

class ListFragment: Fragment() {
    private lateinit var mUserViewModel: UserViewModel
    private var bindingFr: ListFragmentBinding? = null
    private val binding get() = bindingFr!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        bindingFr = ListFragmentBinding.inflate(inflater, container, false)
        val recyclerView = binding.recyclerView
        val adapter = UserListAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        val factory = UserViewModelFactory(requireActivity().application)
        mUserViewModel = ViewModelProvider(this).get(UserViewModel::class.java)

        mUserViewModel.readAllData.observe(viewLifecycleOwner, {user ->
            adapter.setData(user)
        })

        binding.floatingActionButton.setOnClickListener {
            findNavController().navigate(R.id.action_listFragment_to_addFragment2)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        bindingFr = null
    }

}