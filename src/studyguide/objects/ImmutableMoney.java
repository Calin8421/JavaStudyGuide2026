package studyguide.objects;

import java.util.Objects;

/** Immutable class: final class, final fields, no setters. */
public final class ImmutableMoney {
    private final String currency;
    private final double value;

    public ImmutableMoney(String currency, double value) {
        this.currency = currency;
        this.value = value;
    }

    public String getCurrency() {
        return currency;
    }

    public double getValue() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ImmutableMoney)) {
            return false;
        }
        ImmutableMoney other = (ImmutableMoney) obj;
        return Objects.equals(currency, other.currency) && Double.compare(value, other.value) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, value);
    }

    @Override
    public String toString() {
        return value + " " + currency;
    }
}

