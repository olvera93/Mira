package com.olvera.mira.data.mission

import com.olvera.mira.domain.model.Mission
import com.olvera.mira.domain.repository.MissionRepository

class FakeMissionRepository : MissionRepository {

    private val missions = listOf(
        Mission(
            id = "city-detail-01",
            dayNumber = 1,
            title = "Encuentra lo extraordinario",
            hook = "Fotografía algo cotidiano que casi nadie mira.",
            instructions = "Encuentra un detalle de tu ciudad y fotografíalo desde una perspectiva interesante.",
            technique = "Observación y selección del sujeto",
            techniqueExplanation = "La fotografía comienza antes de presionar el obturador.\n\n" +
                "Aprende a observar tu entorno e identificar pequeños detalles que normalmente pasan desapercibidos. " +
                "Busca texturas, formas, patrones, contrastes o elementos que cuenten una historia.\n\n" +
                "El secreto está en elegir un sujeto y darle protagonismo dentro de tu composición.",
            practiceSteps = listOf(
                "Observa tu entorno e identifica tres detalles que normalmente ignorarías.",
                "Acércate al que más llame tu atención y busca eliminar elementos que distraigan.",
                "Prueba diferentes ángulos y perspectivas antes de tomar la fotografía."
            ),
            photoObjective = "Consigue una fotografía de un objeto o detalle cotidiano que, gracias a tu perspectiva, parezca extraordinario.",
            durationMinutes = 10
        ),
        Mission(
            id = "city-thirds-02",
            dayNumber = 2,
            title = "Saca al sujeto del centro",
            hook = "Una foto con el sujeto a un lado suele contar más.",
            instructions = "Elige un sujeto de tu ciudad y colócalo sobre una de las líneas o puntos de la regla de los tercios.",
            technique = "Regla de los tercios",
            techniqueExplanation = "Imagina tu foto dividida en una cuadrícula de 3 × 3.\n\n" +
                "Los cuatro puntos donde se cruzan las líneas son lugares naturales para tu sujeto. " +
                "Colocarlo ahí, en vez de en el centro, deja espacio para que la foto respire y guía la mirada.\n\n" +
                "En la cámara de Mira, activa \"Guía\" para ver la cuadrícula mientras encuadras.",
            practiceSteps = listOf(
                "Abre la cámara y activa la Guía para ver la cuadrícula.",
                "Coloca a tu sujeto sobre uno de los cuatro puntos de cruce.",
                "Si hay horizonte, alinéalo con la línea de arriba o la de abajo, nunca en medio."
            ),
            photoObjective = "Consigue una fotografía donde el sujeto esté sobre uno de los puntos de la regla de los tercios y no en el centro.",
            durationMinutes = 10
        )
    )

    override suspend fun getDailyMission(dayNumber: Int): Mission? {
        return missions.firstOrNull { it.dayNumber == dayNumber }
    }
}
