package com.j2ee.carbooking.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "otpTokens")
public class OtpToken {

    @Id
    private String id;

    private String email;

    private String token; // 6 số cho OTP đăng ký, UUID cho reset password

    private String type;
// "REGISTER" — xác minh OTP khi đăng ký
// "RESET"    — link reset mật khẩu

    private LocalDateTime expiredAt; // OTP: 5 phút, Reset: 15 phút

    private Boolean used = false; // đã dùng rồi thì không dùng lại được

    // Explicit getters/setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public LocalDateTime getExpiredAt() { return expiredAt; }
    public void setExpiredAt(LocalDateTime expiredAt) { this.expiredAt = expiredAt; }

    public Boolean getUsed() { return used; }
    public void setUsed(boolean used) { this.used = used; }
}

