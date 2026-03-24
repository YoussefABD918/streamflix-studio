package streamflix.javaFX.controller;

import streamflix.javaFX.model.Movie;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.List;

public class HomeController {
    
    @FXML private HBox trendingRow;
    @FXML private HBox newReleasesRow;
    @FXML private HBox actionRow;
    @FXML private HBox dramaRow;
    @FXML private HBox comedyRow;
    @FXML private VBox heroSection;
    
    @FXML
    public void initialize() {
        loadMovies();
    }
    
    private void loadMovies() {
        // Sample movies (replace with real data from database/API later)
        List<Movie> trendingMovies = getSampleMovies("Trending");
        List<Movie> newReleases = getSampleMovies("New");
        List<Movie> actionMovies = getSampleMovies("Action");
        List<Movie> dramaMovies = getSampleMovies("Drama");
        List<Movie> comedyMovies = getSampleMovies("Comedy");
        
        populateMovieRow(trendingRow, trendingMovies);
        populateMovieRow(newReleasesRow, newReleases);
        populateMovieRow(actionRow, actionMovies);
        populateMovieRow(dramaRow, dramaMovies);
        populateMovieRow(comedyRow, comedyMovies);
        
        setupHeroSection();
    }
    
    private void populateMovieRow(HBox row, List<Movie> movies) {
        row.getChildren().clear();
        
        for (Movie movie : movies) {
            VBox movieCard = createMovieCard(movie);
            row.getChildren().add(movieCard);
        }
    }
    
   private VBox createMovieCard(Movie movie) {
    VBox card = new VBox(10);
    card.setAlignment(Pos.CENTER);
    card.getStyleClass().add("movie-card");
    card.setPrefWidth(250);
    
    // Movie thumbnail with REAL IMAGE
    StackPane thumbnailContainer = new StackPane();
    thumbnailContainer.setPrefSize(250, 375); // Netflix poster ratio (2:3)
    thumbnailContainer.setStyle(
        "-fx-background-color: #1a1a1a;" +
        "-fx-background-radius: 8;"
    );
    
    // Try to load real poster image
    if (movie.getThumbnailUrl() != null && !movie.getThumbnailUrl().isEmpty()) {
        try {
            ImageView posterImage = new ImageView();
            Image image = new Image(movie.getThumbnailUrl(), true); // Load in background
            
            posterImage.setImage(image);
            posterImage.setFitWidth(250);
            posterImage.setFitHeight(375);
            posterImage.setPreserveRatio(false);
            posterImage.setSmooth(true);
            posterImage.setStyle("-fx-background-radius: 8;");
            
            // Add loading indicator
            Label loadingLabel = new Label("Loading...");
            loadingLabel.setStyle("-fx-text-fill: #999; -fx-font-size: 12px;");
            
            thumbnailContainer.getChildren().add(loadingLabel);
            
            // When image loads, replace loading text
            image.progressProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal.doubleValue() >= 1.0) {
                    thumbnailContainer.getChildren().clear();
                    thumbnailContainer.getChildren().add(posterImage);
                }
            });
            
            // If image fails to load, show placeholder
            image.errorProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal) {
                    thumbnailContainer.getChildren().clear();
                    VBox placeholder = createPlaceholder(movie);
                    thumbnailContainer.getChildren().add(placeholder);
                }
            });
            
        } catch (Exception e) {
            // Fallback to placeholder
            VBox placeholder = createPlaceholder(movie);
            thumbnailContainer.getChildren().add(placeholder);
        }
    } else {
        // No URL provided - use placeholder
        VBox placeholder = createPlaceholder(movie);
        thumbnailContainer.getChildren().add(placeholder);
    }
    
    // Title label
    Label titleLabel = new Label(movie.getTitle());
    titleLabel.getStyleClass().add("movie-title");
    titleLabel.setMaxWidth(250);
    titleLabel.setWrapText(true);
    
    // Rating
    Label ratingLabel = new Label("⭐ " + String.format("%.1f", movie.getRating()) + "/10");
    ratingLabel.setStyle("-fx-text-fill: #ffd700; -fx-font-size: 12px;");
    
    card.getChildren().addAll(thumbnailContainer, titleLabel, ratingLabel);
    
    // Hover effect
    DropShadow glow = new DropShadow();
    glow.setColor(Color.web("#E50914"));
    glow.setRadius(25);
    glow.setSpread(0.3);
    
    card.setOnMouseEntered(e -> {
        card.setEffect(glow);
        card.setScaleX(1.05);
        card.setScaleY(1.05);
        card.setStyle("-fx-cursor: hand;");
    });
    
    card.setOnMouseExited(e -> {
        card.setEffect(null);
        card.setScaleX(1.0);
        card.setScaleY(1.0);
    });
    
    // Click to play
    card.setOnMouseClicked(e -> playMovie(movie));
    
    return card;
}

// Helper method for placeholder
private VBox createPlaceholder(Movie movie) {
    VBox placeholder = new VBox(10);
    placeholder.setAlignment(Pos.CENTER);
    placeholder.setPrefSize(250, 375);
    placeholder.setStyle(
        "-fx-background-color: linear-gradient(to bottom right, #2a2a2a, #1a1a1a);" +
        "-fx-border-color: #E50914;" +
        "-fx-border-width: 2;" +
        "-fx-border-radius: 8;" +
        "-fx-background-radius: 8;"
    );
    
    Label categoryBadge = new Label(movie.getCategory().toUpperCase());
    categoryBadge.setStyle(
        "-fx-text-fill: white;" +
        "-fx-font-size: 10px;" +
        "-fx-font-weight: bold;" +
        "-fx-padding: 4 10;" +
        "-fx-background-color: #E50914;" +
        "-fx-background-radius: 3;"
    );
    
    Label titlePlaceholder = new Label(movie.getTitle());
    titlePlaceholder.setStyle(
        "-fx-text-fill: white;" +
        "-fx-font-size: 16px;" +
        "-fx-font-weight: bold;" +
        "-fx-text-alignment: center;"
    );
    titlePlaceholder.setWrapText(true);
    titlePlaceholder.setMaxWidth(220);
    
    Label durationLabel = new Label(movie.getDuration() + " min");
    durationLabel.setStyle("-fx-text-fill: #999; -fx-font-size: 11px;");
    
    placeholder.getChildren().addAll(categoryBadge, titlePlaceholder, durationLabel);
    
    return placeholder;
}
    
    private void setupHeroSection() {
        // Netflix-style hero background with gradient
        heroSection.setStyle(
            "-fx-background-color: linear-gradient(to right, rgba(20,20,20,0.9), transparent), " +
            "linear-gradient(to bottom, rgba(20,20,20,0.3), #141414), " +
            "#1a1a1a;" +
            "-fx-background-radius: 12;"
        );
    }
    
    private List<Movie> getSampleMovies(String category) {
        List<Movie> movies = new ArrayList<>();
        
        // Real movie posters from TMDb (free, no API key needed for display)
        switch (category) {
            case "Trending":
                movies.add(new Movie("Stranger Things", 
                    "https://image.tmdb.org/t/p/w500/49WJfeN0moxb9IPfGn8AIqMGskD.jpg",
                    "videos/stranger_things.mp4", 
                    "When a young boy vanishes, a small town uncovers a mystery.", 
                    "Sci-Fi", 120, 8.7));
                
                movies.add(new Movie("Wednesday", 
                    "https://image.tmdb.org/t/p/w500/9PFonBhy4cQy7Jz20NpMygczOkv.jpg",
                    "videos/wednesday.mp4", 
                    "Wednesday Addams at Nevermore Academy.", 
                    "Mystery", 110, 8.5));
                
                movies.add(new Movie("The Witcher", 
                    "https://image.tmdb.org/t/p/w500/7vjaCdMw15FEbXyLQTVa04URsPm.jpg",
                    "videos/witcher.mp4", 
                    "Geralt of Rivia, a solitary monster hunter.", 
                    "Fantasy", 115, 8.2));
                
                movies.add(new Movie("Breaking Bad", 
                    "https://image.tmdb.org/t/p/w500/ggFHVNu6YYI5L9pCfOacjizRGt.jpg",
                    "videos/breaking_bad.mp4", 
                    "A chemistry teacher turned meth producer.", 
                    "Drama", 95, 9.5));
                
                movies.add(new Movie("The Crown", 
                    "https://image.tmdb.org/t/p/w500/1M876KPjulVwppEpldhdc8V4o68.jpg",
                    "videos/crown.mp4", 
                    "The reign of Queen Elizabeth II.", 
                    "Drama", 105, 8.6));
                break;
                
            case "New":
                movies.add(new Movie("The Last of Us", 
                    "https://image.tmdb.org/t/p/w500/uKvVjHNqB5VmOrdxqAt2F7J78ED.jpg",
                    "videos/last_of_us.mp4", 
                    "A post-apocalyptic survival story.", 
                    "Action", 100, 8.9));
                
                movies.add(new Movie("House of the Dragon", 
                    "https://image.tmdb.org/t/p/w500/z2yahl2uefxDCl0nogcRBstwruJ.jpg",
                    "videos/hotd.mp4", 
                    "The Targaryen civil war.", 
                    "Fantasy", 120, 8.4));
                
                movies.add(new Movie("1899", 
                    "https://image.tmdb.org/t/p/w500/fJySztKWGfYKcSDOQHCsuxHPRmK.jpg",
                    "videos/1899.mp4", 
                    "Mysterious events on an immigrant ship.", 
                    "Mystery", 115, 7.8));
                
                movies.add(new Movie("Dahmer", 
                    "https://image.tmdb.org/t/p/w500/f2PVrIjq0H4uScKlVjHt5a8S3qD.jpg",
                    "videos/dahmer.mp4", 
                    "The story of Jeffrey Dahmer.", 
                    "Crime", 105, 8.0));
                
                movies.add(new Movie("You", 
                    "https://image.tmdb.org/t/p/w500/7bEYwjUvlJW7GerM8GYmqwl4oS3.jpg",
                    "videos/you.mp4", 
                    "A obsessive bookstore manager.", 
                    "Thriller", 95, 7.7));
                break;
                
            case "Action":
                movies.add(new Movie("Squid Game", 
                    "https://image.tmdb.org/t/p/w500/dDlEmu3EZ0Pgg93K2SVNLCjCSvE.jpg",
                    "videos/squid_game.mp4", 
                    "Deadly survival games for money.", 
                    "Action", 110, 8.0));
                
                movies.add(new Movie("Peaky Blinders", 
                    "https://image.tmdb.org/t/p/w500/vUUqzWa2LnHIVqkaKVlVGkVcZIW.jpg",
                    "videos/peaky.mp4", 
                    "A gangster family in 1900s England.", 
                    "Crime", 115, 8.8));
                
                movies.add(new Movie("Money Heist", 
                    "https://image.tmdb.org/t/p/w500/reEMJA1uzscCbkpeRJeTT2bjqUp.jpg",
                    "videos/money_heist.mp4", 
                    "The perfect heist on the Royal Mint.", 
                    "Thriller", 105, 8.2));
                
                movies.add(new Movie("Vikings", 
                    "https://image.tmdb.org/t/p/w500/bQLrHIRNEkE3PdIWQrZHynQZazu.jpg",
                    "videos/vikings.mp4", 
                    "Legendary Norse hero Ragnar Lothbrok.", 
                    "Action", 120, 8.5));
                
                movies.add(new Movie("Narcos", 
                    "https://image.tmdb.org/t/p/w500/rTmal9fDbwh5F0waol2hq35U4ah.jpg",
                    "videos/narcos.mp4", 
                    "The rise and fall of drug kingpins.", 
                    "Crime", 100, 8.8));
                break;
                
            case "Drama":
                movies.add(new Movie("Dark", 
                    "https://image.tmdb.org/t/p/w500/56v2KjBlU4XaOv9rVYEQypROD7P.jpg",
                    "videos/dark.mp4", 
                    "A time-travel mystery in a small town.", 
                    "Drama", 110, 8.7));
                
                movies.add(new Movie("Ozark", 
                    "https://image.tmdb.org/t/p/w500/m73kraRtG4WJMDVLVYnBi9nWaWO.jpg",
                    "videos/ozark.mp4", 
                    "Money laundering in the Ozarks.", 
                    "Drama", 105, 8.5));
                
                movies.add(new Movie("The Queen's Gambit", 
                    "https://image.tmdb.org/t/p/w500/zU0htwkhNvBQdVSIKB9s6hgVeFK.jpg",
                    "videos/queens_gambit.mp4", 
                    "A chess prodigy's rise to fame.", 
                    "Drama", 95, 8.5));
                
                movies.add(new Movie("Succession", 
                    "https://image.tmdb.org/t/p/w500/7HW47XbkNQ5fiwQFYGWdw9gs144.jpg",
                    "videos/succession.mp4", 
                    "A dysfunctional media empire family.", 
                    "Drama", 100, 8.9));
                
                movies.add(new Movie("Better Call Saul", 
                    "https://image.tmdb.org/t/p/w500/fC2HDm5t0kHl7mTm7jxMR31b7by.jpg",
                    "videos/saul.mp4", 
                    "The transformation of Jimmy McGill.", 
                    "Drama", 110, 8.9));
                break;
                
            case "Comedy":
                movies.add(new Movie("The Office", 
                    "https://image.tmdb.org/t/p/w500/7DJKHzAi83BmQrWLrYYOqcoKfhR.jpg",
                    "videos/office.mp4", 
                    "Mockumentary on office life.", 
                    "Comedy", 90, 9.0));
                
                movies.add(new Movie("Brooklyn Nine-Nine", 
                    "https://image.tmdb.org/t/p/w500/hgRMSOt7a1b8qyQR68vUixJPang.jpg",
                    "videos/b99.mp4", 
                    "Detectives in Brooklyn precinct.", 
                    "Comedy", 85, 8.4));
                
                movies.add(new Movie("The Good Place", 
                    "https://image.tmdb.org/t/p/w500/qIhsuhoIYR5yTnDta0IL4senbeN.jpg",
                    "videos/good_place.mp4", 
                    "The afterlife's waiting room.", 
                    "Comedy", 80, 8.2));
                
                movies.add(new Movie("Parks and Recreation", 
                    "https://image.tmdb.org/t/p/w500/nbcgDT2SLMDnF6j8AYKEBxaWbhj.jpg",
                    "videos/parks.mp4", 
                    "Public officials in a small town.", 
                    "Comedy", 85, 8.6));
                
                movies.add(new Movie("Schitt's Creek", 
                    "https://image.tmdb.org/t/p/w500/iRfSzrPS5VYWQv7KVSEg2BZZL6C.jpg",
                    "videos/schitts.mp4", 
                    "A wealthy family loses everything.", 
                    "Comedy", 90, 8.5));
                break;
                
            default:
                // Fallback to generic placeholder
                for (int i = 1; i <= 5; i++) {
                    movies.add(new Movie(
                        category + " Movie " + i,
                        "https://image.tmdb.org/t/p/w500/wwemzKWzjKYJFfCeiB57q3r4Bcm.png",
                        "videos/default" + i + ".mp4",
                        "An exciting " + category + " movie.",
                        category,
                        100,
                        7.5
                    ));
                }
        }
        
        return movies;
    }
    @FXML
    private void playMovie(Movie movie) {
        System.out.println("Playing: " + movie.getTitle());
        // TODO: Open video player
        // We'll create this next!
    }
    
    @FXML
    private void playFeatured() {
        System.out.println("Playing featured content");
    }
    
    @FXML
    private void showFeaturedInfo() {
        System.out.println("Showing more info");
    }
    
}