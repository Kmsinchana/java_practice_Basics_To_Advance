package com.main.daotest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.main.login.LoginService;

public class TestLogin {
	LoginService service;
	@BeforeEach
	public void init() {
		service = new LoginService();
	}
	@AfterEach
	public void cleanup() {
		service = null;
	}
	@Test
	public void testAuthencticateValidInput() {
		boolean test = service.authenticate("test", "1234");
		assertTrue(test);
	}
	@Test
	public void testAuthenticateInvalidInput() {
		boolean test = service.authenticate("test", "test");
		assertFalse(test);
	}
	@Test
	public void testAuthenticateThrowIllegalUserPwdEmpty() {
		assertThrows(IllegalArgumentException.class, ()->service.authenticate("", ""));
	}
	@Test
	public void testAuthenticateThrowsIllegalUserPwdNull() {
		assertThrows(IllegalArgumentException.class, ()->service.authenticate(null, null));
	}
}
