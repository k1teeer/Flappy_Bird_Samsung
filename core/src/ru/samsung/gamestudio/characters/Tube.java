package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;
    Random random = new Random();

    float x;
    int gapY;
    int distanceBetweenTubes;
    boolean isPointReceived;

    final int speed = 440;
    final int width = 200;
    final int height = 700;
    final int gapHeight = 370;
    final int padding = 90;

    public Tube(int tubeCount) {
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        textureUpperTube = new Texture("pictures_for_game/tube/tube_flipped.png");
        textureDownTube = new Texture("pictures_for_game/tube/tube.png");
    }

    public void reset(int tubeIdx) {
        x = SCR_WIDTH + distanceBetweenTubes * tubeIdx;
        randomGap();
    }

    private void randomGap() {
        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * padding - gapHeight + 1);
        isPointReceived = false;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move(float delta) {
        x -= speed * delta;
        if (x < -width) {
            x += SCR_WIDTH + width + distanceBetweenTubes;
            randomGap();
        }
    }

    public boolean isHit(Bird bird) {
        boolean betweenTubes = bird.x + bird.width >= x && bird.x <= x + width;
        return betweenTubes && (bird.y <= gapY - gapHeight / 2
                || bird.y + bird.height >= gapY + gapHeight / 2);
    }

    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && bird.x > x + width;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }
}
