package com.cabolabs.utils.levenshtein;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for the LevenshteinDistance class.
 */
@DisplayName("LevenshteinDistance Tests")
class LevenshteinDistanceTest {

    @Nested
    @DisplayName("Calculate Method Tests")
    class CalculateTests {

        @Test
        @DisplayName("Should return 0 for identical strings")
        void testIdenticalStrings() {
            assertEquals(0, LevenshteinDistance.calculate("hello", "hello"));
            assertEquals(0, LevenshteinDistance.calculate("", ""));
            assertEquals(0, LevenshteinDistance.calculate("a", "a"));
        }

        @Test
        @DisplayName("Should return length when comparing with empty string")
        void testEmptyStrings() {
            assertEquals(5, LevenshteinDistance.calculate("hello", ""));
            assertEquals(5, LevenshteinDistance.calculate("", "hello"));
            assertEquals(0, LevenshteinDistance.calculate("", ""));
        }

        @ParameterizedTest
        @CsvSource({
            "kitten, sitting, 3",
            "saturday, sunday, 3",
            "book, back, 2",
            "test, text, 1",
            "algorithm, altruistic, 6",
            "abc, xyz, 3",
            "flaw, lawn, 2",
            "intention, execution, 5"
        })
        @DisplayName("Should calculate correct distance for various string pairs")
        void testVariousStringPairs(String s1, String s2, int expectedDistance) {
            assertEquals(expectedDistance, LevenshteinDistance.calculate(s1, s2));
        }

        @Test
        @DisplayName("Should be symmetric (distance same regardless of order)")
        void testSymmetry() {
            assertEquals(
                LevenshteinDistance.calculate("hello", "world"),
                LevenshteinDistance.calculate("world", "hello")
            );
            assertEquals(
                LevenshteinDistance.calculate("abc", "def"),
                LevenshteinDistance.calculate("def", "abc")
            );
        }

        @Test
        @DisplayName("Should handle single character differences")
        void testSingleCharacterDifference() {
            assertEquals(1, LevenshteinDistance.calculate("cat", "bat"));
            assertEquals(1, LevenshteinDistance.calculate("test", "tent"));
            assertEquals(1, LevenshteinDistance.calculate("hello", "helo"));
        }

        @Test
        @DisplayName("Should handle case sensitivity")
        void testCaseSensitivity() {
            assertEquals(1, LevenshteinDistance.calculate("Hello", "hello"));
            assertEquals(5, LevenshteinDistance.calculate("HELLO", "hello"));
        }

        @Test
        @DisplayName("Should throw exception for null inputs")
        void testNullInputs() {
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.calculate(null, "hello"));
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.calculate("hello", null));
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.calculate(null, null));
        }

        @Test
        @DisplayName("Should handle strings with special characters")
        void testSpecialCharacters() {
            assertEquals(1, LevenshteinDistance.calculate("hello!", "hello?"));
            assertEquals(0, LevenshteinDistance.calculate("@#$%", "@#$%"));
            assertEquals(3, LevenshteinDistance.calculate("test123", "test456"));
        }

        @Test
        @DisplayName("Should handle Unicode characters")
        void testUnicodeCharacters() {
            assertEquals(0, LevenshteinDistance.calculate("café", "café"));
            assertEquals(1, LevenshteinDistance.calculate("café", "cafe"));
            assertEquals(0, LevenshteinDistance.calculate("你好", "你好"));
        }
    }

    @Nested
    @DisplayName("Normalized Distance Tests")
    class NormalizedDistanceTests {

        @Test
        @DisplayName("Should return 0.0 for identical strings")
        void testIdenticalStrings() {
            assertEquals(0.0, LevenshteinDistance.normalizedDistance("hello", "hello"), 0.001);
            assertEquals(0.0, LevenshteinDistance.normalizedDistance("", ""), 0.001);
        }

        @Test
        @DisplayName("Should return 1.0 for completely different strings of same length")
        void testCompletelyDifferentStrings() {
            assertEquals(1.0, LevenshteinDistance.normalizedDistance("abc", "xyz"), 0.001);
            assertEquals(1.0, LevenshteinDistance.normalizedDistance("111", "222"), 0.001);
        }

        @ParameterizedTest
        @CsvSource({
            "kitten, sitting, 0.428",
            "saturday, sunday, 0.375",
            "hello, hallo, 0.200",
            "test, text, 0.250"
        })
        @DisplayName("Should calculate correct normalized distance")
        void testNormalizedDistanceValues(String s1, String s2, double expected) {
            assertEquals(expected, LevenshteinDistance.normalizedDistance(s1, s2), 0.001);
        }

        @Test
        @DisplayName("Should be between 0.0 and 1.0")
        void testRangeBounds() {
            double distance = LevenshteinDistance.normalizedDistance("hello", "world");
            assertTrue(distance >= 0.0 && distance <= 1.0);
        }

        @Test
        @DisplayName("Should handle empty strings correctly")
        void testEmptyStrings() {
            assertEquals(1.0, LevenshteinDistance.normalizedDistance("hello", ""), 0.001);
            assertEquals(1.0, LevenshteinDistance.normalizedDistance("", "world"), 0.001);
            assertEquals(0.0, LevenshteinDistance.normalizedDistance("", ""), 0.001);
        }

        @Test
        @DisplayName("Should throw exception for null inputs")
        void testNullInputs() {
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.normalizedDistance(null, "hello"));
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.normalizedDistance("hello", null));
        }

        @Test
        @DisplayName("Should normalize by longer string length")
        void testNormalizationByLongerString() {
            // "hello" (5) vs "hi" (2) -> distance 4, normalized by 5 = 0.8
            assertEquals(0.8, LevenshteinDistance.normalizedDistance("hello", "hi"), 0.001);
            // "hi" (2) vs "hello" (5) -> same result
            assertEquals(0.8, LevenshteinDistance.normalizedDistance("hi", "hello"), 0.001);
        }
    }

    @Nested
    @DisplayName("Similarity Tests")
    class SimilarityTests {

        @Test
        @DisplayName("Should return 1.0 for identical strings")
        void testIdenticalStrings() {
            assertEquals(1.0, LevenshteinDistance.similarity("hello", "hello"), 0.001);
            assertEquals(1.0, LevenshteinDistance.similarity("test", "test"), 0.001);
        }

        @Test
        @DisplayName("Should return 0.0 for completely different strings")
        void testCompletelyDifferentStrings() {
            assertEquals(0.0, LevenshteinDistance.similarity("abc", "xyz"), 0.001);
        }

        @ParameterizedTest
        @CsvSource({
            "kitten, sitting, 0.571",
            "saturday, sunday, 0.625",
            "hello, hallo, 0.800"
        })
        @DisplayName("Should calculate correct similarity")
        void testSimilarityValues(String s1, String s2, double expected) {
            assertEquals(expected, LevenshteinDistance.similarity(s1, s2), 0.001);
        }

        @Test
        @DisplayName("Should be inverse of normalized distance")
        void testInverseRelationship() {
            String s1 = "hello";
            String s2 = "world";
            
            double distance = LevenshteinDistance.normalizedDistance(s1, s2);
            double similarity = LevenshteinDistance.similarity(s1, s2);
            
            assertEquals(1.0, distance + similarity, 0.001);
        }

        @Test
        @DisplayName("Should be between 0.0 and 1.0")
        void testRangeBounds() {
            double similarity = LevenshteinDistance.similarity("hello", "world");
            assertTrue(similarity >= 0.0 && similarity <= 1.0);
        }
    }

    @Nested
    @DisplayName("Find Closest Match Tests")
    class FindClosestMatchTests {

        @Test
        @DisplayName("Should find exact match")
        void testExactMatch() {
            String result = LevenshteinDistance.findClosestMatch(
                "hello",
                "world", "hello", "test"
            );
            assertEquals("hello", result);
        }

        @Test
        @DisplayName("Should find closest match from candidates")
        void testClosestMatch() {
            String result = LevenshteinDistance.findClosestMatch(
                "groovy",
                "gravy", "groove", "grouchy", "java"
            );
            // "groovy" is closest to "groove" (distance 1)
            assertEquals("groove", result);
        }

        @Test
        @DisplayName("Should handle single candidate")
        void testSingleCandidate() {
            String result = LevenshteinDistance.findClosestMatch("hello", "world");
            assertEquals("world", result);
        }

        @Test
        @DisplayName("Should return null for empty candidates array")
        void testEmptyCandidates() {
            assertNull(LevenshteinDistance.findClosestMatch("hello"));
            assertNull(LevenshteinDistance.findClosestMatch("hello", new String[0]));
        }

        @Test
        @DisplayName("Should return null for null candidates array")
        void testNullCandidates() {
            assertNull(LevenshteinDistance.findClosestMatch("hello", (String[]) null));
        }

        @Test
        @DisplayName("Should skip null candidates")
        void testNullCandidatesInArray() {
            String result = LevenshteinDistance.findClosestMatch(
                "hello",
                null, "world", null, "hello"
            );
            assertEquals("hello", result);
        }

        @Test
        @DisplayName("Should throw exception for null target")
        void testNullTarget() {
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.findClosestMatch(null, "hello", "world"));
        }

        @Test
        @DisplayName("Should handle all null candidates")
        void testAllNullCandidates() {
            String result = LevenshteinDistance.findClosestMatch("hello", null, null, null);
            assertNull(result);
        }
    }

    @Nested
    @DisplayName("Are Similar Tests")
    class AreSimilarTests {

        @Test
        @DisplayName("Should return true for identical strings")
        void testIdenticalStrings() {
            assertTrue(LevenshteinDistance.areSimilar("hello", "hello", 0.0));
            assertTrue(LevenshteinDistance.areSimilar("test", "test", 0.5));
        }

        @Test
        @DisplayName("Should return true when within threshold")
        void testWithinThreshold() {
            assertTrue(LevenshteinDistance.areSimilar("hello", "hallo", 0.3));
            assertTrue(LevenshteinDistance.areSimilar("test", "text", 0.5));
        }

        @Test
        @DisplayName("Should return false when exceeds threshold")
        void testExceedsThreshold() {
            assertFalse(LevenshteinDistance.areSimilar("hello", "world", 0.3));
            assertFalse(LevenshteinDistance.areSimilar("abc", "xyz", 0.5));
        }

        @Test
        @DisplayName("Should handle boundary cases")
        void testBoundaryCases() {
            // Exactly at threshold
            assertTrue(LevenshteinDistance.areSimilar("hello", "hallo", 0.2));
            
            // Just above threshold
            assertFalse(LevenshteinDistance.areSimilar("hello", "world", 0.79));
        }

        @Test
        @DisplayName("Should throw exception for invalid threshold")
        void testInvalidThreshold() {
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.areSimilar("hello", "world", -0.1));
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.areSimilar("hello", "world", 1.1));
        }

        @Test
        @DisplayName("Should accept threshold boundaries 0.0 and 1.0")
        void testThresholdBoundaries() {
            assertDoesNotThrow(() -> LevenshteinDistance.areSimilar("hello", "world", 0.0));
            assertDoesNotThrow(() -> LevenshteinDistance.areSimilar("hello", "world", 1.0));
        }

        @Test
        @DisplayName("Should throw exception for null inputs")
        void testNullInputs() {
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.areSimilar(null, "hello", 0.5));
            assertThrows(IllegalArgumentException.class, 
                () -> LevenshteinDistance.areSimilar("hello", null, 0.5));
        }
    }

    @Nested
    @DisplayName("Utility Class Tests")
    class UtilityClassTests {

        @Test
        @DisplayName("Should not be instantiable")
        void testCannotInstantiate() throws Exception {
            var constructor = LevenshteinDistance.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            
            var exception = assertThrows(java.lang.reflect.InvocationTargetException.class, () -> {
                constructor.newInstance();
            });
            
            // Verify the cause is an AssertionError
            assertTrue(exception.getCause() instanceof AssertionError);
        }
    }

    @Nested
    @DisplayName("Performance and Edge Cases")
    class PerformanceAndEdgeCaseTests {

        @Test
        @DisplayName("Should handle long strings efficiently")
        void testLongStrings() {
            String s1 = "a".repeat(1000);
            String s2 = "b".repeat(1000);
            
            int distance = LevenshteinDistance.calculate(s1, s2);
            assertEquals(1000, distance);
        }

        @Test
        @DisplayName("Should handle strings with repeated patterns")
        void testRepeatedPatterns() {
            assertEquals(0, LevenshteinDistance.calculate("ababab", "ababab"));
            assertEquals(2, LevenshteinDistance.calculate("ababab", "ababcd"));
        }

        @Test
        @DisplayName("Should handle strings with whitespace")
        void testWhitespace() {
            assertEquals(1, LevenshteinDistance.calculate("hello world", "helloworld"));
            assertEquals(2, LevenshteinDistance.calculate("  hello", "hello"));
        }

        @Test
        @DisplayName("Should handle numeric strings")
        void testNumericStrings() {
            assertEquals(3, LevenshteinDistance.calculate("123456", "123789"));
            assertEquals(1, LevenshteinDistance.calculate("100", "101"));
        }
    }
}
