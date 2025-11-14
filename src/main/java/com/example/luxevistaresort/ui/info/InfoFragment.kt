package com.example.luxevistaresort.ui.info

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.luxevistaresort.R
import com.example.luxevistaresort.databinding.FragmentInfoBinding

class InfoFragment : Fragment() {

    private lateinit var binding: FragmentInfoBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentInfoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.tvExclusiveOffers.text = getString(R.string.offer_1).trimIndent()

        binding.tvAttractions.text = getString(R.string.offer_2).trimIndent()

        binding.tvNotifications.text = getString(R.string.offer_3).trimIndent()
    }
}
