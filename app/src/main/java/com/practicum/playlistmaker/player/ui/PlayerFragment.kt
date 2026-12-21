package com.practicum.playlistmaker.player.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.Utils
import com.practicum.playlistmaker.databinding.FragmentPlayerBinding
import com.practicum.playlistmaker.player.ui.models.PlayerState
import com.practicum.playlistmaker.search.domain.models.Track
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf

class PlayerFragment: Fragment() {

    companion object {
        private const val EXTRA_TRACK_ID = "track_id"

        fun createIntent(trackId: String): Fragment{
            return PlayerFragment().apply {
                arguments = bundleOf(EXTRA_TRACK_ID to trackId)
            }
        }
    }

    private var _binding: FragmentPlayerBinding? = null
    private val binding get() = _binding!!

    private lateinit var trackId: String
    private val viewModel: PlayerViewModel by viewModel { parametersOf(trackId) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlayerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        trackId = requireArguments().getString(EXTRA_TRACK_ID) ?: ""

        binding.backArrow.setOnClickListener { parentFragmentManager.popBackStack() }
        binding.ibPlay.setOnClickListener {
            viewModel.playbackControl()
        }

        viewModel.observeTrack().observe(viewLifecycleOwner) { track ->
            bindTrack(track)
        }

        viewModel.observePlayerState().observe(viewLifecycleOwner) { state ->
            renderState(state)
        }


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onPause() {
        super.onPause()
        viewModel.pausePlayer()
    }

    private fun bindTrack(track: Track) {
        Glide.with(this)
            .load(track.getCoverArtwork())
            .centerCrop()
            .transform(RoundedCorners(Utils.dpToPx(8f, requireContext())))
            .placeholder(R.drawable.album_placeholder)
            .error(R.drawable.album_placeholder)
            .into(binding.ivAlbumCover)

        binding.tvSongName.text = track.trackName
        binding.tvArtistName.text = track.artistName
        binding.tvDurationValue.text = track.formattedDuration

        if (track.collectionName.isEmpty()) {
            binding.groupAlbum.visibility = View.GONE
        } else {
            binding.groupAlbum.visibility = View.VISIBLE
            binding.tvAlbumValue.text = track.collectionName
        }

        if (track.releaseDate.isEmpty()) {
            binding.groupYear.visibility = View.GONE
        } else {
            binding.groupYear.visibility = View.VISIBLE
            binding.tvYearValue.text = track.releaseDate.split("-")[0]
        }

        binding.tvGenreValue.text = track.primaryGenreName
        binding.tvCountryValue.text = track.country
    }

    private fun renderState(state: PlayerState) {
        when (state) {
            is PlayerState.Default -> {
                binding.ibPlay.isEnabled = false
                binding.ibPlay.setImageResource(R.drawable.ic_play_button_84)
                binding.tvPlayTime.setText(R.string.song_time_placeholder)
            }
            is PlayerState.Prepared -> {
                binding.ibPlay.isEnabled = true
                binding.ibPlay.setImageResource(R.drawable.ic_play_button_84)
                binding.tvPlayTime.setText(R.string.song_time_placeholder)
            }
            is PlayerState.Playing -> {
                binding.ibPlay.isEnabled = true
                binding.ibPlay.setImageResource(R.drawable.ic_pause_button_84)
                binding.tvPlayTime.text = state.progress
            }
            is PlayerState.Paused -> {
                binding.ibPlay.isEnabled = true
                binding.ibPlay.setImageResource(R.drawable.ic_play_button_84)
                binding.tvPlayTime.text = state.progress
            }
        }
    }
}