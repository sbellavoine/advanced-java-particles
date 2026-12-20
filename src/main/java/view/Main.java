package view;

import java.util.Random;

import model.ParticleGenerator;
import model.World;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Rectangle2D bounds = Screen.getPrimary().getBounds();
        double width = bounds.getWidth();
        double height = bounds.getHeight();

        ParticleGenerator generator = new ParticleGenerator(new Random());
        World world = new World(width, height, generator.generate(width, height));

        Canvas canvas = new Canvas(width, height);
        WorldRenderer renderer = new WorldRenderer(canvas.getGraphicsContext2D());
        Scene scene = new Scene(new Pane(canvas), width, height, Color.BLACK);

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.SPACE) {
                world.togglePause();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                Platform.exit();
            }
        });

        new AnimationTimer() {
            private long lastTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime != 0) {
                    world.step((now - lastTime) / 1_000_000_000.0);
                }
                lastTime = now;
                renderer.draw(world);
            }
        }.start();

        stage.setScene(scene);
        stage.setFullScreenExitHint("");
        stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        stage.setFullScreen(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
