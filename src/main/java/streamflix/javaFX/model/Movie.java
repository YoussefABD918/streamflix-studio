package streamflix.javaFX.model;
public class Movie {
    private String title;
    private String thumbnailUrl;
    private String videoUrl;
    private String description;
    private String category;
    private int duration; // in minutes
    private double rating;

    public Movie(String title, String thumbnailUrl, String videoUrl, String description, String category, int duration, double rating) {
        this.title = title;
        this.thumbnailUrl = thumbnailUrl;
        this.videoUrl = videoUrl;
        this.description = description;
        this.category = category;
        this.duration = duration;
        this.rating = rating;
    }

    // Getters
    public String getTitle() { return title; }
    public String getThumbnailUrl() { return thumbnailUrl; }
    public String getVideoUrl() { return videoUrl; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getDuration() { return duration; }
    public double getRating() { return rating; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
    public void setDescription(String description) { this.description = description; }
    public void setCategory(String category) { this.category = category; }
    public void setDuration(int duration) { this.duration = duration; }
    public void setRating(double rating) { this.rating = rating; }
}