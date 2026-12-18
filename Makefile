all:
	javac -d build/classes -cp src/main/java com/company/adapters/FlashcardExportAdapter.java
	@echo 'Compilation completed.'

run:
	java -cp build/classes:build/resources/main com.company.MainClass
	@echo 'Application is running.'

test:
	java -cp build/classes:build/resources/main:tests/test_runner:build/test-classes org.junit.runner.JUnitCore tests.test_runner.TestFlashcardExportAdapter
	@echo 'Tests completed.'

coverage:
	coverage-cmd -r build/reports
	@echo 'Coverage report generated.'

clean:
	rm -rf build/
	@echo 'Clean completed.'