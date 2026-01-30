# Levenshtein Distance Library

A Java library for calculating Levenshtein distance and string similarity metrics.

## Overview

The Levenshtein distance is a string metric for measuring the difference between two sequences. It is calculated as the minimum number of single-character edits (insertions, deletions, or substitutions) required to transform one string into another.

## Features

- **Raw Distance Calculation**: Get the exact number of edits needed
- **Normalized Distance**: Get a value between 0.0 (identical) and 1.0 (completely different)
- **Similarity Score**: Get a value between 1.0 (identical) and 0.0 (completely different)
- **Find Closest Match**: Find the best matching string from a list of candidates
- **Similarity Check**: Check if two strings are similar within a threshold
- **Thread-safe**: All methods are static and thread-safe
- **Well-tested**: Comprehensive unit tests with JUnit 5

## Requirements

- Java 11 or higher
- Gradle 7.0 or higher (for building)

## Installation

### Gradle

Add to your `build.gradle`:

```gradle
dependencies {
    implementation 'com.cabolabs.utils:levenshtein-distance:1.0.0'
}
```

### Maven

Add to your `pom.xml`:

```xml
<dependency>
    <groupId>com.cabolabs.utils</groupId>
    <artifactId>levenshtein-distance</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

### Basic Distance Calculation

```java
import com.cabolabs.utils.levenshtein.LevenshteinDistance;

// Calculate raw Levenshtein distance
int distance = LevenshteinDistance.calculate("kitten", "sitting");
// Returns: 3 (3 edits needed)

// Calculate normalized distance (0.0 = identical, 1.0 = completely different)
double normalizedDist = LevenshteinDistance.normalizedDistance("kitten", "sitting");
// Returns: 0.428... (normalized by length of longer string)

// Calculate similarity score (1.0 = identical, 0.0 = completely different)
double similarity = LevenshteinDistance.similarity("hello", "hallo");
// Returns: 0.8 (80% similar)
```

### Finding Closest Match

```java
String target = "groovy";
String[] candidates = {"gravy", "groove", "grouchy", "java", "kotlin"};

String closest = LevenshteinDistance.findClosestMatch(target, candidates);
// Returns: "groove" (closest match to "groovy")
```

### Checking Similarity with Threshold

```java
// Check if strings are similar within a 30% difference threshold
boolean similar = LevenshteinDistance.areSimilar("hello", "hallo", 0.3);
// Returns: true (only 20% different)

boolean similar2 = LevenshteinDistance.areSimilar("hello", "world", 0.3);
// Returns: false (80% different, exceeds threshold)
```

## API Reference

### `calculate(String s1, String s2)`

Calculates the raw Levenshtein distance between two strings.

- **Parameters:**
  - `s1` - First string
  - `s2` - Second string
- **Returns:** `int` - Number of edits needed (0 means identical)
- **Throws:** `IllegalArgumentException` if either string is null

### `normalizedDistance(String s1, String s2)`

Calculates the normalized distance between two strings.

- **Parameters:**
  - `s1` - First string
  - `s2` - Second string
- **Returns:** `double` - Value between 0.0 (identical) and 1.0 (completely different)
- **Throws:** `IllegalArgumentException` if either string is null

### `similarity(String s1, String s2)`

Calculates the similarity score between two strings.

- **Parameters:**
  - `s1` - First string
  - `s2` - Second string
- **Returns:** `double` - Value between 1.0 (identical) and 0.0 (completely different)
- **Throws:** `IllegalArgumentException` if either string is null

### `findClosestMatch(String target, String... candidates)`

Finds the closest matching string from a list of candidates.

- **Parameters:**
  - `target` - String to compare against
  - `candidates` - Array of candidate strings
- **Returns:** `String` - Closest matching candidate, or null if no candidates
- **Throws:** `IllegalArgumentException` if target is null

### `areSimilar(String s1, String s2, double threshold)`

Checks if two strings are similar within a given threshold.

- **Parameters:**
  - `s1` - First string
  - `s2` - Second string
  - `threshold` - Maximum normalized distance (0.0 to 1.0)
- **Returns:** `boolean` - True if similar within threshold
- **Throws:** `IllegalArgumentException` if strings are null or threshold is invalid

## Building

### Build the Library

```bash
./gradlew build
```

### Run Tests

```bash
./gradlew test
```

### Generate JAR

```bash
./gradlew jar
```

The JAR will be located in `build/libs/levenshtein-distance-1.0.0.jar`

### Generate Javadoc

```bash
./gradlew javadoc
```

Documentation will be in `build/docs/javadoc/`

## Examples

### Spell Checking

```java
String userInput = "recieve";
String[] dictionary = {"receive", "retrieve", "believe", "achieve"};

String suggestion = LevenshteinDistance.findClosestMatch(userInput, dictionary);
System.out.println("Did you mean: " + suggestion);
// Output: Did you mean: receive
```

### Fuzzy String Matching

```java
List<String> products = Arrays.asList("iPhone 15", "Samsung Galaxy", "Google Pixel");
String searchQuery = "iphone15";

products.stream()
    .filter(product -> LevenshteinDistance.areSimilar(
        searchQuery.toLowerCase(), 
        product.toLowerCase().replace(" ", ""), 
        0.3
    ))
    .forEach(System.out::println);
// Output: iPhone 15
```

### Data Deduplication

```java
List<String> names = Arrays.asList("John Smith", "Jon Smith", "Jane Doe");
String newName = "John Smth";

boolean isDuplicate = names.stream()
    .anyMatch(name -> LevenshteinDistance.similarity(name, newName) > 0.8);

if (isDuplicate) {
    System.out.println("Possible duplicate found!");
}
```

## Algorithm Complexity

- **Time Complexity**: O(m × n) where m and n are the lengths of the input strings
- **Space Complexity**: O(m × n) for the dynamic programming matrix

## License

This project is licensed under the Apache License 2.0 - see the LICENSE file for details.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## Authors

Levenshtein Distance Library Team

## Acknowledgments

- Based on the Levenshtein distance algorithm by Vladimir Levenshtein (1965)
