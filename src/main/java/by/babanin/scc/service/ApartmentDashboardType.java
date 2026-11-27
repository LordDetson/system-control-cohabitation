package by.babanin.scc.service;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Getter
public enum ApartmentDashboardType {
    NORMAL("Apartments Dashboard", false, "You aren't settled yet"),
    MANAGED("Managed Apartments Dashboard", true, "No Managed Apartments Available");

    String title;
    boolean editApartments;
    String emptyApartmentsMessage;

    ApartmentDashboardType(
            String title,
            boolean editApartments,
            String emptyApartmentsMessage
    ) {
        this.title = title;
        this.editApartments = editApartments;
        this.emptyApartmentsMessage = emptyApartmentsMessage;
    }
}
