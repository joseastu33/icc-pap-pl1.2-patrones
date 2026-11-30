# Ingeniería en Ciencias de la Computación

### Programación Aplicada

### PL1.2 - Patrones: SnakeLab

## Integrantes
- Andrés Mendez
- José Astudillo

## Mockup realizado

![Mockup realizado](docs/Mockup.png)

## Mockup mejorado con Stitch AI

![Mockup mejorado con Stitch AI](docs/image-1.png)

## Diagrama UML

![Diagrama UML](docs/image-2.png)

## Patrón escogido: Observer

El patrón Observer lo utilizamos para notificar a la interfaz cuando existen cambios en el juego. Por ejemplo, cuando cambia el puntaje obtenido o el estado de la partida.

De esta manera, los componentes que están registrados como observadores reciben las notificaciones y pueden actualizar la información que muestran.

## Versión de Java utilizada

OpenJDK 21.0.13.1 LTS

## Ejecución del proyecto

Para iniciar el juego desde una terminal, ejecutar el siguiente comando:

```bash
java -jar SnakeLab.jar
```