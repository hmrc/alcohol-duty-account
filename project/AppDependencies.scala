import sbt.*

object AppDependencies {

  private val bootstrapVersion    = "10.10.0"
  private val hmrcMongoVersion    = "2.15.0"
  private lazy val logbackVersion = "1.6.8"

  private val compile: Seq[ModuleID] = Seq(
    "org.typelevel"     %% "cats-core"                 % "2.13.0",
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30" % bootstrapVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"        % hmrcMongoVersion,
    "com.beachape"      %% "enumeratum-play-json"      % "1.9.9"
  )

  private val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30"  % bootstrapVersion % Test,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-test-play-30" % hmrcMongoVersion % Test,
    "org.scalatestplus" %% "scalacheck-1-17"         % "3.2.18.0"       % Test
  )

  val itDependencies = Seq.empty

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  def apply(): Seq[ModuleID] = compile ++ test
}
