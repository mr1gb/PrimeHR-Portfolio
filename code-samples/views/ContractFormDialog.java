package com.example.demo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.TextField;

public class ContractFormDialog extends Dialog {
    private ResponsibilityPositionTypeService positionTypeService;
    private final ContractService contractService;
    private final EmploymentRelationService employmentRelationService;
    private final DepartmentEntityService departmentEntityService;
    private final SpecialtyService specialtyService;
    private ResponsibilityPositionService responsibilityPositionService;
    private final EmployeeAdvanceService advanceService;
    private final EmployeeEntity employee;
    private ContractEntity contract;
    private BorderAreaAllowanceService borderAllowanceService;
    private TextField tfContractNumber = new TextField("Αρ. Σύμβασης");

    private ComboBox<EmploymentRelationEntity> cbEmploymentRelation =
        new ComboBox<>("Εργ. Σχέση");

    private ComboBox<EducationCategory> cbEducationCategory =
        new ComboBox<>("Βαθμίδα Εκπαίδευσης");
    private ComboBox<InsuredCategory> cbInsuredCategory =
        new ComboBox<>();
    private ComboBox<DepartmentEntity> cbDepartment =
        new ComboBox<>("Επιλογή Υπηρεσίας");

    private ComboBox<SpecialtyEntity> cbSpecialtyEntity =
        new ComboBox<>("Ειδικότητες");

    private DatePicker dpStartDate = new DatePicker("Έναρξη");
    private DatePicker dpEndDate = new DatePicker("Λήξη");
