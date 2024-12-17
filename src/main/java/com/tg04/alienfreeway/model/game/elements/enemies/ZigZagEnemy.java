package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;

import java.util.Random;

public class ZigZagEnemy extends Enemy {
    private boolean movingDown; // Tracks the direction of movement
    private final Random random = new Random();

    public ZigZagEnemy(int x, int y) {
        super(x, y, 3, 2, 20, 2); // Health: 1, Speed: 1
        this.movingDown = random.nextBoolean(); // Randomize initial direction
    }

    @Override
    public void setPosition(Position newPosition) {
        // Adjust Y position for zigzag behavior
        int newY = newPosition.getY();
        if (movingDown) {
            newY++;
            if (newY >= 22) movingDown = false; // Bottom boundary
        } else {
            newY--;
            if (newY <= 1) movingDown = true; // Top boundary
        }

        super.setPosition(new Position(newPosition.getX(), newY));
    }

    public void moveZigZag() {
        int newY = getPosition().getY();
        if (movingDown) {
            newY++;
            if (newY >= 22) movingDown = false; // Switch direction at bottom
        } else {
            newY--;
            if (newY <= 1) movingDown = true; // Switch direction at top
        }
        setPosition(new Position(getPosition().getX() - getSpeed(), newY)); // Move left and adjust Y
    }


    @Override
    public String toString() {
        return "ZigZagEnemy at " + getPosition() + " [Speed=" + getSpeed() + ", Health=" + getEnemyHealth() + "]";
    }
}
