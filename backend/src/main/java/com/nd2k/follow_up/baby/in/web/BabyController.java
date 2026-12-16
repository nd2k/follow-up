package com.nd2k.follow_up.baby.in.web;

import com.nd2k.follow_up.baby.core.port.in.CreateBabyUseCase;
import com.nd2k.follow_up.baby.core.port.in.ListBabiesUseCase;
import com.nd2k.follow_up.baby.in.web.dto.BabyResponse;
import com.nd2k.follow_up.baby.in.web.dto.CreateBabyRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/babies")
public class BabyController {

    private final ListBabiesUseCase listBabiesUseCase;
    private final CreateBabyUseCase createBabyUseCase;

    public BabyController(ListBabiesUseCase listBabiesUseCase, CreateBabyUseCase createBabyUseCase) {
        this.listBabiesUseCase = listBabiesUseCase;
        this.createBabyUseCase = createBabyUseCase;
    }

    private Long currentUserId(Authentication authentication) {
        return Long.parseLong(authentication.getName());
    }

    @GetMapping
    public List<BabyResponse> listBabies(Authentication authentication) {
        Long userId = currentUserId(authentication);
        return listBabiesUseCase.listForUser(userId).stream()
                .map(BabyResponse::from)
                .toList();
    }

    @PostMapping
    public ResponseEntity<BabyResponse> createBaby(@Valid @RequestBody CreateBabyRequest request, 
                                                   Authentication authentication) {
        Long userId = currentUserId(authentication);
        // For now, pass 0 as size - this could be enhanced later
        var baby = createBabyUseCase.create(request.name(), request.birthDate(), userId, 0);
        return ResponseEntity.status(HttpStatus.CREATED).body(BabyResponse.from(baby));
    }
}
