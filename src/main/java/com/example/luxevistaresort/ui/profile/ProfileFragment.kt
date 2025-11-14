package com.example.luxevistaresort.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.luxevistaresort.databinding.FragmentProfileBinding
import com.example.luxevistaresort.ui.auth.LoginActivity
import com.example.luxevistaresort.utils.SessionManager
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding
    private lateinit var viewModel: ProfileViewModel
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        sessionManager = SessionManager(requireContext())
        viewModel = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(ProfileViewModel::class.java)

        viewModel.profile.observe(viewLifecycleOwner) { profile ->
            profile?.let {
                binding.etName.setText(it.name)
                binding.etEmail.setText(it.email)
                binding.etPreferences.setText(it.preferences)
                binding.etDates.setText(it.travelDates)
            }
        }

        viewModel.loadProfile()

        // Update profile
        binding.btnUpdate.setOnClickListener {
            val updatedName = binding.etName.text.toString()
            val updatedEmail = binding.etEmail.text.toString()
            val updatedPreferences = binding.etPreferences.text.toString()
            val updatedDates = binding.etDates.text.toString()

            viewModel.updateProfile(
                name = updatedName,
                email = updatedEmail,
                preferences = updatedPreferences,
                travelDates = updatedDates
            )

            Toast.makeText(requireContext(), "Profile updated", Toast.LENGTH_SHORT).show()
        }

        // Logout
        binding.btnLogout.setOnClickListener {
            sessionManager.logout()
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            requireActivity().finish()
        }
    }
}
