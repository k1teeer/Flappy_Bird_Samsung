package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenMenu extends ScreenAdapter {

    MyGdxGame myGdxGame;
    MovingBackground background;
    Texture bird;
    BitmapFont title;
    TextButton buttonStart, buttonExit;

    public ScreenMenu(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        background = new MovingBackground("pictures_for_game/background/restart_bg.png");
        bird = new Texture("pictures_for_game/bird/bird0.png");
        title = new BitmapFont();
        title.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        title.getData().setScale(6);
        buttonStart = new TextButton(710, 380, "Start");
        buttonExit = new TextButton(710, 175, "Exit");
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector2 touch = myGdxGame.viewport.unproject(new Vector2(Gdx.input.getX(), Gdx.input.getY()));
            if (buttonStart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
                return;
            }
            if (buttonExit.isHit((int) touch.x, (int) touch.y)) {
                Gdx.app.exit();
                return;
            }
        }

        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        myGdxGame.batch.draw(bird, 140, 212, 360, 268);
        title.setColor(0.13f, 0.05f, 0.42f, 1);
        title.draw(myGdxGame.batch, "Flappy Bird", 0, 604, 640, Align.center, false);
        title.setColor(1, 1, 1, 1);
        title.draw(myGdxGame.batch, "Flappy Bird", 0, 611, 640, Align.center, false);
        buttonStart.draw(myGdxGame.batch);
        buttonExit.draw(myGdxGame.batch);
        myGdxGame.batch.end();
    }

    @Override
    public void dispose() {
        background.dispose();
        bird.dispose();
        title.dispose();
        buttonStart.dispose();
        buttonExit.dispose();
    }
}
