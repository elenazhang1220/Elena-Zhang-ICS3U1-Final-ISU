//NAME: Elena Zhang
import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);

        //Add song IDs into an ArrayList
        ArrayList<Integer> songIDs = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            songIDs.add(i);
        }

        //Add initial song titles into an ArrayList
        ArrayList<String> songTitles = new ArrayList<>();
        songTitles.add("Love Like You");
        songTitles.add("Escapism");
        songTitles.add("It's Over Isn't It");
        songTitles.add("4 Minutes 33 Seconds");
        songTitles.add("Canon in D");

        //Add initial song artists into an ArrayList
        ArrayList<String> songArtists = new ArrayList<>();
        songArtists.add("Rebecca Sugar");
        songArtists.add("AJ Michalka");
        songArtists.add("Deedee Magno Hall");
        songArtists.add("John Cage");
        songArtists.add("Johann Pachelbel");

        //Add initial song ratings into an ArrayList
        ArrayList<Integer> songRatings = new ArrayList<>();
        songRatings.add(91);
        songRatings.add(87);
        songRatings.add(95);
        songRatings.add(35);
        songRatings.add(50);

        //Greeting the user
        System.out.println("Welcome to the Music Library Manager!");
        System.out.println("------------------------------------------------");
        System.out.println("Main Menu:");
        System.out.println("[1] Add a song");
        System.out.println("[2] Average rating of the library");
        System.out.println("[3] Minimum and maximum rated song");
        System.out.println("[4] Display the list of songs");
        System.out.println("[5] Display the rating distribution");
        System.out.println("[6] Search a song");
        System.out.println("[7] Display the top and bottom 20%");
        System.out.println("[8] Exit the program");
        System.out.print("Where would you like to go? Enter number: ");

        //Navigating the library
        String menu = sc.nextLine().trim();
        //Removes any leading zeros of input
        while (menu.length() > 1 && menu.startsWith("0")) {
            menu = menu.replaceFirst("0", "");
        }
        //While the user doesn't exit the program, the program will run
        while (!menu.equals("8")) {
            //Checks which option the user entered and executes a code block accordingly
            switch (menu) {
                case "1":
                    System.out.println("------------------------------------------------");
                    System.out.println("[1]");
                    //User enters song information and stores it into the corresponding ArrayLists
                    //Adds a new song ID in the ID ArrayList
                    songIDs.add(songIDs.size()+1);

                    //Takes user input and stores it in the title ArrayList
                    System.out.print("Enter song title: ");
                    String title = sc.nextLine().trim();
                    //If the title is empty, the user will be prompted to enter input until a valid title is entered
                    while (title.length() < 1) {
                        System.out.print("Invalid; please enter a title: ");
                        title = sc.nextLine().trim();
                    }
                    songTitles.add(title);

                    //Takes user input and stores it in the artist ArrayList
                    System.out.print("Enter song artist: ");
                    String artist = sc.nextLine().trim();
                    //If the artist is empty, the user will be prompted to enter input until a valid artist is entered
                    while (artist.length() < 1) {
                        System.out.print("Invalid; please enter an artist: ");
                        artist = sc.nextLine().trim();
                    }
                    songArtists.add(artist);

                    //Takes user input and stores it in the rating ArrayList
                    System.out.print("Enter rating: ");
                    String rating = sc.nextLine().trim();
                    //Removes any leading zeros
                    while (rating.length() > 1 && rating.startsWith("0")) {
                        rating = rating.replaceFirst("0", "");
                    }
                    //Checks whether the rating entered is valid
                    //Every possible rating is added into an ArrayList
                    ArrayList<String> possibleRatings = new ArrayList<>();
                    for (int i = 0; i <= 100; i++) {
                        possibleRatings.add(String.valueOf(i));
                    }
                    //If the entered rating is not found within the ArrayList, an error message is printed and the user is prompted to enter a valid rating until one is entered
                    while (!possibleRatings.contains(rating)) {
                        System.out.print("Invalid; please enter a valid rating: ");
                        rating = sc.nextLine().trim();
                    }
                    songRatings.add(Integer.parseInt(rating));
                    System.out.println("Song saved.");
                    System.out.println("------------------------------------------------");

                    //The user is asked if they would like to add another song
                    System.out.println("Would you like to add another song? Enter number:");
                    System.out.println("[1] Yes");
                    System.out.println("[2] No");
                    String input = sc.nextLine().trim();
                    //Remove any leading zeros of input
                    while (input.length() > 1 && input.startsWith("0")) {
                        input = input.replaceFirst("0", "");
                    }
                    //If an invalid option is entered, an error message is printed and the user is prompted to enter a valid option until one is entered
                    while (!input.equals("1") && !input.equals("2")) {
                        System.out.print("Invalid; please select an available option: ");
                        input = sc.nextLine().trim();
                    }
                    //If the user selects yes, information for a new song is entered and saved into the ArrayList
                    if (input.equals("1")) {
                        //Adds a new song ID to the ArrayList
                        songIDs.add(songIDs.size());

                        //Takes user input and stores it in the title ArrayList
                        System.out.print("Enter song title: ");
                        title = sc.nextLine().trim();
                        //If the title is empty, the user will be prompted to enter input until a valid title is entered
                        while (title.length() < 1) {
                            System.out.print("Invalid; please enter a title: ");
                            title = sc.nextLine().trim();
                        }
                        songTitles.add(title);

                        //Takes user input and stores it in the artist ArrayList
                        System.out.print("Enter song artist: ");
                        artist = sc.nextLine().trim();
                        //If the artist is empty, the user will be prompted to enter input until a valid artist is entered
                        while (artist.length() < 1) {
                            System.out.print("Invalid; please enter an artist: ");
                            artist = sc.nextLine().trim();
                        }
                        songArtists.add(artist);

                        //Takes user input and stores it in the rating ArrayList
                        System.out.print("Enter rating: ");
                        rating = sc.nextLine().trim();
                        //Removes any leading zeros of input
                        while (rating.length() > 1 && rating.startsWith("0")) {
                            rating = rating.replaceFirst("0", "");
                        }
                        //Checks whether the rating entered is valid
                        //Every possible rating is added into an ArrayList
                        possibleRatings = new ArrayList<>();
                        for (int i = 0; i <= 100; i++) {
                            possibleRatings.add(String.valueOf(i));
                        }
                        //If the entered rating is not found within the ArrayList, an error message is printed and the user is prompted to enter a valid rating until one is entered
                        while (!possibleRatings.contains(rating)) {
                            System.out.print("Invalid; please enter a valid rating: ");
                            rating = sc.nextLine().trim();
                        }
                        songRatings.add(Integer.parseInt(rating));
                        System.out.println("Song saved.");
                    }
                    break;

                case "2":
                    System.out.println("------------------------------------------------");
                    System.out.println("[2]");
                    //If no songs are in the library, the program doesn't run and returns to the main menu
                    if (songIDs.size() == 0) {
                        System.out.println("No songs in library.");
                        break;
                    }

                    int sum = 0;
                    //The program iterates through each song in the ratings ArrayList
                    for (int songRating : songRatings) {
                        //The rating is then added to the sum of all the ratings
                        sum += songRating;
                    }
                    //The average is calculated by dividing the sum by the total number of ratings
                    double average = (double) sum/songRatings.size();
                    System.out.println("The average rating of the library is " + average);
                    break;

                case "3":
                    System.out.println("------------------------------------------------");
                    System.out.println("[3]");
                    //If no songs are in the library, the program doesn't run and returns to the main menu
                    if (songIDs.size() == 0) {
                        System.out.println("No songs in library.");
                        break;
                    }

                    //Initialize the variables to store the minimum and maximum ratings and their corresponding songs
                    int maxRating = 0;
                    int minRating = 100;
                    //Iterate through each song in the ArrayList
                    for (int songRating : songRatings) {
                        //If the rating is higher than the current highest rating, the highest rating become the current rating
                        if (songRating > maxRating) {
                            maxRating = songRating;
                        }
                        //If the rating is lower than the current lowest rating, the lowest rating becomes the current rating
                        else if (songRating < minRating) {
                            minRating = songRating;
                        }
                    }

                    //Output the highest and lowest ratings and their corresponding songs
                    System.out.println("The highest rating is: " + maxRating + " | The highest rated song is: "
                            + songTitles.get(songRatings.indexOf(maxRating)) + " by "
                            + songArtists.get(songRatings.indexOf(maxRating)));
                    System.out.println("The lowest rating is: " + minRating + " | The lowest rated song is: "
                            + songTitles.get(songRatings.indexOf(minRating)) + " by "
                            + songArtists.get(songRatings.indexOf(minRating)));
                    break;

                case "4":
                    System.out.println("------------------------------------------------");
                    System.out.println("[4]");
                    //If no songs are in the library, the program doesn't run and returns to the main menu
                    if (songIDs.size() == 0) {
                        System.out.println("No songs in library.");
                        break;
                    }

                    //Iterate through each ArrayList and print the element at i in each
                    for (int i = 0; i < songIDs.size(); i++) {
                        System.out.println("ID: " + songIDs.get(i) + " | Title: " + songTitles.get(i) + " | Artist: " + songArtists.get(i) + " | Rating: " + songRatings.get(i));
                    }

                    //Output the menu
                    System.out.println("------------------------------------------------");
                    System.out.println("Menu:");
                    System.out.println("[1] Edit a song");
                    System.out.println("[2] Remove a song");
                    System.out.println("[3] Return to main menu");
                    //Prompt the user to select an option and take the user input
                    System.out.print("Where would you like to go? Enter number: ");
                    input = sc.nextLine().trim();
                    //Remove any leading zeros of input
                    while (input.length() > 1 && input.startsWith("0")) {
                        input = input.replaceFirst("0", "");
                    }
                    //If an invalid option is entered, an error message is printed and the user is prompted to enter a valid option until one is entered
                    while (!input.equals("1") && !input.equals("2") && !input.equals("3")) {
                        System.out.print("Invalid; please select an available option: ");
                        input = sc.nextLine().trim();
                    }

                    //Checks user input and executes a code block accordingly
                    switch (input) {
                        case "1":
                            System.out.println("------------------------------------------------");
                            System.out.println("Edit a song:");
                            //User inputs the ID of the song they want to edit
                            System.out.print("Enter song ID: ");
                            String id = sc.nextLine().trim();
                            //Program checks whether the ID entered is valid
                            //Every possible ID is added into an ArrayList
                            while (id.length() < 1) {
                                System.out.print("Invalid; please enter an available ID: ");
                                id = sc.nextLine().trim();
                            }
                            //If the entered ID is not found within the ArrayList, an error message is printed and the user is prompted to enter a valid ID until one is entered
                            while (!songIDs.contains(Integer.parseInt(id))) {
                                System.out.print("Invalid; please enter an available ID: ");
                                id = sc.nextLine().trim();
                            }

                            //Asks the user what element of the song they would like to edit
                            System.out.println("Menu:");
                            System.out.println("[1] Title");
                            System.out.println("[2] Artist");
                            System.out.println("[3] Rating");
                            System.out.print("What would you like to edit? ");
                            input = sc.nextLine().trim();
                            //Remove any leading zeros
                            while (input.length() > 1 && input.startsWith("0")) {
                                input = input.replaceFirst("0", "");
                            }
                            //If an unavailable option is entered, an error message is printed and the user is prompted to enter a valid option until option is entered
                            while (!input.equals("1") && !input.equals("2") && !input.equals("3")) {
                                System.out.print("Invalid; please select an available option: ");
                                input = sc.nextLine().trim();
                            }

                            //Checks which option the user selected and executes a code block accordingly
                            switch(input) {
                                case "1":
                                    //The new title is entered as user input
                                    System.out.print("Enter new song title: ");
                                    title = sc.nextLine().trim();
                                    //If the title is empty, the user will be prompted to enter input until a valid title is entered
                                    while (title.length() < 1) {
                                        System.out.print("Invalid; please enter a title: ");
                                        title = sc.nextLine().trim();
                                    }
                                    //The input replaces the original title in the title ArrayList
                                    songTitles.set(songIDs.indexOf(id), title);
                                    break;
                                case "2":
                                    //The new artist is entered as user input
                                    System.out.print("Enter new song artist: ");
                                    artist = sc.nextLine().trim();
                                    //If the artist is empty, the user will be prompted to enter input until a valid artist is entered
                                    while (artist.length() < 1) {
                                        System.out.print("Invalid; please enter an artist: ");
                                        artist = sc.nextLine().trim();
                                    }
                                    //The input replaces the original artist in the artist ArrayList
                                    songArtists.set(songIDs.indexOf(id), artist);
                                case "3":
                                    //The new rating is entered as user input
                                    System.out.print("Enter new rating: ");
                                    rating = sc.nextLine().trim();
                                    //Removes any leading zeros of input
                                    while (rating.length() > 1 && rating.startsWith("0")) {
                                        rating = rating.replaceFirst("0", "");
                                    }
                                    //Program checks whether the rating entered is valid
                                    //Every possible rating is added into an ArrayList
                                    possibleRatings = new ArrayList<>();
                                    for (int i = 0; i <= 100; i++) {
                                        possibleRatings.add(String.valueOf(i));
                                    }
                                    //If the entered rating is not found within the ArrayList, an error message is printed and the user is prompted to enter a valid rating until one is entered
                                    while (!possibleRatings.contains(rating)) {
                                        System.out.print("Invalid; please enter a valid rating: ");
                                        rating = sc.nextLine().trim();
                                    }
                                    //The input replaces the original rating in the rating ArrayList
                                    songRatings.set(songIDs.indexOf(id), Integer.parseInt(rating));
                            }
                            System.out.println("Song saved");
                            break;

                        case "2":
                            System.out.println("------------------------------------------------");
                            System.out.println("Remove a song:");
                            //User inputs the ID of the song they want to remove
                            System.out.print("Enter song ID: ");
                            id = sc.nextLine().trim();
                            //If the input is empty, an error message is printed and the user is prompted to enter a valid ID until one is entered
                            while (id.length() < 1) {
                                System.out.print("Invalid; please enter an available ID: ");
                                id = sc.nextLine().trim();
                            }
                            //Remove any leading zeros of input
                            while (!songIDs.contains(Integer.parseInt(id))) {
                                System.out.print("Invalid; please enter an available ID: ");
                                id = sc.nextLine().trim();
                            }
                            //The song at the ID entered is removed in each ArrayList
                            songIDs.remove(Integer.parseInt(id));
                            songTitles.remove(Integer.parseInt(id) - 1);
                            songArtists.remove(Integer.parseInt(id) - 1);
                            songRatings.remove(Integer.parseInt(id) - 1);

                            //The program iterates through the songs that come after the song removed
                            //The song IDs are shifted up one
                            for (int i = Integer.parseInt(id) - 1; i < songIDs.size(); i++) {
                                songIDs.set(i, i+1);
                            }
                            System.out.println("Song removed");
                            break;

                        case "3":
                            //The program returns to the main menu
                            System.out.println("------------------------------------------------");
                            System.out.println("Returning to main menu");
                            break;
                        default:
                            break;
                    }
                    break;

                case "5":
                    System.out.println("------------------------------------------------");
                    System.out.println("[5]");
                    //If no songs are in the library, the program doesn't run and returns to the main menu
                    if (songIDs.size() == 0) {
                        System.out.println("No songs in library.");
                        break;
                    }

                    //The program initializes the variables to store the number of songs rated each number of stars
                    int five = 0;
                    int four = 0;
                    int three = 0;
                    int two = 0;
                    int one = 0;
                    //The program iterates through the songs ArrayList and increases the variable of the number of stars it is rated
                    for (int songRating : songRatings) {
                        if (songRating > 89) {
                            five++;
                        } else if (songRating > 74) {
                            four++;
                        } else if (songRating > 59) {
                            three++;
                        } else if (songRating > 39) {
                            two++;
                        } else {
                            one++;
                        }
                    }
                    //The number of songs at each star rating is added into an ArrayList
                    ArrayList<Integer> stars = new ArrayList<>();
                    stars.add(five);
                    stars.add(four);
                    stars.add(three);
                    stars.add(two);
                    stars.add(one);

                    //The number of stars that has the most songs is saved into the max to find the height of the chart
                    maxRating = 0;
                    //The program iterates through the stars ArrayList
                    for (int star : stars) {
                        //If the number of songs at the current star rating is larger than the current max, the max becomes the current number of songs
                        if (star > maxRating)
                            maxRating = star;
                    }

                    //Iterates until the height is reached
                    while (maxRating > 0) {
                        //Iterates over each column of the graph
                        for (int star : stars) {
                            //If the number of songs rated that amount of stars is less than the height, the program will print a space for that row
                            if (star < maxRating)
                                System.out.print("  ");
                                //If the number of songs rated that amount of stars is equal to the height, the program will print a star for that row
                            else
                                System.out.print("* ");
                            System.out.print(" ");
                        }
                        System.out.println();
                        //The height of the graph decrements after each row is printed
                        maxRating--;
                    }
                    System.out.println("--------------");
                    System.out.println("5* 4* 3* 2* 1*");
                    break;

                case "6":
                    System.out.println("------------------------------------------------");
                    System.out.println("[6]");
                    //If no songs are in the library, the program doesn't run and returns to the main menu
                    if (songIDs.size() == 0) {
                        System.out.println("No songs in library.");
                        break;
                    }
                    //The user is prompted to enter their search, the input is saved in lowercase
                    System.out.print("Search a song by title, artist, or part of the title or artist name: ");
                    String search = sc.nextLine().trim().toLowerCase();
                    //If the search is empty, an error message is printed and the user is prompted to enter a valid search until one is entered
                    while (search.length() < 1) {
                        System.out.print("Invalid; please enter a search: ");
                        search = sc.nextLine().trim().toLowerCase();
                    }

                    sum = 0;
                    //The program iterates through each rating in the rating ArrayList
                    for (int songRating : songRatings) {
                        sum += songRating;
                    }
                    //The average is calculated by dividing the sum by the total number of ratings
                    average = (double) sum/songRatings.size();

                    System.out.println("------------------------------------------------");
                    System.out.println("Results:");
                    //The program starts by assuming that no songs match the search
                    boolean contains = false;
                    //The program iterates through each song title and song artist to check whether it contains the search
                    for (int i = 0; i < songIDs.size(); i++) {
                        if (songTitles.get(i).toLowerCase().contains(search) || songArtists.get(i).toLowerCase().contains(search)) {
                            //If the song contains the search, the boolean becomes true
                            contains = true;
                            //The element in each ArrayList at i is printed
                            System.out.print("ID: " + songIDs.get(i) + " | Title: " + songTitles.get(i) + " | Artist: " + songArtists.get(i) + " | Rating: " + songRatings.get(i));
                            //Checks whether the rating of the song is higher, lower or equal to the average rating of the library
                            if (songRatings.get(i) < average)
                                System.out.println(" | below average rating");
                            else if (songRatings.get(i) > average)
                                System.out.println(" | above average rating");
                            else
                                System.out.println(" | average rating");
                        }
                    }
                    //If no songs contain the search, a message is printed
                    if (!contains)
                        System.out.println("No songs found\nReturning to main menu");
                    break;

                case "7":
                    System.out.println("------------------------------------------------");
                    System.out.println("[7]");
                    //If no songs are in the library, the program doesn't run and returns to the main menu
                    if (songIDs.size() == 0) {
                        System.out.println("No songs in library.");
                        break;
                    }
                    //If there are less than 5 songs in the library, there are not enough to create a top 20%; the program doesn't run and returns to the main menu
                    if (songIDs.size() < 5) {
                        System.out.println("Not enough songs in library");
                        break;
                    }

                    //A copy of the ArrayList of songs is made
                    ArrayList<Integer> copyRatings = new ArrayList<>();
                    for (int songRating : songRatings) {
                        copyRatings.add(songRating);
                    }
                    //An empty ArrayList is made to arrange the songs
                    ArrayList<Integer> arrangedRatings = new ArrayList<>();
                    int copySize = copyRatings.size();
                    //The ArrayList is arranged from highest to lowest rating
                    while (arrangedRatings.size() != copySize) {
                        maxRating = 0;
                        for (int copyRating : copyRatings) {
                            if (copyRating > maxRating) {
                                //If the current rating is higher than the current max, the current rating becomes the max
                                maxRating = copyRating;
                            }
                        }
                        //The maximum rated song is added to the arranged ArrayList and removed from the copy ArrayList
                        copyRatings.remove(copyRatings.indexOf(maxRating));
                        arrangedRatings.add(maxRating);
                    }

                    //The number of songs in the top 20% is found by dividing the size of the ArrayList by 5
                    int top20 = arrangedRatings.size()/5;
                    //The number of songs in the bottom 20% is found by subtracting the number of songs in the top 20% from the size of the ArrayList
                    int bottom20 = arrangedRatings.size()-arrangedRatings.size()/5;

                    System.out.println("Top 20%:");
                    //The program iterates through the first 20% of the ArrayList
                    for (int i = 0; i < top20; i++) {
                        //The element corresponding to the rating at i in each ArrayList is printed
                        System.out.println("ID: "  + songIDs.get(songRatings.indexOf(arrangedRatings.get(i))) + " | Title: "
                                + songTitles.get(songRatings.indexOf(arrangedRatings.get(i))) + " | Artist: "
                                + songArtists.get(songRatings.indexOf(arrangedRatings.get(i))) + " | Rating: "
                                + songRatings.get(songRatings.indexOf(arrangedRatings.get(i))));
                    }
                    System.out.println("Bottom 20%:");
                    //The program iterates through the bottom 20% of the ArrayList until it reaches the end
                    for (int i = bottom20; i < arrangedRatings.size(); i++) {
                        //The element corresponding to the rating at i in each ArrayList is printed
                        System.out.println("ID: "  + songIDs.get(songRatings.indexOf(arrangedRatings.get(i))) + " | Title: "
                                + songTitles.get(songRatings.indexOf(arrangedRatings.get(i))) + " | Artist: "
                                + songArtists.get(songRatings.indexOf(arrangedRatings.get(i))) + " | Rating: "
                                + songRatings.get(songRatings.indexOf(arrangedRatings.get(i))));
                    }
                    break;

                //If invalid input is entered, the program notifies the user before returning to the main menu
                default:
                    System.out.println("------------------------------------------------");
                    System.out.println("Invalid; please select an available option: ");
                    break;
            }

            //After the code block is executed, the program returns to the main menu
            System.out.println("------------------------------------------------");
            System.out.println("Main Menu:");
            System.out.println("[1] Add a song");
            System.out.println("[2] Average rating of the library");
            System.out.println("[3] Minimum and maximum rated song");
            System.out.println("[4] Display the list of songs");
            System.out.println("[5] Display the rating distribution");
            System.out.println("[6] Search a song");
            System.out.println("[7] Display the top and bottom 20%");
            System.out.println("[8] Exit the program");
            System.out.print("Where would you like to go? Enter number: ");
            menu = sc.nextLine().trim();
        }

        //Final message when exiting the code
        System.out.println("------------------------------------------------");
        System.out.println("[8]");
        System.out.println("Thank you for using the MLM!");
        sc.close();
    }
}