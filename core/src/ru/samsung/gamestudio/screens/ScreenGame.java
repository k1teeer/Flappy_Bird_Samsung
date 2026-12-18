package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.characters.Bird;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.characters.Tube;

public class ScreenGame extends ScreenAdapter {

    MyGdxGame myGdxGame;
    Bird bird;
    PointCounter pointCounter;
    MovingBackground background;
    Tube[] tubes = new Tube[3];
    int gamePoints;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        for (int i = 0; i < tubes.length; i++) {
            tubes[i] = new Tube(tubes.length);
        }
        background = new MovingBackground("pictures_for_game/background/game_bg.png");
        bird = new Bird(120, 180, 135);
        pointCounter = new PointCounter(SCR_WIDTH - 360, SCR_HEIGHT - 40);
    }

    @Override
    public void show() {
        gamePoints = 0;
        bird.reset();
        for (int i = 0; i < tubes.length; i++) {
            tubes[i].reset(i);
        }
    }

    @Override
    public void render(float delta) {
        delta = Math.min(delta, 0.05f);
        if (Gdx.input.justTouched()) {
            bird.onClick();
        }

        background.move(delta);
        bird.fly(delta);
        boolean isGameOver = !bird.isInField();
        for (Tube tube : tubes) {
            tube.move(delta);
            if (tube.isHit(bird)) isGameOver = true;
            if (!isGameOver && tube.needAddPoint(bird)) {
                gamePoints++;
                tube.setPointReceived();
            }
        }

        if (isGameOver) {
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
            return;
        }

        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        for (Tube tube : tubes) tube.draw(myGdxGame.batch);
        bird.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);
        myGdxGame.batch.end();
    }

    @Override
    public void dispose() {
        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        for (Tube tube : tubes) tube.dispose();
    }
}
