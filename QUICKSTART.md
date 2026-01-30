# Quick Start Guide

## Getting Started with Levenshtein Distance Library

### Prerequisites
- Java 11 or higher
- Gradle 7.0+ (or use the included wrapper)

### Project Structure
```
levenshtein-distance/
├── build.gradle              # Build configuration
├── settings.gradle           # Project settings
├── README.md                 # Full documentation
├── QUICKSTART.md            # This file
├── .gitignore               # Git ignore rules
├── gradlew                  # Gradle wrapper (Unix)
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/cabolabs/utils/levenshtein/
│   │           ├── LevenshteinDistance.java  # Main library class
│   │           └── Example.java              # Usage examples
│   └── test/
│       └── java/
│           └── com/cabolabs/utils/levenshtein/
│               └── LevenshteinDistanceTest.java  # Unit tests
└── gradle/
    └── wrapper/
        └── gradle-wrapper.properties
```

### Build the Project

```bash
# Navigate to project directory
cd levenshtein-distance

# Build the project
./gradlew build

# Or on Windows
gradlew.bat build
```

### Run Tests

```bash
# Run all tests
./gradlew test

# Run tests with detailed output
./gradlew test --info
```

### Run Examples

```bash
# Compile and run the example class
./gradlew run

# Or compile first then run with Java
./gradlew build
java -cp build/classes/java/main com.cabolabs.utils.levenshtein.Example
```

### Use in Your Project

#### 1. Build the JAR

```bash
./gradlew jar
```

The JAR will be created at: `build/libs/levenshtein-distance-1.0.0.jar`

#### 2. Add to Your Project

**Using Gradle:**
```gradle
dependencies {
    implementation files('path/to/levenshtein-distance-1.0.0.jar')
}
```

**Using Maven:**
```xml
<dependency>
    <groupId>com.cabolabs.utils</groupId>
    <artifactId>levenshtein-distance</artifactId>
    <version>1.0.0</version>
    <scope>system</scope>
    <systemPath>${project.basedir}/path/to/levenshtein-distance-1.0.0.jar</systemPath>
</dependency>
```

#### 3. Import and Use

```java
import com.cabolabs.utils.levenshtein.LevenshteinDistance;

public class MyApp {
    public static void main(String[] args) {
        // Calculate distance
        int distance = LevenshteinDistance.calculate("hello", "hallo");
        System.out.println("Distance: " + distance);  // Output: 1
        
        // Calculate similarity
        double similarity = LevenshteinDistance.similarity("hello", "hallo");
        System.out.println("Similarity: " + similarity);  // Output: 0.8
    }
}
```

### Quick API Reference

```java
// Raw distance (number of edits)
int dist = LevenshteinDistance.calculate("cat", "bat");  // Returns: 1

// Normalized distance (0.0 to 1.0)
double norm = LevenshteinDistance.normalizedDistance("cat", "dog");  // Returns: 1.0

// Similarity (1.0 = identical, 0.0 = different)
double sim = LevenshteinDistance.similarity("test", "text");  // Returns: 0.75

// Find closest match
String match = LevenshteinDistance.findClosestMatch("hello", 
    "hallo", "world", "help");  // Returns: "hallo"

// Check if similar within threshold
boolean similar = LevenshteinDistance.areSimilar("test", "text", 0.3);  // Returns: true
```

### Common Use Cases

#### Spell Checking
```java
String[] dictionary = {"receive", "believe", "achieve"};
String input = "recieve";
String suggestion = LevenshteinDistance.findClosestMatch(input, dictionary);
// Returns: "receive"
```

#### Fuzzy Matching
```java
boolean matches = LevenshteinDistance.areSimilar(
    userInput.toLowerCase(),
    dbValue.toLowerCase(),
    0.2  // 20% difference allowed
);
```

#### Data Deduplication
```java
List<String> items = getItems();
String newItem = "New Item";

boolean isDuplicate = items.stream()
    .anyMatch(item -> LevenshteinDistance.similarity(item, newItem) > 0.9);
```

### Troubleshooting

**Issue: Tests failing**
- Ensure Java 11+ is installed: `java -version`
- Clean and rebuild: `./gradlew clean build`

**Issue: Gradle wrapper not working**
- Make sure gradlew is executable: `chmod +x gradlew`
- Or use installed Gradle: `gradle build`

**Issue: OutOfMemoryError with long strings**
- The algorithm uses O(m×n) memory
- For very long strings (>10,000 chars), consider using a different algorithm

### Next Steps

1. Read the full [README.md](README.md) for detailed documentation
2. Check out [Example.java](src/main/java/com/cabolabs/utils/levenshtein/Example.java) for more examples
3. Review [LevenshteinDistanceTest.java](src/test/java/com/cabolabs/utils/levenshtein/LevenshteinDistanceTest.java) for test patterns

### Support

For issues or questions:
- Check the README.md for comprehensive documentation
- Review the test cases for usage examples
- Examine the Example.java file for practical implementations
