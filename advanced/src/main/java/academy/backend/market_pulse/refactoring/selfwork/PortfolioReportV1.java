package academy.backend.market_pulse.refactoring.selfwork;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Задание для самостоятельной работы №1: длинный метод. Приёмы: Extract Method, Replace Temp with
 * Query, Extract Variable. Поведение (текст отчёта) менять нельзя — тесты {@code PortfolioReportTest}
 * должны оставаться зелёными после каждого шага.
 */
public class PortfolioReportV1 {

    public String render(List<Holding> holdings) {
        StringBuilder builder = new StringBuilder("Портфель\n--------\n");
        if (holdings.isEmpty()) {
            return builder.append("Пусто\n").toString();
        }

        processHoldings(holdings, builder);
        appendSummary(holdings, builder);
        return builder.toString();
    }

    private void processHoldings(List<Holding> holdings, StringBuilder builder) {
        for (Holding holding : holdings) {
            builder.append(holding.ticker()).append(": ")
                    .append(holding.quantity()).append(" шт., ")
                    .append(formatPnl(positionPnl(holding))).append("\n");
        }
    }

    private void appendSummary(List<Holding> holdings, StringBuilder builder) {
        BigDecimal totalCost = BigDecimal.ZERO;
        BigDecimal totalValue = BigDecimal.ZERO;
        Holding best = holdings.get(0);
        Holding worst = holdings.get(0);

        for (Holding holding : holdings) {
            totalCost = totalCost.add(positionCost(holding));
            totalValue = totalValue.add(positionValue(holding));

            BigDecimal pnl = positionPnl(holding);
            if (pnl.compareTo(positionPnl(best)) > 0) {
                best = holding;
            }
            if (pnl.compareTo(positionPnl(worst)) < 0) {
                worst = holding;
            }
        }

        BigDecimal totalPnl = totalValue.subtract(totalCost);
        builder.append("Итого: ").append(formatMoney(totalValue))
                .append(" (").append(formatPnl(totalPnl)).append(")\n");
        builder.append("Лучшая: ").append(best.ticker()).append("\n");
        builder.append("Худшая: ").append(worst.ticker()).append("\n");
    }

    private BigDecimal positionCost(Holding holding) {
        return holding.buyPrice().multiply(BigDecimal.valueOf(holding.quantity()));
    }

    private BigDecimal positionValue(Holding holding) {
        return holding.currentPrice().multiply(BigDecimal.valueOf(holding.quantity()));
    }

    private BigDecimal positionPnl(Holding holding) {
        return positionValue(holding).subtract(positionCost(holding));
    }

    private String formatPnl(BigDecimal pnl) {
        String sign = pnl.signum() > 0 ? "+" : "";
        return sign + formatMoney(pnl);
    }

    private String formatMoney(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}
