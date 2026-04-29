package org.threeten.p836bp.format;

import java.util.Locale;
import org.threeten.p836bp.DateTimeException;
import org.threeten.p836bp.Instant;
import org.threeten.p836bp.ZoneId;
import org.threeten.p836bp.ZoneOffset;
import org.threeten.p836bp.chrono.ChronoLocalDate;
import org.threeten.p836bp.chrono.Chronology;
import org.threeten.p836bp.chrono.IsoChronology;
import org.threeten.p836bp.jdk8.DefaultInterfaceTemporalAccessor;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.TemporalAccessor;
import org.threeten.p836bp.temporal.TemporalField;
import org.threeten.p836bp.temporal.TemporalQueries;
import org.threeten.p836bp.temporal.TemporalQuery;
import org.threeten.p836bp.temporal.ValueRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class DateTimePrintContext {
    private Locale locale;
    private int optional;
    private DecimalStyle symbols;
    private TemporalAccessor temporal;

    public DateTimePrintContext(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        this.temporal = adjust(temporalAccessor, dateTimeFormatter);
        this.locale = dateTimeFormatter.getLocale();
        this.symbols = dateTimeFormatter.getDecimalStyle();
    }

    public <R> R getValue(TemporalQuery<R> temporalQuery) {
        R r11 = (R) this.temporal.query(temporalQuery);
        if (r11 != null || this.optional != 0) {
            return r11;
        }
        throw new DateTimeException("Unable to extract value: " + this.temporal.getClass());
    }

    public void endOptional() {
        this.optional--;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public DecimalStyle getSymbols() {
        return this.symbols;
    }

    public TemporalAccessor getTemporal() {
        return this.temporal;
    }

    public void setDateTime(TemporalAccessor temporalAccessor) {
        Jdk8Methods.requireNonNull(temporalAccessor, "temporal");
        this.temporal = temporalAccessor;
    }

    public void setLocale(Locale locale) {
        Jdk8Methods.requireNonNull(locale, "locale");
        this.locale = locale;
    }

    public void startOptional() {
        this.optional++;
    }

    public String toString() {
        return this.temporal.toString();
    }

    private static TemporalAccessor adjust(final TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        final Chronology chronology;
        Chronology chronology2 = dateTimeFormatter.getChronology();
        ZoneId zone = dateTimeFormatter.getZone();
        if (chronology2 == null && zone == null) {
            return temporalAccessor;
        }
        Chronology chronology3 = (Chronology) temporalAccessor.query(TemporalQueries.chronology());
        final ZoneId zoneId = (ZoneId) temporalAccessor.query(TemporalQueries.zoneId());
        final ChronoLocalDate chronoLocalDateDate = null;
        if (Jdk8Methods.equals(chronology3, chronology2)) {
            chronology2 = null;
        }
        if (Jdk8Methods.equals(zoneId, zone)) {
            zone = null;
        }
        if (chronology2 == null && zone == null) {
            return temporalAccessor;
        }
        if (chronology2 != null) {
            chronology = chronology2;
        } else {
            chronology = chronology3;
        }
        if (zone != null) {
            zoneId = zone;
        }
        if (zone != null) {
            if (temporalAccessor.isSupported(ChronoField.INSTANT_SECONDS)) {
                if (chronology == null) {
                    chronology = IsoChronology.INSTANCE;
                }
                return chronology.zonedDateTime(Instant.from(temporalAccessor), zone);
            }
            ZoneId zoneIdNormalized = zone.normalized();
            ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.query(TemporalQueries.offset());
            if ((zoneIdNormalized instanceof ZoneOffset) && zoneOffset != null && !zoneIdNormalized.equals(zoneOffset)) {
                throw new DateTimeException("Invalid override zone for temporal: " + zone + " " + temporalAccessor);
            }
        }
        if (chronology2 != null) {
            if (temporalAccessor.isSupported(ChronoField.EPOCH_DAY)) {
                chronoLocalDateDate = chronology.date(temporalAccessor);
            } else if (chronology2 != IsoChronology.INSTANCE || chronology3 != null) {
                for (ChronoField chronoField : ChronoField.values()) {
                    if (chronoField.isDateBased() && temporalAccessor.isSupported(chronoField)) {
                        throw new DateTimeException("Invalid override chronology for temporal: " + chronology2 + " " + temporalAccessor);
                    }
                }
            }
        }
        return new DefaultInterfaceTemporalAccessor() { // from class: org.threeten.bp.format.DateTimePrintContext.1
            @Override // org.threeten.p836bp.temporal.TemporalAccessor
            public long getLong(TemporalField temporalField) {
                return (chronoLocalDateDate == null || !temporalField.isDateBased()) ? temporalAccessor.getLong(temporalField) : chronoLocalDateDate.getLong(temporalField);
            }

            @Override // org.threeten.p836bp.temporal.TemporalAccessor
            public boolean isSupported(TemporalField temporalField) {
                return (chronoLocalDateDate == null || !temporalField.isDateBased()) ? temporalAccessor.isSupported(temporalField) : chronoLocalDateDate.isSupported(temporalField);
            }

            @Override // org.threeten.p836bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p836bp.temporal.TemporalAccessor
            public ValueRange range(TemporalField temporalField) {
                return (chronoLocalDateDate == null || !temporalField.isDateBased()) ? temporalAccessor.range(temporalField) : chronoLocalDateDate.range(temporalField);
            }

            @Override // org.threeten.p836bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p836bp.temporal.TemporalAccessor
            public <R> R query(TemporalQuery<R> temporalQuery) {
                if (temporalQuery == TemporalQueries.chronology()) {
                    return (R) chronology;
                }
                if (temporalQuery == TemporalQueries.zoneId()) {
                    return (R) zoneId;
                }
                if (temporalQuery == TemporalQueries.precision()) {
                    return (R) temporalAccessor.query(temporalQuery);
                }
                return temporalQuery.queryFrom(this);
            }
        };
    }

    public Long getValue(TemporalField temporalField) {
        try {
            return Long.valueOf(this.temporal.getLong(temporalField));
        } catch (DateTimeException e11) {
            if (this.optional > 0) {
                return null;
            }
            throw e11;
        }
    }

    public DateTimePrintContext(TemporalAccessor temporalAccessor, Locale locale, DecimalStyle decimalStyle) {
        this.temporal = temporalAccessor;
        this.locale = locale;
        this.symbols = decimalStyle;
    }
}
