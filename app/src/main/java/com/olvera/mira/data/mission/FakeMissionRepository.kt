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
        )
    )

    override suspend fun getDailyMission(dayNumber: Int): Mission? {
        return missions.firstOrNull { it.dayNumber == dayNumber }
    }
}
