package co.com.crediyarequests.model;

import co.com.crediyarequests.model.exceptions.ValidationException;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Validator<T> {

    private final T target;

    private final List<String> errors = new ArrayList<>();

    private Validator(T target) {
        this.target = target;
    }

    public static <T> Validator<T> of(T target) {
        return new Validator<>(target);
    }

    public Validator<T> validate(Predicate<T> condition, String errorMessage) {
        if (!condition.test(target)) {
            errors.add(errorMessage);
        }
        return this;
    }

    public void throwIfInvalid() {
        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }

}
