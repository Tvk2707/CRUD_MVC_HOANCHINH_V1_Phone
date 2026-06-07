package Service;

import Repository.PhoneRepository;
import entity.phone;

import java.util.List;

public class PhoneService {
    private PhoneRepository PhoneRepository= new PhoneRepository();

    public List<phone> getPhone() {
        return PhoneRepository.getPhone();
    }

    public void InsertPhone(phone phones) {
        PhoneRepository.InsertPhone(phones);
    }

    public phone getFindById(Long id) {
      return   PhoneRepository.getFindById(id);
    }

    public void updatePhone(phone phones) {
        PhoneRepository.updatePhone(phones);
    }

    public void deletePhone(Long id) {
        PhoneRepository.deletePhone(id);
    }
}
