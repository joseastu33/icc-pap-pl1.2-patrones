# Casos de prueba — SnakeLab

| ID | Operación / entrada | Resultado esperado | Aspecto validado | Evidencia |
|---|---|---|---|---|
| CA01 | Abrir SnakeLab | Se visualiza el tablero y la partida inicia en Preparado, sin movimiento. | State | <img src="./CA01_abrir_snakelab.png" width="250"> |
| CA02 | Iniciar y cambiar dirección con flechas | La serpiente se desplaza; se impide el giro directo de 180°. | Movimiento | <img src="./CA02_movimiento_serpiente.png" width="250"> |
| CA03 | Pausar y reanudar | La posición y las duraciones de efectos no cambian durante la pausa. | State | <img src="./CA03_pausar_reanudar.png" width="250"> |
| CA04 | Provocar colisión con borde | La partida pasa a Terminado y detiene el desplazamiento. | State / colisión | <img src="./CA04_colision_borde.png" width="250"> |
| CA05 | Provocar colisión con el cuerpo | La partida finaliza correctamente. | Colisión | <img src="./CA05_colision_cuerpo.png" width="250"> |
| CA06 | Consumir comida normal | La longitud aumenta y se actualiza la puntuación definida. | Mecánica | <img src="./CA06_comida_normal.png" width="250"> |
| CA07 | Ubicar comida en coordenadas libres | La comida aparece exactamente en X e Y. | Panel manual | <img src="./CA07_ubicar_comida.png" width="250"> |
| CA08 | Ingresar texto no numérico o coordenadas fuera de límites | Se rechaza la operación sin modificar la comida existente. | Validación | <img src="./CA08_validacion_coordenadas.png" width="250"> |
| CA09 | Intentar ubicar comida sobre la serpiente | Se rechaza la casilla ocupada y se conserva el tablero. | Validación | ![CA09](CA09_comida_sobre_serpiente.png) |
| CA10 | Presionar Generar aleatoria | La comida se ubica dentro de los límites y fuera del cuerpo. | Generación |  ![CA10](CA10_presionar_generar_aleatoria.png)   |
| CA11 | Solicitar comida sin casillas disponibles | Se informa que el tablero está completo y la partida se resuelve coherentemente. | Caso límite | ![CA11](CA11_solicitar_comida_sin_casillas.png) |
| CA12 | Consumir alimento de puntuación doble | Se activa el decorador y se observa la modificación de los puntos durante su vigencia. | Decorator | ![CA12](CA12_puntuacion_doble.png) |
| CA13 | Consumir alimento de velocidad | Se aplica el decorador y cambia el intervalo de desplazamiento. | Decorator | ![CA13](CA13_consumir_alimento_velocidad.png) |
| CA14 | Mantener ambos efectos activos | Se comprueba la composición de los dos decoradores y su finalización. | Decorator | ![CA14](CA14_mantener_ambos_efectos_activos.png) |
| CA15 | Reiniciar una partida | Se restablecen cuerpo, puntuación, velocidad, comida y efectos. | State / reinicio | ![CA15](CA15_reiniciar_juego.png) |
| CA16 | Ejecutar caso del tercer patrón | Una operación real demuestra la intervención de sus participantes. | Tercer patrón | ![CA16](CA16_ejecutar_tercer_patron.png) |
| CA17 | Ejecutar `java -jar SnakeLab.jar` | El juego abre desde terminal, sin iniciar el IDE, con la versión documentada. | Distribución | ![CA17](CA17_jar_ejecutable.png) |

## CONCLUSIONES

**1. Utilidad del patrón State en el control de la partida**

La implementación del patrón State permitió organizar el comportamiento de SnakeLab mediante los estados PREPARADO, JUGANDO, PAUSADO y TERMINADO. Esto facilitó controlar las transiciones de la partida y evitar que el movimiento continuara cuando el juego estaba pausado o había finalizado. Esta funcionalidad se comprobó durante las pruebas de ejecución, especialmente al iniciar, pausar y provocar una colisión con los bordes del tablero. Por lo tanto, se evidencia que State permite mantener un control más organizado del ciclo de vida de la partida.

**2. Composición de efectos mediante el patrón Decorator**

La implementación del patrón Decorator permitió agregar funcionalidades a las reglas del juego sin modificar directamente su comportamiento base. Mediante este patrón se incorporaron efectos como la duplicación de puntos y la modificación de la velocidad de la serpiente. Esta decisión facilitó combinar los efectos y mantener separadas las reglas originales de las funcionalidades adicionales. Las pruebas de consumo de alimentos y aplicación de efectos permitieron comprobar el funcionamiento de estas características.

**3. Aporte del patrón Observer en la comunicación del sistema**

El patrón Observer permitió establecer un mecanismo de notificación entre la lógica de la partida y los componentes que necesitan conocer sus cambios. De esta manera, la interfaz puede reflejar información como el estado actual y la puntuación sin depender de una actualización manual desde cada componente. Esto contribuye a reducir el acoplamiento entre la lógica del juego y la presentación visual, facilitando el mantenimiento y la organización del programa.

**4. Distribución y compatibilidad del archivo JAR**

La generación de un archivo JAR permite distribuir la aplicación Java sin necesidad de entregar individualmente todos los archivos fuente. Sin embargo, su ejecución en otros equipos está condicionada por la compatibilidad de la versión de Java utilizada, la configuración del entorno y la inclusión de las dependencias y recursos necesarios. Por ello, es importante comprobar el funcionamiento del JAR en un entorno distinto al de desarrollo antes de considerar garantizada su portabilidad. Esta constituye una limitación que debe tenerse en cuenta durante la distribución del proyecto.