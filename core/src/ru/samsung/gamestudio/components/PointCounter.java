package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class PointCounter {

    int x, y;
    BitmapFont font;

    public PointCounter(int x, int y) {
        this.x = x;
        this.y = y;
        font = new BitmapFont();
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        font.getData().setScale(4f);
    }

    public void draw(Batch batch, int countOfPoints) {
        drawLine(batch, "Score: " + countOfPoints, y, Color.WHITE);
    }

    public void drawBest(Batch batch, int bestScore) {
        drawLine(batch, "Best: " + bestScore, y - 110, Color.GOLD);
    }

    private void drawLine(Batch batch, String text, int top, Color color) {
        font.setColor(0.13f, 0.05f, 0.42f, 1);
        font.draw(batch, text, x, top - 4);
        font.setColor(color);
        font.draw(batch, text, x, top);
    }

    public void dispose() {
        font.dispose();
    }
}
