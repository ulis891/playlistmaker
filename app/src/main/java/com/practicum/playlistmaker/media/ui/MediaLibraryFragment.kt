package com.practicum.playlistmaker.media.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.databinding.FragmentMedialibraryBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class MediaLibraryFragment : Fragment(){

    companion object {
        private const val NUMBER = "number"

        fun newInstance(number: Int) = MediaLibraryFragment().apply {
            arguments = Bundle().apply {
                putInt(NUMBER, number)
            }
        }
    }

    private var _binding: FragmentMedialibraryBinding? = null
    private val binding get() = _binding!!


    private val favoritesTracksViewModel: FavoritesTracksViewModel by viewModel()
    private val playlistsViewModel: PlaylistsViewModel by viewModel()


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        _binding = FragmentMedialibraryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureTab()
    }

    private fun configureTab() {
        val tabNumber = arguments?.getInt(NUMBER, 1) ?: 1
        when (tabNumber) {
            1 -> {
                binding.newPlaylistButton.visibility = View.GONE
                binding.mediaMessage.text = getString(R.string.no_library_tracks_placeholder)
            }
            2 -> {
                binding.newPlaylistButton.visibility = View.VISIBLE
                binding.mediaMessage.text = getString(R.string.no_playlists_placeholder)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null

    }

}