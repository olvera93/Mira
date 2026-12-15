package com.olvera.mira.di

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import com.olvera.mira.MiraApplication

/** Reads the [AppContainer] from the creation extras inside a `viewModelFactory` initializer. */
fun CreationExtras.appContainer(): AppContainer =
    (this[APPLICATION_KEY] as MiraApplication).container
