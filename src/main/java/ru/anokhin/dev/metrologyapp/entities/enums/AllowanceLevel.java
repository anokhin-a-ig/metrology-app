package ru.anokhin.dev.metrologyapp.entities.enums;

public enum AllowanceLevel {
    ELECTRICITY_220, // электро до 220В
    ELECTRICITY_1000, // электро до 1000В
    ELECTRICITY_10KV, // электро до 10кВ
    FIRE_SAVE, // пожарная
    GENERAL_SAFETY, // общая техника безопасности
    CALIBRATION,    // допуск на калибровку
    VERIFICATION,   // допуск на поверку
    ATTESTATION     // допуск на аттестацию
}
