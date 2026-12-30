package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ContractRepository
        extends JpaRepository<ContractEntity, Long> {

    Optional<ContractEntity> findByIdAndCompany_Id(
            Long id,
            Long companyId
    );

    @EntityGraph(attributePaths = {
            "employee",
            "employmentRelation",
            "department",
            "specialty",
            "educationCategory",
            "insuredCategory"
    })
    List<ContractEntity> findByCompany_idAndActiveTrue(
            Long companyId
    );

    @EntityGraph(attributePaths = {
            "company",
            "employee",
            "department",
            "specialty",
            "employmentRelation",
            "educationCategory"
    })
    List<ContractEntity> findByCompany_IdAndEmployee_Id(
            Long companyId,
            Long employeeId
    );

    @EntityGraph(attributePaths = {
            "company",
            "employee",
            "department",
            "specialty",
            "employmentRelation",
            "educationCategory"
    })
    Optional<ContractEntity>
            findFirstByCompany_IdAndEmployee_IdAndActiveTrue(
                    Long companyId,
                    Long employeeId
            );

    @Query("""
            select c
            from ContractEntity c
            join fetch c.employmentRelation
            join fetch c.specialty
            where c.employee = :employee
              and c.company.id = :companyId
              and c.active = true
            """)
    Optional<ContractEntity>
            findFirstByEmployeeAndSpecialtyAndActiveTrue(
                    @Param("employee") EmployeeEntity employee,
                    @Param("companyId") Long companyId
            );

    @Query("""
            select count(c) > 0
            from ContractEntity c
            where c.employee.id = :employeeId
              and c.company.id = :companyId
              and c.active = true
            """)
    boolean existsByCompany_IdAndActiveContract(
            @Param("employeeId") Long employeeId,
            @Param("companyId") Long companyId
    );

    boolean existsByEmployee_IdAndCompany_IdAndActiveTrueAndIdNot(
            Long employeeId,
            Long companyId,
            Long contractId
    );

    boolean existsByIdAndCompany_Id(
            Long id,
            Long companyId
    );
}
