package com.cabolabs.utils.levenshtein;

/**
 * Utility class for calculating Levenshtein distance and string similarity metrics.
 * <p>
 * The Levenshtein distance is a string metric for measuring the difference between two sequences.
 * It is calculated as the minimum number of single-character edits (insertions, deletions, or
 * substitutions) required to transform one string into another.
 * </p>
 * <p>
 * This class provides both raw distance calculations and normalized distance/similarity scores.
 * </p>
 *
 * @author Levenshtein Distance Library
 * @version 1.0.0
 */
public final class LevenshteinDistance {

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private LevenshteinDistance() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    /**
     * Calculates the Levenshtein distance between two strings.
     * <p>
     * The Levenshtein distance is the minimum number of single-character edits
     * (insertions, deletions, or substitutions) needed to transform one string into another.
     * </p>
     *
     * @param s1 the first string (null is treated as empty string)
     * @param s2 the second string (null is treated as empty string)
     * @return the Levenshtein distance (0 means strings are identical)
     * @throws IllegalArgumentException if either string is null
     */
    public static int calculate(String s1, String s2) {
        if (s1 == null || s2 == null) {
            throw new IllegalArgumentException("Input strings cannot be null");
        }

        int len1 = s1.length();
        int len2 = s2.length();

        // If one string is empty, distance is the length of the other
        if (len1 == 0) return len2;
        if (len2 == 0) return len1;

        // Create a distance matrix
        int[][] dp = new int[len1 + 1][len2 + 1];

        // Initialize first column (deletion from s1)
        for (int i = 0; i <= len1; i++) {
            dp[i][0] = i;
        }

        // Initialize first row (insertion to s1)
        for (int j = 0; j <= len2; j++) {
            dp[0][j] = j;
        }

        // Fill the matrix using dynamic programming
        for (int i = 1; i <= len1; i++) {
            for (int j = 1; j <= len2; j++) {
                // Cost is 0 if characters match, 1 if they don't
                int cost = (s1.charAt(i - 1) == s2.charAt(j - 1)) ? 0 : 1;

                dp[i][j] = Math.min(
                    Math.min(
                        dp[i - 1][j] + 1,       // Deletion
                        dp[i][j - 1] + 1        // Insertion
                    ),
                    dp[i - 1][j - 1] + cost     // Substitution
                );
            }
        }

        return dp[len1][len2];
    }

    /**
     * Calculates the normalized Levenshtein distance between two strings.
     * <p>
     * The result is normalized by dividing by the length of the longer string,
     * producing a value between 0.0 and 1.0.
     * </p>
     *
     * @param s1 the first string
     * @param s2 the second string
     * @return normalized distance where 0.0 means perfect match and 1.0 means completely different
     * @throws IllegalArgumentException if either string is null
     */
    public static double normalizedDistance(String s1, String s2) {
        if (s1 == null || s2 == null) {
            throw new IllegalArgumentException("Input strings cannot be null");
        }

        int len1 = s1.length();
        int len2 = s2.length();

        // If both strings are empty, they're identical
        if (len1 == 0 && len2 == 0) {
            return 0.0;
        }

        // Calculate raw Levenshtein distance
        int distance = calculate(s1, s2);

        // Normalize by the length of the longer string
        int maxLength = Math.max(len1, len2);

        return (double) distance / maxLength;
    }

    /**
     * Calculates the similarity score between two strings.
     * <p>
     * The similarity is calculated as 1.0 minus the normalized distance,
     * producing a value between 0.0 and 1.0.
     * </p>
     *
     * @param s1 the first string
     * @param s2 the second string
     * @return similarity score where 1.0 means perfect match and 0.0 means completely different
     * @throws IllegalArgumentException if either string is null
     */
    public static double similarity(String s1, String s2) {
        return 1.0 - normalizedDistance(s1, s2);
    }

    /**
     * Finds the closest matching string from a list of candidates.
     * <p>
     * Compares the target string with each candidate and returns the one
     * with the smallest normalized distance.
     * </p>
     *
     * @param target     the string to compare against
     * @param candidates array of candidate strings to search
     * @return the closest matching candidate, or null if candidates array is empty or null
     * @throws IllegalArgumentException if target is null
     */
    public static String findClosestMatch(String target, String... candidates) {
        if (target == null) {
            throw new IllegalArgumentException("Target string cannot be null");
        }
        
        if (candidates == null || candidates.length == 0) {
            return null;
        }

        String bestMatch = null;
        double bestDistance = Double.MAX_VALUE;

        for (String candidate : candidates) {
            if (candidate != null) {
                double distance = normalizedDistance(target, candidate);
                if (distance < bestDistance) {
                    bestDistance = distance;
                    bestMatch = candidate;
                }
            }
        }

        return bestMatch;
    }

    /**
     * Checks if two strings are similar within a given threshold.
     * <p>
     * Two strings are considered similar if their normalized distance
     * is less than or equal to the threshold.
     * </p>
     *
     * @param s1        the first string
     * @param s2        the second string
     * @param threshold the maximum normalized distance to consider strings similar (0.0 to 1.0)
     * @return true if the strings are similar within the threshold, false otherwise
     * @throws IllegalArgumentException if either string is null or threshold is not between 0.0 and 1.0
     */
    public static boolean areSimilar(String s1, String s2, double threshold) {
        if (threshold < 0.0 || threshold > 1.0) {
            throw new IllegalArgumentException("Threshold must be between 0.0 and 1.0");
        }
        
        return normalizedDistance(s1, s2) <= threshold;
    }
}
