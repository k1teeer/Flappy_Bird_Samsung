package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenRestart extends ScreenAdapter {

    MyGdxGame myGdxGame;
    MovingBackground background;
    TextButton buttonRestart, buttonMenu;
    PointCounter pointCounter;
    int gamePoints, bestScore;

    public ScreenRestart(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        pointCounter = new PointCounter(755, 485);
        buttonRestart = new TextButton(100, 380, "Restart");
        buttonMenu = new TextButton(100, 175, "Menu");
        background = new MovingBackground("pictures_for_game/background/restart_bg.png");
    }

    @Override
    public void show() {
        if (gamePoints > bestScore) bestScore = gamePoints;
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector2 touch = myGdxGame.viewport.unproject(new Vector2(Gdx.input.getX(), Gdx.input.getY()));
            if (buttonRestart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
                return;
            }
            if (buttonMenu.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
                return;
            }
        }

        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        buttonMenu.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);
        pointCounter.drawBest(myGdxGame.batch, bestScore);
        myGdxGame.batch.end();
    }

    @Override
    public void dispose() {
        background.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        pointCounter.dispose();
    }
}
