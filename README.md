Comparativa de Paradigmas de Programación
Descripción
Este proyecto implementa un sistema de inventario tecnológico utilizando Spring Boot.

Se desarrollaron dos soluciones para resolver el mismo problema:

Paradigma Imperativo
Paradigma Funcional (Streams API)
Problema Resuelto
El sistema:

Filtra equipos activos adquiridos en los últimos 5 años.
Agrupa los equipos por categoría.
Calcula valor total por categoría.
Calcula promedio de precios.
Obtiene el equipo más costoso de cada categoría.
Genera un resumen automático mediante Inteligencia Artificial.
Comparación de Paradigmas
Paradigma Imperativo
Utiliza:

for
if
variables acumuladoras
HashMap
Ventajas:

Control detallado de la ejecución.
Fácil seguimiento paso a paso.
Desventajas:

Más líneas de código.
Mayor esfuerzo de mantenimiento.
Paradigma Funcional
Utiliza:

Streams
filter
groupingBy
Collectors
summarizingDouble
summarizingDouble
Ventajas:

Código más compacto.
Mayor legibilidad.
Mejor mantenibilidad.
Desventajas:

Requiere conocimiento de programación funcional.
Conclusión
El paradigma funcional resulta más expresivo y mantenible para el procesamiento de grandes volúmenes de datos. El paradigma imperativo ofrece mayor control del flujo de ejecución, pero requiere más código y esfuerzo de mantenimiento.