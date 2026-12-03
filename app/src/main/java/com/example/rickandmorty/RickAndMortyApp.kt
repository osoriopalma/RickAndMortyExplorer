package com.example.rickandmorty

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp //anotacion para inicializar Hilt y generar el contenedor de dependencias a nivel de toda la aplicación
class RickAndMortyApp : Application() {

}