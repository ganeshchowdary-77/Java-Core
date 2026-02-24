package org.assignment.phones.dao;

import org.assignment.phones.entity.Phone;

import java.util.List;

public interface PhoneDAO {
    void addPhone(Phone p);
    void deleteById(Integer id);
    void updateById(Integer id, Phone p);
    List<Phone> findAll();
    Phone findById(Integer id);
    boolean existsById(Integer id);
    List<Phone> sortByCostAsc();
    List<Phone> sortByCostDesc();
    List<Phone> sortByDateOfReleaseDesc();
    List<Phone> findByBrand(String brand);
    List<Phone> findByNameContaining(String keyWord);
}
