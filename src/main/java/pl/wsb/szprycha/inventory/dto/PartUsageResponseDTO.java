package pl.wsb.szprycha.inventory.dto;

import pl.wsb.szprycha.inventory.repository.PartUsage;

/** Jeden wiersz raportu zużycia części w takiej postaci, w jakiej widzi go klient API. */
public class PartUsageResponseDTO {

    private final String partName;
    private final long orders;
    private final Long pieces;

    public PartUsageResponseDTO(String partName, long orders, Long pieces) {
        this.partName = partName;
        this.orders = orders;
        this.pieces = pieces;
    }

    // mapowanie projekcja → DTO w jednym miejscu
    public static PartUsageResponseDTO from(PartUsage usage) {
        return new PartUsageResponseDTO(usage.getPartName(), usage.getOrders(), usage.getPieces());
    }

    public String getPartName() {
        return partName;
    }

    public long getOrders() {
        return orders;
    }

    public Long getPieces() {
        return pieces;
    }
}
