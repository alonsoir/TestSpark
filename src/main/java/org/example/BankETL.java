package org.example;

import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

public class BankETL {

    public static void main(String[] args) {

        // Dentro de main(), antes de crear SparkSession
        Logger.getLogger("org").setLevel(Level.WARN);
        Logger.getLogger("akka").setLevel(Level.WARN);
        // Crear SparkSession
        SparkSession spark = SparkSession.builder()
                .appName("Bank ETL")
                .master("local[*]")  // correr en local con todos los cores
                .getOrCreate();

        // Ruta del CSV
        String path = "data/bank.csv";

        // Cargar CSV como DataFrame
        Dataset<Row> df = spark.read()
                .option("header", "true")
                .option("inferSchema", "true")
                .csv(path);

        df.createOrReplaceTempView("bank");

        System.out.println("=== Datos cargados ===");
        df.show(5);

        // 1️⃣ Rango de edad de usuarios con más préstamos
        System.out.println("\n=== Rango de edad de usuarios con préstamos ===");
        Dataset<Row> ageRange = spark.sql(
                "SELECT MIN(age) as min_age, MAX(age) as max_age " +
                        "FROM bank WHERE loan = 'yes'");
        ageRange.show();

        // 2️⃣ Rango de edad y estado civil de usuarios con mayor saldo
        System.out.println("\n=== Usuarios con mayor saldo ===");
        Dataset<Row> maxBalance = spark.sql(
                "SELECT age, marital, balance " +
                        "FROM bank ORDER BY balance DESC LIMIT 1");
        maxBalance.show();

        // 3️⃣ Forma más común de contactar clientes entre 25 y 35 años
        System.out.println("\n=== Forma de contacto más común 25-35 años ===");
        Dataset<Row> contact25_35 = spark.sql(
                "SELECT contact, COUNT(*) AS count " +
                        "FROM bank WHERE age BETWEEN 25 AND 35 " +
                        "GROUP BY contact ORDER BY count DESC LIMIT 1");
        contact25_35.show();

        // 4️⃣ Saldo promedio, máximo y mínimo por campaña, estado civil y trabajo
        System.out.println("\n=== Estadísticas de saldo por campaña, marital y trabajo ===");
        Dataset<Row> balanceStats = spark.sql(
                "SELECT campaign, marital, job, " +
                        "AVG(balance) as avg_balance, " +
                        "MAX(balance) as max_balance, " +
                        "MIN(balance) as min_balance " +
                        "FROM bank GROUP BY campaign, marital, job " +
                        "ORDER BY campaign, marital, job");
        balanceStats.show();

        // 5️⃣ Trabajo más común según condiciones

        System.out.println("\n=== Trabajo más común entre casados ===");
        Dataset<Row> jobMarried = spark.sql(
                "SELECT job, COUNT(*) AS count " +
                        "FROM bank WHERE marital = 'married' " +
                        "GROUP BY job ORDER BY count DESC LIMIT 1");
        jobMarried.show();

        System.out.println("\n=== Trabajo más común entre quienes tienen vivienda propia ===");
        Dataset<Row> jobHousing = spark.sql(
                "SELECT job, COUNT(*) AS count " +
                        "FROM bank WHERE housing = 'yes' " +
                        "GROUP BY job ORDER BY count DESC LIMIT 1");
        jobHousing.show();

        System.out.println("\n=== Trabajo más común entre saldo > 1200 ===");
        Dataset<Row> jobBalance = spark.sql(
                "SELECT job, COUNT(*) AS count " +
                        "FROM bank WHERE balance > 1200 " +
                        "GROUP BY job ORDER BY count DESC LIMIT 1");
        jobBalance.show();

        System.out.println("\n=== Trabajo más común en campaña 3 ===");
        Dataset<Row> jobCampaign3 = spark.sql(
                "SELECT job, COUNT(*) AS count " +
                        "FROM bank WHERE campaign = 3 " +
                        "GROUP BY job ORDER BY count DESC LIMIT 1");
        jobCampaign3.show();

        // Cerrar Spark
        spark.stop();
    }
}
