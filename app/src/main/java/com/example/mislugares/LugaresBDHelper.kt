package com.example.mislugares

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LugaresBDHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_VERSION = 4
        private const val DATABASE_NAME = "lugares.db"
        const val TABLE_LUGARES = "lugares"

        const val KEY_ID = "_id"
        const val KEY_NOMBRE = "nombre"
        const val KEY_DIRECCION = "direccion"
        const val KEY_LONGITUD = "longitud"
        const val KEY_LATITUD = "latitud"
        const val KEY_TIPO = "tipo"
        const val KEY_FOTO_URI = "fotoUri"
        const val KEY_TELEFONO = "telefono"
        const val KEY_URL = "url"
        const val KEY_COMENTARIO = "comentario"
        const val KEY_FECHA = "fecha"
        const val KEY_VALORACION = "valoracion"
        const val KEY_DIFICULTAD = "dificultad"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_LUGARES (
                $KEY_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $KEY_NOMBRE TEXT,
                $KEY_DIRECCION TEXT,
                $KEY_LONGITUD REAL,
                $KEY_LATITUD REAL,
                $KEY_TIPO INTEGER,
                $KEY_DIFICULTAD INTEGER,
                $KEY_FOTO_URI TEXT,
                $KEY_TELEFONO INTEGER,
                $KEY_URL TEXT,
                $KEY_COMENTARIO TEXT,
                $KEY_FECHA BIGINT,
                $KEY_VALORACION REAL
            )
        """.trimIndent()
        db.execSQL(createTableQuery)

        // ==========================================
        // SENDERISMO Y CAMPING — Cerros y Parques Naturales de Monterrey
        // ==========================================

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Cerro de la Silla', " +
                    "'Monterrey, Nuevo León', -100.2887, 25.6516, " +
                    "${TipoLugar.SENDERISMO.ordinal}, ${Dificultad.AVANZADO.ordinal}, " +
                    "null, 0, '', " +
                    "'Icono de Monterrey. Ruta exigente solo para senderistas con experiencia, con vistas panorámicas únicas.', ${System.currentTimeMillis()}, 4.8)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Parque Ecológico Chipinque', " +
                    "'San Pedro Garza García, NL', -100.3500, 25.6167, " +
                    "${TipoLugar.SENDERISMO.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Senderos naturales en la Sierra Madre con vistas increíbles de Monterrey. Ideal para familias.', ${System.currentTimeMillis()}, 5.0)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Parque La Estanzuela', " +
                    "'Carretera Nacional, NL', -100.1783, 25.5466, " +
                    "${TipoLugar.SENDERISMO.ordinal}, ${Dificultad.INTERMEDIO.ordinal}, " +
                    "null, 0, '', " +
                    "'Hermosas cascadas y rutas de senderismo de nivel intermedio en un entorno natural.', ${System.currentTimeMillis()}, 4.8)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Parque Ecológico La Huasteca', " +
                    "'Santa Catarina, NL', -100.4442, 25.6458, " +
                    "${TipoLugar.SENDERISMO.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Impresionantes cañones de roca caliza. Ideal para senderismo, ciclismo de montaña y escalada.', ${System.currentTimeMillis()}, 4.7)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Cerro de las Mitras', " +
                    "'Monterrey/Santa Catarina, NL', -100.4208, 25.7042, " +
                    "${TipoLugar.SENDERISMO.ordinal}, ${Dificultad.AVANZADO.ordinal}, " +
                    "null, 0, '', " +
                    "'Ruta técnica con minas abandonadas y vistas panorámicas de la ciudad. Solo para expertos.', ${System.currentTimeMillis()}, 4.9)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Cola de Caballo', " +
                    "'El Cercado, Santiago, NL', -100.1517, 25.4261, " +
                    "${TipoLugar.SENDERISMO.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Hermosa cascada natural de 25 metros, perfecta para ecoturismo y acampar en los alrededores.', ${System.currentTimeMillis()}, 4.6)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Cañón de la Huasteca', " +
                    "'Santa Catarina, NL', -100.4500, 25.6400, " +
                    "${TipoLugar.SENDERISMO.ordinal}, ${Dificultad.INTERMEDIO.ordinal}, " +
                    "null, 0, '', " +
                    "'Espectacular cañón con paredes verticales de hasta 300 metros. Zona de campamento disponible.', ${System.currentTimeMillis()}, 4.7)"
        )

        // ==========================================
        // LUGARES DE INTERÉS — Restaurantes, Centros Comerciales, Parques Urbanos
        // ==========================================

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Macroplaza (Gran Plaza)', " +
                    "'Centro de Monterrey, NL', -100.3098, 25.6692, " +
                    "${TipoLugar.PARQUE.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Una de las plazas más grandes del mundo. Rodeada de museos, el Obelisco de la Luz y espacios culturales.', ${System.currentTimeMillis()}, 4.5)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Parque Fundidora', " +
                    "'Av. Fundidora, Monterrey, NL', -100.3090, 25.6756, " +
                    "${TipoLugar.PARQUE.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Parque recreativo en antigua fundidora de acero. Tiene horno 3 habilitado como museo, patinódromo y lago.', ${System.currentTimeMillis()}, 4.8)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'La Gran Plaza Fashion Mall', " +
                    "'Av. Lázaro Cárdenas 1000, Monterrey, NL', -100.3102, 25.6694, " +
                    "${TipoLugar.COMPRAS.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Centro comercial de alta gama con más de 200 tiendas, restaurantes y cines. El más visitado de Monterrey.', ${System.currentTimeMillis()}, 4.3)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Galerías Monterrey', " +
                    "'Av. Insurgentes 2500, Monterrey, NL', -100.3320, 25.6950, " +
                    "${TipoLugar.COMPRAS.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Centro comercial con tiendas departamentales, moda, entretenimiento y amplia zona de restaurantes.', ${System.currentTimeMillis()}, 4.2)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'El Rey del Cabrito', " +
                    "'Constitución 817, Centro, Monterrey, NL', -100.3060, 25.6680, " +
                    "${TipoLugar.RESTAURANTE.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 8183450909, 'https://www.elreydecabrito.com.mx', " +
                    "'Restaurante icónico de Monterrey desde 1976. El mejor cabrito al pastor de la ciudad. Una parada obligada.', ${System.currentTimeMillis()}, 4.9)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Mercado Juárez', " +
                    "'Av. Juárez, Centro, Monterrey, NL', -100.3078, 25.6686, " +
                    "${TipoLugar.RESTAURANTE.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Mercado tradicional con decenas de puestos de comida regiomontana: gorditas, machacado, pan de pulque y más.', ${System.currentTimeMillis()}, 4.4)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Barrio Antiguo', " +
                    "'Barrio Antiguo, Centro, Monterrey, NL', -100.3078, 25.6689, " +
                    "${TipoLugar.ESPECTACULO.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, '', " +
                    "'Zona histórica y cultural con arte, galerías, cafés y vida nocturna. Patrimonio cultural de Monterrey.', ${System.currentTimeMillis()}, 4.6)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'Estadio BBVA (Rayados)', " +
                    "'Av. Pablo Livas 2011, Guadalupe, NL', -100.2486, 25.6697, " +
                    "${TipoLugar.DEPORTE.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 0, 'https://www.rayados.com', " +
                    "'Moderno estadio de fútbol, hogar de los Rayados de Monterrey. Capacidad para 53,500 personas.', ${System.currentTimeMillis()}, 4.8)"
        )

        db.execSQL(
            "INSERT INTO $TABLE_LUGARES VALUES (null, " +
                    "'MARCO — Museo de Arte Contemporáneo', " +
                    "'Zuazua 525, Centro, Monterrey, NL', -100.3083, 25.6681, " +
                    "${TipoLugar.EDUCACION.ordinal}, ${Dificultad.PRINCIPIANTE.ordinal}, " +
                    "null, 8183422477, 'https://www.marco.org.mx', " +
                    "'Museo de arte contemporáneo de clase mundial. Exposiciones nacionales e internacionales en continua rotación.', ${System.currentTimeMillis()}, 4.7)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_LUGARES")
        onCreate(db)
    }
}
