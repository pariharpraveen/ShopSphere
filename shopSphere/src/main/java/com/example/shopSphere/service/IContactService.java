package com.example.shopSphere.service;



import com.example.shopSphere.dto.ContactRequestDto;
import com.example.shopSphere.dto.ContactResponseDto;
import com.example.shopSphere.dto.ProductDto;

import java.util.List;

public interface IContactService {

    boolean saveContact(ContactRequestDto contactRequestDto);
    List<ContactResponseDto> getAllOpenMessages();

    void updateMessageStatus(Long contactId, String status);
}
