package org.joda.time.base;

import java.io.Serializable;
import org.joda.time.Chronology;
import org.joda.time.DateTimeUtils;
import org.joda.time.Duration;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;
import org.joda.time.ReadWritablePeriod;
import org.joda.time.ReadableDuration;
import org.joda.time.ReadableInstant;
import org.joda.time.ReadablePartial;
import org.joda.time.ReadablePeriod;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.convert.ConverterManager;
import org.joda.time.convert.PeriodConverter;
import org.joda.time.field.FieldUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BasePeriod extends AbstractPeriod implements ReadablePeriod, Serializable {
    private static final ReadablePeriod DUMMY_PERIOD = new AbstractPeriod() { // from class: org.joda.time.base.BasePeriod.1
        @Override // org.joda.time.ReadablePeriod
        public int getValue(int i11) {
            return 0;
        }

        @Override // org.joda.time.ReadablePeriod
        public PeriodType getPeriodType() {
            return PeriodType.time();
        }
    };
    private static final long serialVersionUID = -2110953284060001145L;
    private final PeriodType iType;
    private final int[] iValues;

    public BasePeriod(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, PeriodType periodType) {
        this.iType = checkPeriodType(periodType);
        this.iValues = setPeriodInternal(i11, i12, i13, i14, i15, i16, i17, i18);
    }

    private void setPeriodInternal(ReadablePeriod readablePeriod) {
        int[] iArr = new int[size()];
        int size = readablePeriod.size();
        for (int i11 = 0; i11 < size; i11++) {
            checkAndUpdate(readablePeriod.getFieldType(i11), iArr, readablePeriod.getValue(i11));
        }
        setValues(iArr);
    }

    public void setPeriod(ReadablePeriod readablePeriod) {
        if (readablePeriod == null) {
            setValues(new int[size()]);
        } else {
            setPeriodInternal(readablePeriod);
        }
    }

    public void addField(DurationFieldType durationFieldType, int i11) {
        addFieldInto(this.iValues, durationFieldType, i11);
    }

    public void addPeriod(ReadablePeriod readablePeriod) {
        if (readablePeriod != null) {
            setValues(addPeriodInto(getValues(), readablePeriod));
        }
    }

    @Override // org.joda.time.ReadablePeriod
    public PeriodType getPeriodType() {
        return this.iType;
    }

    @Override // org.joda.time.ReadablePeriod
    public int getValue(int i11) {
        return this.iValues[i11];
    }

    public void mergePeriod(ReadablePeriod readablePeriod) {
        if (readablePeriod != null) {
            setValues(mergePeriodInto(getValues(), readablePeriod));
        }
    }

    public void setField(DurationFieldType durationFieldType, int i11) {
        setFieldInto(this.iValues, durationFieldType, i11);
    }

    public void setValue(int i11, int i12) {
        this.iValues[i11] = i12;
    }

    public void setValues(int[] iArr) {
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    private void checkAndUpdate(DurationFieldType durationFieldType, int[] iArr, int i11) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf == -1) {
            if (i11 == 0) {
                return;
            }
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType.getName() + "'");
        }
        iArr[iIndexOf] = i11;
    }

    public void addFieldInto(int[] iArr, DurationFieldType durationFieldType, int i11) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf == -1) {
            if (i11 == 0 && durationFieldType != null) {
                return;
            }
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType + "'");
        }
        iArr[iIndexOf] = FieldUtils.safeAdd(iArr[iIndexOf], i11);
    }

    public int[] addPeriodInto(int[] iArr, ReadablePeriod readablePeriod) {
        int size = readablePeriod.size();
        for (int i11 = 0; i11 < size; i11++) {
            DurationFieldType fieldType = readablePeriod.getFieldType(i11);
            int value = readablePeriod.getValue(i11);
            if (value != 0) {
                int iIndexOf = indexOf(fieldType);
                if (iIndexOf != -1) {
                    iArr[iIndexOf] = FieldUtils.safeAdd(getValue(iIndexOf), value);
                } else {
                    throw new IllegalArgumentException("Period does not support field '" + fieldType.getName() + "'");
                }
            }
        }
        return iArr;
    }

    public PeriodType checkPeriodType(PeriodType periodType) {
        return DateTimeUtils.getPeriodType(periodType);
    }

    public int[] mergePeriodInto(int[] iArr, ReadablePeriod readablePeriod) {
        int size = readablePeriod.size();
        for (int i11 = 0; i11 < size; i11++) {
            checkAndUpdate(readablePeriod.getFieldType(i11), iArr, readablePeriod.getValue(i11));
        }
        return iArr;
    }

    public void setFieldInto(int[] iArr, DurationFieldType durationFieldType, int i11) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf == -1) {
            if (i11 == 0 && durationFieldType != null) {
                return;
            }
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType + "'");
        }
        iArr[iIndexOf] = i11;
    }

    public void setPeriod(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        setValues(setPeriodInternal(i11, i12, i13, i14, i15, i16, i17, i18));
    }

    public Duration toDurationFrom(ReadableInstant readableInstant) {
        long instantMillis = DateTimeUtils.getInstantMillis(readableInstant);
        return new Duration(instantMillis, DateTimeUtils.getInstantChronology(readableInstant).add(this, instantMillis, 1));
    }

    public Duration toDurationTo(ReadableInstant readableInstant) {
        long instantMillis = DateTimeUtils.getInstantMillis(readableInstant);
        return new Duration(DateTimeUtils.getInstantChronology(readableInstant).add(this, instantMillis, -1), instantMillis);
    }

    public BasePeriod(long j11, long j12, PeriodType periodType, Chronology chronology) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        Chronology chronology2 = DateTimeUtils.getChronology(chronology);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = chronology2.get(this, j11, j12);
    }

    private int[] setPeriodInternal(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int[] iArr = new int[size()];
        checkAndUpdate(DurationFieldType.years(), iArr, i11);
        checkAndUpdate(DurationFieldType.months(), iArr, i12);
        checkAndUpdate(DurationFieldType.weeks(), iArr, i13);
        checkAndUpdate(DurationFieldType.days(), iArr, i14);
        checkAndUpdate(DurationFieldType.hours(), iArr, i15);
        checkAndUpdate(DurationFieldType.minutes(), iArr, i16);
        checkAndUpdate(DurationFieldType.seconds(), iArr, i17);
        checkAndUpdate(DurationFieldType.millis(), iArr, i18);
        return iArr;
    }

    public BasePeriod(ReadableInstant readableInstant, ReadableInstant readableInstant2, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        if (readableInstant == null && readableInstant2 == null) {
            this.iType = periodTypeCheckPeriodType;
            this.iValues = new int[size()];
            return;
        }
        long instantMillis = DateTimeUtils.getInstantMillis(readableInstant);
        long instantMillis2 = DateTimeUtils.getInstantMillis(readableInstant2);
        Chronology intervalChronology = DateTimeUtils.getIntervalChronology(readableInstant, readableInstant2);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = intervalChronology.get(this, instantMillis, instantMillis2);
    }

    public BasePeriod(ReadablePartial readablePartial, ReadablePartial readablePartial2, PeriodType periodType) {
        if (readablePartial != null && readablePartial2 != null) {
            if ((readablePartial instanceof BaseLocal) && (readablePartial2 instanceof BaseLocal) && readablePartial.getClass() == readablePartial2.getClass()) {
                PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
                long localMillis = ((BaseLocal) readablePartial).getLocalMillis();
                long localMillis2 = ((BaseLocal) readablePartial2).getLocalMillis();
                Chronology chronology = DateTimeUtils.getChronology(readablePartial.getChronology());
                this.iType = periodTypeCheckPeriodType;
                this.iValues = chronology.get(this, localMillis, localMillis2);
                return;
            }
            if (readablePartial.size() == readablePartial2.size()) {
                int size = readablePartial.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (readablePartial.getFieldType(i11) != readablePartial2.getFieldType(i11)) {
                        throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
                    }
                }
                if (DateTimeUtils.isContiguous(readablePartial)) {
                    this.iType = checkPeriodType(periodType);
                    Chronology chronologyWithUTC = DateTimeUtils.getChronology(readablePartial.getChronology()).withUTC();
                    this.iValues = chronologyWithUTC.get(this, chronologyWithUTC.set(readablePartial, 0L), chronologyWithUTC.set(readablePartial2, 0L));
                    return;
                }
                throw new IllegalArgumentException("ReadablePartial objects must be contiguous");
            }
            throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
        }
        throw new IllegalArgumentException("ReadablePartial objects must not be null");
    }

    public BasePeriod(ReadableInstant readableInstant, ReadableDuration readableDuration, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long instantMillis = DateTimeUtils.getInstantMillis(readableInstant);
        long jSafeAdd = FieldUtils.safeAdd(instantMillis, DateTimeUtils.getDurationMillis(readableDuration));
        Chronology instantChronology = DateTimeUtils.getInstantChronology(readableInstant);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = instantChronology.get(this, instantMillis, jSafeAdd);
    }

    public BasePeriod(ReadableDuration readableDuration, ReadableInstant readableInstant, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long durationMillis = DateTimeUtils.getDurationMillis(readableDuration);
        long instantMillis = DateTimeUtils.getInstantMillis(readableInstant);
        long jSafeSubtract = FieldUtils.safeSubtract(instantMillis, durationMillis);
        Chronology instantChronology = DateTimeUtils.getInstantChronology(readableInstant);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = instantChronology.get(this, jSafeSubtract, instantMillis);
    }

    public BasePeriod(long j11) {
        this.iType = PeriodType.standard();
        int[] iArr = ISOChronology.getInstanceUTC().get(DUMMY_PERIOD, j11);
        int[] iArr2 = new int[8];
        this.iValues = iArr2;
        System.arraycopy(iArr, 0, iArr2, 4, 4);
    }

    public BasePeriod(long j11, PeriodType periodType, Chronology chronology) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        Chronology chronology2 = DateTimeUtils.getChronology(chronology);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = chronology2.get(this, j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BasePeriod(Object obj, PeriodType periodType, Chronology chronology) {
        PeriodConverter periodConverter = ConverterManager.getInstance().getPeriodConverter(obj);
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType == null ? periodConverter.getPeriodType(obj) : periodType);
        this.iType = periodTypeCheckPeriodType;
        if (this instanceof ReadWritablePeriod) {
            this.iValues = new int[size()];
            periodConverter.setInto((ReadWritablePeriod) this, obj, DateTimeUtils.getChronology(chronology));
        } else {
            this.iValues = new MutablePeriod(obj, periodTypeCheckPeriodType, chronology).getValues();
        }
    }

    public BasePeriod(int[] iArr, PeriodType periodType) {
        this.iType = periodType;
        this.iValues = iArr;
    }
}
