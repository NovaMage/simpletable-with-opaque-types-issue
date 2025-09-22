ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.7.3"

val scalaSqlVersion = "0.2.1"

lazy val root = (project in file("."))
  .settings(
    name := "TestingScalaSqlSimpleTable"
  )

libraryDependencies += "com.lihaoyi" %% "scalasql" % scalaSqlVersion
libraryDependencies += "com.lihaoyi" %% "scalasql-namedtuples" % scalaSqlVersion
