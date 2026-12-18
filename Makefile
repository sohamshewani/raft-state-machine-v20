all:
mvn compile

unit-test:
mvn test -Dtest="*Test"

integration-test:
mvn test -Dtest=IntegrationTest

run:
mvn exec:java -Dexec.mainClass=com.raft.state.RaftNode -Dexec.args="--config config.properties"

install:
mvn install

clean:
mvn clean

.PHONY: all unit-test integration-test run install clean