package io.github.AR2030.book_network.book;

import jakarta.validation.constraints.NotBlank;

public record BookRequest(

        @NotBlank(message = "title is blank")
        String title,
        @NotBlank(message = "authorName is blank")
        String authorName,
        @NotBlank(message = "isbn is blank")
        String isbn,
        @NotBlank(message = "synopsis is blank")
        String synopsis,
        boolean shareable
) {
}