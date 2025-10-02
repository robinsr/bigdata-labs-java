plugins {
    application
}

application { mainClass = "net.ryanryan.sparkbatch.BatchJob" }

dependencies {
  implementation("org.apache.spark:spark-sql_2.12:3.5.1")
}