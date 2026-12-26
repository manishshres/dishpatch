package dev.manish.dishpatch.platform.domain;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Which orders a fee report covers (KAN-235, KAN-236). The days are each location's own.
 *
 * @param from the first day
 * @param to the last day
 * @param tenantId only this restaurant, or {@code null}
 * @param locationId only this location, or {@code null}
 */
public record FeeReportFilter(LocalDate from, LocalDate to, UUID tenantId, UUID locationId) {}
