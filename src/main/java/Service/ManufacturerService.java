package Service;

import Repository.ManufacturerRepository;
import entity.manufacturer;

import java.util.List;

public class ManufacturerService {
    private ManufacturerRepository repository = new ManufacturerRepository();
    public List<manufacturer> getManufacturers() {
       return repository.getManufacturers();
    }

    public manufacturer getFindByID(Long manafacturerId) {
        return  repository.getFindById(manafacturerId);
    }
}
