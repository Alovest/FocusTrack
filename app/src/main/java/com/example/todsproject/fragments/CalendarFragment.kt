package com.example.todsproject.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.replace
import androidx.navigation.fragment.findNavController
import com.example.todsproject.R
import com.example.todsproject.databinding.CalendarFragmentBinding

class CalendarFragment: Fragment() {
    private var bindingFr: CalendarFragmentBinding? = null
    private val binding get() = bindingFr!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        bindingFr = CalendarFragmentBinding.inflate(inflater, container, false)
        binding.calendar.setOnDateChangeListener { view, year, month, dayOfMonth ->
            val addFragment = AddFragment()

            val args = Bundle()
            args.putInt("year", year)
            args.putInt("month", month)
            args.putInt("dayOfMonth", dayOfMonth)

           


        }
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        bindingFr = null
    }
}

