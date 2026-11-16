package academy.backend.market_pulse.refactoring.selfwork;

import academy.backend.market_pulse.refactoring.selfwork.enums.HoldingType;

/**
 * Задание для самостоятельной работы №2: один и тот же {@code switch} по типу повторяется в трёх
 * методах. Приёмы: Replace Conditional with Polymorphism (или enum с полями), Extract Class. Тесты
 * {@code InstrumentRulesTest} должны оставаться зелёными.
 */
public class InstrumentRulesV1 {

    public int lotSize(String type) {
        HoldingType holdingType = HoldingType.valueOf(type);
        return holdingType.getLotSize();
    }

    public int settlementDays(String type) {
        HoldingType holdingType = HoldingType.valueOf(type);
        return holdingType.getDays();
    }

    public String label(String type) {
        HoldingType holdingType = HoldingType.valueOf(type);
        return holdingType.getLabel();
    }
}
