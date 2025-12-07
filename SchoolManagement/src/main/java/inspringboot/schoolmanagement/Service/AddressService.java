package inspringboot.schoolmanagement.Service;

import inspringboot.schoolmanagement.ApiResponse.ApiException;
import inspringboot.schoolmanagement.DTO.AddressDTO;
import inspringboot.schoolmanagement.Model.Address;
import inspringboot.schoolmanagement.Model.Teacher;
import inspringboot.schoolmanagement.Repository.AddressRepository;
import inspringboot.schoolmanagement.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public void addAddress(Integer teacherId, AddressDTO addressDTO) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if (teacher == null) {
            throw new ApiException("teacher not found");
        }

        Address address = new Address();
        address.setId(teacherId);
        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());
        address.setTeacher(teacher);

        addressRepository.save(address);
    }

    public void updateAddress(Integer teacherId, AddressDTO addressDTO) {
        Address oldAddress = addressRepository.findAddressById(teacherId);

        if (oldAddress == null) {
            throw new ApiException("address not found");
        }

        oldAddress.setArea(addressDTO.getArea());
        oldAddress.setStreet(addressDTO.getStreet());
        oldAddress.setBuildingNumber(addressDTO.getBuildingNumber());

        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer teacherId) {
        Address address = addressRepository.findAddressById(teacherId);

        if (address == null) {
            throw new ApiException("address not found");
        }

        addressRepository.delete(address);
    }
}

