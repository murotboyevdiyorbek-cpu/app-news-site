package dasturlash.uz.appnewssite.controller;

import dasturlash.uz.appnewssite.dto.ApiResponse;
import dasturlash.uz.appnewssite.dto.RoleDTO;
import dasturlash.uz.appnewssite.service.LavozimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/lavozim")
public class RoleController {

    private final LavozimService lavozimService;

    @PostMapping
    @PreAuthorize(value = "hasAuthority(T(dasturlash.uz.appnewssite.enumtype.Permission).CREATE_ROLE)")
    public HttpEntity<?> createRole(@Valid @RequestBody RoleDTO roleDto) {
        ApiResponse apiResponse = lavozimService.addUser(roleDto);
        return ResponseEntity.status(apiResponse.isSuccess() ? 200 : 409).body(apiResponse);
    }

    @PutMapping ("/{id}")
    @PreAuthorize(value = "hasAuthority('EDIT_LAVOZIM')")
    public HttpEntity<?> editLavozim(@PathVariable Long id,
            @Valid @RequestBody RoleDTO roleDto) {
        ApiResponse apiResponse = lavozimService.editLavozim(id, roleDto);
        return ResponseEntity.status(apiResponse.isSuccess() ? 200 : 409).body(apiResponse);
    }

}
