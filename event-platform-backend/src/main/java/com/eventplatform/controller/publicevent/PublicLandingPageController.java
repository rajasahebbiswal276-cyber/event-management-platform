
package com.eventplatform.controller.publicevent;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.response.LandingPageResponse;
import com.eventplatform.service.LandingPageService;

@RestController
@RequestMapping("/api/public/events")
public class PublicLandingPageController {

	private final LandingPageService landingPageService;

	public PublicLandingPageController(LandingPageService landingPageService) {
		this.landingPageService = landingPageService;
	}

	// Get public event landing page using event slug
	@GetMapping("/{slug}/landing-page")
	public ResponseEntity<LandingPageResponse> getPublicLandingPage(@PathVariable String slug) {

		return ResponseEntity.ok(landingPageService.getPublicLandingPage(slug));
	}
}
