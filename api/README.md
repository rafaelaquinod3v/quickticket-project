# liquidbase rollback
mvn liquibase:rollback -Dliquibase.rollbackCount=3

mvn liquibase:dropAll

mvn liquibase:rollback -Dliquibase.rollbackTag=base_limpia