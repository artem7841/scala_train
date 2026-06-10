ThisBuild / scalaVersion := "2.13.18"

lazy val root = (project in file("."))
  .settings(
    name := "untitled1"
  )
// Для Scala 2.13 / Scala 3
libraryDependencies += "org.scala-lang.modules" %% "scala-xml" % "2.4.0"
libraryDependencies += "org.jsoup" % "jsoup" % "1.17.2"
