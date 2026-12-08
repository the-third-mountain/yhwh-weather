.PHONY: build check

build:
	./gradlew assembleDebug

check:
	./gradlew lintDebug
