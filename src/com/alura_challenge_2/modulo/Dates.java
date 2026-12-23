package com.alura_challenge_2.modulo;

import com.google.gson.annotations.SerializedName;

import java.math.BigDecimal;
import java.util.Map;

public record Dates(
        String result,
        @SerializedName("error-type") String errorType,
        @SerializedName("time_last_update_utc") String lastUpdate,
        @SerializedName("conversion_rate") BigDecimal rate,
        @SerializedName("conversion_rates") Map<String, BigDecimal> rates) {
}
