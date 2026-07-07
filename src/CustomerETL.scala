import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._

object CustomerETL {

  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("Customer ETL")
      .master("local[*]")
      .getOrCreate()

    import spark.implicits._

    val customerDF = spark.read
      .option("header", "true")
      .option("inferSchema", "true")
      .csv("data/customers.csv")

    val dfClean = customerDF
      .dropDuplicates()
      .withColumn("name", trim($"name"))
      .withColumn("city", trim($"city"))
      .withColumn("email", lower(trim($"email")))
      .na.fill("Unknown", Seq("name"))
      .na.fill("Not Available", Seq("phone"))
      .withColumn(
        "is_valid_email",
        when($"email".contains("@") && $"email".contains("."), "Valid")
          .otherwise("Invalid")
      )

    dfClean.show(false)

    spark.stop()
  }
}
