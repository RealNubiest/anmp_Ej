package com.example.studentpro.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.studentpro.R
import com.example.studentpro.databinding.FragmentStudentListBinding
import com.example.studentpro.viewmodel.ListViewModel

class StudentListFragment : Fragment() {



    private lateinit var binding: FragmentStudentListBinding
    private val adapter = StudentListAdapter(arrayListOf())
    private lateinit var viewModel: ListViewModel

    

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentStudentListBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //view model instantiate
        viewModel = ViewModelProvider(this).get(ListViewModel::class.java)
        viewModel.refresh()

        //recycleview instantiate
        binding.recViewStudent.layoutManager = LinearLayoutManager(context)
        binding.recViewStudent.adapter = adapter

        //swipe refresh handler
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refresh()
        }

        observeViewModel()

    }
    fun observeViewModel(){

        //obseve studentsLD
        viewModel.studentsLD.observe(viewLifecycleOwner, Observer{
            adapter.updateStudentList(it)
            binding.swipeRefresh.isRefreshing = false

        })


        //observe errorLD
        viewModel.errorLD.observe(viewLifecycleOwner, Observer{
            if(it)
                binding.txtError.visibility = View.VISIBLE
            else
                binding.txtError.visibility = View.GONE

        })

        //observe loadingLD

        viewModel.loadingLD.observe(viewLifecycleOwner, Observer{
            if(it)
                binding.progressLoad.visibility = View.VISIBLE
            else
                binding.progressLoad.visibility = View.GONE

        })
    }


}