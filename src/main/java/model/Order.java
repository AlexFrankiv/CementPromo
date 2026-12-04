package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Order(LocalDateTime orderTime, String company, BigDecimal quantityKg) {
}
