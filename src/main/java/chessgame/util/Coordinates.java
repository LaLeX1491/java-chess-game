package chessgame.util;

public class Coordinates {

    private int x;
    private int y;

    public Coordinates(int x, int y) {
        if (x < 0 || x > 7 || y < 0 || y > 7) throw new IllegalArgumentException("Coordinates need to be between 0-7!");
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Coordinates other)) return false;

        return this.getX() == other.getX() &&
                this.getY() == other.getY();
    }
}