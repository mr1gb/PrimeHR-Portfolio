package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContractService {

    private final PayRollParametersService parametersService;
    private final ContractRepository contractRepository;
    private final EmployeeRepository employeeRepository;

    public List<ContractEntity> findActive() {

        Long companyId = parametersService.getCompany().getId();

        return contractRepository
                .findByCompany_idAndActiveTrue(companyId);
    }

    public List<ContractEntity> findByCompanyIdAndEmployeeId(
            Long employeeId) {

        Long companyId = parametersService.getCompany().getId();

        return contractRepository
                .findByCompany_IdAndEmployee_Id(
                        companyId,
                        employeeId
                );
    }

    public ContractEntity save(ContractEntity contract) {

        CompanyEntity company = parametersService.getCompany();

        // Validate employee ownership.
        if (contract.getEmployee() == null ||
                contract.getEmployee().getId() == null ||
                !employeeRepository.existsByCompany_IdAndId(
                        company.getId(),
                        contract.getEmployee().getId()
                )) {

            throw new IllegalArgumentException(
                    "Ο εργαζόμενος δεν ανήκει στην εταιρεία"
            );
        }

        // Validate contract ownership when updating.
        if (contract.getId() != null) {

            if (!contractRepository.existsByIdAndCompany_Id(
                    contract.getId(),
                    company.getId()
            )) {

                throw new IllegalArgumentException(
                        "Η σύμβαση δεν ανήκει στην εταιρεία"
                );
            }
        }

        contract.setCompany(company);

        return contractRepository.save(contract);
    }

    public Optional<ContractEntity> findByActiveContract(
            EmployeeEntity employee) {

        Long companyId = parametersService.getCompany().getId();

        return contractRepository
                .findFirstByEmployeeAndSpecialtyAndActiveTrue(
                        employee,
                        companyId
                );
    }

    public Optional<ContractEntity> findByCompanyIdEmployeeIdAndActive(
            Long employeeId) {

        Long companyId = parametersService.getCompany().getId();

        return contractRepository
                .findFirstByCompany_IdAndEmployee_IdAndActiveTrue(
                        companyId,
                        employeeId
                );
    }

    public ContractEntity findIdAndCompanyId(Long id) {

        Long companyId = parametersService.getCompany().getId();

        return contractRepository
                .findByIdAndCompany_Id(id, companyId)
                .orElseThrow(() -> new RuntimeException(
                        "Δεν βρέθηκε η σύμβαση στην τρέχουσα εταιρεία."
                ));
    }

    public boolean checkContactStatus(Long employeeId) {

        Long companyId = parametersService.getCompany().getId();

        return contractRepository
                .existsByCompany_IdAndActiveContract(
                        employeeId,
                        companyId
                );
    }

    public boolean existsOtherActiveContract(
            Long employeeId,
            Long contractId) {

        Long companyId = parametersService.getCompany().getId();

        return contractRepository
                .existsByEmployee_IdAndCompany_IdAndActiveTrueAndIdNot(
                        employeeId,
                        companyId,
                        contractId
                );
    }
}
