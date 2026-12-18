package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {

    int x, width, height;
    float y, speed;
    float animationTime;
    Texture[] framesArray;

    public Bird(int x, int width, int height) {
        this.x = x;
        this.width = width;
        this.height = height;
        framesArray = new Texture[]{
                new Texture("pictures_for_game/bird/bird0.png"),
                new Texture("pictures_for_game/bird/bird1.png"),
                new Texture("pictures_for_game/bird/bird2.png")
        };
        reset();
    }

    public void reset() {
        y = (SCR_HEIGHT - height) / 2f;
        speed = 0;
        animationTime = 0;
    }

    public void onClick() {
        speed = 460;
    }

    public void fly(float delta) {
        speed -= 1350 * delta;
        y += speed * delta;
        animationTime += delta;
    }

    public boolean isInField() {
        return y >= 0 && y + height <= SCR_HEIGHT;
    }

    public void draw(Batch batch) {
        int frame = (int) (animationTime / 0.1f) % 4;
        if (frame == 3) frame = 1;
        batch.draw(framesArray[frame], x, y, width, height);
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }
}
