#Grupo: Recursividad

#Respuestas
*Nueva estructura es más rápida que la búsqueda lineal anterior.
La nueva estructura de busqueda es mejor debido a la flexibilidad del ordenamiento, menos predisposición a fallas y con mayor facilidad de lectura. Siendo lasLa nueva linea emplea lógica avanza y funciones dinámicas que permiten una búsqueda rápida y eficiente, solucionando el problema del colapso del sistema. En la linea anterior, la búsqueda se realizaba en un array ordinario, teniendo que recorrerlo de principio a fin en cada iteración, complicando la escalabilidad a la hora de disponer cientos o miles de elementos. nuevas funciones más dinámicas.

*Como evitar problemas de bucles anidados en términos de rendimiento 
Evita los bucles porque se usa una búsqueda directa (Hashset). En vez de comparar cada coordenada (complejidad O(n²)) se hara una única revision sobre la colección, donde verifica en ese recorrido  si cada coordenada ya fue procesada, usando operaciones de busqueda e inserción promedio ( O(1)). Esto quiere decir que HashSet es de complejidad O(, reduce el tkempo de procesamiento por lo que podremos usar grandes volumenes de datos sin afectar negativamente al rendimiento.

*Ordenamiento natural sin romper la posibilidad de otras posibles formas
La manera de solucionarlo es con comparable y comparator, siendo por bateria el orden "natural" y dando posibilidades de otro tipo de orden (como por tarifa).Gracias a estas funciones, nos permite mantener una responsabilidad unica para cada criterio de comparación. Asi podremos ordenar de diferentes formas sin modificar o afectar la lógica interna de la entidad ni a los procesos.