package com.hcl.books;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmailMaskerTest {
    @Test void masksEmailLocalPart() {
        assertEquals("s***@example.com", EmailMasker.mask("santhiya@example.com"));
    }
    @Test void leavesTextWithoutEmailUnchanged() {
        assertEquals("no email", EmailMasker.mask("no email"));
    }
}