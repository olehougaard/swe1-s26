package dk.via;

import java.math.BigDecimal;
import java.util.Objects;

public final class Book implements Item {
    private final String isbn;
    private final BigDecimal price;
    private final int pages;

    public Book(String isbn, BigDecimal price, int pages) {
        this.isbn = isbn;
        this.price = price;
        this.pages = pages;
    }

    public String isbn() {
        return isbn;
    }

    @Override
    public BigDecimal price() {
        return price;
    }

    public int pages() {
        return pages;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Book) obj;
        return Objects.equals(this.isbn, that.isbn) &&
                Objects.equals(this.price, that.price) &&
                this.pages == that.pages;
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, price, pages);
    }

    @Override
    public String toString() {
        return "Book[" +
                "isbn=" + isbn + ", " +
                "price=" + price + ", " +
                "pages=" + pages + ']';
    }

}
