CLASS_DIR = out/production/Chuck-a-Luck
JAR_DIR = out/artifacts
JAR_NAME = $(JAR_DIR)/Chuck-a-Luck.jar
PACKAGE = me.rob.DiceGame
MAIN_CLASS = $(PACKAGE).Main

SOURCES := $(shell find src -name "*.java")

compile:
	@mkdir -p $(CLASS_DIR)
	javac -d $(CLASS_DIR) -sourcepath src $(SOURCES)

jar:
	@mkdir -p $(JAR_DIR)
	jar cfe $(JAR_NAME) $(MAIN_CLASS) -C $(CLASS_DIR) . -C resources .

run:
	java -jar $(JAR_NAME) --seed $(SEED)

run-extended:
	java -jar $(JAR_NAME) --mode extended --seed $(SEED)

doc:
	javadoc -d doc -sourcepath src -subpackages $(PACKAGE)

clean:
	@rm -rf out
	@rm -f $(JAR_NAME)
	@rm -rf doc