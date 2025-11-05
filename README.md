# 🎯 TicTacToe-JavaAI

[![Java](https://img.shields.io/badge/Java-21+-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

Un juego de **Tres en Raya (Triqui)** implementado en Java con Inteligencia Artificial utilizando el algoritmo **Minimax**. El proyecto demuestra el uso de estructuras de datos tipo árbol n-ario y algoritmos de búsqueda adversarial para crear una IA competitiva.

## 📋 Tabla de Contenidos

- [🎯 TicTacToe-JavaAI](#-tictactoe-javaai)
  - [📋 Tabla de Contenidos](#-tabla-de-contenidos)
  - [🚀 Características](#-características)
  - [🏗️ Arquitectura del Proyecto](#️-arquitectura-del-proyecto)
  - [📊 Estructura de Clases](#-estructura-de-clases)
    - [🎮 Clase `Triqui`](#-clase-triqui)
    - [🎲 Clase `Tablero`](#-clase-tablero)
  - [🧠 Algoritmo Minimax](#-algoritmo-minimax)
    - [📈 Funcionamiento](#-funcionamiento)
    - [🎯 Estados de Evaluación](#-estados-de-evaluación)
    - [🔄 Estrategia](#-estrategia)
  - [⚙️ Requisitos del Sistema](#️-requisitos-del-sistema)
  - [🔧 Instalación y Ejecución](#-instalación-y-ejecución)
    - [1️⃣ Clonar el Repositorio](#1️⃣-clonar-el-repositorio)
    - [2️⃣ Compilar el Proyecto](#2️⃣-compilar-el-proyecto)
    - [3️⃣ Ejecutar el Juego](#3️⃣-ejecutar-el-juego)
    - [4️⃣ Alternativa con JAR](#4️⃣-alternativa-con-jar)
  - [🎮 Cómo Jugar](#-cómo-jugar)
    - [📋 Reglas del Juego](#-reglas-del-juego)
    - [🎯 Interfaz de Juego](#-interfaz-de-juego)
    - [🏆 Condiciones de Victoria](#-condiciones-de-victoria)
  - [📈 Análisis de Complejidad](#-análisis-de-complejidad)
    - [⏱️ Complejidad Temporal](#️-complejidad-temporal)
    - [💾 Complejidad Espacial](#-complejidad-espacial)
  - [🔍 Detalles Técnicos](#-detalles-técnicos)
    - [🛠️ Patrones de Diseño Utilizados](#️-patrones-de-diseño-utilizados)
    - [🧪 Optimizaciones Implementadas](#-optimizaciones-implementadas)
    - [🔒 Manejo de Errores](#-manejo-de-errores)

## 🚀 Características

- ✅ **Juego completo de Tres en Raya** con interfaz de consola
- 🤖 **IA inteligente** que utiliza el algoritmo Minimax
- 🌳 **Estructura de árbol n-ario** para representar estados del juego
- 🎯 **IA invencible** - nunca perderá una partida
- 🔍 **Generación dinámica** del árbol de posibilidades
- 📊 **Validación completa** de movimientos y estados de juego
- 🎨 **Interfaz intuitiva** de consola con visualización clara del tablero

## 🏗️ Arquitectura del Proyecto

```
src/main/java/org/florez/
├── Main.java          # Punto de entrada de la aplicación
├── Triqui.java        # Lógica principal del juego y algoritmo Minimax
├── Tablero.java       # Representación y operaciones del tablero
└── Nodo_nario.java    # Estructura de nodo para el árbol de decisiones
```

## 📊 Estructura de Clases

| Clase | Responsabilidad | Métodos Principales |
|-------|----------------|-------------------|
| **Main** | Punto de entrada | `main()` |
| **Triqui** | Lógica del juego y IA | `jugar()`, `minimax()`, `encontrarMejorMovimiento()` |
| **Tablero** | Estado del juego | `hacerMovimiento()`, `verificarEstado()`, `getCeldasVacias()` |
| **Nodo_nario** | Nodo del árbol | `agregarHijo()` |

### 🎮 Clase `Triqui`

```java
// Constantes del juego
private static final char JUGADOR_HUMANO = 'X';
private static final char JUGADOR_IA = 'O';
```

| Método | Descripción | Complejidad |
|--------|-------------|-------------|
| `generarPosibilidades()` | Construye el árbol de estados posibles | O(9!) |
| `minimax()` | Implementa el algoritmo Minimax | O(b^d) |
| `encontrarMejorMovimiento()` | Selecciona la mejor jugada | O(n) |
| `verificarFinDeJuego()` | Evalúa condiciones de victoria | O(1) |

### 🎲 Clase `Tablero`

| Método | Descripción | Complejidad |
|--------|-------------|-------------|
| `hacerMovimiento()` | Realiza un movimiento en el tablero | O(1) |
| `verificarEstado()` | Verifica ganador o empate | O(1) |
| `getCeldasVacias()` | Obtiene posiciones disponibles | O(9) |
| `clonar()` | Crea una copia del tablero | O(9) |
| `imprimirTablero()` | Muestra el estado actual | O(9) |

## 🧠 Algoritmo Minimax

El proyecto implementa el algoritmo Minimax para crear una IA competitiva:

### 📈 Funcionamiento

```mermaid
graph TD
    A[Estado Actual] --> B[Generar Posibilidades]
    B --> C[Evaluar con Minimax]
    C --> D[Seleccionar Mejor Movimiento]
    D --> E[Ejecutar Jugada]
```

### 🎯 Estados de Evaluación

| Estado | Valor | Descripción |
|--------|-------|-------------|
| Victoria IA | +10 | La IA gana la partida |
| Victoria Humano | -10 | El humano gana la partida |
| Empate | 0 | No hay ganador |
| Continúa | N/A | El juego sigue |

### 🔄 Estrategia

- **Maximizador**: La IA busca maximizar su puntuación
- **Minimizador**: Asume que el humano jugará óptimamente
- **Poda**: Se detiene cuando encuentra un estado terminal

## ⚙️ Requisitos del Sistema

| Componente | Versión Mínima | Recomendada |
|------------|----------------|-------------|
| **Java** | JDK 11+ | JDK 21+ |
| **Maven** | 3.6+ | 3.8+ |
| **Sistema Operativo** | Windows, macOS, Linux | Cualquiera |
| **Memoria RAM** | 512 MB | 1 GB |

## 🔧 Instalación y Ejecución

### 1️⃣ Clonar el Repositorio

```bash
git clone https://github.com/dvchinx/TicTacToe-JavaAI.git
cd TicTacToe-JavaAI
```

### 2️⃣ Compilar el Proyecto

```bash
mvn clean compile
```

### 3️⃣ Ejecutar el Juego

```bash
mvn exec:java -Dexec.mainClass="org.florez.Main"
```

### 4️⃣ Alternativa con JAR

```bash
mvn package
java -jar target/triqui-1.0-SNAPSHOT.jar
```

## 🎮 Cómo Jugar

### 📋 Reglas del Juego

1. **Objetivo**: Formar una línea de 3 símbolos (horizontal, vertical o diagonal)
2. **Jugadores**: Humano (X) vs IA (O)
3. **Turnos**: Alternados, comenzando por el humano
4. **Coordenadas**: Filas y columnas de 0 a 2

### 🎯 Interfaz de Juego

```
- - -
- - -
- - -

Es tu turno (X).
Ingresa la fila (0-2): 1
Ingresa la columna (0-2): 1

- - -
- X -
- - -

Turno de la IA (O), pensando...
La IA jugó.

O - -
- X -
- - -
```

### 🏆 Condiciones de Victoria

| Tipo | Descripción | Ejemplo |
|------|-------------|---------|
| **Horizontal** | 3 en línea horizontal | `X X X` |
| **Vertical** | 3 en línea vertical | `X`<br>`X`<br>`X` |
| **Diagonal** | 3 en línea diagonal | `X - -`<br>`- X -`<br>`- - X` |
| **Empate** | Tablero lleno sin ganador | Todas las casillas ocupadas |

## 📈 Análisis de Complejidad

### ⏱️ Complejidad Temporal

| Operación | Complejidad | Descripción |
|-----------|-------------|-------------|
| **Generar árbol completo** | O(9!) | Todos los estados posibles |
| **Minimax** | O(b^d) | b=factor ramificación, d=profundidad |
| **Evaluación de estado** | O(1) | Verificar victoria/empate |
| **Movimiento** | O(1) | Actualizar tablero |

### 💾 Complejidad Espacial

| Estructura | Espacio | Descripción |
|------------|---------|-------------|
| **Tablero** | O(1) | Matriz 3x3 fija |
| **Árbol de juego** | O(9!) | En el peor caso |
| **Pila de recursión** | O(d) | Profundidad máxima 9 |

## 🔍 Detalles Técnicos

### 🛠️ Patrones de Diseño Utilizados

- **Strategy Pattern**: Algoritmo Minimax intercambiable
- **State Pattern**: Estados del tablero
- **Builder Pattern**: Construcción del árbol de decisiones

### 🧪 Optimizaciones Implementadas

- ✅ **Clonación eficiente** de tableros
- ✅ **Evaluación temprana** de estados terminales
- ✅ **Generación dinámica** del árbol solo cuando es necesario
- ✅ **Validación robusta** de entrada del usuario

### 🔒 Manejo de Errores

| Error | Manejo | Mensaje |
|-------|--------|---------|
| **Entrada inválida** | Try-catch | "Entrada inválida. Por favor ingresa números." |
| **Coordenadas fuera de rango** | Validación | "Movimiento inválido. Inténtalo de nuevo." |
| **Casilla ocupada** | Verificación | "Movimiento inválido. Inténtalo de nuevo." |

---
<br/><br/><br/>

<div align="center">

**⭐ Si te gusta este proyecto, ¡dale una estrella! ⭐**

Desarrollado con ❤️ por [Jesús Florez](https://github.com/dvchinx)

[🚀 Reportar Bug](https://github.com/dvchinx/TicTacToe-JavaAI/issues) • [✨ Solicitar Feature](https://github.com/dvchinx/TicTacToe-JavaAI/issues)

</div>