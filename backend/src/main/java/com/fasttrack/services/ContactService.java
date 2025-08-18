package com.fasttrack.services;

import com.fasttrack.models.request.ContactRequest;

public interface ContactService {
    void receiveContact(ContactRequest request);
}
