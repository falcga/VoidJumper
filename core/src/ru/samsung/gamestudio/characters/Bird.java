package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {

    int x, y;
    int width, height;

    int speed;

    private int currentLineIndex = -1;
    private final int[] teleportPattern = {1, 2, 3, 2};
    private int line1Y;
    private int line2Y;
    private int line3Y;
    private int floorHeight = 100;
    private int ceilingHeight = 100;
    private int playableHeight;

    Texture texture;

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;

        try {
            texture = new Texture("ju.png");
        } catch (Exception e) {
            texture = new Texture("birdTiles/bird0.png");
        }
        playableHeight = SCR_HEIGHT - floorHeight - ceilingHeight;
        if (playableHeight <= 0) {
            playableHeight = SCR_HEIGHT - 200;
        }
        int safetyMargin = 2;
        int minBirdY = floorHeight + safetyMargin;
        int maxBirdY = SCR_HEIGHT - ceilingHeight - this.height - safetyMargin;
        if (maxBirdY < minBirdY) {
            maxBirdY = minBirdY + 50;
        }
        int availableRange = maxBirdY - minBirdY;
        if (availableRange < 0) availableRange = 100;
        line1Y = maxBirdY;
        line3Y = minBirdY;
        line2Y = minBirdY + availableRange / 2;
        this.y = line2Y;
    }

    public void setY(int y) {
        this.y = y;
    }
    
    public void reset() {
        currentLineIndex = -1;
        y = line2Y;
    }

    public void onClick() {
        if (currentLineIndex == -1) {
            currentLineIndex = 0;
            y = line1Y;
        } else {
            currentLineIndex = (currentLineIndex + 1) % teleportPattern.length;
            int targetLine = teleportPattern[currentLineIndex];
            
            switch (targetLine) {
                case 1:
                    y = line1Y;
                    break;
                case 2:
                    y = line2Y;
                    break;
                case 3:
                    y = line3Y;
                    break;
            }
        }
    }

    public void fly() {
    }

    public boolean isInField() {
        if (y + height >= SCR_HEIGHT - ceilingHeight) {
            return false;
        }
        if (y <= floorHeight) {
            return false;
        }
        return true;
    }

    public void draw(Batch batch) {
        batch.draw(texture, x, y, width, height);
    }

    public void dispose() {
        texture.dispose();
    }
    
    public int getFloorHeight() {
        return floorHeight;
    }
    
    public int getCeilingHeight() {
        return ceilingHeight;
    }
    
    public int getPlayableHeight() {
        return playableHeight;
    }
    
    public int getLine1Y() {
        return line1Y;
    }
    
    public int getLine2Y() {
        return line2Y;
    }
    
    public int getLine3Y() {
        return line3Y;
    }
    
    public int getHeight() {
        return height;
    }
    
    public int getWidth() {
        return width;
    }

}
