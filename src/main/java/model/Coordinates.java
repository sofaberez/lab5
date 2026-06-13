package model;

/**
 * Координаты организации.
 */
public class Coordinates {
    private Integer x;
    private float y;

    /**
     * Создает координаты и сразу проверяет ограничения из задания.
     */
    public Coordinates(Integer x, float y) {
        if (x == null) {
            throw new IllegalArgumentException("x не может быть null");
        }

        if (x > 671) {
            throw new IllegalArgumentException("максимальное значение x: 671");
        }

        if (y <= -915) {
            throw new IllegalArgumentException("y должно быть больше -915");
        }

        this.x = x;
        this.y = y;
    }

    public Integer getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    @Override
    public  String toString() {
        return  "Coordinates{x=" + x + ", y= " + y + "}";
    }
}
