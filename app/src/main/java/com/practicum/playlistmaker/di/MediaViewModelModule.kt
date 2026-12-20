package com.practicum.playlistmaker.di

import com.practicum.playlistmaker.media.ui.FavoritesTracksViewModel
import com.practicum.playlistmaker.media.ui.PlaylistsViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val mediaViewModelModule = module {
    viewModel { FavoritesTracksViewModel() }
    viewModel { PlaylistsViewModel() }
}
