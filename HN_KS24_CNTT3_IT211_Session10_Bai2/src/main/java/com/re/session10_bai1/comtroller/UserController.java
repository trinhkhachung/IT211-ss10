package com.re.session10_bai1.comtroller;


import com.re.session10_bai1.model.dto.request.UserAccountDTO;
import com.re.session10_bai1.model.dto.response.ApiDataResponse;
import com.re.session10_bai1.model.entity.User;
import com.re.session10_bai1.model.entity.UserAccount;
import com.re.session10_bai1.service.UserAccountService;
import com.re.session10_bai1.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    private final UserAccountService userAccountService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<UserAccount>> createAccount(@Valid @RequestBody UserAccountDTO dto) {
        log.info("Nhận request tạo UserAccount cho userId={}, balance={}", dto.getUserId(), dto.getBalance());

        User user = userService.findById(dto.getUserId());

        if (user == null) {
            log.warn("Không thấy tài khoản User nào");
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "không tìm thấy tài khoản User nào",
                    null,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }

        UserAccount account = userAccountService.createUserAccount(user, dto.getBalance());
        log.info("Tạo tài khoản thành công: {}", account.getId());
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Tạo tài khoản thành công",
                account,
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}

