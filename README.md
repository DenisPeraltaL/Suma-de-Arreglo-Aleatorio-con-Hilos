# Suma de Arreglo Aleatorio con Hilos
**Tabla de contenido**

## 📌 ¿Qué hace el programa?
El programa SumaConHilos es una aplicación en Java con interfaz gráfica (usando Swing) que permite:
- Generar un arreglo de números aleatorios de gran tamaño (100,000 a 10,000,000 elementos).
- Sumar los elementos del arreglo utilizando múltiples hilos, lo que simula el procesamiento paralelo.
- Mostrar en pantalla las sumas parciales realizadas por cada hilo y al final la suma total del arreglo.
- El usuario puede seleccionar entre 2, 4 u 8 hilos para realizar la suma paralela. Esto permite observar cómo la carga de trabajo se distribuye y cómo cambia el rendimiento dependiendo del número de hilos.


## 🧠 Explicación del código

### 1. Generación del arreglo
- Se elige aleatoriamente un tamaño entre los tres.
- Se llena el arreglo con valores aleatorios del 0 al 99.

Java　
```java
int[] tamaños = {100_000, 1_000_000, 10_000_000};
int tamaño = tamaños[random.nextInt(tamaños.length)];
arreglo = new int[tamaño];

```


### 2. División del trabajo
- Se crea un arreglo sumaParcial para almacenar los resultados de cada hilo.
- Se inicializa un arreglo de hilos.

Java　
```java
int numHilos = Integer.parseInt((String) cantidadHilosCombo.getSelectedItem());
int tamanoArreglo = arreglo.length;
long[] sumaParcial = new long[numHilos];
Thread[] hilos = new Thread[numHilos];

```


### 3. Cálculo con hilos
Cada hilo calcula la suma de una parte del arreglo:

Java　
```java
int inicio = indice * (tamanoArreglo / numHilos);
int fin = (indice == numHilos - 1) ? tamanoArreglo : (indice + 1) * (tamanoArreglo / numHilos);

```

- La división garantiza que cada hilo procese una sección distinta del arreglo.
- El último hilo se asegura de tomar los elementos restantes (por si la división no es exacta).


### 4. Sincronización
Después de iniciar los hilos:

Java　
```java
for (Thread hilo : hilos) {
    hilo.join();
}

```

- Se espera a que todos los hilos terminen con .join().



### 5. Resultado final
Después de recolectar las sumas parciales:

Java　
```java
for (long s : sumaParcial) {
    sumaFinal += s;
}

```

-Se suman las sumas parciales y se muestra el total en la interfaz.


## 📈 Explicación de los resultados
Los resultados aparecen en el JTextArea:
- Primero, muestra cuántos elementos tiene el arreglo.
- Luego, para cada hilo, se muestra su suma parcial.
- Finalmente, aparece la suma total del arreglo.

![image](https://github.com/user-attachments/assets/c41d26f3-e166-4db5-b641-f6fda5cf5ac6)

![image](https://github.com/user-attachments/assets/9aca03f4-2a34-45bb-b268-cdeddfd3f206)


- Cada hilo trabaja con una porción diferente del arreglo.
- La suma total debe coincidir con la suma de todas las parciales.
- Usar más hilos puede mejorar la velocidad (aunque depende del procesador).
