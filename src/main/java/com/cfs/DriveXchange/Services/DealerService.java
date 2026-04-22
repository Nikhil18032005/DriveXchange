package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.DealerDto;
import com.cfs.DriveXchange.Repository.DealerRepository;
import com.cfs.DriveXchange.entity.Dealer;
import com.cfs.DriveXchange.exception.DuplicateResourceException;
import com.cfs.DriveXchange.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DealerService {

    private final DealerRepository dealerRepository;

    @Transactional
    public DealerDto create(DealerDto dto) {

        if (dealerRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Dealer", "email", dto.getEmail());
        }

        if (dealerRepository.existsByPhone(dto.getPhone())) {
            throw new DuplicateResourceException("Dealer", "phone", dto.getPhone());
        }

        Dealer dealer = new Dealer();
        dealer.setDealerName(dto.getDealerName());
        dealer.setAddress(dto.getAddress());
        dealer.setEmail(dto.getEmail());
        dealer.setPhone(dto.getPhone());
        dealer.setRating(dto.getRating());

        Dealer saved = dealerRepository.save(dealer);

        DealerDto response = new DealerDto();
        response.setDealerId(saved.getId());
        response.setDealerName(saved.getDealerName());
        response.setAddress(saved.getAddress());
        response.setEmail(saved.getEmail());
        response.setPhone(saved.getPhone());
        response.setRating(saved.getRating());

        return response;
    }

    public DealerDto getById(Long dealerId) {

        Dealer dealer = dealerRepository.findById(dealerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Dealer", "id", dealerId));

        DealerDto dto = new DealerDto();
        dto.setDealerId(dealer.getId());
        dto.setDealerName(dealer.getDealerName());
        dto.setAddress(dealer.getAddress());
        dto.setEmail(dealer.getEmail());
        dto.setPhone(dealer.getPhone());
        dto.setRating(dealer.getRating());

        return dto;
    }
}