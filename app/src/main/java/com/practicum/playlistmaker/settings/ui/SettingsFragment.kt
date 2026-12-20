package com.practicum.playlistmaker.settings.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.databinding.FragmentSettingsBinding
import com.practicum.playlistmaker.sharing.domain.EmailData
import org.koin.androidx.viewmodel.ext.android.viewModel

class SettingsFragment : Fragment() {

    private val settingsViewModel: SettingsViewModel by viewModel<SettingsViewModel>()

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        settingsViewModel.observeDarkMode().observe(viewLifecycleOwner) { isDark ->
            binding.switchDarkMode.isChecked = isDark
        }

        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            settingsViewModel.toggleDarkMode(isChecked)
        }

        binding.clickableShareRow.setOnClickListener {
            settingsViewModel.shareApp(getString(R.string.url_practicum))
        }

        binding.clickableSupportRow.setOnClickListener {
            val emailData = EmailData(
                to = arrayOf(getString(R.string.my_email)),
                subject = getString(R.string.mail_subject),
                body = getString(R.string.mail_text)
            )
            settingsViewModel.openSupport(emailData)
        }

        binding.clickableAgreementRow.setOnClickListener {
            settingsViewModel.openTerms(getString(R.string.url_agreement))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}