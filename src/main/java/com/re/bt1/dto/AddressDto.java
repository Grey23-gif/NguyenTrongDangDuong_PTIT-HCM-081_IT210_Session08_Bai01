package com.re.bt1.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    @NotBlank(message = "Tên người nhận không được để trống hoặc chỉ chứa khoảng trắng")
    private String receiverName;

    @NotBlank(message = "Địa chỉ chi tiết không được để trống hoặc chỉ chứa khoảng trắng")
    private String detailedAddress;

    // getters, setters...
}

//Annotation @NotNull chỉ kiểm tra xem trường dữ liệu có bị null hay không. Nó không kiểm tra nội dung bên trong.
//Khi người dùng nhập toàn khoảng trắng (space), chuỗi đó không phải là null nên bước kiểm tra này vẫn được coi là hợp lệ (passed), dẫn đến việc lưu địa chỉ "trắng" vào hệ thống.
