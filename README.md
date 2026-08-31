# Gestión de Alumnos — Java (Colecciones)

Práctica del módulo Programación (DAW). Gestión de un censo de alumnos y de un registro de partes utilizando diferentes colecciones de Java.

## Enunciado

El programa permite gestionar un **censo de alumnos** y un **registro de partes**.

Se utilizan dos tipos de colecciones:

* `ArrayList` para almacenar los partes registrados.
* `HashSet` para mantener el censo de alumnos sin duplicados.

Cada alumno tiene un **ID, nombre y curso**. El ID se utiliza para identificar a cada alumno y para comprobar si dos objetos `Alumno` son iguales.

## Clases

### Alumno

Atributos:

* `id`
* `nombre`
* `curso`

Métodos:

* Getters y setters
* `toString()` — muestra los datos del alumno
* `equals()` — compara alumnos mediante su ID
* `hashCode()` — genera el código hash utilizando el ID

### Main

Clase principal del programa.

Inicializa varios alumnos de ejemplo y gestiona dos colecciones:

* `ArrayList<Alumno> partes` — almacena los partes registrados.
* `Set<Alumno> censo` — almacena los alumnos del censo evitando duplicados.

El programa dispone de un menú con diferentes opciones para gestionar los alumnos y los partes.

## Menú

```text
---MENÚ DEL PROGRAMA---
1.-Mostrar censo de alumno
2.-Mostrar registro de partes
3.-Añadir alumno al censo
4.-Eliminar alumno del censo por ID
5.-Poner parte a un alumno buscándolo por ID
6.-Mostrar número de alumnos en el censo
7.-Mostrar número total de partes registrados
8.-Buscar datos alumno por ID y mostrar cuántas partes tiene
9.-Salir
```

## Funcionamiento

El programa permite:

* Mostrar todos los alumnos del censo.
* Mostrar el registro de partes.
* Añadir nuevos alumnos al censo.
* Eliminar alumnos mediante su ID.
* Añadir un parte a un alumno buscando su ID.
* Consultar el número de alumnos del censo.
* Consultar el número total de partes.
* Buscar un alumno y mostrar sus datos y número de partes.
* Salir del programa.

Al eliminar un alumno del censo, también se eliminan sus partes registradas.

## Colecciones utilizadas

### ArrayList

Se utiliza para almacenar los partes:

```java
ArrayList<Alumno> partes = new ArrayList();
```

Permite almacenar elementos repetidos, por lo que un mismo alumno puede aparecer varias veces si tiene varios partes.

### HashSet

Se utiliza para almacenar el censo:

```java
Set<Alumno> censo = new HashSet();
```

No permite alumnos duplicados. Para determinar si dos alumnos son iguales se utilizan los métodos `equals()` y `hashCode()` de la clase `Alumno`.

## Ejemplo de ejecución

```text
---MENÚ DEL PROGRAMA---
1.-Mostrar censo de alumno
2.-Mostrar registro de partes
3.-Añadir alumno al censo
4.-Eliminar alumno del censo por ID
5.-Poner parte a un alumno buscándolo por ID
6.-Mostrar número de alumnos en el censo
7.-Mostrar número total de partes registrados
8.-Buscar datos alumno por ID y mostrar cuántas partes tiene
9.-Salir

Elige una opción: 1

---CENSO DE ALUMNOS---
Alumno [id=1, nombre=Ana Pérez, curso=1ºDAM]
Alumno [id=2, nombre=Luis Solís, curso=1ºDAM]
Alumno [id=3, nombre=Marta Ruiz, curso=1ºDAM]
Alumno [id=4, nombre=Javier Ortega, curso=1ºDAW]
Alumno [id=5, nombre=Lucía Sánchez, curso=1ºDAW]
Alumno [id=6, nombre=Carlos Martín, curso=1ºDAW]
```

## Conceptos utilizados

* Programación Orientada a Objetos (POO)
* Clases y objetos
* Encapsulamiento
* Constructores
* Getters y setters
* `ArrayList`
* `HashSet`
* `Set`
* Colecciones de Java
* `equals()`
* `hashCode()`
* `toString()`
* Búsqueda de objetos por ID
* Menús mediante `switch`
* `Scanner`
* Bucles y condicionales

## Estructura

```text
📦 paq
 ┣ 📜 Alumno.java
 ┗ 📜 Main.java
```

## Autor

[Nataly Github](https://github.com/natalipaulino13) — DAW 2025/2026
