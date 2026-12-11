package com.eventplatform.service.impl;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.eventplatform.util.JwtService;
import com.eventplatform.dto.response.LoginResponse;
import com.eventplatform.dto.response.OrganizationResponse;
import com.eventplatform.entity.Organization;
import com.eventplatform.exception.EmailAlreadyExistsException;
import com.eventplatform.exception.InvalidCredentialsException;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.OrganizationRepository;
import com.eventplatform.dto.request.LoginRequest;
import com.eventplatform.dto.request.OrganizationRegisterRequest;

import com.eventplatform.service.OrganizationService;

@Service
public class OrganizationServiceImpl implements OrganizationService {
	private final OrganizationRepository organizationRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public OrganizationServiceImpl(OrganizationRepository organizationRepository, PasswordEncoder passwordEncoder,
			JwtService jwtService) {

		this.organizationRepository = organizationRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	@Override
	public OrganizationResponse registerOrganization(OrganizationRegisterRequest request) {
		String email = request.getEmail().trim().toLowerCase(Locale.ROOT);
		if (organizationRepository.existsByEmail(email)) {
			throw new EmailAlreadyExistsException("An organization with this email already exists.");
		}
		Organization organization = new Organization();

		organization.setOrganizationName(request.getOrganizationName().trim());
		organization.setEmail(email);
		organization.setPhone(request.getPhone().trim());

		organization.setPasswordHash(passwordEncoder.encode(request.getPassword()));

		organization.setLogoUrl(request.getLogoUrl());
		organization.setDescription(request.getDescription());

		Organization savedOrganization = organizationRepository.save(organization);
		return mapToResponse(savedOrganization);
	}

	@Override
	public OrganizationResponse getOrganizationById(Long id) {
		Organization organization = organizationRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Organization not found with id: " + id));

		return mapToResponse(organization);
	}

	private OrganizationResponse mapToResponse(Organization organization) {

		return new OrganizationResponse(organization.getId(), organization.getOrganizationName(),
				organization.getEmail(), organization.getPhone(), organization.getLogoUrl(),
				organization.getDescription(), organization.getCreatedAt());
	}

	@Override
	public LoginResponse loginOrganization(LoginRequest request) {

		String email = request.getEmail().trim().toLowerCase(Locale.ROOT);

		Organization organization = organizationRepository.findByEmail(email)
				.orElseThrow(() -> new InvalidCredentialsException("Invalid email or password."));

		boolean passwordMatches = passwordEncoder.matches(request.getPassword(), organization.getPasswordHash());

		if (!passwordMatches) {
			throw new InvalidCredentialsException("Invalid email or password.");
		}

		String token = jwtService.generateToken(organization);

		return new LoginResponse(token, "Bearer", organization.getId(), organization.getOrganizationName(),
				organization.getEmail());
	}

}
