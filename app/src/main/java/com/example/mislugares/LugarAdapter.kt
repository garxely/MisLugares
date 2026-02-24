package com.example.mislugares

import android.content.res.ColorStateList
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AdaptadorLugares(
    private var lugares: List<Lugar>,
    private val onItemClicked: (Int) -> Unit
) : RecyclerView.Adapter<AdaptadorLugares.ViewHolder>() {

    private lateinit var aplicacion: AplicacionMisLugares

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombreTextView: TextView = view.findViewById(R.id.nombre)
        val direccionTextView: TextView = view.findViewById(R.id.direccion)
        val distanciaTextView: TextView = view.findViewById(R.id.distancia)
        val fotoImageView: ImageView = view.findViewById(R.id.foto)
        val valoracionRatingBar: RatingBar = view.findViewById(R.id.valoracion)
        val dificultadTextView: TextView = view.findViewById(R.id.dificultad)
        val tipoBadge: TextView = view.findViewById(R.id.tipoBadge)
        val tipoColorBar: View = view.findViewById(R.id.tipoColorBar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        aplicacion = parent.context.applicationContext as AplicacionMisLugares
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lugar, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val lugar = lugares[position]
        val ctx = holder.itemView.context

        holder.nombreTextView.text = lugar.nombre
        holder.direccionTextView.text =
            lugar.direccion.takeIf { !it.isNullOrEmpty() } ?: "Sin dirección"
        holder.valoracionRatingBar.rating = lugar.valoracion

        // Color de tipo para barra lateral y badge
        val tipoColor = getTipoColor(lugar.tipo, ctx)
        holder.tipoColorBar.setBackgroundColor(tipoColor)
        holder.tipoBadge.text = lugar.tipo.texto
        holder.tipoBadge.backgroundTintList = ColorStateList.valueOf(tipoColor)

        // Dificultad: solo visible para senderismo/naturaleza
        if (lugar.tipo == TipoLugar.NATURALEZA || lugar.tipo == TipoLugar.SENDERISMO) {
            holder.dificultadTextView.visibility = View.VISIBLE
            val (textoDF, colorDF) = when (lugar.dificultad) {
                Dificultad.PRINCIPIANTE -> Pair("Principiante", ContextCompat.getColor(ctx, R.color.dificultad_principiante))
                Dificultad.INTERMEDIO   -> Pair("Intermedio",   ContextCompat.getColor(ctx, R.color.dificultad_intermedio))
                Dificultad.AVANZADO     -> Pair("Avanzado",     ContextCompat.getColor(ctx, R.color.dificultad_avanzado))
            }
            holder.dificultadTextView.text = textoDF
            holder.dificultadTextView.backgroundTintList = ColorStateList.valueOf(colorDF)
        } else {
            holder.dificultadTextView.visibility = View.GONE
        }

        // Distancia
        val posActual = aplicacion.posicionActual
        if (posActual != GeoPunto.SIN_POSICION && lugar.posicion != GeoPunto.SIN_POSICION) {
            val distancia = posActual.distancia(lugar.posicion)
            val textoDistancia = when {
                distancia > 2000 -> "${"%.1f".format(distancia / 1000)} km"
                distancia >= 0   -> "${distancia.toInt()} m"
                else             -> "..."
            }
            holder.distanciaTextView.text = textoDistancia
            holder.distanciaTextView.visibility = View.VISIBLE
        } else {
            holder.distanciaTextView.visibility = View.GONE
        }

        // Foto con Glide
        if (!lugar.fotoUri.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(Uri.parse(lugar.fotoUri))
                .placeholder(R.drawable.mapa)
                .error(R.drawable.mapa)
                .into(holder.fotoImageView)
        } else {
            Glide.with(holder.itemView.context)
                .load(R.drawable.mapa)
                .into(holder.fotoImageView)
        }

        holder.itemView.setOnClickListener {
            onItemClicked(position)
        }
    }

    override fun getItemCount() = lugares.size

    fun actualizarLugares(nuevosLugares: List<Lugar>) {
        this.lugares = nuevosLugares
        notifyDataSetChanged()
    }

    private fun getTipoColor(tipo: TipoLugar, ctx: android.content.Context): Int {
        return ContextCompat.getColor(ctx, when (tipo) {
            TipoLugar.RESTAURANTE          -> R.color.tipo_restaurante
            TipoLugar.BAR                  -> R.color.tipo_bar
            TipoLugar.COPAS                -> R.color.tipo_copas
            TipoLugar.NATURALEZA           -> R.color.tipo_naturaleza
            TipoLugar.SENDERISMO           -> R.color.tipo_senderismo
            TipoLugar.COMPRAS              -> R.color.tipo_compras
            TipoLugar.PARQUE               -> R.color.tipo_parque
            TipoLugar.HOTEL                -> R.color.tipo_hotel
            TipoLugar.DEPORTE              -> R.color.tipo_deporte
            TipoLugar.EDUCACION            -> R.color.tipo_educacion
            TipoLugar.ESPECTACULO          -> R.color.tipo_espectaculo
            TipoLugar.GASOLINERA           -> R.color.tipo_gasolinera
            else                           -> R.color.tipo_otros
        })
    }
}
