package learn.library.controllers;

import learn.library.domain.CheckoutService;
import learn.library.domain.Result;
import learn.library.models.Checkout;
import learn.library.models.LibraryBook;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@RestController
@CrossOrigin()
@RequestMapping("/api/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @GetMapping("/{checkoutId}")
    public ResponseEntity<Checkout> findById(@PathVariable String checkoutId){
        Checkout checkout = checkoutService.findById(checkoutId);
        if(checkout == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(checkout);
    }

    @GetMapping("/user/{userId}")
    public List<Checkout> findByAppUserId(@PathVariable String userId){
        return checkoutService.findByAppUserId(userId);
    }

    @GetMapping("/library-book/{libraryBookId}")
    public List<Checkout> findByLibraryBookId(@PathVariable String libraryBookId){
        return checkoutService.findByLibraryBookId(libraryBookId);
    }

    @PostMapping
    public ResponseEntity<Object> add(@RequestBody Checkout checkout){
        Result<Checkout> result = checkoutService.add(checkout);
        if(result.isSuccess()){
            return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
        }
        return ErrorResponse.build(result);
    }

    @PostMapping("library-book/{libraryBook}/{appUserId}")
    public ResponseEntity<Object> addByLibraryBook(@PathVariable LibraryBook libraryBook, @PathVariable String appUserId){
        Checkout checkout = new Checkout();
        checkout.setCheckoutDate(LocalDate.now());
        checkout.setLibraryBook(libraryBook);
        checkout.setAppUserId(appUserId);
        Result<Checkout> result = checkoutService.add(checkout);
        if(result.isSuccess()){
            return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
        }
        return ErrorResponse.build(result);
    }

    @PutMapping("/{checkoutId}")
    public ResponseEntity<Object> update(@PathVariable String checkoutId, @RequestBody Checkout checkout){
        if(!checkout.getCheckoutId().equals(checkoutId)){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        Result<Checkout> result = checkoutService.update(checkout);
        if(result.isSuccess()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ErrorResponse.build(result);
    }

    @DeleteMapping("/{checkoutId}")
    public ResponseEntity<Void> delete(@PathVariable String checkoutId){
        if(checkoutService.deleteById(checkoutId)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}