package dasturlash.uz.appnewssite.service;

import dasturlash.uz.appnewssite.dto.ApiResponse;
import dasturlash.uz.appnewssite.dto.RoleDTO;
import dasturlash.uz.appnewssite.entity.RoleEntity;
import dasturlash.uz.appnewssite.repository.RoleRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LavozimService {

    private final RoleRepository roleRepository;


    public ApiResponse addUser(@Valid RoleDTO roleDto) {
        Optional<RoleEntity> byName = roleRepository.findByName(roleDto.name());
        if (byName.isPresent()) {
            return new ApiResponse("Bunday lavozim mavjut",false);
        }
        RoleEntity lavozim = new RoleEntity();
        lavozim.setName(roleDto.name());
        lavozim.setPermissionList(roleDto.permissionList());
        lavozim.setDescription(roleDto.description());
        roleRepository.save(lavozim);
        return new ApiResponse("Saved",true);
    }

    public ApiResponse editLavozim(Long id, @Valid RoleDTO roleDto) {


        return new ApiResponse("",true);
    }
}
