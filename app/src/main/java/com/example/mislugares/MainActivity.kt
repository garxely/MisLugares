package com.example.mislugares

import android.content.Intent
import android.content.SharedPreferences
import android.media.MediaPlayer
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.preference.PreferenceManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mislugares.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val repositorio: LugarRepositorio by lazy {
        (application as AplicacionMisLugares).repositorio
    }
    private val casosUsoLugar by lazy { CasosUsoLugar(this, repositorio) }

    private var mediaPlayer: MediaPlayer? = null
    private lateinit var prefs: SharedPreferences

    private lateinit var adaptador: AdaptadorLugares

    // Lista actualmente mostrada (filtrada según la pestaña seleccionada)
    private var listaFiltradaActual: List<Lugar> = emptyList()

    // Estado de la sección activa (false = Lugares de Interés, true = Senderismo)
    private var mostrandoSenderismo = false

    private val requestPermissionLauncher: ActivityResultLauncher<String> =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                casosUsoLocalizacion.permisoConcedido()
            }
        }
    private val casosUsoLocalizacion: CasosUsoLocalizacion by lazy {
        CasosUsoLocalizacion(this, requestPermissionLauncher)
    }
    private val preferenciasLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        finish()
        startActivity(intent)
    }

    companion object {
        var debeRefrescarLista = false
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        prefs = PreferenceManager.getDefaultSharedPreferences(this)

        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(this, R.raw.musica_fondo)
            mediaPlayer?.isLooping = true
        }

        adaptador = AdaptadorLugares(emptyList()) { posicion ->
            if (posicion < listaFiltradaActual.size) {
                val idLugar = listaFiltradaActual[posicion].id
                if (idLugar.isNotEmpty()) {
                    casosUsoLugar.mostrar(idLugar)
                }
            }
        }
        repositorio.adaptador = adaptador

        binding.contentMain.recyclerView.apply {
            setHasFixedSize(true)
            layoutManager = LinearLayoutManager(this@MainActivity)
            this.adapter = adaptador
        }

        binding.fab.setOnClickListener {
            val intent = Intent(this, EdicionLugarActivity::class.java)
            startActivity(intent)
        }

        configurarChipsOrden()
        configurarNavegacionInferior()

        casosUsoLocalizacion.ultimaLocalizacion()
    }

    private fun configurarChipsOrden() {
        sincronizarChipsConPreferencia()

        binding.contentMain.chipGroupOrden.setOnCheckedStateChangeListener { _, checkedIds ->
            if (checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            val nuevoOrden = when (checkedIds[0]) {
                R.id.chipOrdenNombre     -> "1"
                R.id.chipOrdenValoracion -> "2"
                R.id.chipOrdenDistancia  -> "3"
                else -> "1"
            }
            prefs.edit().putString("orden", nuevoOrden).apply()
            refrescarLista()
        }
    }

    private fun sincronizarChipsConPreferencia() {
        val ordenActual = prefs.getString("orden", "1") ?: "1"
        val chipId = when (ordenActual) {
            "2"  -> R.id.chipOrdenValoracion
            "3"  -> R.id.chipOrdenDistancia
            else -> R.id.chipOrdenNombre
        }
        // Evitar disparar el listener al sincronizar
        val grupo = binding.contentMain.chipGroupOrden
        if (grupo.checkedChipId != chipId) {
            grupo.check(chipId)
        }
    }

    private fun configurarNavegacionInferior() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_lugares_interes -> {
                    mostrandoSenderismo = false
                    binding.contentMain.textViewCategoria.text = "Lugares de Interés"
                    refrescarLista()
                    true
                }
                R.id.nav_senderismo -> {
                    mostrandoSenderismo = true
                    binding.contentMain.textViewCategoria.text = "Senderismo y Camping"
                    refrescarLista()
                    true
                }
                else -> false
            }
        }
        binding.bottomNav.selectedItemId = R.id.nav_lugares_interes
    }

    private fun refrescarLista() {
        repositorio.iniciarEscuchador { listaCompleta ->
            val filtrada = if (mostrandoSenderismo) {
                listaCompleta.filter {
                    it.tipo == TipoLugar.NATURALEZA || it.tipo == TipoLugar.SENDERISMO
                }
            } else {
                listaCompleta.filter {
                    it.tipo != TipoLugar.NATURALEZA && it.tipo != TipoLugar.SENDERISMO
                }
            }
            listaFiltradaActual = filtrada
            adaptador.actualizarLugares(filtrada)
        }
    }

    private fun iniciarMusica() {
        mediaPlayer?.let {
            if (prefs.getBoolean("musica_habilitada", true) && !it.isPlaying) {
                try {
                    it.start()
                } catch (e: IllegalStateException) {
                    android.util.Log.e("MainActivity", "Error al iniciar MediaPlayer", e)
                }
            }
        }
    }

    private fun pararMusica(liberarRecursos: Boolean = false) {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.pause()
            }
            if (liberarRecursos) {
                it.release()
                mediaPlayer = null
            }
        }
    }

    override fun onResume() {
        super.onResume()
        sincronizarChipsConPreferencia()
        refrescarLista()
        casosUsoLocalizacion.activarProveedores()
        iniciarMusica()
    }

    override fun onPause() {
        super.onPause()
        casosUsoLocalizacion.desactivarProveedores()
        pararMusica(liberarRecursos = false)
        repositorio.detenerEscuchador()
    }

    override fun onDestroy() {
        super.onDestroy()
        pararMusica(liberarRecursos = true)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_mapa -> {
                val intent = Intent(this, MapaActivity::class.java)
                startActivity(intent)
                true
            }
            R.id.action_preferencias -> {
                val intent = Intent(this, PreferenciasActivity::class.java)
                preferenciasLauncher.launch(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
