package learn.library.controllers;

import learn.library.domain.AppUserService;
import learn.library.models.AppUser;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AppUserControllerTest {

    @Mock
    private AppUserService appUserService;

    @InjectMocks
    private AppUserController appUserController;

    @Test
    void shouldFindById() {
        String appUserId = "user123";
        AppUser mockUser = new AppUser();
        mockUser.setAppUserId(appUserId);
        mockUser.setEmail("test@example.com");

        when(appUserService.findByAppUser(appUserId)).thenReturn(mockUser);

        ResponseEntity<AppUser> response = appUserController.findByAppUser(appUserId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockUser, response.getBody());
    }

    @Test
    void shouldNotFindById() {
        String appUserId = "nonexistent";
        when(appUserService.findByAppUser(appUserId)).thenReturn(null);

        ResponseEntity<AppUser> response = appUserController.findByAppUser(appUserId);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(null, response.getBody());
    }
}