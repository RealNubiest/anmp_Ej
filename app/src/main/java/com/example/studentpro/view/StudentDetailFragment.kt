package com.example.studentpro.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.studentpro.R
import com.example.studentpro.databinding.FragmentStudentDetailBinding
import com.example.studentpro.viewmodel.DetailViewModel
import java.util.Observer
import kotlin.jvm.java


class StudentDetailFragment : Fragment() {

    private lateinit var binding: FragmentStudentDetailBinding
    private lateinit var viewModel: DetailViewModel



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
            binding = FragmentStudentDetailBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val student = StudentDetailFragmentArgs.fromBundle(requireArguments()).student

        //instantiate viewModel
        viewModel = ViewModelProvider(this).get(DetailViewModel::class.java)
        viewModel.fetch(student.id)

        observeViewModel()
    }

    fun observeViewModel(){
        viewModel.studentLD.observe(viewLifecycleOwner, androidx.lifecycle.Observer{
            binding.txtName.setText(it.name)
            binding.txtNrp.setText(it.id)
            binding.txtBod.setText(it.bod)
            binding.txtPhone.setText(it.Phone)
        })
    }


}