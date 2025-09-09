Este ejemplo está diseñado para resolver esta premisa inicial:

"Se desarrollará un ejercicio sencillo con Java 8 y la biblioteca Apache Spark 2.3, y, si es necesario, se utilizará Docker (servicios de almacenamiento, etc.).

El ejercicio consiste en lo siguiente:
A partir del conjunto de datos bancarios adjunto (bank.csv), se solicita la siguiente ETL:
Crear una ETL que facilite la información para que los usuarios puedan consultarla con un cliente SQL.
Crear una ETL para resolver las siguientes preguntas:
¿Cuál es el rango de edad de los usuarios que solicitan más préstamos?
¿Cuál es el rango de edad y el estado civil de los usuarios con mayor saldo en sus cuentas?
¿Cuál es la forma más común de contactar con los clientes de entre 25 y 35 años?
¿Cuál es el saldo promedio, máximo y mínimo para cada tipo de campaña, teniendo en cuenta su estado civil y profesión?
¿Cuál es el tipo de trabajo más común entre quienes están casados (trabajo = casados), quienes tienen casa propia (vivienda = sí), quienes tienen más de 1200 € en la cuenta y quienes pertenecen a la campaña 3?
Os adjunto el pdf original en el que lo pone y csv al que hace referencia la prueba.”

Esta es la forma de generar la imagen docker y ejecutarla:

````markdown
# 🏦 Bank ETL con Spark

Este proyecto es un ejemplo de ETL en Java con **Apache Spark** que procesa datos de clientes de un banco.

---

## 🛠️ Construcción de la imagen Docker

Para construir la imagen Docker del proyecto, ejecuta:

```bash
docker build -t bank-etl . --no-cache
````

<details>
<summary>📦 Salida resumida de la construcción</summary>

```
[+] Building 42.4s (17/17) FINISHED
=> [internal] load build definition from Dockerfile 0.0s
=> => transferring dockerfile: 925B 0.0s
=> [internal] load metadata for docker.io/library/eclipse-temurin:8-jdk-focal 0.5s
...
=> [stage-1 5/5] COPY data ./data 0.0s
=> exporting to image 5.3s
=> => naming to docker.io/library/bank-etl:latest 0.0s
```

> La imagen incluye el directorio `data/` con los archivos CSV necesarios para ejecutar el ETL.

</details>

---

## ▶️ Ejecución de la imagen

Para ejecutar el contenedor:

```bash
docker run --rm bank-etl
```

<details>
<summary>📝 Salida esperada</summary>

```
SLF4J: Class path contains multiple SLF4J bindings.
SLF4J: Actual binding is of type [org.slf4j.impl.Log4jLoggerFactory]
Using Spark's default log4j profile: org/apache/spark/log4j-defaults.properties
25/09/09 11:43:09 WARN NativeCodeLoader: Unable to load native-hadoop library for your platform... using builtin-java classes
```

</details>

---

## 📊 Datos cargados

| age | job          | marital | education | balance | housing | loan | contact  | day | month | campaign |
| --- | ------------ | ------- | --------- | ------- | ------- | ---- | -------- | --- | ----- | -------- |
| 34  | technician   | married | tertiary  | 1500    | yes     | no   | cellular | 5   | may   | 1        |
| 29  | entrepreneur | single  | secondary | 2000    | no      | yes  | cellular | 6   | may   | 3        |

---

## 📈 Análisis realizados

### 🔹 Rango de edad de usuarios con préstamos

| min\_age | max\_age |
| -------- | -------- |
| 29       | 29       |

### 🔹 Usuarios con mayor saldo

| age | marital | balance |
| --- | ------- | ------- |
| 29  | single  | 2000    |

### 🔹 Forma de contacto más común (25-35 años)

| contact  | count |
| -------- | ----- |
| cellular | 2     |

### 🔹 Estadísticas de saldo por campaña, marital y trabajo

| campaign | marital | job          | avg\_balance | max\_balance | min\_balance |
| -------- | ------- | ------------ | ------------ | ------------ | ------------ |
| 1        | married | technician   | 1500.0       | 1500         | 1500         |
| 3        | single  | entrepreneur | 2000.0       | 2000         | 2000         |

### 🔹 Trabajo más común entre casados

| job        | count |
| ---------- | ----- |
| technician | 1     |

### 🔹 Trabajo más común entre quienes tienen vivienda propia

| job        | count |
| ---------- | ----- |
| technician | 1     |

### 🔹 Trabajo más común entre saldo > 1200

| job          | count |
| ------------ | ----- |
| entrepreneur | 1     |

### 🔹 Trabajo más común en campaña 3

| job          | count |
| ------------ | ----- |
| entrepreneur | 1     |

---

## ☕ Versión de Java utilizada

```bash
java -version
```

<details>
<summary>📌 Salida esperada</summary>

```
openjdk version "1.8.0_282"
OpenJDK Runtime Environment Corretto-8.282.08.1 (build 1.8.0_282-b08)
OpenJDK 64-Bit Server VM Corretto-8.282.08.1 (build 25.282-b08, mixed mode)
```

</details>

---

