package org.threeten.p836bp.temporal;

import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import java.util.Locale;
import java.util.Map;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.Duration;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.chrono.Chronology;
import org.threeten.p836bp.chrono.IsoChronology;
import org.threeten.p836bp.format.ResolverStyle;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class IsoFields {
    public static final TemporalField DAY_OF_QUARTER = Field.DAY_OF_QUARTER;
    public static final TemporalField QUARTER_OF_YEAR = Field.QUARTER_OF_YEAR;
    public static final TemporalField WEEK_OF_WEEK_BASED_YEAR = Field.WEEK_OF_WEEK_BASED_YEAR;
    public static final TemporalField WEEK_BASED_YEAR = Field.WEEK_BASED_YEAR;
    public static final TemporalUnit WEEK_BASED_YEARS = Unit.WEEK_BASED_YEARS;
    public static final TemporalUnit QUARTER_YEARS = Unit.QUARTER_YEARS;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Field implements TemporalField {
        DAY_OF_QUARTER { // from class: org.threeten.bp.temporal.IsoFields.Field.1
            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return ChronoUnit.DAYS;
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return IsoFields.QUARTER_YEARS;
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.DAY_OF_YEAR) && temporalAccessor.isSupported(ChronoField.MONTH_OF_YEAR) && temporalAccessor.isSupported(ChronoField.YEAR) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange range() {
                return ValueRange.m158368of(1L, 90L, 92L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.p836bp.temporal.TemporalField
            public TemporalAccessor resolve(Map<TemporalField, Long> map, TemporalAccessor temporalAccessor, ResolverStyle resolverStyle) {
                LocalDate localDatePlusDays;
                ChronoField chronoField = ChronoField.YEAR;
                Long l11 = map.get(chronoField);
                TemporalField temporalField = Field.QUARTER_OF_YEAR;
                Long l12 = map.get(temporalField);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iCheckValidIntValue = chronoField.checkValidIntValue(l11.longValue());
                long jLongValue = map.get(Field.DAY_OF_QUARTER).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    localDatePlusDays = LocalDate.m158322of(iCheckValidIntValue, 1, 1).plusMonths(Jdk8Methods.safeMultiply(Jdk8Methods.safeSubtract(l12.longValue(), 1L), 3)).plusDays(Jdk8Methods.safeSubtract(jLongValue, 1L));
                } else {
                    int iCheckValidIntValue2 = temporalField.range().checkValidIntValue(l12.longValue(), temporalField);
                    if (resolverStyle == ResolverStyle.STRICT) {
                        int i11 = 91;
                        if (iCheckValidIntValue2 == 1) {
                            if (!IsoChronology.INSTANCE.isLeapYear(iCheckValidIntValue)) {
                                i11 = 90;
                            }
                        } else if (iCheckValidIntValue2 != 2) {
                            i11 = 92;
                        }
                        ValueRange.m158367of(1L, i11).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDatePlusDays = LocalDate.m158322of(iCheckValidIntValue, ((iCheckValidIntValue2 - 1) * 3) + 1, 1).plusDays(jLongValue - 1);
                }
                map.remove(this);
                map.remove(chronoField);
                map.remove(temporalField);
                return localDatePlusDays;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "DayOfQuarter";
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r11, long j11) {
                long from = getFrom(r11);
                range().checkValidValue(j11, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return (R) r11.with(chronoField, r11.getLong(chronoField) + (j11 - from));
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                int i11;
                if (temporalAccessor.isSupported(this)) {
                    int i12 = temporalAccessor.get(ChronoField.DAY_OF_YEAR);
                    int i13 = temporalAccessor.get(ChronoField.MONTH_OF_YEAR);
                    long j11 = temporalAccessor.getLong(ChronoField.YEAR);
                    int[] iArr = Field.QUARTER_DAYS;
                    int i14 = (i13 - 1) / 3;
                    if (IsoChronology.INSTANCE.isLeapYear(j11)) {
                        i11 = 4;
                    } else {
                        i11 = 0;
                    }
                    return i12 - iArr[i14 + i11];
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    long j11 = temporalAccessor.getLong(Field.QUARTER_OF_YEAR);
                    if (j11 == 1) {
                        if (IsoChronology.INSTANCE.isLeapYear(temporalAccessor.getLong(ChronoField.YEAR))) {
                            return ValueRange.m158367of(1L, 91L);
                        }
                        return ValueRange.m158367of(1L, 90L);
                    }
                    if (j11 == 2) {
                        return ValueRange.m158367of(1L, 91L);
                    }
                    if (j11 != 3 && j11 != 4) {
                        return range();
                    }
                    return ValueRange.m158367of(1L, 92L);
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
            }
        },
        QUARTER_OF_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.2
            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return IsoFields.QUARTER_YEARS;
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return ChronoUnit.YEARS;
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.MONTH_OF_YEAR) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange range() {
                return ValueRange.m158367of(1L, 4L);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "QuarterOfYear";
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r11, long j11) {
                long from = getFrom(r11);
                range().checkValidValue(j11, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return (R) r11.with(chronoField, r11.getLong(chronoField) + ((j11 - from) * 3));
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return (temporalAccessor.getLong(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: QuarterOfYear");
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                return range();
            }
        },
        WEEK_OF_WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.3
            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return ChronoUnit.WEEKS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.p836bp.temporal.TemporalField
            public String getDisplayName(Locale locale) {
                Jdk8Methods.requireNonNull(locale, "locale");
                return "Week";
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return IsoFields.WEEK_BASED_YEARS;
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.EPOCH_DAY) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange range() {
                return ValueRange.m158368of(1L, 52L, 53L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.p836bp.temporal.TemporalField
            public TemporalAccessor resolve(Map<TemporalField, Long> map, TemporalAccessor temporalAccessor, ResolverStyle resolverStyle) {
                LocalDate localDateWith;
                long j11;
                TemporalField temporalField = Field.WEEK_BASED_YEAR;
                Long l11 = map.get(temporalField);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l12 = map.get(chronoField);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iCheckValidIntValue = temporalField.range().checkValidIntValue(l11.longValue(), temporalField);
                long jLongValue = map.get(Field.WEEK_OF_WEEK_BASED_YEAR).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    long jLongValue2 = l12.longValue();
                    if (jLongValue2 > 7) {
                        long j12 = jLongValue2 - 1;
                        j11 = j12 / 7;
                        jLongValue2 = (j12 % 7) + 1;
                    } else if (jLongValue2 < 1) {
                        j11 = (jLongValue2 / 7) - 1;
                        jLongValue2 = (jLongValue2 % 7) + 7;
                    } else {
                        j11 = 0;
                    }
                    localDateWith = LocalDate.m158322of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).plusWeeks(j11).with((TemporalField) chronoField, jLongValue2);
                } else {
                    int iCheckValidIntValue2 = chronoField.checkValidIntValue(l12.longValue());
                    if (resolverStyle == ResolverStyle.STRICT) {
                        Field.getWeekRange(LocalDate.m158322of(iCheckValidIntValue, 1, 4)).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDateWith = LocalDate.m158322of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).with((TemporalField) chronoField, iCheckValidIntValue2);
                }
                map.remove(this);
                map.remove(temporalField);
                map.remove(chronoField);
                return localDateWith;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r11, long j11) {
                range().checkValidValue(j11, this);
                return (R) r11.plus(Jdk8Methods.safeSubtract(j11, getFrom(r11)), ChronoUnit.WEEKS);
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return Field.getWeek(LocalDate.from(temporalAccessor));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return Field.getWeekRange(LocalDate.from(temporalAccessor));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }
        },
        WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.4
            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return IsoFields.WEEK_BASED_YEARS;
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return ChronoUnit.FOREVER;
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.EPOCH_DAY) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange range() {
                return ChronoField.YEAR.range();
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                return ChronoField.YEAR.range();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "WeekBasedYear";
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r11, long j11) {
                if (isSupportedBy(r11)) {
                    int iCheckValidIntValue = range().checkValidIntValue(j11, Field.WEEK_BASED_YEAR);
                    LocalDate localDateFrom = LocalDate.from((TemporalAccessor) r11);
                    int i11 = localDateFrom.get(ChronoField.DAY_OF_WEEK);
                    int week = Field.getWeek(localDateFrom);
                    if (week == 53 && Field.getWeekRange(iCheckValidIntValue) == 52) {
                        week = 52;
                    }
                    return (R) r11.with(LocalDate.m158322of(iCheckValidIntValue, 1, 4).plusDays((i11 - r6.get(r0)) + ((week - 1) * 7)));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }

            @Override // org.threeten.p836bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return Field.getWeekBasedYear(LocalDate.from(temporalAccessor));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }
        };

        private static final int[] QUARTER_DAYS = {0, 90, InterfaceC32369r.f125207h1, 273, 0, 91, InterfaceC32369r.f125210i1, DefaultImageHeaderParser.f16155n};

        /* JADX INFO: Access modifiers changed from: private */
        public static ValueRange getWeekRange(LocalDate localDate) {
            return ValueRange.m158367of(1L, getWeekRange(getWeekBasedYear(localDate)));
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public boolean isDateBased() {
            return true;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public boolean isTimeBased() {
            return false;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public TemporalAccessor resolve(Map<TemporalField, Long> map, TemporalAccessor temporalAccessor, ResolverStyle resolverStyle) {
            return null;
        }

        /* synthetic */ Field(C387101 c387101) {
            this();
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public String getDisplayName(Locale locale) {
            Jdk8Methods.requireNonNull(locale, "locale");
            return toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getWeek(LocalDate localDate) {
            int iOrdinal = localDate.getDayOfWeek().ordinal();
            int dayOfYear = localDate.getDayOfYear() - 1;
            int i11 = (3 - iOrdinal) + dayOfYear;
            int i12 = i11 - ((i11 / 7) * 7);
            int i13 = i12 - 3;
            if (i13 < -3) {
                i13 = i12 + 4;
            }
            if (dayOfYear < i13) {
                return (int) getWeekRange(localDate.withDayOfYear(180).minusYears(1L)).getMaximum();
            }
            int i14 = ((dayOfYear - i13) / 7) + 1;
            if (i14 == 53 && i13 != -3 && (i13 != -2 || !localDate.isLeapYear())) {
                return 1;
            }
            return i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getWeekBasedYear(LocalDate localDate) {
            int year = localDate.getYear();
            int dayOfYear = localDate.getDayOfYear();
            if (dayOfYear <= 3) {
                if (dayOfYear - localDate.getDayOfWeek().ordinal() < -2) {
                    return year - 1;
                }
                return year;
            }
            if (dayOfYear >= 363) {
                if (((dayOfYear - 363) - (localDate.isLeapYear() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0) {
                    return year + 1;
                }
                return year;
            }
            return year;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getWeekRange(int i11) {
            LocalDate localDateM158322of = LocalDate.m158322of(i11, 1, 1);
            if (localDateM158322of.getDayOfWeek() != DayOfWeek.THURSDAY) {
                return (localDateM158322of.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateM158322of.isLeapYear()) ? 53 : 52;
            }
            return 53;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isIso(TemporalAccessor temporalAccessor) {
            return Chronology.from(temporalAccessor).equals(IsoChronology.INSTANCE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Unit implements TemporalUnit {
        WEEK_BASED_YEARS("WeekBasedYears", Duration.ofSeconds(31556952)),
        QUARTER_YEARS("QuarterYears", Duration.ofSeconds(7889238));

        private final Duration duration;
        private final String name;

        @Override // org.threeten.p836bp.temporal.TemporalUnit
        public boolean isDateBased() {
            return true;
        }

        @Override // org.threeten.p836bp.temporal.TemporalUnit
        public boolean isDurationEstimated() {
            return true;
        }

        @Override // org.threeten.p836bp.temporal.TemporalUnit
        public boolean isTimeBased() {
            return false;
        }

        @Override // org.threeten.p836bp.temporal.TemporalUnit
        public <R extends Temporal> R addTo(R r11, long j11) {
            int i11 = C387101.$SwitchMap$org$threeten$bp$temporal$IsoFields$Unit[ordinal()];
            if (i11 == 1) {
                return (R) r11.with(IsoFields.WEEK_BASED_YEAR, Jdk8Methods.safeAdd(r11.get(r0), j11));
            }
            if (i11 == 2) {
                return (R) r11.plus(j11 / 256, ChronoUnit.YEARS).plus((j11 % 256) * 3, ChronoUnit.MONTHS);
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // org.threeten.p836bp.temporal.TemporalUnit
        public long between(Temporal temporal, Temporal temporal2) {
            int i11 = C387101.$SwitchMap$org$threeten$bp$temporal$IsoFields$Unit[ordinal()];
            if (i11 == 1) {
                TemporalField temporalField = IsoFields.WEEK_BASED_YEAR;
                return Jdk8Methods.safeSubtract(temporal2.getLong(temporalField), temporal.getLong(temporalField));
            }
            if (i11 == 2) {
                return temporal.until(temporal2, ChronoUnit.MONTHS) / 3;
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // org.threeten.p836bp.temporal.TemporalUnit
        public Duration getDuration() {
            return this.duration;
        }

        @Override // org.threeten.p836bp.temporal.TemporalUnit
        public boolean isSupportedBy(Temporal temporal) {
            return temporal.isSupported(ChronoField.EPOCH_DAY);
        }

        @Override // java.lang.Enum, org.threeten.p836bp.temporal.TemporalUnit
        public String toString() {
            return this.name;
        }

        Unit(String str, Duration duration) {
            this.name = str;
            this.duration = duration;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.temporal.IsoFields$1 */
    public static /* synthetic */ class C387101 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$IsoFields$Unit;

        static {
            int[] iArr = new int[Unit.values().length];
            $SwitchMap$org$threeten$bp$temporal$IsoFields$Unit = iArr;
            try {
                iArr[Unit.WEEK_BASED_YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$IsoFields$Unit[Unit.QUARTER_YEARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private IsoFields() {
        throw new AssertionError("Not instantiable");
    }
}
