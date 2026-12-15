package com.olvera.mira.data.mission

import com.olvera.mira.domain.model.CameraOverlay
import com.olvera.mira.domain.model.Lesson
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.domain.repository.MissionRepository

/**
 * Missions for the "Mira tu ciudad en 7 días" challenge, bundled with the app.
 * Each day teaches one technique and pairs it with a camera overlay.
 */
class LocalMissionRepository : MissionRepository {

    override suspend fun getDailyMission(dayNumber: Int): Mission? =
        missions.firstOrNull { it.dayNumber == dayNumber }

    override suspend fun getAllMissions(): List<Mission> = missions

    companion object {
        val missions: List<Mission> = listOf(
            Mission(
                id = "city-detail-01",
                dayNumber = 1,
                title = "Encuentra lo extraordinario",
                hook = "Fotografía algo cotidiano que casi nadie mira.",
                technique = "Observación y selección del sujeto",
                techniqueExplanation = "La fotografía comienza antes de presionar el obturador.\n\n" +
                    "Aprende a observar tu entorno e identificar pequeños detalles que normalmente pasan desapercibidos. " +
                    "Busca texturas, formas, patrones, contrastes o elementos que cuenten una historia.\n\n" +
                    "El secreto está en elegir un sujeto y darle protagonismo dentro de tu composición.",
                practiceSteps = listOf(
                    "Observa tu entorno e identifica tres detalles que normalmente ignorarías.",
                    "Acércate al que más llame tu atención y elimina lo que distraiga.",
                    "Prueba diferentes ángulos y perspectivas antes de disparar."
                ),
                photoObjective = "Una fotografía de un objeto o detalle cotidiano que, gracias a tu perspectiva, parezca extraordinario.",
                durationMinutes = 10,
                instructions = "Camina diez minutos sin prisa. Elige un solo detalle de tu " +
                    "ciudad (una textura, una manija, una grieta) y acércate hasta que llene " +
                    "la mayor parte del encuadre.",
                lesson = Lesson(
                    title = "Una foto, un sujeto",
                    keyPoints = listOf(
                        "Elige un sujeto claro antes de levantar la cámara.",
                        "Acércate: si dudas, da dos pasos más.",
                        "Revisa los bordes y saca lo que distraiga."
                    ),
                    proTip = "Toca la pantalla sobre tu sujeto para enfocarlo y medir la luz ahí."
                ),
                overlay = CameraOverlay.NONE,
                selfCheck = listOf(
                    "Se entiende cuál es el sujeto en un segundo.",
                    "No hay objetos que distraigan en los bordes.",
                    "El sujeto está enfocado."
                ),
                emoji = "🔍",
                badgeName = "Ojo curioso",
                feedback = "Encontraste belleza donde otros solo pasan de largo. Ese es el primer paso de cualquier fotógrafo."
            ),
            Mission(
                id = "city-thirds-02",
                dayNumber = 2,
                title = "Sal del centro",
                hook = "Coloca a tu sujeto fuera del centro y observa cómo cambia la foto.",
                technique = "Regla de los tercios",
                techniqueExplanation = "Divide la imagen en tres partes iguales a lo ancho y a lo " +
                    "alto. Los puntos donde se cruzan las líneas son lugares naturales " +
                    "para poner tu sujeto.",
                practiceSteps = listOf(
                    "Activa la guía de tercios en la cámara.",
                    "Coloca a tu sujeto sobre una de las cuatro intersecciones.",
                    "Gira o muévete para dejar espacio hacia donde mira o avanza."
                ),
                photoObjective = "Una fotografía con un sujeto aislado fuera del centro y con aire hacia donde mira.",
                durationMinutes = 10,
                instructions = "Encuentra una persona, árbol o farol aislado. Usa la " +
                    "cuadrícula y colócalo sobre una de las intersecciones, dejando espacio " +
                    "hacia donde mira o se mueve.",
                lesson = Lesson(
                    title = "La regla de los tercios",
                    keyPoints = listOf(
                        "Pon el sujeto en una intersección, no en el centro.",
                        "Coloca el horizonte en el tercio superior o inferior.",
                        "Deja aire en la dirección hacia la que mira el sujeto."
                    ),
                    proTip = "Es una guía, no una ley. Rómpela cuando tengas una razón."
                ),
                overlay = CameraOverlay.RULE_OF_THIRDS,
                selfCheck = listOf(
                    "El sujeto está cerca de una intersección de la cuadrícula.",
                    "El horizonte no corta la foto por la mitad.",
                    "Hay espacio hacia donde mira el sujeto."
                ),
                emoji = "📐",
                badgeName = "Maestro de los tercios",
                feedback = "Sacar al sujeto del centro le da aire y movimiento a tu foto. Ya lo sientes."
            ),
            Mission(
                id = "city-lines-03",
                dayNumber = 3,
                title = "Sigue la línea",
                hook = "Usa calles, banquetas o barandales para guiar la mirada.",
                technique = "Líneas guía",
                techniqueExplanation = "El ojo sigue las líneas de forma natural. Si la línea " +
                    "termina en tu sujeto, la foto se ordena sola.",
                practiceSteps = listOf(
                    "Busca calles, banquetas, barandales o vías que formen líneas.",
                    "Haz que la línea entre por una esquina o borde del encuadre.",
                    "Baja la cámara y prueba al menos dos alturas."
                ),
                photoObjective = "Una fotografía donde una línea clara lleve la mirada hasta tu punto de interés.",
                durationMinutes = 15,
                instructions = "Busca una línea que entre por una esquina o borde de la foto " +
                    "y lleve hacia un punto de interés. Agáchate o cambia de lado hasta que " +
                    "la línea se vea fuerte.",
                lesson = Lesson(
                    title = "Líneas que guían la mirada",
                    keyPoints = listOf(
                        "Haz que la línea empiece en un borde o esquina.",
                        "Las diagonales dan más energía que las horizontales.",
                        "Bajar la cámara exagera la perspectiva."
                    ),
                    proTip = "Las líneas convergentes (vías, pasillos) crean mucha profundidad."
                ),
                overlay = CameraOverlay.RULE_OF_THIRDS,
                selfCheck = listOf(
                    "Hay una línea clara que entra desde un borde.",
                    "La línea lleva hacia algo interesante.",
                    "Probé al menos dos alturas de cámara."
                ),
                emoji = "🛤️",
                badgeName = "Guía de miradas",
                feedback = "Tus líneas ahora llevan la mirada justo a donde quieres."
            ),
            Mission(
                id = "city-light-04",
                dayNumber = 4,
                title = "Persigue la luz",
                hook = "Fotografía el mismo lugar con luz de frente, lateral y a contraluz.",
                technique = "Dirección de la luz",
                techniqueExplanation = "La misma escena se ve plana, dramática o mágica según de " +
                    "dónde venga la luz. La luz lateral revela texturas y volumen.",
                practiceSteps = listOf(
                    "Elige un objeto que puedas rodear.",
                    "Fotografíalo con luz de frente, de lado y a contraluz.",
                    "Compara las tres y quédate con la que tenga más volumen."
                ),
                photoObjective = "Una fotografía donde la dirección de la luz revele forma, textura o una silueta.",
                durationMinutes = 15,
                instructions = "Elige un objeto que puedas rodear. Toma una foto con el sol " +
                    "detrás de ti, otra con el sol a un lado y otra con el sol detrás del " +
                    "objeto. Quédate con la que tenga más volumen.",
                lesson = Lesson(
                    title = "La luz cambia todo",
                    keyPoints = listOf(
                        "Luz frontal: colores fieles, poca textura.",
                        "Luz lateral: volumen, sombras y textura.",
                        "Contraluz: siluetas y bordes brillantes."
                    ),
                    proTip = "La primera y la última hora de sol dan la luz más suave y cálida."
                ),
                overlay = CameraOverlay.NONE,
                selfCheck = listOf(
                    "Sé de dónde viene la luz en mi foto.",
                    "Las sombras ayudan a mostrar forma o textura.",
                    "Las zonas claras no están quemadas."
                ),
                emoji = "🌅",
                badgeName = "Cazador de luz",
                feedback = "Has demostrado una gran observación. La luz puede revelar ángulos y formas únicas de tu ciudad."
            ),
            Mission(
                id = "city-reflections-05",
                dayNumber = 5,
                title = "La ciudad al revés",
                hook = "Encuentra un reflejo en un charco, ventana o superficie pulida.",
                technique = "Reflejos y simetría",
                techniqueExplanation = "La simetría transmite calma y orden. Los reflejos te dan " +
                    "una segunda versión de la escena y rompen la rutina visual.",
                practiceSteps = listOf(
                    "Busca un charco, ventana o superficie pulida.",
                    "Acerca la cámara a la superficie para agrandar el reflejo.",
                    "Usa la guía de simetría y el nivel para alinear la foto."
                ),
                photoObjective = "Una fotografía simétrica donde el reflejo sea tan importante como la escena real.",
                durationMinutes = 15,
                instructions = "Busca un reflejo y alinea la línea donde se encuentra con la " +
                    "realidad en el centro de la guía de simetría. Mantén el teléfono " +
                    "nivelado.",
                lesson = Lesson(
                    title = "Simetría y reflejos",
                    keyPoints = listOf(
                        "Para simetría, centra el sujeto sin miedo.",
                        "Acerca la cámara al charco para un reflejo más grande.",
                        "Usa el indicador de nivel para que nada se incline."
                    ),
                    proTip = "Después de llover la ciudad está llena de espejos."
                ),
                overlay = CameraOverlay.SYMMETRY,
                selfCheck = listOf(
                    "El horizonte o eje de simetría está recto.",
                    "El reflejo se distingue con claridad.",
                    "Las dos mitades se equilibran."
                ),
                emoji = "🪞",
                badgeName = "Mundo espejo",
                feedback = "Viste la ciudad dos veces en una sola foto. La simetría te queda bien."
            ),
            Mission(
                id = "city-frame-06",
                dayNumber = 6,
                title = "Un marco dentro del marco",
                hook = "Encuadra tu sujeto a través de una puerta, arco o ventana.",
                technique = "Encuadre natural",
                techniqueExplanation = "Un marco dentro de la foto dirige la mirada, da " +
                    "profundidad y cuenta dónde estabas parado.",
                practiceSteps = listOf(
                    "Encuentra un arco, ventana, puerta o ramas.",
                    "Coloca a tu sujeto dentro de ese hueco.",
                    "Toca el sujeto para enfocar y medir la luz ahí."
                ),
                photoObjective = "Una fotografía donde un marco natural rodee al sujeto y dé profundidad.",
                durationMinutes = 15,
                instructions = "Encuentra un hueco (arco, ventana, ramas) y úsalo para " +
                    "rodear a tu sujeto. Prueba enfocar el sujeto y dejar el marco más " +
                    "oscuro o desenfocado.",
                lesson = Lesson(
                    title = "Encuadre natural",
                    keyPoints = listOf(
                        "El marco no necesita rodear todo el sujeto.",
                        "Un marco oscuro hace que el sujeto brille.",
                        "Cuida que el marco no compita con el sujeto."
                    ),
                    proTip = "Toca el sujeto para medir la luz ahí y el marco quedará más oscuro."
                ),
                overlay = CameraOverlay.RULE_OF_THIRDS,
                selfCheck = listOf(
                    "Hay un marco claro alrededor del sujeto.",
                    "El sujeto sigue siendo lo más importante.",
                    "La foto tiene sensación de profundidad."
                ),
                emoji = "🖼️",
                badgeName = "Enmarcador",
                feedback = "Un marco dentro del marco le da profundidad e historia a tu imagen."
            ),
            Mission(
                id = "city-story-07",
                dayNumber = 7,
                title = "Tu ciudad en una foto",
                hook = "Combina lo aprendido para contar cómo se siente tu ciudad.",
                technique = "Composición completa",
                techniqueExplanation = "Las técnicas son herramientas para contar algo. Elige " +
                    "primero la historia y luego las herramientas que la refuercen.",
                practiceSteps = listOf(
                    "Elige una palabra que describa tu ciudad.",
                    "Busca una escena que la represente.",
                    "Combina al menos dos técnicas de la semana y toma varias fotos."
                ),
                photoObjective = "Una fotografía que transmita tu palabra usando al menos dos técnicas de la semana.",
                durationMinutes = 20,
                instructions = "Piensa en una palabra que describa tu ciudad. Sal a " +
                    "buscarla y usa al menos dos técnicas de esta semana en una sola foto.",
                lesson = Lesson(
                    title = "Junta todo",
                    keyPoints = listOf(
                        "Empieza con una idea, no con la cámara.",
                        "Combina sujeto claro, buena luz y una composición.",
                        "Toma varias y quédate con la mejor."
                    ),
                    proTip = "Compara esta foto con la del día 1: ahí está tu progreso."
                ),
                overlay = CameraOverlay.RULE_OF_THIRDS,
                selfCheck = listOf(
                    "La foto transmite la palabra que elegí.",
                    "Usé al menos dos técnicas de la semana.",
                    "Estoy orgulloso de esta foto."
                ),
                emoji = "🏙️",
                badgeName = "Mirada de ciudad",
                feedback = "Completaste el reto. Compara esta foto con la del día 1: ese es tu progreso."
            )
        )
    }
}
