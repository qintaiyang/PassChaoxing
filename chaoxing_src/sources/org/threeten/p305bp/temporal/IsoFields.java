package org.threeten.p305bp.temporal;

import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.chad.library.adapter.base.BaseQuickAdapter;
import java.util.Locale;
import java.util.Map;
import org.threeten.p305bp.DayOfWeek;
import org.threeten.p305bp.Duration;
import org.threeten.p305bp.LocalDate;
import org.threeten.p305bp.chrono.Chronology;
import org.threeten.p305bp.chrono.IsoChronology;
import org.threeten.p305bp.format.ResolverStyle;
import org.threeten.p305bp.jdk8.Jdk8Methods;
import p179d1.InterfaceC5687r;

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
            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return ChronoUnit.DAYS;
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return IsoFields.QUARTER_YEARS;
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.DAY_OF_YEAR) && temporalAccessor.isSupported(ChronoField.MONTH_OF_YEAR) && temporalAccessor.isSupported(ChronoField.YEAR) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange range() {
                return ValueRange.m21380of(1L, 90L, 92L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.p305bp.temporal.TemporalField
            public TemporalAccessor resolve(Map<TemporalField, Long> map, TemporalAccessor temporalAccessor, ResolverStyle resolverStyle) {
                LocalDate localDatePlusDays;
                ChronoField chronoField = ChronoField.YEAR;
                Long l9 = map.get(chronoField);
                TemporalField temporalField = Field.QUARTER_OF_YEAR;
                Long l10 = map.get(temporalField);
                if (l9 == null || l10 == null) {
                    return null;
                }
                int iCheckValidIntValue = chronoField.checkValidIntValue(l9.longValue());
                long jLongValue = map.get(Field.DAY_OF_QUARTER).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    localDatePlusDays = LocalDate.m21334of(iCheckValidIntValue, 1, 1).plusMonths(Jdk8Methods.safeMultiply(Jdk8Methods.safeSubtract(l10.longValue(), 1L), 3)).plusDays(Jdk8Methods.safeSubtract(jLongValue, 1L));
                } else {
                    int iCheckValidIntValue2 = temporalField.range().checkValidIntValue(l10.longValue(), temporalField);
                    if (resolverStyle == ResolverStyle.STRICT) {
                        int i9 = 91;
                        if (iCheckValidIntValue2 == 1) {
                            if (!IsoChronology.INSTANCE.isLeapYear(iCheckValidIntValue)) {
                                i9 = 90;
                            }
                        } else if (iCheckValidIntValue2 != 2) {
                            i9 = 92;
                        }
                        ValueRange.m21379of(1L, i9).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDatePlusDays = LocalDate.m21334of(iCheckValidIntValue, ((iCheckValidIntValue2 - 1) * 3) + 1, 1).plusDays(jLongValue - 1);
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

            @Override // org.threeten.p305bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r9, long j9) {
                long from = getFrom(r9);
                range().checkValidValue(j9, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return (R) r9.with(chronoField, r9.getLong(chronoField) + (j9 - from));
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                int i9;
                if (temporalAccessor.isSupported(this)) {
                    int i10 = temporalAccessor.get(ChronoField.DAY_OF_YEAR);
                    int i11 = temporalAccessor.get(ChronoField.MONTH_OF_YEAR);
                    long j9 = temporalAccessor.getLong(ChronoField.YEAR);
                    int[] iArr = Field.QUARTER_DAYS;
                    int i12 = (i11 - 1) / 3;
                    if (IsoChronology.INSTANCE.isLeapYear(j9)) {
                        i9 = 4;
                    } else {
                        i9 = 0;
                    }
                    return i10 - iArr[i12 + i9];
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    long j9 = temporalAccessor.getLong(Field.QUARTER_OF_YEAR);
                    if (j9 == 1) {
                        if (IsoChronology.INSTANCE.isLeapYear(temporalAccessor.getLong(ChronoField.YEAR))) {
                            return ValueRange.m21379of(1L, 91L);
                        }
                        return ValueRange.m21379of(1L, 90L);
                    }
                    if (j9 == 2) {
                        return ValueRange.m21379of(1L, 91L);
                    }
                    if (j9 != 3 && j9 != 4) {
                        return range();
                    }
                    return ValueRange.m21379of(1L, 92L);
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
            }
        },
        QUARTER_OF_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.2
            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return IsoFields.QUARTER_YEARS;
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return ChronoUnit.YEARS;
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.MONTH_OF_YEAR) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange range() {
                return ValueRange.m21379of(1L, 4L);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "QuarterOfYear";
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r9, long j9) {
                long from = getFrom(r9);
                range().checkValidValue(j9, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return (R) r9.with(chronoField, r9.getLong(chronoField) + ((j9 - from) * 3));
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return (temporalAccessor.getLong(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: QuarterOfYear");
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                return range();
            }
        },
        WEEK_OF_WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.3
            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return ChronoUnit.WEEKS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.p305bp.temporal.TemporalField
            public String getDisplayName(Locale locale) {
                Jdk8Methods.requireNonNull(locale, "locale");
                return "Week";
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return IsoFields.WEEK_BASED_YEARS;
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.EPOCH_DAY) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange range() {
                return ValueRange.m21380of(1L, 52L, 53L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.p305bp.temporal.TemporalField
            public TemporalAccessor resolve(Map<TemporalField, Long> map, TemporalAccessor temporalAccessor, ResolverStyle resolverStyle) {
                LocalDate localDateWith;
                long j9;
                TemporalField temporalField = Field.WEEK_BASED_YEAR;
                Long l9 = map.get(temporalField);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l10 = map.get(chronoField);
                if (l9 == null || l10 == null) {
                    return null;
                }
                int iCheckValidIntValue = temporalField.range().checkValidIntValue(l9.longValue(), temporalField);
                long jLongValue = map.get(Field.WEEK_OF_WEEK_BASED_YEAR).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    long jLongValue2 = l10.longValue();
                    if (jLongValue2 > 7) {
                        long j10 = jLongValue2 - 1;
                        j9 = j10 / 7;
                        jLongValue2 = (j10 % 7) + 1;
                    } else if (jLongValue2 < 1) {
                        j9 = (jLongValue2 / 7) - 1;
                        jLongValue2 = (jLongValue2 % 7) + 7;
                    } else {
                        j9 = 0;
                    }
                    localDateWith = LocalDate.m21334of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).plusWeeks(j9).with((TemporalField) chronoField, jLongValue2);
                } else {
                    int iCheckValidIntValue2 = chronoField.checkValidIntValue(l10.longValue());
                    if (resolverStyle == ResolverStyle.STRICT) {
                        Field.getWeekRange(LocalDate.m21334of(iCheckValidIntValue, 1, 4)).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDateWith = LocalDate.m21334of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).with((TemporalField) chronoField, iCheckValidIntValue2);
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

            @Override // org.threeten.p305bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r9, long j9) {
                range().checkValidValue(j9, this);
                return (R) r9.plus(Jdk8Methods.safeSubtract(j9, getFrom(r9)), ChronoUnit.WEEKS);
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return Field.getWeek(LocalDate.from(temporalAccessor));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return Field.getWeekRange(LocalDate.from(temporalAccessor));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }
        },
        WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.4
            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getBaseUnit() {
                return IsoFields.WEEK_BASED_YEARS;
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public TemporalUnit getRangeUnit() {
                return ChronoUnit.FOREVER;
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
                return temporalAccessor.isSupported(ChronoField.EPOCH_DAY) && Field.isIso(temporalAccessor);
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange range() {
                return ChronoField.YEAR.range();
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
                return ChronoField.YEAR.range();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "WeekBasedYear";
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public <R extends Temporal> R adjustInto(R r9, long j9) {
                if (isSupportedBy(r9)) {
                    int iCheckValidIntValue = range().checkValidIntValue(j9, Field.WEEK_BASED_YEAR);
                    LocalDate localDateFrom = LocalDate.from((TemporalAccessor) r9);
                    int i9 = localDateFrom.get(ChronoField.DAY_OF_WEEK);
                    int week = Field.getWeek(localDateFrom);
                    if (week == 53 && Field.getWeekRange(iCheckValidIntValue) == 52) {
                        week = 52;
                    }
                    return (R) r9.with(LocalDate.m21334of(iCheckValidIntValue, 1, 4).plusDays((i9 - r6.get(r0)) + ((week - 1) * 7)));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }

            @Override // org.threeten.p305bp.temporal.TemporalField
            public long getFrom(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.isSupported(this)) {
                    return Field.getWeekBasedYear(LocalDate.from(temporalAccessor));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }
        };

        private static final int[] QUARTER_DAYS = {0, 90, InterfaceC5687r.f17550h1, BaseQuickAdapter.f14983R, 0, 91, InterfaceC5687r.f17553i1, DefaultImageHeaderParser.f14428n};

        /* JADX INFO: Access modifiers changed from: private */
        public static ValueRange getWeekRange(LocalDate localDate) {
            return ValueRange.m21379of(1L, getWeekRange(getWeekBasedYear(localDate)));
        }

        @Override // org.threeten.p305bp.temporal.TemporalField
        public boolean isDateBased() {
            return true;
        }

        @Override // org.threeten.p305bp.temporal.TemporalField
        public boolean isTimeBased() {
            return false;
        }

        @Override // org.threeten.p305bp.temporal.TemporalField
        public TemporalAccessor resolve(Map<TemporalField, Long> map, TemporalAccessor temporalAccessor, ResolverStyle resolverStyle) {
            return null;
        }

        /* synthetic */ Field(C64581 c64581) {
            this();
        }

        @Override // org.threeten.p305bp.temporal.TemporalField
        public String getDisplayName(Locale locale) {
            Jdk8Methods.requireNonNull(locale, "locale");
            return toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getWeek(LocalDate localDate) {
            int iOrdinal = localDate.getDayOfWeek().ordinal();
            int dayOfYear = localDate.getDayOfYear() - 1;
            int i9 = (3 - iOrdinal) + dayOfYear;
            int i10 = i9 - ((i9 / 7) * 7);
            int i11 = i10 - 3;
            if (i11 < -3) {
                i11 = i10 + 4;
            }
            if (dayOfYear < i11) {
                return (int) getWeekRange(localDate.withDayOfYear(InterfaceC5687r.f17547g1).minusYears(1L)).getMaximum();
            }
            int i12 = ((dayOfYear - i11) / 7) + 1;
            if (i12 == 53 && i11 != -3 && (i11 != -2 || !localDate.isLeapYear())) {
                return 1;
            }
            return i12;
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
        public static int getWeekRange(int i9) {
            LocalDate localDateM21334of = LocalDate.m21334of(i9, 1, 1);
            if (localDateM21334of.getDayOfWeek() != DayOfWeek.THURSDAY) {
                return (localDateM21334of.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateM21334of.isLeapYear()) ? 53 : 52;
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

        @Override // org.threeten.p305bp.temporal.TemporalUnit
        public boolean isDateBased() {
            return true;
        }

        @Override // org.threeten.p305bp.temporal.TemporalUnit
        public boolean isDurationEstimated() {
            return true;
        }

        @Override // org.threeten.p305bp.temporal.TemporalUnit
        public boolean isTimeBased() {
            return false;
        }

        @Override // org.threeten.p305bp.temporal.TemporalUnit
        public <R extends Temporal> R addTo(R r9, long j9) {
            int i9 = C64581.$SwitchMap$org$threeten$bp$temporal$IsoFields$Unit[ordinal()];
            if (i9 == 1) {
                return (R) r9.with(IsoFields.WEEK_BASED_YEAR, Jdk8Methods.safeAdd(r9.get(r0), j9));
            }
            if (i9 == 2) {
                return (R) r9.plus(j9 / 256, ChronoUnit.YEARS).plus((j9 % 256) * 3, ChronoUnit.MONTHS);
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // org.threeten.p305bp.temporal.TemporalUnit
        public long between(Temporal temporal, Temporal temporal2) {
            int i9 = C64581.$SwitchMap$org$threeten$bp$temporal$IsoFields$Unit[ordinal()];
            if (i9 == 1) {
                TemporalField temporalField = IsoFields.WEEK_BASED_YEAR;
                return Jdk8Methods.safeSubtract(temporal2.getLong(temporalField), temporal.getLong(temporalField));
            }
            if (i9 == 2) {
                return temporal.until(temporal2, ChronoUnit.MONTHS) / 3;
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // org.threeten.p305bp.temporal.TemporalUnit
        public Duration getDuration() {
            return this.duration;
        }

        @Override // org.threeten.p305bp.temporal.TemporalUnit
        public boolean isSupportedBy(Temporal temporal) {
            return temporal.isSupported(ChronoField.EPOCH_DAY);
        }

        @Override // java.lang.Enum, org.threeten.p305bp.temporal.TemporalUnit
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
    public static /* synthetic */ class C64581 {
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
