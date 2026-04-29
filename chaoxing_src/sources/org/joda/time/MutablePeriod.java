package org.joda.time;

import java.io.Serializable;
import org.joda.convert.FromString;
import org.joda.time.base.BasePeriod;
import org.joda.time.field.FieldUtils;
import org.joda.time.format.ISOPeriodFormat;
import org.joda.time.format.PeriodFormatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MutablePeriod extends BasePeriod implements ReadWritablePeriod, Cloneable, Serializable {
    private static final long serialVersionUID = 3436451121567212165L;

    public MutablePeriod() {
        super(0L, (PeriodType) null, (Chronology) null);
    }

    @FromString
    public static MutablePeriod parse(String str) {
        return parse(str, ISOPeriodFormat.standard());
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(DurationFieldType durationFieldType, int i11) {
        super.addField(durationFieldType, i11);
    }

    @Override // org.joda.time.base.BasePeriod, org.joda.time.ReadWritablePeriod
    public void setPeriod(ReadablePeriod readablePeriod) {
        super.setPeriod(readablePeriod);
    }

    public MutablePeriod(PeriodType periodType) {
        super(0L, periodType, (Chronology) null);
    }

    public static MutablePeriod parse(String str, PeriodFormatter periodFormatter) {
        return periodFormatter.parsePeriod(str).toMutablePeriod();
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(ReadablePeriod readablePeriod) {
        super.addPeriod(readablePeriod);
    }

    @Override // org.joda.time.base.BasePeriod, org.joda.time.ReadWritablePeriod
    public void setPeriod(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        super.setPeriod(i11, i12, i13, i14, i15, i16, i17, i18);
    }

    public MutablePeriod(int i11, int i12, int i13, int i14) {
        super(0, 0, 0, 0, i11, i12, i13, i14, PeriodType.standard());
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        setPeriod(FieldUtils.safeAdd(getYears(), i11), FieldUtils.safeAdd(getMonths(), i12), FieldUtils.safeAdd(getWeeks(), i13), FieldUtils.safeAdd(getDays(), i14), FieldUtils.safeAdd(getHours(), i15), FieldUtils.safeAdd(getMinutes(), i16), FieldUtils.safeAdd(getSeconds(), i17), FieldUtils.safeAdd(getMillis(), i18));
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addDays(int i11) {
        super.addField(DurationFieldType.days(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addHours(int i11) {
        super.addField(DurationFieldType.hours(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addMillis(int i11) {
        super.addField(DurationFieldType.millis(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addMinutes(int i11) {
        super.addField(DurationFieldType.minutes(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addMonths(int i11) {
        super.addField(DurationFieldType.months(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addSeconds(int i11) {
        super.addField(DurationFieldType.seconds(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addWeeks(int i11) {
        super.addField(DurationFieldType.weeks(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addYears(int i11) {
        super.addField(DurationFieldType.years(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void clear() {
        super.setValues(new int[size()]);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public MutablePeriod copy() {
        return (MutablePeriod) clone();
    }

    public int getDays() {
        return getPeriodType().getIndexedField(this, PeriodType.DAY_INDEX);
    }

    public int getHours() {
        return getPeriodType().getIndexedField(this, PeriodType.HOUR_INDEX);
    }

    public int getMillis() {
        return getPeriodType().getIndexedField(this, PeriodType.MILLI_INDEX);
    }

    public int getMinutes() {
        return getPeriodType().getIndexedField(this, PeriodType.MINUTE_INDEX);
    }

    public int getMonths() {
        return getPeriodType().getIndexedField(this, PeriodType.MONTH_INDEX);
    }

    public int getSeconds() {
        return getPeriodType().getIndexedField(this, PeriodType.SECOND_INDEX);
    }

    public int getWeeks() {
        return getPeriodType().getIndexedField(this, PeriodType.WEEK_INDEX);
    }

    public int getYears() {
        return getPeriodType().getIndexedField(this, PeriodType.YEAR_INDEX);
    }

    @Override // org.joda.time.base.BasePeriod
    public void mergePeriod(ReadablePeriod readablePeriod) {
        super.mergePeriod(readablePeriod);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void set(DurationFieldType durationFieldType, int i11) {
        super.setField(durationFieldType, i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setDays(int i11) {
        super.setField(DurationFieldType.days(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setHours(int i11) {
        super.setField(DurationFieldType.hours(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setMillis(int i11) {
        super.setField(DurationFieldType.millis(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setMinutes(int i11) {
        super.setField(DurationFieldType.minutes(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setMonths(int i11) {
        super.setField(DurationFieldType.months(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setPeriod(ReadableInterval readableInterval) {
        if (readableInterval == null) {
            setPeriod(0L);
        } else {
            setPeriod(readableInterval.getStartMillis(), readableInterval.getEndMillis(), DateTimeUtils.getChronology(readableInterval.getChronology()));
        }
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setSeconds(int i11) {
        super.setField(DurationFieldType.seconds(), i11);
    }

    @Override // org.joda.time.base.BasePeriod, org.joda.time.ReadWritablePeriod
    public void setValue(int i11, int i12) {
        super.setValue(i11, i12);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setWeeks(int i11) {
        super.setField(DurationFieldType.weeks(), i11);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setYears(int i11) {
        super.setField(DurationFieldType.years(), i11);
    }

    public MutablePeriod(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        super(i11, i12, i13, i14, i15, i16, i17, i18, PeriodType.standard());
    }

    public MutablePeriod(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, PeriodType periodType) {
        super(i11, i12, i13, i14, i15, i16, i17, i18, periodType);
    }

    public MutablePeriod(long j11) {
        super(j11);
    }

    public void setPeriod(ReadableInstant readableInstant, ReadableInstant readableInstant2) {
        if (readableInstant == readableInstant2) {
            setPeriod(0L);
        } else {
            setPeriod(DateTimeUtils.getInstantMillis(readableInstant), DateTimeUtils.getInstantMillis(readableInstant2), DateTimeUtils.getIntervalChronology(readableInstant, readableInstant2));
        }
    }

    public MutablePeriod(long j11, PeriodType periodType) {
        super(j11, periodType, (Chronology) null);
    }

    public MutablePeriod(long j11, Chronology chronology) {
        super(j11, (PeriodType) null, chronology);
    }

    public MutablePeriod(long j11, PeriodType periodType, Chronology chronology) {
        super(j11, periodType, chronology);
    }

    public MutablePeriod(long j11, long j12) {
        super(j11, j12, null, null);
    }

    public MutablePeriod(long j11, long j12, PeriodType periodType) {
        super(j11, j12, periodType, null);
    }

    public void setPeriod(long j11, long j12) {
        setPeriod(j11, j12, null);
    }

    public MutablePeriod(long j11, long j12, Chronology chronology) {
        super(j11, j12, null, chronology);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(ReadableInterval readableInterval) {
        if (readableInterval != null) {
            add(readableInterval.toPeriod(getPeriodType()));
        }
    }

    public void setPeriod(long j11, long j12, Chronology chronology) {
        setValues(DateTimeUtils.getChronology(chronology).get(this, j11, j12));
    }

    public MutablePeriod(long j11, long j12, PeriodType periodType, Chronology chronology) {
        super(j11, j12, periodType, chronology);
    }

    public void add(ReadableDuration readableDuration) {
        if (readableDuration != null) {
            add(new Period(readableDuration.getMillis(), getPeriodType()));
        }
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableInstant readableInstant2) {
        super(readableInstant, readableInstant2, (PeriodType) null);
    }

    public void add(long j11) {
        add(new Period(j11, getPeriodType()));
    }

    public void setPeriod(ReadableDuration readableDuration) {
        setPeriod(readableDuration, (Chronology) null);
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableInstant readableInstant2, PeriodType periodType) {
        super(readableInstant, readableInstant2, periodType);
    }

    public void add(long j11, Chronology chronology) {
        add(new Period(j11, getPeriodType(), chronology));
    }

    public void setPeriod(ReadableDuration readableDuration, Chronology chronology) {
        setPeriod(DateTimeUtils.getDurationMillis(readableDuration), chronology);
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableDuration readableDuration) {
        super(readableInstant, readableDuration, (PeriodType) null);
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableDuration readableDuration, PeriodType periodType) {
        super(readableInstant, readableDuration, periodType);
    }

    public void setPeriod(long j11) {
        setPeriod(j11, (Chronology) null);
    }

    public MutablePeriod(ReadableDuration readableDuration, ReadableInstant readableInstant) {
        super(readableDuration, readableInstant, (PeriodType) null);
    }

    public void setPeriod(long j11, Chronology chronology) {
        setValues(DateTimeUtils.getChronology(chronology).get(this, j11));
    }

    public MutablePeriod(ReadableDuration readableDuration, ReadableInstant readableInstant, PeriodType periodType) {
        super(readableDuration, readableInstant, periodType);
    }

    public MutablePeriod(Object obj) {
        super(obj, (PeriodType) null, (Chronology) null);
    }

    public MutablePeriod(Object obj, PeriodType periodType) {
        super(obj, periodType, (Chronology) null);
    }

    public MutablePeriod(Object obj, Chronology chronology) {
        super(obj, (PeriodType) null, chronology);
    }

    public MutablePeriod(Object obj, PeriodType periodType, Chronology chronology) {
        super(obj, periodType, chronology);
    }
}
