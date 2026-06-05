package studyguide.objects;

/** Generic class: T is a type parameter chosen by the caller. */
public class Box<T> {
    private final T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

