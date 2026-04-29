package org.threeten.p836bp.temporal;

import java.io.InvalidObjectException;
import java.io.Serializable;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.threeten.p836bp.DateTimeException;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.Year;
import org.threeten.p836bp.chrono.ChronoLocalDate;
import org.threeten.p836bp.chrono.Chronology;
import org.threeten.p836bp.format.ResolverStyle;
import org.threeten.p836bp.jdk8.Jdk8Methods;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class WeekFields implements Serializable {
    private static final ConcurrentMap<String, WeekFields> CACHE = new ConcurrentHashMap(4, 0.75f, 2);
    public static final WeekFields ISO = new WeekFields(DayOfWeek.MONDAY, 4);
    public static final WeekFields SUNDAY_START = m158371of(DayOfWeek.SUNDAY, 1);
    private static final long serialVersionUID = -1177360819670808121L;
    private final DayOfWeek firstDayOfWeek;
    private final int minimalDays;
    private final transient TemporalField dayOfWeek = ComputedDayOfField.ofDayOfWeekField(this);
    private final transient TemporalField weekOfMonth = ComputedDayOfField.ofWeekOfMonthField(this);
    private final transient TemporalField weekOfYear = ComputedDayOfField.ofWeekOfYearField(this);
    private final transient TemporalField weekOfWeekBasedYear = ComputedDayOfField.ofWeekOfWeekBasedYearField(this);
    private final transient TemporalField weekBasedYear = ComputedDayOfField.ofWeekBasedYearField(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ComputedDayOfField implements TemporalField {
        private final TemporalUnit baseUnit;
        private final String name;
        private final ValueRange range;
        private final TemporalUnit rangeUnit;
        private final WeekFields weekDef;
        private static final ValueRange DAY_OF_WEEK_RANGE = ValueRange.m158367of(1, 7);
        private static final ValueRange WEEK_OF_MONTH_RANGE = ValueRange.m158369of(0, 1, 4, 6);
        private static final ValueRange WEEK_OF_YEAR_RANGE = ValueRange.m158369of(0, 1, 52, 54);
        private static final ValueRange WEEK_OF_WEEK_BASED_YEAR_RANGE = ValueRange.m158368of(1, 52, 53);
        private static final ValueRange WEEK_BASED_YEAR_RANGE = ChronoField.YEAR.range();

        private int startOfWeekOffset(int i11, int i12) {
            int iFloorMod = Jdk8Methods.floorMod(i11 - i12, 7);
            return iFloorMod + 1 > this.weekDef.getMinimalDaysInFirstWeek() ? 7 - iFloorMod : -iFloorMod;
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
            long jCheckValidIntValue;
            ChronoLocalDate chronoLocalDateDate;
            long jCheckValidIntValue2;
            ChronoLocalDate chronoLocalDateDate2;
            long jCheckValidIntValue3;
            int iLocalizedDayOfWeek;
            long jLocalizedWeekOfYear;
            int value = this.weekDef.getFirstDayOfWeek().getValue();
            if (this.rangeUnit == ChronoUnit.WEEKS) {
                map.put(ChronoField.DAY_OF_WEEK, Long.valueOf(Jdk8Methods.floorMod((value - 1) + (this.range.checkValidIntValue(map.remove(this).longValue(), this) - 1), 7) + 1));
                return null;
            }
            ChronoField chronoField = ChronoField.DAY_OF_WEEK;
            if (!map.containsKey(chronoField)) {
                return null;
            }
            if (this.rangeUnit == ChronoUnit.FOREVER) {
                if (!map.containsKey(this.weekDef.weekOfWeekBasedYear)) {
                    return null;
                }
                Chronology chronologyFrom = Chronology.from(temporalAccessor);
                int iFloorMod = Jdk8Methods.floorMod(chronoField.checkValidIntValue(map.get(chronoField).longValue()) - value, 7) + 1;
                int iCheckValidIntValue = range().checkValidIntValue(map.get(this).longValue(), this);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    chronoLocalDateDate2 = chronologyFrom.date(iCheckValidIntValue, 1, this.weekDef.getMinimalDaysInFirstWeek());
                    jCheckValidIntValue3 = map.get(this.weekDef.weekOfWeekBasedYear).longValue();
                    iLocalizedDayOfWeek = localizedDayOfWeek(chronoLocalDateDate2, value);
                    jLocalizedWeekOfYear = localizedWeekOfYear(chronoLocalDateDate2, iLocalizedDayOfWeek);
                } else {
                    chronoLocalDateDate2 = chronologyFrom.date(iCheckValidIntValue, 1, this.weekDef.getMinimalDaysInFirstWeek());
                    jCheckValidIntValue3 = this.weekDef.weekOfWeekBasedYear.range().checkValidIntValue(map.get(this.weekDef.weekOfWeekBasedYear).longValue(), this.weekDef.weekOfWeekBasedYear);
                    iLocalizedDayOfWeek = localizedDayOfWeek(chronoLocalDateDate2, value);
                    jLocalizedWeekOfYear = localizedWeekOfYear(chronoLocalDateDate2, iLocalizedDayOfWeek);
                }
                ChronoLocalDate chronoLocalDatePlus = chronoLocalDateDate2.plus(((jCheckValidIntValue3 - jLocalizedWeekOfYear) * 7) + (iFloorMod - iLocalizedDayOfWeek), (TemporalUnit) ChronoUnit.DAYS);
                if (resolverStyle == ResolverStyle.STRICT && chronoLocalDatePlus.getLong(this) != map.get(this).longValue()) {
                    throw new DateTimeException("Strict mode rejected date parsed to a different year");
                }
                map.remove(this);
                map.remove(this.weekDef.weekOfWeekBasedYear);
                map.remove(chronoField);
                return chronoLocalDatePlus;
            }
            ChronoField chronoField2 = ChronoField.YEAR;
            if (!map.containsKey(chronoField2)) {
                return null;
            }
            int iFloorMod2 = Jdk8Methods.floorMod(chronoField.checkValidIntValue(map.get(chronoField).longValue()) - value, 7) + 1;
            int iCheckValidIntValue2 = chronoField2.checkValidIntValue(map.get(chronoField2).longValue());
            Chronology chronologyFrom2 = Chronology.from(temporalAccessor);
            TemporalUnit temporalUnit = this.rangeUnit;
            ChronoUnit chronoUnit = ChronoUnit.MONTHS;
            if (temporalUnit != chronoUnit) {
                if (temporalUnit != ChronoUnit.YEARS) {
                    throw new IllegalStateException("unreachable");
                }
                long jLongValue = map.remove(this).longValue();
                ChronoLocalDate chronoLocalDateDate3 = chronologyFrom2.date(iCheckValidIntValue2, 1, 1);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    jCheckValidIntValue = ((jLongValue - localizedWeekOfYear(chronoLocalDateDate3, localizedDayOfWeek(chronoLocalDateDate3, value))) * 7) + (iFloorMod2 - r3);
                } else {
                    jCheckValidIntValue = (iFloorMod2 - r3) + ((this.range.checkValidIntValue(jLongValue, this) - localizedWeekOfYear(chronoLocalDateDate3, localizedDayOfWeek(chronoLocalDateDate3, value))) * 7);
                }
                ChronoLocalDate chronoLocalDatePlus2 = chronoLocalDateDate3.plus(jCheckValidIntValue, (TemporalUnit) ChronoUnit.DAYS);
                if (resolverStyle == ResolverStyle.STRICT && chronoLocalDatePlus2.getLong(chronoField2) != map.get(chronoField2).longValue()) {
                    throw new DateTimeException("Strict mode rejected date parsed to a different year");
                }
                map.remove(this);
                map.remove(chronoField2);
                map.remove(chronoField);
                return chronoLocalDatePlus2;
            }
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (!map.containsKey(chronoField3)) {
                return null;
            }
            long jLongValue2 = map.remove(this).longValue();
            if (resolverStyle == ResolverStyle.LENIENT) {
                chronoLocalDateDate = chronologyFrom2.date(iCheckValidIntValue2, 1, 1).plus(map.get(chronoField3).longValue() - 1, (TemporalUnit) chronoUnit);
                jCheckValidIntValue2 = ((jLongValue2 - localizedWeekOfMonth(chronoLocalDateDate, localizedDayOfWeek(chronoLocalDateDate, value))) * 7) + (iFloorMod2 - r3);
            } else {
                chronoLocalDateDate = chronologyFrom2.date(iCheckValidIntValue2, chronoField3.checkValidIntValue(map.get(chronoField3).longValue()), 8);
                jCheckValidIntValue2 = (iFloorMod2 - r3) + ((this.range.checkValidIntValue(jLongValue2, this) - localizedWeekOfMonth(chronoLocalDateDate, localizedDayOfWeek(chronoLocalDateDate, value))) * 7);
            }
            ChronoLocalDate chronoLocalDatePlus3 = chronoLocalDateDate.plus(jCheckValidIntValue2, (TemporalUnit) ChronoUnit.DAYS);
            if (resolverStyle == ResolverStyle.STRICT && chronoLocalDatePlus3.getLong(chronoField3) != map.get(chronoField3).longValue()) {
                throw new DateTimeException("Strict mode rejected date parsed to a different month");
            }
            map.remove(this);
            map.remove(chronoField2);
            map.remove(chronoField3);
            map.remove(chronoField);
            return chronoLocalDatePlus3;
        }

        private int computeWeek(int i11, int i12) {
            return ((i11 + 7) + (i12 - 1)) / 7;
        }

        private int localizedDayOfWeek(TemporalAccessor temporalAccessor, int i11) {
            return Jdk8Methods.floorMod(temporalAccessor.get(ChronoField.DAY_OF_WEEK) - i11, 7) + 1;
        }

        private int localizedWBY(TemporalAccessor temporalAccessor) {
            int iFloorMod = Jdk8Methods.floorMod(temporalAccessor.get(ChronoField.DAY_OF_WEEK) - this.weekDef.getFirstDayOfWeek().getValue(), 7) + 1;
            int i11 = temporalAccessor.get(ChronoField.YEAR);
            long jLocalizedWeekOfYear = localizedWeekOfYear(temporalAccessor, iFloorMod);
            if (jLocalizedWeekOfYear == 0) {
                return i11 - 1;
            }
            if (jLocalizedWeekOfYear < 53) {
                return i11;
            }
            return jLocalizedWeekOfYear >= ((long) computeWeek(startOfWeekOffset(temporalAccessor.get(ChronoField.DAY_OF_YEAR), iFloorMod), (Year.isLeap((long) i11) ? 366 : 365) + this.weekDef.getMinimalDaysInFirstWeek())) ? i11 + 1 : i11;
        }

        private int localizedWOWBY(TemporalAccessor temporalAccessor) {
            int iFloorMod = Jdk8Methods.floorMod(temporalAccessor.get(ChronoField.DAY_OF_WEEK) - this.weekDef.getFirstDayOfWeek().getValue(), 7) + 1;
            long jLocalizedWeekOfYear = localizedWeekOfYear(temporalAccessor, iFloorMod);
            if (jLocalizedWeekOfYear == 0) {
                return ((int) localizedWeekOfYear(Chronology.from(temporalAccessor).date(temporalAccessor).minus(1L, (TemporalUnit) ChronoUnit.WEEKS), iFloorMod)) + 1;
            }
            if (jLocalizedWeekOfYear >= 53) {
                if (jLocalizedWeekOfYear >= computeWeek(startOfWeekOffset(temporalAccessor.get(ChronoField.DAY_OF_YEAR), iFloorMod), (Year.isLeap((long) temporalAccessor.get(ChronoField.YEAR)) ? 366 : 365) + this.weekDef.getMinimalDaysInFirstWeek())) {
                    return (int) (jLocalizedWeekOfYear - (r7 - 1));
                }
            }
            return (int) jLocalizedWeekOfYear;
        }

        private long localizedWeekOfMonth(TemporalAccessor temporalAccessor, int i11) {
            int i12 = temporalAccessor.get(ChronoField.DAY_OF_MONTH);
            return computeWeek(startOfWeekOffset(i12, i11), i12);
        }

        private long localizedWeekOfYear(TemporalAccessor temporalAccessor, int i11) {
            int i12 = temporalAccessor.get(ChronoField.DAY_OF_YEAR);
            return computeWeek(startOfWeekOffset(i12, i11), i12);
        }

        public static ComputedDayOfField ofDayOfWeekField(WeekFields weekFields) {
            return new ComputedDayOfField("DayOfWeek", weekFields, ChronoUnit.DAYS, ChronoUnit.WEEKS, DAY_OF_WEEK_RANGE);
        }

        public static ComputedDayOfField ofWeekBasedYearField(WeekFields weekFields) {
            return new ComputedDayOfField("WeekBasedYear", weekFields, IsoFields.WEEK_BASED_YEARS, ChronoUnit.FOREVER, WEEK_BASED_YEAR_RANGE);
        }

        public static ComputedDayOfField ofWeekOfMonthField(WeekFields weekFields) {
            return new ComputedDayOfField("WeekOfMonth", weekFields, ChronoUnit.WEEKS, ChronoUnit.MONTHS, WEEK_OF_MONTH_RANGE);
        }

        public static ComputedDayOfField ofWeekOfWeekBasedYearField(WeekFields weekFields) {
            return new ComputedDayOfField("WeekOfWeekBasedYear", weekFields, ChronoUnit.WEEKS, IsoFields.WEEK_BASED_YEARS, WEEK_OF_WEEK_BASED_YEAR_RANGE);
        }

        public static ComputedDayOfField ofWeekOfYearField(WeekFields weekFields) {
            return new ComputedDayOfField("WeekOfYear", weekFields, ChronoUnit.WEEKS, ChronoUnit.YEARS, WEEK_OF_YEAR_RANGE);
        }

        private ValueRange rangeWOWBY(TemporalAccessor temporalAccessor) {
            int iFloorMod = Jdk8Methods.floorMod(temporalAccessor.get(ChronoField.DAY_OF_WEEK) - this.weekDef.getFirstDayOfWeek().getValue(), 7) + 1;
            long jLocalizedWeekOfYear = localizedWeekOfYear(temporalAccessor, iFloorMod);
            if (jLocalizedWeekOfYear == 0) {
                return rangeWOWBY(Chronology.from(temporalAccessor).date(temporalAccessor).minus(2L, (TemporalUnit) ChronoUnit.WEEKS));
            }
            return jLocalizedWeekOfYear >= ((long) computeWeek(startOfWeekOffset(temporalAccessor.get(ChronoField.DAY_OF_YEAR), iFloorMod), (Year.isLeap((long) temporalAccessor.get(ChronoField.YEAR)) ? 366 : 365) + this.weekDef.getMinimalDaysInFirstWeek())) ? rangeWOWBY(Chronology.from(temporalAccessor).date(temporalAccessor).plus(2L, (TemporalUnit) ChronoUnit.WEEKS)) : ValueRange.m158367of(1L, r0 - 1);
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public <R extends Temporal> R adjustInto(R r11, long j11) {
            int iCheckValidIntValue = this.range.checkValidIntValue(j11, this);
            if (iCheckValidIntValue == r11.get(this)) {
                return r11;
            }
            if (this.rangeUnit != ChronoUnit.FOREVER) {
                return (R) r11.plus(iCheckValidIntValue - r1, this.baseUnit);
            }
            int i11 = r11.get(this.weekDef.weekOfWeekBasedYear);
            long j12 = (long) ((j11 - r1) * 52.1775d);
            ChronoUnit chronoUnit = ChronoUnit.WEEKS;
            Temporal temporalPlus = r11.plus(j12, chronoUnit);
            if (temporalPlus.get(this) > iCheckValidIntValue) {
                return (R) temporalPlus.minus(temporalPlus.get(this.weekDef.weekOfWeekBasedYear), chronoUnit);
            }
            if (temporalPlus.get(this) < iCheckValidIntValue) {
                temporalPlus = temporalPlus.plus(2L, chronoUnit);
            }
            R r12 = (R) temporalPlus.plus(i11 - temporalPlus.get(this.weekDef.weekOfWeekBasedYear), chronoUnit);
            return r12.get(this) > iCheckValidIntValue ? (R) r12.minus(1L, chronoUnit) : r12;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public TemporalUnit getBaseUnit() {
            return this.baseUnit;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public String getDisplayName(Locale locale) {
            Jdk8Methods.requireNonNull(locale, "locale");
            return this.rangeUnit == ChronoUnit.YEARS ? "Week" : toString();
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public long getFrom(TemporalAccessor temporalAccessor) {
            int iLocalizedWBY;
            int iFloorMod = Jdk8Methods.floorMod(temporalAccessor.get(ChronoField.DAY_OF_WEEK) - this.weekDef.getFirstDayOfWeek().getValue(), 7) + 1;
            TemporalUnit temporalUnit = this.rangeUnit;
            if (temporalUnit == ChronoUnit.WEEKS) {
                return iFloorMod;
            }
            if (temporalUnit == ChronoUnit.MONTHS) {
                int i11 = temporalAccessor.get(ChronoField.DAY_OF_MONTH);
                iLocalizedWBY = computeWeek(startOfWeekOffset(i11, iFloorMod), i11);
            } else if (temporalUnit == ChronoUnit.YEARS) {
                int i12 = temporalAccessor.get(ChronoField.DAY_OF_YEAR);
                iLocalizedWBY = computeWeek(startOfWeekOffset(i12, iFloorMod), i12);
            } else if (temporalUnit == IsoFields.WEEK_BASED_YEARS) {
                iLocalizedWBY = localizedWOWBY(temporalAccessor);
            } else {
                if (temporalUnit != ChronoUnit.FOREVER) {
                    throw new IllegalStateException("unreachable");
                }
                iLocalizedWBY = localizedWBY(temporalAccessor);
            }
            return iLocalizedWBY;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public TemporalUnit getRangeUnit() {
            return this.rangeUnit;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public boolean isSupportedBy(TemporalAccessor temporalAccessor) {
            if (!temporalAccessor.isSupported(ChronoField.DAY_OF_WEEK)) {
                return false;
            }
            TemporalUnit temporalUnit = this.rangeUnit;
            if (temporalUnit == ChronoUnit.WEEKS) {
                return true;
            }
            if (temporalUnit == ChronoUnit.MONTHS) {
                return temporalAccessor.isSupported(ChronoField.DAY_OF_MONTH);
            }
            if (temporalUnit == ChronoUnit.YEARS) {
                return temporalAccessor.isSupported(ChronoField.DAY_OF_YEAR);
            }
            if (temporalUnit == IsoFields.WEEK_BASED_YEARS) {
                return temporalAccessor.isSupported(ChronoField.EPOCH_DAY);
            }
            if (temporalUnit == ChronoUnit.FOREVER) {
                return temporalAccessor.isSupported(ChronoField.EPOCH_DAY);
            }
            return false;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public ValueRange range() {
            return this.range;
        }

        @Override // org.threeten.p836bp.temporal.TemporalField
        public ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor) {
            ChronoField chronoField;
            TemporalUnit temporalUnit = this.rangeUnit;
            if (temporalUnit == ChronoUnit.WEEKS) {
                return this.range;
            }
            if (temporalUnit == ChronoUnit.MONTHS) {
                chronoField = ChronoField.DAY_OF_MONTH;
            } else {
                if (temporalUnit != ChronoUnit.YEARS) {
                    if (temporalUnit == IsoFields.WEEK_BASED_YEARS) {
                        return rangeWOWBY(temporalAccessor);
                    }
                    if (temporalUnit == ChronoUnit.FOREVER) {
                        return temporalAccessor.range(ChronoField.YEAR);
                    }
                    throw new IllegalStateException("unreachable");
                }
                chronoField = ChronoField.DAY_OF_YEAR;
            }
            int iStartOfWeekOffset = startOfWeekOffset(temporalAccessor.get(chronoField), Jdk8Methods.floorMod(temporalAccessor.get(ChronoField.DAY_OF_WEEK) - this.weekDef.getFirstDayOfWeek().getValue(), 7) + 1);
            ValueRange valueRangeRange = temporalAccessor.range(chronoField);
            return ValueRange.m158367of(computeWeek(iStartOfWeekOffset, (int) valueRangeRange.getMinimum()), computeWeek(iStartOfWeekOffset, (int) valueRangeRange.getMaximum()));
        }

        public String toString() {
            return this.name + "[" + this.weekDef.toString() + "]";
        }

        private ComputedDayOfField(String str, WeekFields weekFields, TemporalUnit temporalUnit, TemporalUnit temporalUnit2, ValueRange valueRange) {
            this.name = str;
            this.weekDef = weekFields;
            this.baseUnit = temporalUnit;
            this.rangeUnit = temporalUnit2;
            this.range = valueRange;
        }
    }

    /* renamed from: of */
    public static WeekFields m158370of(Locale locale) {
        Jdk8Methods.requireNonNull(locale, "locale");
        return m158371of(DayOfWeek.SUNDAY.plus(r4.getFirstDayOfWeek() - 1), new GregorianCalendar(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WeekFields) && hashCode() == obj.hashCode();
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return m158371of(this.firstDayOfWeek, this.minimalDays);
        } catch (IllegalArgumentException e11) {
            throw new InvalidObjectException("Invalid WeekFields" + e11.getMessage());
        }
    }

    public TemporalField dayOfWeek() {
        return this.dayOfWeek;
    }

    public DayOfWeek getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public int getMinimalDaysInFirstWeek() {
        return this.minimalDays;
    }

    public int hashCode() {
        return (this.firstDayOfWeek.ordinal() * 7) + this.minimalDays;
    }

    public String toString() {
        return "WeekFields[" + this.firstDayOfWeek + ',' + this.minimalDays + ']';
    }

    public TemporalField weekBasedYear() {
        return this.weekBasedYear;
    }

    public TemporalField weekOfMonth() {
        return this.weekOfMonth;
    }

    public TemporalField weekOfWeekBasedYear() {
        return this.weekOfWeekBasedYear;
    }

    public TemporalField weekOfYear() {
        return this.weekOfYear;
    }

    private WeekFields(DayOfWeek dayOfWeek, int i11) {
        Jdk8Methods.requireNonNull(dayOfWeek, "firstDayOfWeek");
        if (i11 >= 1 && i11 <= 7) {
            this.firstDayOfWeek = dayOfWeek;
            this.minimalDays = i11;
            return;
        }
        throw new IllegalArgumentException("Minimal number of days is invalid");
    }

    /* renamed from: of */
    public static WeekFields m158371of(DayOfWeek dayOfWeek, int i11) {
        String str = dayOfWeek.toString() + i11;
        ConcurrentMap<String, WeekFields> concurrentMap = CACHE;
        WeekFields weekFields = concurrentMap.get(str);
        if (weekFields != null) {
            return weekFields;
        }
        concurrentMap.putIfAbsent(str, new WeekFields(dayOfWeek, i11));
        return concurrentMap.get(str);
    }
}
