package com.re.bt1.controller;

import com.re.bt1.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {
        // Logic lưu database ở đây...
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}

// Nếu không có @Valid, Spring Boot sẽ không kích hoạt trình kiểm tra Bean Validation cho đối tượng đó.