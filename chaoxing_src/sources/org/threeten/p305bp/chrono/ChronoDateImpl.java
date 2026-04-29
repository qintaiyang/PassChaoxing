package org.threeten.p305bp.chrono;

import java.io.Serializable;
import org.threeten.p305bp.DateTimeException;
import org.threeten.p305bp.LocalDate;
import org.threeten.p305bp.LocalTime;
import org.threeten.p305bp.chrono.ChronoLocalDate;
import org.threeten.p305bp.jdk8.Jdk8Methods;
import org.threeten.p305bp.temporal.ChronoUnit;
import org.threeten.p305bp.temporal.Temporal;
import org.threeten.p305bp.temporal.TemporalAccessor;
import org.threeten.p305bp.temporal.TemporalAdjuster;
import org.threeten.p305bp.temporal.TemporalUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
abstract class ChronoDateImpl<D extends ChronoLocalDate> extends ChronoLocalDate implements Temporal, TemporalAdjuster, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public abstract ChronoDateImpl<D> plusDays(long j9);

    public abstract ChronoDateImpl<D> plusMonths(long j9);

    public ChronoDateImpl<D> plusWeeks(long j9) {
        return plusDays(Jdk8Methods.safeMultiply(j9, 7));
    }

    public abstract ChronoDateImpl<D> plusYears(long j9);

    @Override // org.threeten.p305bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        ChronoLocalDate chronoLocalDateDate = getChronology().date(temporal);
        return temporalUnit instanceof ChronoUnit ? LocalDate.from((TemporalAccessor) this).until(chronoLocalDateDate, temporalUnit) : temporalUnit.between(this, chronoLocalDateDate);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.chrono.ChronoDateImpl$1 */
    public static /* synthetic */ class C64321 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.WEEKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MONTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.DECADES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.CENTURIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MILLENNIA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ChronoDateImpl<D> minusDays(long j9) {
        return j9 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j9);
    }

    public ChronoDateImpl<D> minusMonths(long j9) {
        return j9 == Long.MIN_VALUE ? plusMonths(Long.MAX_VALUE).plusMonths(1L) : plusMonths(-j9);
    }

    public ChronoDateImpl<D> minusWeeks(long j9) {
        return j9 == Long.MIN_VALUE ? plusWeeks(Long.MAX_VALUE).plusWeeks(1L) : plusWeeks(-j9);
    }

    public ChronoDateImpl<D> minusYears(long j9) {
        return j9 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j9);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public ChronoLocalDateTime<?> atTime(LocalTime localTime) {
        return ChronoLocalDateTimeImpl.m21364of(this, localTime);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.Temporal
    public ChronoDateImpl<D> plus(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (C64321.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusDays(j9);
                case 2:
                    return plusDays(Jdk8Methods.safeMultiply(j9, 7));
                case 3:
                    return plusMonths(j9);
                case 4:
                    return plusYears(j9);
                case 5:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 10));
                case 6:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 100));
                case 7:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 1000));
                default:
                    throw new DateTimeException(temporalUnit + " not valid for chronology " + getChronology().getId());
            }
        }
        return (ChronoDateImpl) getChronology().ensureChronoLocalDate(temporalUnit.addTo(this, j9));
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public ChronoPeriod until(ChronoLocalDate chronoLocalDate) {
        throw new UnsupportedOperationException("Not supported in ThreeTen backport");
    }
}
