package org.threeten.p836bp.chrono;

import io.noties.markwon.ext.latex.C34207e;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.threeten.p836bp.DateTimeException;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.ChronoUnit;
import org.threeten.p836bp.temporal.Temporal;
import org.threeten.p836bp.temporal.TemporalAmount;
import org.threeten.p836bp.temporal.TemporalQueries;
import org.threeten.p836bp.temporal.TemporalUnit;
import org.threeten.p836bp.temporal.UnsupportedTemporalTypeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class ChronoPeriodImpl extends ChronoPeriod implements Serializable {
    private static final long serialVersionUID = 275618735781L;
    private final Chronology chronology;
    private final int days;
    private final int months;
    private final int years;

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) obj;
            if (this.years == chronoPeriodImpl.years && this.months == chronoPeriodImpl.months && this.days == chronoPeriodImpl.days && this.chronology.equals(chronoPeriodImpl.chronology)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod, org.threeten.p836bp.temporal.TemporalAmount
    public List<TemporalUnit> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS));
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod, org.threeten.p836bp.temporal.TemporalAmount
    public Temporal addTo(Temporal temporal) {
        Jdk8Methods.requireNonNull(temporal, "temporal");
        Chronology chronology = (Chronology) temporal.query(TemporalQueries.chronology());
        if (chronology != null && !this.chronology.equals(chronology)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + chronology.getId());
        }
        int i11 = this.years;
        if (i11 != 0) {
            temporal = temporal.plus(i11, ChronoUnit.YEARS);
        }
        int i12 = this.months;
        if (i12 != 0) {
            temporal = temporal.plus(i12, ChronoUnit.MONTHS);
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
        return this.chronology;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public int hashCode() {
        return this.chronology.hashCode() + Integer.rotateLeft(this.years, 16) + Integer.rotateLeft(this.months, 8) + this.days;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public ChronoPeriod minus(TemporalAmount temporalAmount) {
        if (temporalAmount instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) temporalAmount;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeSubtract(this.years, chronoPeriodImpl.years), Jdk8Methods.safeSubtract(this.months, chronoPeriodImpl.months), Jdk8Methods.safeSubtract(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to subtract amount: " + temporalAmount);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public ChronoPeriod multipliedBy(int i11) {
        return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeMultiply(this.years, i11), Jdk8Methods.safeMultiply(this.months, i11), Jdk8Methods.safeMultiply(this.days, i11));
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public ChronoPeriod normalized() {
        Chronology chronology = this.chronology;
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        if (!chronology.range(chronoField).isFixed()) {
            return this;
        }
        long maximum = (this.chronology.range(chronoField).getMaximum() - this.chronology.range(chronoField).getMinimum()) + 1;
        long j11 = (this.years * maximum) + this.months;
        return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeToInt(j11 / maximum), Jdk8Methods.safeToInt(j11 % maximum), this.days);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public ChronoPeriod plus(TemporalAmount temporalAmount) {
        if (temporalAmount instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) temporalAmount;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeAdd(this.years, chronoPeriodImpl.years), Jdk8Methods.safeAdd(this.months, chronoPeriodImpl.months), Jdk8Methods.safeAdd(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to add amount: " + temporalAmount);
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod, org.threeten.p836bp.temporal.TemporalAmount
    public Temporal subtractFrom(Temporal temporal) {
        Jdk8Methods.requireNonNull(temporal, "temporal");
        Chronology chronology = (Chronology) temporal.query(TemporalQueries.chronology());
        if (chronology != null && !this.chronology.equals(chronology)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + chronology.getId());
        }
        int i11 = this.years;
        if (i11 != 0) {
            temporal = temporal.minus(i11, ChronoUnit.YEARS);
        }
        int i12 = this.months;
        if (i12 != 0) {
            temporal = temporal.minus(i12, ChronoUnit.MONTHS);
        }
        int i13 = this.days;
        return i13 != 0 ? temporal.minus(i13, ChronoUnit.DAYS) : temporal;
    }

    public ChronoPeriodImpl(Chronology chronology, int i11, int i12, int i13) {
        this.chronology = chronology;
        this.years = i11;
        this.months = i12;
        this.days = i13;
    }

    @Override // org.threeten.p836bp.chrono.ChronoPeriod
    public String toString() {
        if (isZero()) {
            return this.chronology + " P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.chronology);
        sb2.append(C34207e.f129636e);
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
}
