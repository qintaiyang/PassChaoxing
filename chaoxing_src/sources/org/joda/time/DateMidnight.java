package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Locale;
import org.joda.convert.FromString;
import org.joda.time.base.BaseDateTime;
import org.joda.time.field.AbstractReadableInstantFieldProperty;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.ISODateTimeFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DateMidnight extends BaseDateTime implements ReadableDateTime, Serializable {
    private static final long serialVersionUID = 156371964018738L;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = 257629620;
        private DateTimeField iField;
        private DateMidnight iInstant;

        public DateMidnight addToCopy(int i11) {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.add(dateMidnight.getMillis(), i11));
        }

        public DateMidnight setCopy(int i11) {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.set(dateMidnight.getMillis(), i11));
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.getType());
        }

        public DateMidnight addToCopy(long j11) {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.add(dateMidnight.getMillis(), j11));
        }

        public DateMidnight addWrapFieldToCopy(int i11) {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.addWrapField(dateMidnight.getMillis(), i11));
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public Chronology getChronology() {
            return this.iInstant.getChronology();
        }

        public DateMidnight getDateMidnight() {
            return this.iInstant;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public DateTimeField getField() {
            return this.iField;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public long getMillis() {
            return this.iInstant.getMillis();
        }

        public DateMidnight roundCeilingCopy() {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.roundCeiling(dateMidnight.getMillis()));
        }

        public DateMidnight roundFloorCopy() {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.roundFloor(dateMidnight.getMillis()));
        }

        public DateMidnight roundHalfCeilingCopy() {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.roundHalfCeiling(dateMidnight.getMillis()));
        }

        public DateMidnight roundHalfEvenCopy() {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.roundHalfEven(dateMidnight.getMillis()));
        }

        public DateMidnight roundHalfFloorCopy() {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.roundHalfFloor(dateMidnight.getMillis()));
        }

        public DateMidnight setCopy(String str, Locale locale) {
            DateMidnight dateMidnight = this.iInstant;
            return dateMidnight.withMillis(this.iField.set(dateMidnight.getMillis(), str, locale));
        }

        public Property(DateMidnight dateMidnight, DateTimeField dateTimeField) {
            this.iInstant = dateMidnight;
            this.iField = dateTimeField;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iInstant = (DateMidnight) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).getField(this.iInstant.getChronology());
        }

        public DateMidnight setCopy(String str) {
            return setCopy(str, null);
        }

        public DateMidnight withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public DateMidnight withMinimumValue() {
            return setCopy(getMinimumValue());
        }
    }

    public DateMidnight() {
    }

    public static DateMidnight now() {
        return new DateMidnight();
    }

    @FromString
    public static DateMidnight parse(String str) {
        return parse(str, ISODateTimeFormat.dateTimeParser().withOffsetParsed());
    }

    public DateMidnight minus(long j11) {
        return withDurationAdded(j11, -1);
    }

    public DateMidnight plus(long j11) {
        return withDurationAdded(j11, 1);
    }

    public DateMidnight withDurationAdded(long j11, int i11) {
        return (j11 == 0 || i11 == 0) ? this : withMillis(getChronology().add(getMillis(), j11, i11));
    }

    public DateMidnight(DateTimeZone dateTimeZone) {
        super(dateTimeZone);
    }

    public static DateMidnight now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new DateMidnight(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    public static DateMidnight parse(String str, DateTimeFormatter dateTimeFormatter) {
        return dateTimeFormatter.parseDateTime(str).toDateMidnight();
    }

    public Property centuryOfEra() {
        return new Property(this, getChronology().centuryOfEra());
    }

    public Property dayOfMonth() {
        return new Property(this, getChronology().dayOfMonth());
    }

    public Property dayOfWeek() {
        return new Property(this, getChronology().dayOfWeek());
    }

    public Property dayOfYear() {
        return new Property(this, getChronology().dayOfYear());
    }

    public Property era() {
        return new Property(this, getChronology().era());
    }

    public DateMidnight minus(ReadableDuration readableDuration) {
        return withDurationAdded(readableDuration, -1);
    }

    public DateMidnight minusDays(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().days().subtract(getMillis(), i11));
    }

    public DateMidnight minusMonths(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().months().subtract(getMillis(), i11));
    }

    public DateMidnight minusWeeks(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().weeks().subtract(getMillis(), i11));
    }

    public DateMidnight minusYears(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().years().subtract(getMillis(), i11));
    }

    public Property monthOfYear() {
        return new Property(this, getChronology().monthOfYear());
    }

    public DateMidnight plus(ReadableDuration readableDuration) {
        return withDurationAdded(readableDuration, 1);
    }

    public DateMidnight plusDays(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().days().add(getMillis(), i11));
    }

    public DateMidnight plusMonths(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().months().add(getMillis(), i11));
    }

    public DateMidnight plusWeeks(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().weeks().add(getMillis(), i11));
    }

    public DateMidnight plusYears(int i11) {
        return i11 == 0 ? this : withMillis(getChronology().years().add(getMillis(), i11));
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        }
        DateTimeField field = dateTimeFieldType.getField(getChronology());
        if (field.isSupported()) {
            return new Property(this, field);
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public LocalDate toLocalDate() {
        return new LocalDate(getMillis(), getChronology());
    }

    @Deprecated
    public YearMonthDay toYearMonthDay() {
        return new YearMonthDay(getMillis(), getChronology());
    }

    public Property weekOfWeekyear() {
        return new Property(this, getChronology().weekOfWeekyear());
    }

    public Property weekyear() {
        return new Property(this, getChronology().weekyear());
    }

    public DateMidnight withField(DateTimeFieldType dateTimeFieldType, int i11) {
        if (dateTimeFieldType != null) {
            return withMillis(dateTimeFieldType.getField(getChronology()).set(getMillis(), i11));
        }
        throw new IllegalArgumentException("Field must not be null");
    }

    public DateMidnight withFieldAdded(DurationFieldType durationFieldType, int i11) {
        if (durationFieldType != null) {
            return i11 == 0 ? this : withMillis(durationFieldType.getField(getChronology()).add(getMillis(), i11));
        }
        throw new IllegalArgumentException("Field must not be null");
    }

    public DateMidnight withFields(ReadablePartial readablePartial) {
        return readablePartial == null ? this : withMillis(getChronology().set(readablePartial, getMillis()));
    }

    public DateMidnight withPeriodAdded(ReadablePeriod readablePeriod, int i11) {
        return (readablePeriod == null || i11 == 0) ? this : withMillis(getChronology().add(readablePeriod, getMillis(), i11));
    }

    public Property year() {
        return new Property(this, getChronology().year());
    }

    public Property yearOfCentury() {
        return new Property(this, getChronology().yearOfCentury());
    }

    public Property yearOfEra() {
        return new Property(this, getChronology().yearOfEra());
    }

    public DateMidnight(Chronology chronology) {
        super(chronology);
    }

    @Override // org.joda.time.base.BaseDateTime
    public long checkInstant(long j11, Chronology chronology) {
        return chronology.dayOfMonth().roundFloor(j11);
    }

    public DateMidnight minus(ReadablePeriod readablePeriod) {
        return withPeriodAdded(readablePeriod, -1);
    }

    public DateMidnight plus(ReadablePeriod readablePeriod) {
        return withPeriodAdded(readablePeriod, 1);
    }

    public Interval toInterval() {
        Chronology chronology = getChronology();
        long millis = getMillis();
        return new Interval(millis, DurationFieldType.days().getField(chronology).add(millis, 1), chronology);
    }

    public DateMidnight withCenturyOfEra(int i11) {
        return withMillis(getChronology().centuryOfEra().set(getMillis(), i11));
    }

    public DateMidnight withChronology(Chronology chronology) {
        if (chronology == getChronology()) {
            return this;
        }
        return new DateMidnight(getMillis(), chronology);
    }

    public DateMidnight withDayOfMonth(int i11) {
        return withMillis(getChronology().dayOfMonth().set(getMillis(), i11));
    }

    public DateMidnight withDayOfWeek(int i11) {
        return withMillis(getChronology().dayOfWeek().set(getMillis(), i11));
    }

    public DateMidnight withDayOfYear(int i11) {
        return withMillis(getChronology().dayOfYear().set(getMillis(), i11));
    }

    public DateMidnight withDurationAdded(ReadableDuration readableDuration, int i11) {
        return (readableDuration == null || i11 == 0) ? this : withDurationAdded(readableDuration.getMillis(), i11);
    }

    public DateMidnight withEra(int i11) {
        return withMillis(getChronology().era().set(getMillis(), i11));
    }

    public DateMidnight withMillis(long j11) {
        Chronology chronology = getChronology();
        long jCheckInstant = checkInstant(j11, chronology);
        if (jCheckInstant == getMillis()) {
            return this;
        }
        return new DateMidnight(jCheckInstant, chronology);
    }

    public DateMidnight withMonthOfYear(int i11) {
        return withMillis(getChronology().monthOfYear().set(getMillis(), i11));
    }

    public DateMidnight withWeekOfWeekyear(int i11) {
        return withMillis(getChronology().weekOfWeekyear().set(getMillis(), i11));
    }

    public DateMidnight withWeekyear(int i11) {
        return withMillis(getChronology().weekyear().set(getMillis(), i11));
    }

    public DateMidnight withYear(int i11) {
        return withMillis(getChronology().year().set(getMillis(), i11));
    }

    public DateMidnight withYearOfCentury(int i11) {
        return withMillis(getChronology().yearOfCentury().set(getMillis(), i11));
    }

    public DateMidnight withYearOfEra(int i11) {
        return withMillis(getChronology().yearOfEra().set(getMillis(), i11));
    }

    public DateMidnight withZoneRetainFields(DateTimeZone dateTimeZone) {
        DateTimeZone zone = DateTimeUtils.getZone(dateTimeZone);
        DateTimeZone zone2 = DateTimeUtils.getZone(getZone());
        if (zone == zone2) {
            return this;
        }
        return new DateMidnight(zone2.getMillisKeepLocal(zone, getMillis()), getChronology().withZone(zone));
    }

    public DateMidnight(long j11) {
        super(j11);
    }

    public static DateMidnight now(Chronology chronology) {
        if (chronology != null) {
            return new DateMidnight(chronology);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    public DateMidnight(long j11, DateTimeZone dateTimeZone) {
        super(j11, dateTimeZone);
    }

    public DateMidnight(long j11, Chronology chronology) {
        super(j11, chronology);
    }

    public DateMidnight(Object obj) {
        super(obj, (Chronology) null);
    }

    public DateMidnight(Object obj, DateTimeZone dateTimeZone) {
        super(obj, dateTimeZone);
    }

    public DateMidnight(Object obj, Chronology chronology) {
        super(obj, DateTimeUtils.getChronology(chronology));
    }

    public DateMidnight(int i11, int i12, int i13) {
        super(i11, i12, i13, 0, 0, 0, 0);
    }

    public DateMidnight(int i11, int i12, int i13, DateTimeZone dateTimeZone) {
        super(i11, i12, i13, 0, 0, 0, 0, dateTimeZone);
    }

    public DateMidnight(int i11, int i12, int i13, Chronology chronology) {
        super(i11, i12, i13, 0, 0, 0, 0, chronology);
    }
}
