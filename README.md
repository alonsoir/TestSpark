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

┌<▸> ~/g/TestSpark
└➤ docker build -t bank-etl . --no-cache                                                                                                                                                       
[+] Building 42.4s (17/17) FINISHED                                                                                                                                       docker:desktop-linux
=> [internal] load build definition from Dockerfile                                                                                                                                      0.0s
=> => transferring dockerfile: 925B                                                                                                                                                      0.0s
=> [internal] load metadata for docker.io/library/eclipse-temurin:8-jdk-focal                                                                                                            0.5s
=> [internal] load metadata for docker.io/library/maven:3.9.5-eclipse-temurin-8                                                                                                          0.5s
=> [internal] load .dockerignore                                                                                                                                                         0.0s
=> => transferring context: 2B                                                                                                                                                           0.0s
=> [build 1/6] FROM docker.io/library/maven:3.9.5-eclipse-temurin-8@sha256:1e48aaf21b8c6aabdd0fed80ff696e8dd67ad46e87c26af26cd2f221494cc7b1                                              0.0s
=> => resolve docker.io/library/maven:3.9.5-eclipse-temurin-8@sha256:1e48aaf21b8c6aabdd0fed80ff696e8dd67ad46e87c26af26cd2f221494cc7b1                                                    0.0s
=> [stage-1 1/5] FROM docker.io/library/eclipse-temurin:8-jdk-focal@sha256:24dd0ef75eadf6107a0620471ce106d5df9716a2d4d54f2ac0f7cc16b144d823                                              0.0s
=> => resolve docker.io/library/eclipse-temurin:8-jdk-focal@sha256:24dd0ef75eadf6107a0620471ce106d5df9716a2d4d54f2ac0f7cc16b144d823                                                      0.0s
=> [internal] load build context                                                                                                                                                         0.0s
=> => transferring context: 464B                                                                                                                                                         0.0s
=> CACHED [stage-1 2/5] WORKDIR /app                                                                                                                                                     0.0s
=> CACHED [build 2/6] WORKDIR /app                                                                                                                                                       0.0s
=> [build 3/6] COPY pom.xml .                                                                                                                                                            0.0s
=> [build 4/6] COPY src ./src                                                                                                                                                            0.0s
=> [build 5/6] RUN mvn clean package -DskipTests                                                                                                                                        35.5s
=> [build 6/6] RUN ls -la /app/target/                                                                                                                                                   0.2s
=> [stage-1 3/5] COPY --from=build /app/target/bank-etl-spark-1.0-SNAPSHOT.jar app.jar                                                                                                   0.0s
=> [stage-1 4/5] COPY --from=build /app/target/lib ./lib                                                                                                                                 0.3s
=> [stage-1 5/5] COPY data ./data                                                                                                                                                        0.0s
=> exporting to image                                                                                                                                                                    5.3s
=> => exporting layers                                                                                                                                                                   4.4s
=> => exporting manifest sha256:24aeda0bec9e1c28bf951235bae2f8d39fba52300c82e6953917f587a113010c                                                                                         0.0s
=> => exporting config sha256:29c265f3b64979bc6bb328eed1292e2553cb466a48f985c7f91de1add1380e20                                                                                           0.0s
=> => exporting attestation manifest sha256:9304fad924f27257d75da43337f7cdd0a6593e9344168163796d050bf56f6946                                                                             0.0s
=> => exporting manifest list sha256:1e6447b7a0d97d49e59f69d8ead2d582bea032a495dbbda1b88fa0eecd4f22bc                                                                                    0.0s
=> => naming to docker.io/library/bank-etl:latest                                                                                                                                        0.0s
=> => unpacking to docker.io/library/bank-etl:latest                                                                                                                                     0.8s

View build details: docker-desktop://dashboard/build/desktop-linux/desktop-linux/dibssgzc3xiqrlpz8uf1uhpo7

What's next:
View a summary of image vulnerabilities and recommendations → docker scout quickview
┌<▸> ~/g/TestSpark
└➤ docker run --rm bank-etl                                                                                                                                                                    
SLF4J: Class path contains multiple SLF4J bindings.
SLF4J: Found binding in [jar:file:/app/lib/slf4j-log4j12-1.7.16.jar!/org/slf4j/impl/StaticLoggerBinder.class]
SLF4J: Found binding in [jar:file:/app/lib/slf4j-simple-1.7.25.jar!/org/slf4j/impl/StaticLoggerBinder.class]
SLF4J: See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.
SLF4J: Actual binding is of type [org.slf4j.impl.Log4jLoggerFactory]
Using Spark's default log4j profile: org/apache/spark/log4j-defaults.properties
25/09/09 11:43:09 WARN NativeCodeLoader: Unable to load native-hadoop library for your platform... using builtin-java classes where applicable
=== Datos cargados ===
+---+------------+-------+---------+-------+-------+----+--------+---+-----+--------+
|age|         job|marital|education|balance|housing|loan| contact|day|month|campaign|
+---+------------+-------+---------+-------+-------+----+--------+---+-----+--------+
| 34|  technician|married| tertiary|   1500|    yes|  no|cellular|  5|  may|       1|
| 29|entrepreneur| single|secondary|   2000|     no| yes|cellular|  6|  may|       3|
+---+------------+-------+---------+-------+-------+----+--------+---+-----+--------+


=== Rango de edad de usuarios con préstamos ===
+-------+-------+
|min_age|max_age|
+-------+-------+
|     29|     29|
+-------+-------+


=== Usuarios con mayor saldo ===
+---+-------+-------+
|age|marital|balance|
+---+-------+-------+
| 29| single|   2000|
+---+-------+-------+


=== Forma de contacto más común 25-35 años ===
+--------+-----+
| contact|count|
+--------+-----+
|cellular|    2|
+--------+-----+


=== Estadísticas de saldo por campaña, marital y trabajo ===
+--------+-------+------------+-----------+-----------+-----------+
|campaign|marital|         job|avg_balance|max_balance|min_balance|
+--------+-------+------------+-----------+-----------+-----------+
|       1|married|  technician|     1500.0|       1500|       1500|
|       3| single|entrepreneur|     2000.0|       2000|       2000|
+--------+-------+------------+-----------+-----------+-----------+


=== Trabajo más común entre casados ===
+----------+-----+
|       job|count|
+----------+-----+
|technician|    1|
+----------+-----+


=== Trabajo más común entre quienes tienen vivienda propia ===
+----------+-----+
|       job|count|
+----------+-----+
|technician|    1|
+----------+-----+


=== Trabajo más común entre saldo > 1200 ===
+------------+-----+
|         job|count|
+------------+-----+
|entrepreneur|    1|
+------------+-----+


=== Trabajo más común en campaña 3 ===
+------------+-----+
|         job|count|
+------------+-----+
|entrepreneur|    1|
+------------+-----+

┌<▸> ~/g/TestSpark
└➤ java -version                                                                                                                                                                               
openjdk version "1.8.0_282"
OpenJDK Runtime Environment Corretto-8.282.08.1 (build 1.8.0_282-b08)
OpenJDK 64-Bit Server VM Corretto-8.282.08.1 (build 25.282-b08, mixed mode)
┌<▸> ~/g/TestSpark
└➤                                                                                                                                                                                             
                                                                                                                                                                                        