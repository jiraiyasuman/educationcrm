package com.user_service.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.user_service.dto.UserLoginResponse;
import com.user_service.endpoint.CustomerEndpoint;
import com.user_service.service.UserService;
@RequestMapping("/api/v1/user-service/internal")
@RestController
@PreAuthorize("hasRole('SERVICE_ADMIN')")
public class CustomerController implements CustomerEndpoint{
	private final UserService userService;
	/**
	 * @param userService
	 */
	@Autowired
	public CustomerController(UserService userService) {
		super();
		this.userService = userService;
	}
	@Override
	@GetMapping
	public ResponseEntity<Page<UserLoginResponse>> list(int page, int size) throws Exception {
		// TODO Auto-generated method stub
		if (page < 0 || size < 1 || size > 100) 
			return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(userService.getUsersByPagination(PageRequest.of(page,size,Sort.by("id"))));
	}

	@Override
	@GetMapping("/details")
	public ResponseEntity<UserLoginResponse> details(String email) throws Exception {
		// TODO Auto-generated method stub
		return ResponseEntity.ok(userService.getUserByEmail(email));
	}

	@PatchMapping("/ban-status")
    public ResponseEntity<UserLoginResponse> ban(@RequestParam String email,
            @RequestParam boolean banned) {
        return ResponseEntity.ok(userService.updateUserBanStatus(email,banned));
    }

}
