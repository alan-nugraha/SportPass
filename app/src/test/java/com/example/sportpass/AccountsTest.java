package com.example.sportpass;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class AccountsTest {

    @Test
    public void adminLoginReturnsName() {
        assertEquals("Alan Nugraha", Accounts.login("admin", "admin123", Accounts.ADMIN));
    }

    @Test
    public void userLoginReturnsName() {
        assertEquals("Dimas Saputra", Accounts.login("user", "user123", Accounts.USER));
    }

    @Test
    public void wrongPasswordFails() {
        assertNull(Accounts.login("admin", "salah", Accounts.ADMIN));
    }

    @Test
    public void wrongStatusFails() {
        assertNull(Accounts.login("user", "user123", Accounts.ADMIN));
        assertNull(Accounts.login("admin", "admin123", Accounts.USER));
    }

    @Test
    public void initialsTakeFirstTwoWords() {
        assertEquals("AN", Accounts.initials("Alan Nugraha"));
        assertEquals("D", Accounts.initials("  dimas "));
        assertEquals("AB", Accounts.initials("Ali Budi Candra"));
    }
}
