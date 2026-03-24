package streamflix.javaFX.controller;
import javafx.fxml.FXML;
import javafx.scene.chart.*;
import javafx.scene.layout.VBox;

public class AnalyticsController {
    
    @FXML private VBox chartContainer;
    
    @FXML
    public void initialize() {
        createViewsChart();
    }
    
    private void createViewsChart() {
        // Create line chart for views over time
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Date");
        yAxis.setLabel("Views");
        
        LineChart<String, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Views Over Last 30 Days");
        lineChart.setLegendVisible(false);
        
        // Add sample data
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Jan 1", 1200));
        series.getData().add(new XYChart.Data<>("Jan 5", 1800));
        series.getData().add(new XYChart.Data<>("Jan 10", 2400));
        series.getData().add(new XYChart.Data<>("Jan 15", 3100));
        series.getData().add(new XYChart.Data<>("Jan 20", 2800));
        series.getData().add(new XYChart.Data<>("Jan 25", 3600));
        series.getData().add(new XYChart.Data<>("Jan 30", 4200));
        
        lineChart.getData().add(series);
        
        // Style the chart
        lineChart.setStyle("-fx-background-color: transparent;");
        
        // Create bar chart for top videos
        CategoryAxis barXAxis = new CategoryAxis();
        NumberAxis barYAxis = new NumberAxis();
        barXAxis.setLabel("Video");
        barYAxis.setLabel("Views");
        
        BarChart<String, Number> barChart = new BarChart<>(barXAxis, barYAxis);
        barChart.setTitle("Top 5 Videos This Month");
        barChart.setLegendVisible(false);
        
        XYChart.Series<String, Number> barSeries = new XYChart.Series<>();
        barSeries.getData().add(new XYChart.Data<>("Video 1", 12500));
        barSeries.getData().add(new XYChart.Data<>("Video 2", 9800));
        barSeries.getData().add(new XYChart.Data<>("Video 3", 8600));
        barSeries.getData().add(new XYChart.Data<>("Video 4", 7200));
        barSeries.getData().add(new XYChart.Data<>("Video 5", 6400));
        
        barChart.getData().add(barSeries);
        barChart.setStyle("-fx-background-color: transparent;");
        
        // Add charts to container
        if (chartContainer != null) {
            chartContainer.getChildren().clear();
            chartContainer.getChildren().addAll(lineChart, barChart);
        }
    }
}