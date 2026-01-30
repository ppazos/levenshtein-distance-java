package com.cabolabs.utils.levenshtein;

import java.util.Arrays;
import java.util.List;

/**
 * Example usage of the LevenshteinDistance library.
 */
public class Example {

    public static void main(String[] args) {
        System.out.println("=== Levenshtein Distance Library Examples ===\n");

        // Example 1: Basic distance calculation
        basicDistanceExample();
        
        // Example 2: Normalized distance and similarity
        normalizedDistanceExample();
        
        // Example 3: Finding closest match
        closestMatchExample();
        
        // Example 4: Similarity threshold checking
        similarityThresholdExample();
        
        // Example 5: Practical spell checker
        spellCheckerExample();
    }

    private static void basicDistanceExample() {
        System.out.println("Example 1: Basic Distance Calculation");
        System.out.println("-------------------------------------");
        
        String[][] pairs = {
            {"kitten", "sitting"},
            {"saturday", "sunday"},
            {"hello", "hello"},
            {"algorithm", "altruistic"}
        };
        
        for (String[] pair : pairs) {
            int distance = LevenshteinDistance.calculate(pair[0], pair[1]);
            System.out.printf("'%s' vs '%s': distance = %d%n", 
                pair[0], pair[1], distance);
        }
        System.out.println();
    }

    private static void normalizedDistanceExample() {
        System.out.println("Example 2: Normalized Distance and Similarity");
        System.out.println("---------------------------------------------");
        
        String[][] pairs = {
            {"hello", "hallo"},
            {"test", "text"},
            {"groovy", "gravy"}
        };
        
        for (String[] pair : pairs) {
            double normalized = LevenshteinDistance.normalizedDistance(pair[0], pair[1]);
            double similarity = LevenshteinDistance.similarity(pair[0], pair[1]);
            
            System.out.printf("'%s' vs '%s':%n", pair[0], pair[1]);
            System.out.printf("  Normalized distance: %.3f (0.0 = identical, 1.0 = different)%n", 
                normalized);
            System.out.printf("  Similarity score: %.3f (1.0 = identical, 0.0 = different)%n", 
                similarity);
        }
        System.out.println();
    }

    private static void closestMatchExample() {
        System.out.println("Example 3: Finding Closest Match");
        System.out.println("--------------------------------");
        
        String target = "groovy";
        String[] candidates = {"gravy", "groove", "grouchy", "java", "kotlin", "python"};
        
        System.out.printf("Target: '%s'%n", target);
        System.out.printf("Candidates: %s%n%n", Arrays.toString(candidates));
        
        // Show distances to all candidates
        System.out.println("Distances to all candidates:");
        for (String candidate : candidates) {
            double distance = LevenshteinDistance.normalizedDistance(target, candidate);
            System.out.printf("  '%s': %.3f%n", candidate, distance);
        }
        
        // Find the best match
        String bestMatch = LevenshteinDistance.findClosestMatch(target, candidates);
        System.out.printf("%nBest match: '%s'%n", bestMatch);
        System.out.println();
    }

    private static void similarityThresholdExample() {
        System.out.println("Example 4: Similarity Threshold Checking");
        System.out.println("---------------------------------------");
        
        String reference = "password";
        String[] testStrings = {"pasword", "passw0rd", "password123", "secret"};
        double threshold = 0.3;
        
        System.out.printf("Reference: '%s'%n", reference);
        System.out.printf("Threshold: %.1f (max difference allowed)%n%n", threshold);
        
        for (String test : testStrings) {
            boolean similar = LevenshteinDistance.areSimilar(reference, test, threshold);
            double distance = LevenshteinDistance.normalizedDistance(reference, test);
            
            System.out.printf("'%s': distance = %.3f, similar = %s%n", 
                test, distance, similar);
        }
        System.out.println();
    }

    private static void spellCheckerExample() {
        System.out.println("Example 5: Practical Spell Checker");
        System.out.println("---------------------------------");
        
        String[] dictionary = {
            "receive", "believe", "achieve", "retrieve", 
            "deceive", "conceive", "perceive"
        };
        
        String[] misspellings = {"recieve", "beleive", "retreive"};
        
        System.out.println("Dictionary: " + Arrays.toString(dictionary));
        System.out.println();
        
        for (String misspelling : misspellings) {
            String suggestion = LevenshteinDistance.findClosestMatch(misspelling, dictionary);
            double similarity = LevenshteinDistance.similarity(misspelling, suggestion);
            
            System.out.printf("Input: '%s'%n", misspelling);
            System.out.printf("Suggestion: '%s' (%.1f%% match)%n%n", 
                suggestion, similarity * 100);
        }
    }
}
