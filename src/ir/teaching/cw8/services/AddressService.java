package ir.teaching.cw8.services;

import ir.teaching.cw8.domain.Address;
import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.repository.AddressRepository;

public class AddressService {
    private AddressRepository addRepo;

    public AddressService(AddressRepository addRepo) {
        this.addRepo = addRepo;
    }

    public void addNewAddress(String city, String postalCode, String neighborhood , User user){
        Address add = new Address(city, postalCode, neighborhood, user);
        addRepo.save(add);

    }
    public Address findAddressById(Integer id){
        return addRepo.findById(id);
    }
}
