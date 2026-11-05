############################################################################### Main
help:	      # This help
	@cls
	@echo ""
	@echo "****   ***  ***** ***** ***** ****  *   * "
	@echo "*   * *   *   *     *   *     *   * **  * "
	@echo "****  *****   *     *   ****  ****  * * * "
	@echo "*     *   *   *     *   *     *  *  *  ** "
	@echo "*     *   *   *     *   ***** *   * *   * "
	@echo ""
	@type $(MAKEFILE_LIST) | findstr /R "^[a-zA-Z_-]*:.*"

############################################################################### Project support

addDependecy: #  When you add a new dependency in pom.xml
	@mvn compile -s .mvn/settings.xml


clean:  # When something is broken/weird:
	@mvn clean compile -s .mvn/settings.xml

package: # When you want to generate a .jar file:
	@mvn package -s .mvn/settings.xml
