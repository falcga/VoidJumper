package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import ru.samsung.gamestudio.MyGdxGame;

public class Ground {
    
    Texture texture;
    TextureRegion region;
    
    int texture1X, texture2X;
    int speed = 2;
    int height;
    boolean isFlipped;
    
    public Ground(String texturePath, int height, boolean flipped) {
        this.height = height;
        this.isFlipped = flipped;
        
        try {
            texture = new Texture(texturePath);
        } catch (Exception e) {
            try {
                texture = new Texture("button_bg.png");
            } catch (Exception e2) {
                throw new RuntimeException("Could not load ground texture: " + texturePath, e);
            }
        }
        
        region = new TextureRegion(texture);
        
        if (flipped) {
            region.flip(false, true);
        }
        
        texture1X = 0;
        texture2X = MyGdxGame.SCR_WIDTH;
    }
    
    public void move() {
        texture1X -= speed;
        texture2X -= speed;
        
        if (texture1X <= -MyGdxGame.SCR_WIDTH) {
            texture1X = MyGdxGame.SCR_WIDTH;
        }
        if (texture2X <= -MyGdxGame.SCR_WIDTH) {
            texture2X = MyGdxGame.SCR_WIDTH;
        }
    }
    
    public void draw(Batch batch, int y) {
        batch.draw(region, texture1X, y, MyGdxGame.SCR_WIDTH, height);
        batch.draw(region, texture2X, y, MyGdxGame.SCR_WIDTH, height);
    }
    
    public void dispose() {
        texture.dispose();
    }
}

