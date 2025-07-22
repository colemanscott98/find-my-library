package learn.library.controllers;

import learn.library.domain.DonationService;
import learn.library.domain.Result;
import learn.library.models.Donation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin()
@RequestMapping("/api/donation")
public class DonationController {

    private DonationService donationService;


    public DonationController(DonationService donationService) {
        this.donationService = donationService;
    }

    @GetMapping("/{donationId}")
    public ResponseEntity<Donation> findById(@PathVariable String donationId){
        Donation donation = donationService.findById(donationId);
        if(donation == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(donation);
    }

    @GetMapping("/user/{userId}")
    public List<Donation> findByAppUserId(@PathVariable String userId){
        return donationService.findByAppUserId(userId);
    }

    @GetMapping("/library/{userId}")
    public List<Donation> findByLibraryId(@PathVariable String libraryId){
        return donationService.findByLibraryId(libraryId);
    }

    @GetMapping("/book/{isbn}")
    public List<Donation> findByIsbn(@PathVariable String isbn){
        return donationService.findByIsbn(isbn);
    }

    @PostMapping
    public ResponseEntity<Object> add(@RequestBody Donation donation){
        Result<Donation> result = donationService.add(donation);
        if(result.isSuccess()){
            return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
        }
        else{
            return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{donationId}")
    public ResponseEntity<Object> update(@PathVariable String donationId, @RequestBody Donation donation) {
        if(!donation.getDonationId().equals(donationId)) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        Result<Donation> result = donationService.update(donation);
        if(result.isSuccess()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else{
            return new ResponseEntity<>(result.getMessages(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{donationId}")
    public ResponseEntity<Void> delete(@PathVariable String donationId){
        if(donationService.deleteById(donationId)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
