package inspringboot.schoolmanagement.Controller;

import inspringboot.schoolmanagement.DTO.AddressDTO;
import inspringboot.schoolmanagement.Service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/address")
public class AddressController {

    private final AddressService addressService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAddresses() {
        return ResponseEntity.status(200).body(addressService.getAllAddresses());
    }

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addAddress(@PathVariable Integer teacherId, @RequestBody AddressDTO addressDTO) {
        addressService.addAddress(teacherId, addressDTO);
        return ResponseEntity.status(200).body("address added");
    }

    @PutMapping("/update/{teacherId}")
    public ResponseEntity<?> updateAddress(@PathVariable Integer teacherId, @RequestBody AddressDTO addressDTO) {
        addressService.updateAddress(teacherId, addressDTO);
        return ResponseEntity.status(200).body("address updated");
    }

    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer teacherId) {
        addressService.deleteAddress(teacherId);
        return ResponseEntity.status(200).body("address deleted");
    }
}
