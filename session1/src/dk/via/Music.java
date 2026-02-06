package dk.via;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Objects;

public final class Music implements Item {
    private final int id;
    private final BigDecimal price;
    private final Duration length;

    public Music(int id, BigDecimal price, Duration length) {
        this.id = id;
        this.price = price;
        this.length = length;
    }

    public int id() {
        return id;
    }

    @Override
    public BigDecimal price() {
        return price;
    }

    public Duration length() {
        return length;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Music) obj;
        return this.id == that.id &&
                Objects.equals(this.price, that.price) &&
                Objects.equals(this.length, that.length);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, price, length);
    }

    @Override
    public String toString() {
        return "Music[" +
                "id=" + id + ", " +
                "price=" + price + ", " +
                "length=" + length + ']';
    }

}
