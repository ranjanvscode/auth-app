package com.submodule.auth.specification;

import com.submodule.auth.entity.User;
import com.submodule.auth.enums.Provider;
import org.springframework.data.jpa.domain.Specification;

public final class UserSpecification {

    private UserSpecification() {
    }

    public static Specification<User> search(String search) {
        return (root, query, criteriaBuilder) -> {

            if (search == null || search.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            String value = "%" + search.trim().toLowerCase() + "%";

            return criteriaBuilder.or(
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("name")),
                            value
                    ),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("email")),
                            value
                    )
            );
        };
    }

    public static Specification<User> provider(Provider provider) {
        return (root, query, criteriaBuilder) -> {

            if (provider == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    root.get("provider"),
                    provider
            );
        };
    }

    public static Specification<User> enabled(Boolean enabled) {
        return (root, query, criteriaBuilder) -> {

            if (enabled == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    root.get("enabled"),
                    enabled
            );
        };
    }

    public static Specification<User> emailVerified(Boolean emailVerified) {
        return (root, query, criteriaBuilder) -> {

            if (emailVerified == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    root.get("emailVerified"),
                    emailVerified
            );
        };
    }

    public static Specification<User> phoneVerified(Boolean phoneVerified) {
        return (root, query, criteriaBuilder) -> {

            if (phoneVerified == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    root.get("phoneVerified"),
                    phoneVerified
            );
        };
    }
}