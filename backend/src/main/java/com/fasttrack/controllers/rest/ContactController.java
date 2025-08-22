package com.fasttrack.controllers.rest;

import com.fasttrack.models.request.ContactRequest;
import com.fasttrack.services.ContactService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
@Tag(name = "ContactController")
public class ContactController {
    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<Void> contactUs(@RequestBody ContactRequest request){
        contactService.receiveContact(request);
        return ResponseEntity.noContent().build();
    }
}
