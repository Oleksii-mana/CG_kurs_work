package com.example.cg_lab_7;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.BlendMode;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Random;

public class HelloApplication extends Application {

    private static final int CELL_SIZE = 10;
    private static final int SCREEN_WIDTH = 1000;
    private static final int SCREEN_HEIGHT = 800;
    private static final int OPERATIONS_PER_FRAME = 90;
    private final Random random = new Random();

    @Override
    public void start(Stage stage) {
        VBox mainLayout = new VBox(10);
        mainLayout.setPadding(new Insets(10));

        Canvas canvas = new Canvas(SCREEN_WIDTH, SCREEN_HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

        mainLayout.getChildren().addAll(canvas);

        AnimationTimer gpuController = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (int i = 0; i < OPERATIONS_PER_FRAME; i++) {
                    simulateGPULoad(gc);
                }
            }
        };
        gpuController.start();

        Scene scene = new Scene(mainLayout);
        stage.setTitle("Lab 7");
        stage.setScene(scene);
        stage.show();
    }

    private void simulateGPULoad(GraphicsContext gc) {
        int gridX = random.nextInt(SCREEN_WIDTH / CELL_SIZE);
        int gridY = random.nextInt(SCREEN_HEIGHT / CELL_SIZE);

        double x = gridX * CELL_SIZE;
        double y = gridY * CELL_SIZE;
        double w = (random.nextInt(5) + 1) * CELL_SIZE;
        double h = (random.nextInt(5) + 1) * CELL_SIZE;

        Color color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256), 0.8); // 0.8 прозорість

        int mode = random.nextInt(4);

        switch (mode) {
            case 0:
                gc.setGlobalBlendMode(BlendMode.SRC_OVER);
                gc.setFill(color);
                gc.fillRect(x, y, w, h);
                break;

            case 1:
                gc.setGlobalBlendMode(BlendMode.EXCLUSION);
                gc.setFill(color);
                gc.fillRect(x, y, w, h);
                break;

            case 2:
                gc.setGlobalBlendMode(BlendMode.ADD);
                gc.setFill(color);
                gc.fillRect(x, y, w, h);
                break;

            case 3:
                gc.setGlobalBlendMode(BlendMode.SRC_OVER);
                gc.setFill(Color.WHITE);
                gc.fillRect(x, y, w, h);
                break;
        }
    }

    public static void main(String[] args) {
        launch();
    }
}