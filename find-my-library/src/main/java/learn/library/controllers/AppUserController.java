package learn.library.controllers;


import learn.library.domain.AppUserService;
import learn.library.models.AppUser;
import learn.library.models.Checkout;
import learn.library.models.Library;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/appuser")
public class AppUserController {

    private final AppUserService appUserService;

    public AppUserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @GetMapping("/{appUserId}")
    public ResponseEntity<AppUser> findByAppUser(@PathVariable String appUserId){
        AppUser appUser = appUserService.findByAppUser(appUserId);
        if(appUser == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(appUser);
    }


}


