package org.example.internshipModel;

public enum InternshipField {
    TECHNOLOGY("Technology"),
    ACCOUNTING("Accounting"),
    BANKING_AND_FINANCE("Banking and Finance"),
    ENGINEERING("Engineering"),
    HEALTHCARE("Healthcare"),
    EDUCATION("Education"),
    LAW("Law"),
    MARKETING_AND_ADVERTISING("Marketing and Advertising"),
    MEDIA_AND_COMMUNICATIONS("Media and Communications"),
    ARTS_AND_DESIGN("Arts and Design"),
    AGRICULTURE("Agriculture"),
    ENERGY_AND_UTILITIES("Energy and Utilities"),
    CONSTRUCTION_AND_REAL_ESTATE("Construction and Real Estate"),
    MANUFACTURING("Manufacturing"),
    LOGISTICS_AND_SUPPLY_CHAIN("Logistics and Supply Chain"),
    HOSPITALITY_AND_TOURISM("Hospitality and Tourism"),
    HUMAN_RESOURCES("Human Resources"),
    GOVERNMENT_AND_PUBLIC_SERVICE("Government and Public Service"),
    NON_PROFIT("Non-Profit"),
    OTHER("Other");

    private final String label;

    InternshipField(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}