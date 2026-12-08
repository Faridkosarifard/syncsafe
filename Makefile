MVNW ?= ./mvnw

.PHONY: help compile test cov check format package demo clean

help:  ## Show available targets
	@grep -E '^[a-zA-Z_-]+:.*?## ' $(MAKEFILE_LIST) | awk 'BEGIN {FS = ":.*?## "}; {printf "  %-12s %s\n", $$1, $$2}'

compile:  ## Compile main and test sources
	$(MVNW) -q -DskipTests compile test-compile

test:  ## Run the test suite
	$(MVNW) -q test

cov:  ## Run tests with the JaCoCo report (HTML under target/site/jacoco)
	$(MVNW) -q verify

format:  ## Apply Spotless formatting
	$(MVNW) -q spotless:apply

check:  ## Format check, Checkstyle, tests and coverage gates
	$(MVNW) -q spotless:check checkstyle:check verify

package:  ## Build the shaded CLI jar (target/syncsafe-<version>-all.jar)
	$(MVNW) -q -DskipTests package

demo: package  ## Create fixture tables and run an aligned and a diverged verify
	@set -- target/syncsafe-*-all.jar; \
	if [ "$$#" -ne 1 ] || [ ! -f "$$1" ]; then \
	  echo "expected exactly one target/syncsafe-*-all.jar, found: $$*"; exit 1; \
	fi; \
	java -jar "$$1" demo --dir demo/out

clean:  ## Remove build output and demo artefacts
	$(MVNW) -q clean
	rm -rf demo/out
