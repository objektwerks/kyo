name := "kyo"
organization := "objektwerks"
version := "1.0.0"
scalaVersion := "3.10.2-RC1"
libraryDependencies ++= {
  val kyoVersion = "1.0-RC7"
  Seq(
    "io.getkyo" %% "kyo-core" % kyoVersion,
    "io.getkyo" %% "kyo-direct" % kyoVersion,
    "ch.qos.logback" % "logback-classic" % "1.6.6",
    "org.scalameta" %% "munit" % "1.3.6" % Test
  )
}
parallelExecution := false
scalacOptions ++= Seq(
  "-Wunused:all"
)
