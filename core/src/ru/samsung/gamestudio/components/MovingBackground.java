package ru.samsung.gamestudio.components;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class MovingBackground {

    Texture texture;
    float x;

    public MovingBackground(String pathToTexture) {
        texture = new Texture(pathToTexture);
    }

    public void move(float delta) {
        x -= 110 * delta;
        if (x <= -SCR_WIDTH) x += SCR_WIDTH;
    }

    public void draw(Batch batch) {
        batch.draw(texture, x, 0, SCR_WIDTH, SCR_HEIGHT);
        batch.draw(texture, x + SCR_WIDTH, 0, SCR_WIDTH, SCR_HEIGHT);
    }

    public void dispose() {
        texture.dispose();
    }
}
