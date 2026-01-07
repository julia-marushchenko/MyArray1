/**
 *  Java program to demonstrate an array.
 */

package com.myarrays;


import java.util.Arrays;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating instance of NewsFeed
        NewsFeed newsFeed = new NewsFeed();

        // Adding values to each element of newsFeed.
        newsFeed.favoriteArticles[0] = "Nature";
        newsFeed.favoriteArticles[1] = "My Food";
        newsFeed.favoriteArticles[2] = "Favorite Sport";
        newsFeed.favoriteArticles[3] = "Films in Cinema";
        newsFeed.favoriteArticles[4] = "News in Tech";
        newsFeed.favoriteArticles[5] = "Trends of Season";

        // Printing arrays 'topics' and 'favoriteArticles' to console
        System.out.println(Arrays.toString(newsFeed.topics));
        System.out.println(Arrays.toString(newsFeed.favoriteArticles));

    }
}

/**
 * NewsFeed class.
 */
class NewsFeed {

    // Fields of NewsFeed.
    String[] topics = {"Opinion", "Tech", "Science", "Health"};
    String[] favoriteArticles;

    // Constructor of the class.
    public NewsFeed(){
        this.favoriteArticles = new String[6];
    }

}