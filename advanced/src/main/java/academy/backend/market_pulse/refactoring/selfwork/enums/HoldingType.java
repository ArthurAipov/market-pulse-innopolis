package academy.backend.market_pulse.refactoring.selfwork.enums;

public enum HoldingType {
    STOCK("Акция", 10, 2),
    BOND("Облигация", 1, 1),
    ETF("Фонд", 1, 2);

    private final String label;
    private final int lotSize;
    private final int days;
    HoldingType(String label, int lotSize, int days) {
        this.label = label;
        this.lotSize = lotSize;
        this.days = days;
    }

    public String getLabel() {
        return label;
    }

    public int getLotSize() {
        return lotSize;
    }

    public int getDays() {
        return days;
    }
}
