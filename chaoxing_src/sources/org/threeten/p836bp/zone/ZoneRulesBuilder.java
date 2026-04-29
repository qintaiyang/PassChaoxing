package org.threeten.p836bp.zone;

import com.google.gson.internal.bind.TypeAdapters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.LocalDateTime;
import org.threeten.p836bp.LocalTime;
import org.threeten.p836bp.Month;
import org.threeten.p836bp.Year;
import org.threeten.p836bp.ZoneOffset;
import org.threeten.p836bp.chrono.ChronoLocalDate;
import org.threeten.p836bp.chrono.IsoChronology;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.TemporalAdjusters;
import org.threeten.p836bp.zone.ZoneOffsetTransitionRule;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class ZoneRulesBuilder {
    private Map<Object, Object> deduplicateMap;
    private List<TZWindow> windowList = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TZRule implements Comparable<TZRule> {
        private int adjustDays;
        private int dayOfMonthIndicator;
        private DayOfWeek dayOfWeek;
        private Month month;
        private int savingAmountSecs;
        private LocalTime time;
        private ZoneOffsetTransitionRule.TimeDefinition timeDefinition;
        private int year;

        public TZRule(int i11, Month month, int i12, DayOfWeek dayOfWeek, LocalTime localTime, int i13, ZoneOffsetTransitionRule.TimeDefinition timeDefinition, int i14) {
            this.year = i11;
            this.month = month;
            this.dayOfMonthIndicator = i12;
            this.dayOfWeek = dayOfWeek;
            this.time = localTime;
            this.adjustDays = i13;
            this.timeDefinition = timeDefinition;
            this.savingAmountSecs = i14;
        }

        private LocalDate toLocalDate() {
            int i11 = this.dayOfMonthIndicator;
            if (i11 < 0) {
                LocalDate localDateM158323of = LocalDate.m158323of(this.year, this.month, this.month.length(IsoChronology.INSTANCE.isLeapYear(this.year)) + 1 + this.dayOfMonthIndicator);
                DayOfWeek dayOfWeek = this.dayOfWeek;
                return dayOfWeek != null ? localDateM158323of.with(TemporalAdjusters.previousOrSame(dayOfWeek)) : localDateM158323of;
            }
            LocalDate localDateM158323of2 = LocalDate.m158323of(this.year, this.month, i11);
            DayOfWeek dayOfWeek2 = this.dayOfWeek;
            return dayOfWeek2 != null ? localDateM158323of2.with(TemporalAdjusters.nextOrSame(dayOfWeek2)) : localDateM158323of2;
        }

        @Override // java.lang.Comparable
        public int compareTo(TZRule tZRule) {
            int iCompareTo = this.year - tZRule.year;
            if (iCompareTo == 0) {
                iCompareTo = this.month.compareTo(tZRule.month);
            }
            if (iCompareTo == 0) {
                iCompareTo = toLocalDate().compareTo((ChronoLocalDate) tZRule.toLocalDate());
            }
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            long secondOfDay = this.time.toSecondOfDay() + (this.adjustDays * 86400);
            long secondOfDay2 = tZRule.time.toSecondOfDay() + (tZRule.adjustDays * 86400);
            if (secondOfDay < secondOfDay2) {
                return -1;
            }
            return secondOfDay > secondOfDay2 ? 1 : 0;
        }

        public ZoneOffsetTransitionRule toTransitionRule(ZoneOffset zoneOffset, int i11) {
            Month month;
            if (this.dayOfMonthIndicator < 0 && (month = this.month) != Month.FEBRUARY) {
                this.dayOfMonthIndicator = month.maxLength() - 6;
            }
            ZoneOffsetTransition transition = toTransition(zoneOffset, i11);
            return new ZoneOffsetTransitionRule(this.month, this.dayOfMonthIndicator, this.dayOfWeek, this.time, this.adjustDays, this.timeDefinition, zoneOffset, transition.getOffsetBefore(), transition.getOffsetAfter());
        }

        public ZoneOffsetTransition toTransition(ZoneOffset zoneOffset, int i11) {
            LocalDateTime localDateTime = (LocalDateTime) ZoneRulesBuilder.this.deduplicate(LocalDateTime.m158330of(((LocalDate) ZoneRulesBuilder.this.deduplicate(toLocalDate())).plusDays(this.adjustDays), this.time));
            ZoneOffset zoneOffset2 = (ZoneOffset) ZoneRulesBuilder.this.deduplicate(ZoneOffset.ofTotalSeconds(zoneOffset.getTotalSeconds() + i11));
            return new ZoneOffsetTransition((LocalDateTime) ZoneRulesBuilder.this.deduplicate(this.timeDefinition.createDateTime(localDateTime, zoneOffset, zoneOffset2)), zoneOffset2, (ZoneOffset) ZoneRulesBuilder.this.deduplicate(ZoneOffset.ofTotalSeconds(zoneOffset.getTotalSeconds() + this.savingAmountSecs)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TZWindow {
        private Integer fixedSavingAmountSecs;
        private final ZoneOffset standardOffset;
        private final ZoneOffsetTransitionRule.TimeDefinition timeDefinition;
        private final LocalDateTime windowEnd;
        private List<TZRule> ruleList = new ArrayList();
        private int maxLastRuleStartYear = Year.MIN_VALUE;
        private List<TZRule> lastRuleList = new ArrayList();

        public TZWindow(ZoneOffset zoneOffset, LocalDateTime localDateTime, ZoneOffsetTransitionRule.TimeDefinition timeDefinition) {
            this.windowEnd = localDateTime;
            this.timeDefinition = timeDefinition;
            this.standardOffset = zoneOffset;
        }

        public void addRule(int i11, int i12, Month month, int i13, DayOfWeek dayOfWeek, LocalTime localTime, int i14, ZoneOffsetTransitionRule.TimeDefinition timeDefinition, int i15) {
            boolean z11;
            if (this.fixedSavingAmountSecs != null) {
                throw new IllegalStateException("Window has a fixed DST saving, so cannot have DST rules");
            }
            if (this.ruleList.size() >= 2000) {
                throw new IllegalStateException("Window has reached the maximum number of allowed rules");
            }
            if (i12 == 999999999) {
                i12 = i11;
                z11 = true;
            } else {
                z11 = false;
            }
            for (int i16 = i11; i16 <= i12; i16++) {
                TZRule tZRule = ZoneRulesBuilder.this.new TZRule(i16, month, i13, dayOfWeek, localTime, i14, timeDefinition, i15);
                if (z11) {
                    this.lastRuleList.add(tZRule);
                    this.maxLastRuleStartYear = Math.max(i11, this.maxLastRuleStartYear);
                } else {
                    this.ruleList.add(tZRule);
                }
            }
        }

        public ZoneOffset createWallOffset(int i11) {
            return ZoneOffset.ofTotalSeconds(this.standardOffset.getTotalSeconds() + i11);
        }

        public boolean isSingleWindowStandardOffset() {
            return this.windowEnd.equals(LocalDateTime.MAX) && this.timeDefinition == ZoneOffsetTransitionRule.TimeDefinition.WALL && this.fixedSavingAmountSecs == null && this.lastRuleList.isEmpty() && this.ruleList.isEmpty();
        }

        public void setFixedSavings(int i11) {
            if (this.ruleList.size() > 0 || this.lastRuleList.size() > 0) {
                throw new IllegalStateException("Window has DST rules, so cannot have fixed savings");
            }
            this.fixedSavingAmountSecs = Integer.valueOf(i11);
        }

        public void tidy(int i11) {
            if (this.lastRuleList.size() == 1) {
                throw new IllegalStateException("Cannot have only one rule defined as being forever");
            }
            if (this.windowEnd.equals(LocalDateTime.MAX)) {
                this.maxLastRuleStartYear = Math.max(this.maxLastRuleStartYear, i11) + 1;
                for (TZRule tZRule : this.lastRuleList) {
                    addRule(tZRule.year, this.maxLastRuleStartYear, tZRule.month, tZRule.dayOfMonthIndicator, tZRule.dayOfWeek, tZRule.time, tZRule.adjustDays, tZRule.timeDefinition, tZRule.savingAmountSecs);
                    tZRule.year = this.maxLastRuleStartYear + 1;
                }
                int i12 = this.maxLastRuleStartYear;
                if (i12 == 999999999) {
                    this.lastRuleList.clear();
                } else {
                    this.maxLastRuleStartYear = i12 + 1;
                }
            } else {
                int year = this.windowEnd.getYear();
                for (TZRule tZRule2 : this.lastRuleList) {
                    addRule(tZRule2.year, year + 1, tZRule2.month, tZRule2.dayOfMonthIndicator, tZRule2.dayOfWeek, tZRule2.time, tZRule2.adjustDays, tZRule2.timeDefinition, tZRule2.savingAmountSecs);
                }
                this.lastRuleList.clear();
                this.maxLastRuleStartYear = Year.MAX_VALUE;
            }
            Collections.sort(this.ruleList);
            Collections.sort(this.lastRuleList);
            if (this.ruleList.size() == 0 && this.fixedSavingAmountSecs == null) {
                this.fixedSavingAmountSecs = 0;
            }
        }

        public void validateWindowOrder(TZWindow tZWindow) {
            if (this.windowEnd.isBefore(tZWindow.windowEnd)) {
                throw new IllegalStateException("Windows must be added in date-time order: " + this.windowEnd + " < " + tZWindow.windowEnd);
            }
        }

        public long createDateTimeEpochSecond(int i11) {
            ZoneOffset zoneOffsetCreateWallOffset = createWallOffset(i11);
            return this.timeDefinition.createDateTime(this.windowEnd, this.standardOffset, zoneOffsetCreateWallOffset).toEpochSecond(zoneOffsetCreateWallOffset);
        }
    }

    public ZoneRulesBuilder addRuleToWindow(LocalDateTime localDateTime, ZoneOffsetTransitionRule.TimeDefinition timeDefinition, int i11) {
        Jdk8Methods.requireNonNull(localDateTime, "transitionDateTime");
        return addRuleToWindow(localDateTime.getYear(), localDateTime.getYear(), localDateTime.getMonth(), localDateTime.getDayOfMonth(), (DayOfWeek) null, localDateTime.toLocalTime(), false, timeDefinition, i11);
    }

    public ZoneRules toRules(String str) {
        return toRules(str, new HashMap());
    }

    public ZoneRulesBuilder addWindow(ZoneOffset zoneOffset, LocalDateTime localDateTime, ZoneOffsetTransitionRule.TimeDefinition timeDefinition) {
        Jdk8Methods.requireNonNull(zoneOffset, "standardOffset");
        Jdk8Methods.requireNonNull(localDateTime, "until");
        Jdk8Methods.requireNonNull(timeDefinition, "untilDefinition");
        TZWindow tZWindow = new TZWindow(zoneOffset, localDateTime, timeDefinition);
        if (this.windowList.size() > 0) {
            tZWindow.validateWindowOrder(this.windowList.get(r2.size() - 1));
        }
        this.windowList.add(tZWindow);
        return this;
    }

    public ZoneRulesBuilder addWindowForever(ZoneOffset zoneOffset) {
        return addWindow(zoneOffset, LocalDateTime.MAX, ZoneOffsetTransitionRule.TimeDefinition.WALL);
    }

    public <T> T deduplicate(T t11) {
        if (!this.deduplicateMap.containsKey(t11)) {
            this.deduplicateMap.put(t11, t11);
        }
        return (T) this.deduplicateMap.get(t11);
    }

    public ZoneRulesBuilder setFixedSavingsToWindow(int i11) {
        if (this.windowList.isEmpty()) {
            throw new IllegalStateException("Must add a window before setting the fixed savings");
        }
        this.windowList.get(r0.size() - 1).setFixedSavings(i11);
        return this;
    }

    public ZoneRules toRules(String str, Map<Object, Object> map) {
        TZWindow tZWindow;
        Jdk8Methods.requireNonNull(str, "zoneId");
        this.deduplicateMap = map;
        if (this.windowList.isEmpty()) {
            throw new IllegalStateException("No windows have been added to the builder");
        }
        ArrayList arrayList = new ArrayList(4);
        ArrayList arrayList2 = new ArrayList(256);
        ArrayList arrayList3 = new ArrayList(2);
        int i11 = 0;
        TZWindow tZWindow2 = this.windowList.get(0);
        ZoneOffset zoneOffset = tZWindow2.standardOffset;
        int iIntValue = tZWindow2.fixedSavingAmountSecs != null ? tZWindow2.fixedSavingAmountSecs.intValue() : 0;
        ZoneOffset zoneOffset2 = (ZoneOffset) deduplicate(ZoneOffset.ofTotalSeconds(zoneOffset.getTotalSeconds() + iIntValue));
        LocalDateTime localDateTime = (LocalDateTime) deduplicate(LocalDateTime.m158324of(Year.MIN_VALUE, 1, 1, 0, 0));
        ZoneOffset zoneOffset3 = zoneOffset2;
        for (TZWindow tZWindow3 : this.windowList) {
            tZWindow3.tidy(localDateTime.getYear());
            Integer numValueOf = tZWindow3.fixedSavingAmountSecs;
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(i11);
                for (TZRule tZRule : tZWindow3.ruleList) {
                    if (tZRule.toTransition(zoneOffset, iIntValue).toEpochSecond() > localDateTime.toEpochSecond(zoneOffset3)) {
                        break;
                    }
                    numValueOf = Integer.valueOf(tZRule.savingAmountSecs);
                }
            }
            if (!zoneOffset.equals(tZWindow3.standardOffset)) {
                arrayList.add(deduplicate(new ZoneOffsetTransition(LocalDateTime.ofEpochSecond(localDateTime.toEpochSecond(zoneOffset3), i11, zoneOffset), zoneOffset, tZWindow3.standardOffset)));
                zoneOffset = (ZoneOffset) deduplicate(tZWindow3.standardOffset);
            }
            ZoneOffset zoneOffset4 = (ZoneOffset) deduplicate(ZoneOffset.ofTotalSeconds(zoneOffset.getTotalSeconds() + numValueOf.intValue()));
            if (!zoneOffset3.equals(zoneOffset4)) {
                arrayList2.add((ZoneOffsetTransition) deduplicate(new ZoneOffsetTransition(localDateTime, zoneOffset3, zoneOffset4)));
            }
            iIntValue = numValueOf.intValue();
            for (TZRule tZRule2 : tZWindow3.ruleList) {
                ZoneOffsetTransition zoneOffsetTransition = (ZoneOffsetTransition) deduplicate(tZRule2.toTransition(zoneOffset, iIntValue));
                if (zoneOffsetTransition.toEpochSecond() >= localDateTime.toEpochSecond(zoneOffset3) && zoneOffsetTransition.toEpochSecond() < tZWindow3.createDateTimeEpochSecond(iIntValue)) {
                    tZWindow = tZWindow2;
                    if (!zoneOffsetTransition.getOffsetBefore().equals(zoneOffsetTransition.getOffsetAfter())) {
                        arrayList2.add(zoneOffsetTransition);
                        iIntValue = tZRule2.savingAmountSecs;
                    }
                } else {
                    tZWindow = tZWindow2;
                }
                tZWindow2 = tZWindow;
            }
            TZWindow tZWindow4 = tZWindow2;
            for (TZRule tZRule3 : tZWindow3.lastRuleList) {
                arrayList3.add((ZoneOffsetTransitionRule) deduplicate(tZRule3.toTransitionRule(zoneOffset, iIntValue)));
                iIntValue = tZRule3.savingAmountSecs;
            }
            zoneOffset3 = (ZoneOffset) deduplicate(tZWindow3.createWallOffset(iIntValue));
            localDateTime = (LocalDateTime) deduplicate(LocalDateTime.ofEpochSecond(tZWindow3.createDateTimeEpochSecond(iIntValue), 0, zoneOffset3));
            i11 = 0;
            tZWindow2 = tZWindow4;
        }
        return new StandardZoneRules(tZWindow2.standardOffset, zoneOffset2, arrayList, arrayList2, arrayList3);
    }

    public ZoneRulesBuilder addRuleToWindow(int i11, Month month, int i12, LocalTime localTime, boolean z11, ZoneOffsetTransitionRule.TimeDefinition timeDefinition, int i13) {
        return addRuleToWindow(i11, i11, month, i12, (DayOfWeek) null, localTime, z11, timeDefinition, i13);
    }

    public ZoneRulesBuilder addRuleToWindow(int i11, int i12, Month month, int i13, DayOfWeek dayOfWeek, LocalTime localTime, boolean z11, ZoneOffsetTransitionRule.TimeDefinition timeDefinition, int i14) {
        Jdk8Methods.requireNonNull(month, TypeAdapters.C2690526.f101421b);
        Jdk8Methods.requireNonNull(localTime, "time");
        Jdk8Methods.requireNonNull(timeDefinition, "timeDefinition");
        ChronoField chronoField = ChronoField.YEAR;
        chronoField.checkValidValue(i11);
        chronoField.checkValidValue(i12);
        if (i13 >= -28 && i13 <= 31 && i13 != 0) {
            if (z11 && !localTime.equals(LocalTime.MIDNIGHT)) {
                throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
            }
            if (!this.windowList.isEmpty()) {
                this.windowList.get(r0.size() - 1).addRule(i11, i12, month, i13, dayOfWeek, localTime, z11 ? 1 : 0, timeDefinition, i14);
                return this;
            }
            throw new IllegalStateException("Must add a window before adding a rule");
        }
        throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
    }

    public ZoneRulesBuilder addRuleToWindow(int i11, int i12, Month month, int i13, DayOfWeek dayOfWeek, LocalTime localTime, int i14, ZoneOffsetTransitionRule.TimeDefinition timeDefinition, int i15) {
        Jdk8Methods.requireNonNull(month, TypeAdapters.C2690526.f101421b);
        Jdk8Methods.requireNonNull(timeDefinition, "timeDefinition");
        ChronoField chronoField = ChronoField.YEAR;
        chronoField.checkValidValue(i11);
        chronoField.checkValidValue(i12);
        if (i13 >= -28 && i13 <= 31 && i13 != 0) {
            if (!this.windowList.isEmpty()) {
                this.windowList.get(r0.size() - 1).addRule(i11, i12, month, i13, dayOfWeek, localTime, i14, timeDefinition, i15);
                return this;
            }
            throw new IllegalStateException("Must add a window before adding a rule");
        }
        throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
    }
}
