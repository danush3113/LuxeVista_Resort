package com.example.luxevistaresort.ui.rooms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.luxevistaresort.databinding.FragmentRoomsBinding

class RoomsFragment : Fragment() {

    private lateinit var binding: FragmentRoomsBinding
    private lateinit var viewModel: RoomViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRoomsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(RoomViewModel::class.java)
        binding.recyclerView.layoutManager = LinearLayoutManager(context)

        viewModel.fetchRooms()

        viewModel.rooms.observe(viewLifecycleOwner) { rooms ->
            binding.recyclerView.adapter = RoomAdapter(rooms)
        }
    }
}
