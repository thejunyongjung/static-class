package com.pluralsight;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NameFormatterTest {

    @Test
    void format_2args_should_produceLastFirst() {
        // Arrange
        String firstName = "Junyong";
        String lastname = "Jung";
        String expectedName = "Jung, Junyong";

        // Act
        String actualName = NameFormatter.format(firstName, lastname);

        // Assert
        assertEquals(expectedName, actualName);
    }

    @Test
    void format_string_should_produceStandardFormat_whenAllPartsGiven() {
        // Arrange
        String prefix = "Dr.";
        String firstName = "Junyong";
        String middleName = "C";
        String lastName = "Jung";
        String suffix = "PhD";
        String expectedName = "Jung, Dr. Junyong C, PhD";

        // Act
        String actualName = NameFormatter.format(prefix, firstName, middleName, lastName, suffix);

        // Assert
        assertEquals(expectedName, actualName);
    }

    @Test
    void format_5args_should_omitPrefix_whenPrefixIsEmpty() {
        String actual = NameFormatter.format("", "Mel", "B", "Johnson", "PhD");
        assertEquals("Johnson, Mel B, PhD", actual);
    }

    @Test
    void format_5args_should_omitMiddleAndSuffix_whenBothAreEmpty() {
        String actual = NameFormatter.format("", "Mel", "", "Johnson", "");
        assertEquals("Johnson, Mel", actual);
    }

    @Test
    void format_5args_should_handleNullsGracefully() {
        String actual = NameFormatter.format(null, "Mel", null, "Johnson", null);
        assertEquals("Johnson, Mel", actual);
    }

    @Test
    void format_string_should_parseFullName_whenAllPartsGiven() {
        String actual = NameFormatter.format("Dr. Mel B Johnson, PhD");
        assertEquals("Johnson, Dr. Mel B, PhD", actual);
    }

    @Test
    void format_string_should_parseWithoutPrefix() {
        String actual = NameFormatter.format("Mel B Johnson, PhD");
        assertEquals("Johnson, Mel B, PhD", actual);
    }

    @Test
    void format_string_should_parseFirstAndLastOnly() {
        String actual = NameFormatter.format("Mel Johnson");
        assertEquals("Johnson, Mel", actual);
    }
}