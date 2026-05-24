# RPG de Mordor — El Señor de los Anillos

Juego RPG por turnos con interfaz gráfica en Java Swing, basado en el universo de El Señor de los Anillos.

## Descripción

Controlas a Frodo  enfrentando enemigos de Mordor: Orcos, Nazgul y Sauron. Te acompañan Aragorn y Gandalf como aliados. Cada partida es distinta gracias a valores aleatorios de vida, daño y curación.

## Características

- Interfaz gráfica completa en **Java Swing** con estética oscura tipo Mordor
- **Top 5 de puntajes** visible en el menú principal y pantalla de fin
- **Todo aleatorio**: vida del jugador, daño, curación, stats de enemigos y aliados
- Barras de vida en tiempo real para todos los personajes
- Log de combate con historial de acciones
- Pantalla de menú, juego y fin de partida

## Tecnologías

- Java 11+
- javax.swing (GUI)
- Programación Orientada a Objetos (herencia, polimorfismo, interfaces, abstracción)

## Cómo ejecutar

1. Abrir el proyecto en **IntelliJ IDEA**
2. File → Open → seleccionar la carpeta `ProyectoFinal`
3. Marcar `src` como Sources Root (clic derecho → Mark Directory As → Sources Root)
4. Ejecutar `Main.java` (clic derecho → Run 'Main.main()')

## Estructura de clases

- `Personaje` (abstracta) → `Jugador`, `Enemigo` → `Orco`, `Nazgul`, `Sauron`
- `Guerrero`, `Mago` (aliados)
- `Item` → `Arma`, `Botiquin`
- `Inventario`, `Atacable` (interfaz), `Curable` (interfaz)
- `Main` — GUI completa en Swing

## Integrantes
Michael Gonzalez

Samuel Jimenez
