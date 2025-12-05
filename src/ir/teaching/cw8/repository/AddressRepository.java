package ir.teaching.cw8.repository;

import ir.teaching.cw8.domain.Address;

public interface AddressRepository {

    void save(Address address);

    Address findById(Integer id);

}
