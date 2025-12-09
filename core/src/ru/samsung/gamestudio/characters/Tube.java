package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;

    Random random;

    int x, gapY;
    int distanceBetweenTubes;

    boolean isPointReceived;

    int speed = 10;
    final int width = 200;
    int height;
    int gapHeight;
    int padding;
    
    int floorHeight;
    int ceilingHeight;
    int playableHeight;
    
    int line1Y;
    int line2Y;
    int line3Y;
    int birdHeight;

    public Tube(int tubeCount, int tubeIdx, int floorHeight, int ceilingHeight, int playableHeight, 
                int line1Y, int line2Y, int line3Y, int birdHeight) {
        this.floorHeight = floorHeight;
        this.ceilingHeight = ceilingHeight;
        this.playableHeight = playableHeight;
        this.line1Y = line1Y;
        this.line2Y = line2Y;
        this.line3Y = line3Y;
        this.birdHeight = birdHeight;
        
        random = new Random();

        int gapMargin = 30;
        gapHeight = birdHeight + gapMargin * 2;
        
        if (gapHeight < 100) gapHeight = 100;
        height = playableHeight;
        int lineChoice = random.nextInt(3);
        switch (lineChoice) {
            case 0:
                gapY = line1Y + birdHeight / 2;
                break;
            case 1:
                gapY = line2Y + birdHeight / 2;
                break;
            case 2:
                gapY = line3Y + birdHeight / 2;
                break;
            default:
                gapY = line2Y + birdHeight / 2;
        }
        
        if (tubeCount <= 1) {
            tubeCount = 2;
        }
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");

        isPointReceived = false;
    }

    public void draw(Batch batch) {
        int upperTubeY = gapY + gapHeight / 2;
        int upperTubeHeight = SCR_HEIGHT - ceilingHeight - upperTubeY;
        if (upperTubeHeight > 0) {
            batch.draw(textureUpperTube, x, upperTubeY, width, upperTubeHeight);
        }
        
        int lowerTubeY = floorHeight;
        int lowerTubeHeight = gapY - gapHeight / 2 - floorHeight;
        if (lowerTubeHeight > 0) {
            batch.draw(textureDownTube, x, lowerTubeY, width, lowerTubeHeight);
        }
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            int lineChoice = random.nextInt(3);
            switch (lineChoice) {
                case 0:
                    gapY = line1Y + birdHeight / 2;
                    break;
                case 1:
                    gapY = line2Y + birdHeight / 2;
                    break;
                case 2:
                    gapY = line3Y + birdHeight / 2;
                    break;
                default:
                    gapY = line2Y + birdHeight / 2;
            }
        }
    }

    public boolean isHit(Bird bird) {
        if (bird.x + bird.width < x || bird.x > x + width) {
            return false;
        }
        int gapTop = gapY + gapHeight / 2;
        int gapBottom = gapY - gapHeight / 2;
        if (bird.y < gapBottom) {
            return true;
        }
        if (bird.y + bird.height > gapTop) {
            return true;
        }
        if (bird.y < floorHeight || bird.y + bird.height > SCR_HEIGHT - ceilingHeight) {
            return true;
        }

        return false;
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