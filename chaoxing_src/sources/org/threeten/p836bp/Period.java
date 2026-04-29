package org.threeten.p836bp;

import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.threeten.p836bp.chrono.ChronoLocalDate;
import org.threeten.p836bp.chrono.ChronoPeriod;
import org.threeten.p836bp.chrono.Chronology;
import org.threeten.p836bp.chrono.IsoChronology;
import org.threeten.p836bp.format.DateTimeParseException;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoUnit;
import org.threeten.p836bp.temporal.Temporal;
import org.threeten.p836bp.temporal.TemporalAmount;
import org.threeten.p836bp.temporal.TemporalUnit;
import org.threeten.p836bp.temporal.UnsupportedTemporalTypeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class Period extends ChronoPeriod implements Serializable {
    private static final long serialVersionUID = -8290556941213247973L;
    private final int days;
    private final int months;
    private final int years;
    public static final Period ZERO = new Period(0, 0, 0);
    private static final Pattern PATTERN = Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);

    public static Period ofDays(int i11) {
        return create(0, 0, i11);
    }

    public static Period ofMonths(int i11) {
        return create(0, i11, 0);
    }

    public static Period ofWeeks(int i11) {
        return create(0, 0, Jdk8Methods.safeMultiply(i11, 7));
    }

    public static Period ofYears(int i11) {
        return create(i11, 0, 0);
    }

    private static int parseNumber(CharSequence charSequence, String str, int i11) {
        if (str == null) {
            return 0;
        }
        try {
            return Jdk8Methods.safeMultiply(Integer.parseInt(str), i11);
        } catch (ArithmeticException e11) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0).initCause(e11));
        }
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Period) {
            Period period = (Period) obj;
            if (this.years == period.years && this.months == period.months && this.days == period.days) {
                return true;
            }
        }
        return false;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod, org.threeten.p836bp.temporal.TemporalAmount
    public List<TemporalUnit> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS));
    }

    private static Period create(int i11, int i12, int i13) {
        return ((i11 | i12) | i13) == 0 ? ZERO : new Period(i11, i12, i13);
    }

    public static Period from(TemporalAmount temporalAmount) {
        if (temporalAmount instanceof Period) {
            return (Period) temporalAmount;
        }
        if ((temporalAmount instanceof ChronoPeriod) && !IsoChronology.INSTANCE.equals(((ChronoPeriod) temporalAmount).getChronology())) {
            throw new DateTimeException("Period requires ISO chronology: " + temporalAmount);
        }
        Jdk8Methods.requireNonNull(temporalAmount, "amount");
        int iSafeToInt = 0;
        int iSafeToInt2 = 0;
        int iSafeToInt3 = 0;
        for (TemporalUnit temporalUnit : temporalAmount.getUnits()) {
            long j11 = temporalAmount.get(temporalUnit);
            if (temporalUnit == ChronoUnit.YEARS) {
                iSafeToInt = Jdk8Methods.safeToInt(j11);
            } else if (temporalUnit == ChronoUnit.MONTHS) {
                iSafeToInt2 = Jdk8Methods.safeToInt(j11);
            } else {
                if (temporalUnit != ChronoUnit.DAYS) {
                    throw new DateTimeException("Unit must be Years, Months or Days, but was " + temporalUnit);
                }
                iSafeToInt3 = Jdk8Methods.safeToInt(j11);
            }
        }
        return create(iSafeToInt, iSafeToInt2, iSafeToInt3);
    }

    public static Period parse(CharSequence charSequence) {
        Jdk8Methods.requireNonNull(charSequence, "text");
        Matcher matcher = PATTERN.matcher(charSequence);
        if (matcher.matches()) {
            int i11 = Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(matcher.group(1)) ? -1 : 1;
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(3);
            String strGroup3 = matcher.group(4);
            String strGroup4 = matcher.group(5);
            if (strGroup != null || strGroup2 != null || strGroup3 != null || strGroup4 != null) {
                try {
                    return create(parseNumber(charSequence, strGroup, i11), parseNumber(charSequence, strGroup2, i11), Jdk8Methods.safeAdd(parseNumber(charSequence, strGroup4, i11), Jdk8Methods.safeMultiply(parseNumber(charSequence, strGroup3, i11), 7)));
                } catch (NumberFormatException e11) {
                    throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0).initCause(e11));
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0);
    }

    private Object readResolve() {
        return ((this.years | this.months) | this.days) == 0 ? ZERO : this;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod, org.threeten.p836bp.temporal.TemporalAmount
    public Temporal addTo(Temporal temporal) {
        Jdk8Methods.requireNonNull(temporal, "temporal");
        int i11 = this.years;
        if (i11 != 0) {
            temporal = this.months != 0 ? temporal.plus(toTotalMonths(), ChronoUnit.MONTHS) : temporal.plus(i11, ChronoUnit.YEARS);
        } else {
            int i12 = this.months;
            if (i12 != 0) {
                temporal = temporal.plus(i12, ChronoUnit.MONTHS);
            }
        }
        int i13 = this.days;
        return i13 != 0 ? temporal.plus(i13, ChronoUnit.DAYS) : temporal;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod, org.threeten.p836bp.temporal.TemporalAmount
    public long get(TemporalUnit temporalUnit) {
        int i11;
        if (temporalUnit == ChronoUnit.YEARS) {
            i11 = this.years;
        } else if (temporalUnit == ChronoUnit.MONTHS) {
            i11 = this.months;
        } else {
            if (temporalUnit != ChronoUnit.DAYS) {
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
            i11 = this.days;
        }
        return i11;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public Chronology getChronology() {
        return IsoChronology.INSTANCE;
    }

    public int getDays() {
        return this.days;
    }

    public int getMonths() {
        return this.months;
    }

    public int getYears() {
        return this.years;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public int hashCode() {
        return this.years + Integer.rotateLeft(this.months, 8) + Integer.rotateLeft(this.days, 16);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public boolean isNegative() {
        return this.years < 0 || this.months < 0 || this.days < 0;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public boolean isZero() {
        return this == ZERO;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public Period minus(TemporalAmount temporalAmount) {
        Period periodFrom = from(temporalAmount);
        return create(Jdk8Methods.safeSubtract(this.years, periodFrom.years), Jdk8Methods.safeSubtract(this.months, periodFrom.months), Jdk8Methods.safeSubtract(this.days, periodFrom.days));
    }

    public Period minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j11);
    }

    public Period minusMonths(long j11) {
        return j11 == Long.MIN_VALUE ? plusMonths(Long.MAX_VALUE).plusMonths(1L) : plusMonths(-j11);
    }

    public Period minusYears(long j11) {
        return j11 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j11);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public Period multipliedBy(int i11) {
        return (this == ZERO || i11 == 1) ? this : create(Jdk8Methods.safeMultiply(this.years, i11), Jdk8Methods.safeMultiply(this.months, i11), Jdk8Methods.safeMultiply(this.days, i11));
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public Period negated() {
        return multipliedBy(-1);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public Period normalized() {
        long totalMonths = toTotalMonths();
        long j11 = totalMonths / 12;
        int i11 = (int) (totalMonths % 12);
        return (j11 == ((long) this.years) && i11 == this.months) ? this : create(Jdk8Methods.safeToInt(j11), i11, this.days);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public Period plus(TemporalAmount temporalAmount) {
        Period periodFrom = from(temporalAmount);
        return create(Jdk8Methods.safeAdd(this.years, periodFrom.years), Jdk8Methods.safeAdd(this.months, periodFrom.months), Jdk8Methods.safeAdd(this.days, periodFrom.days));
    }

    public Period plusDays(long j11) {
        return j11 == 0 ? this : create(this.years, this.months, Jdk8Methods.safeToInt(Jdk8Methods.safeAdd(this.days, j11)));
    }

    public Period plusMonths(long j11) {
        return j11 == 0 ? this : create(this.years, Jdk8Methods.safeToInt(Jdk8Methods.safeAdd(this.months, j11)), this.days);
    }

    public Period plusYears(long j11) {
        return j11 == 0 ? this : create(Jdk8Methods.safeToInt(Jdk8Methods.safeAdd(this.years, j11)), this.months, this.days);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod, org.threeten.p836bp.temporal.TemporalAmount
    public Temporal subtractFrom(Temporal temporal) {
        Jdk8Methods.requireNonNull(temporal, "temporal");
        int i11 = this.years;
        if (i11 != 0) {
            temporal = this.months != 0 ? temporal.minus(toTotalMonths(), ChronoUnit.MONTHS) : temporal.minus(i11, ChronoUnit.YEARS);
        } else {
            int i12 = this.months;
            if (i12 != 0) {
                temporal = temporal.minus(i12, ChronoUnit.MONTHS);
            }
        }
        int i13 = this.days;
        return i13 != 0 ? temporal.minus(i13, ChronoUnit.DAYS) : temporal;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public String toString() {
        if (this == ZERO) {
            return "P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('P');
        int i11 = this.years;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('Y');
        }
        int i12 = this.months;
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('M');
        }
        int i13 = this.days;
        if (i13 != 0) {
            sb2.append(i13);
            sb2.append('D');
        }
        return sb2.toString();
    }

    public long toTotalMonths() {
        return (this.years * 12) + this.months;
    }

    public Period withDays(int i11) {
        return i11 == this.days ? this : create(this.years, this.months, i11);
    }

    public Period withMonths(int i11) {
        return i11 == this.months ? this : create(this.years, i11, this.days);
    }

    public Period withYears(int i11) {
        return i11 == this.years ? this : create(i11, this.months, this.days);
    }

    private Period(int i11, int i12, int i13) {
        this.years = i11;
        this.months = i12;
        this.days = i13;
    }

    public static Period between(LocalDate localDate, LocalDate localDate2) {
        return localDate.until((ChronoLocalDate) localDate2);
    }

    /* renamed from: of */
    public static Period m158342of(int i11, int i12, int i13) {
        return create(i11, i12, i13);
    }
}
