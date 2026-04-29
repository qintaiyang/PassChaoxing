package org.joda.time;

import java.io.Serializable;
import java.math.RoundingMode;
import org.joda.convert.FromString;
import org.joda.time.base.BaseDuration;
import org.joda.time.field.FieldUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Duration extends BaseDuration implements ReadableDuration, Serializable {
    public static final Duration ZERO = new Duration(0);
    private static final long serialVersionUID = 2471658376918L;

    public Duration(long j11) {
        super(j11);
    }

    public Duration dividedBy(long j11) {
        return j11 == 1 ? this : new Duration(FieldUtils.safeDivide(getMillis(), j11));
    }

    public Duration minus(long j11) {
        return withDurationAdded(j11, -1);
    }

    public Duration plus(long j11) {
        return withDurationAdded(j11, 1);
    }

    public Duration withDurationAdded(long j11, int i11) {
        if (j11 == 0 || i11 == 0) {
            return this;
        }
        return new Duration(FieldUtils.safeAdd(getMillis(), FieldUtils.safeMultiply(j11, i11)));
    }

    public Duration(long j11, long j12) {
        super(j11, j12);
    }

    public static Duration millis(long j11) {
        return j11 == 0 ? ZERO : new Duration(j11);
    }

    @FromString
    public static Duration parse(String str) {
        return new Duration(str);
    }

    public static Duration standardDays(long j11) {
        return j11 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j11, DateTimeConstants.MILLIS_PER_DAY));
    }

    public static Duration standardHours(long j11) {
        return j11 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j11, DateTimeConstants.MILLIS_PER_HOUR));
    }

    public static Duration standardMinutes(long j11) {
        return j11 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j11, 60000));
    }

    public static Duration standardSeconds(long j11) {
        return j11 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j11, 1000));
    }

    public Duration dividedBy(long j11, RoundingMode roundingMode) {
        return j11 == 1 ? this : new Duration(FieldUtils.safeDivide(getMillis(), j11, roundingMode));
    }

    public Duration minus(ReadableDuration readableDuration) {
        return readableDuration == null ? this : withDurationAdded(readableDuration.getMillis(), -1);
    }

    public Duration multipliedBy(long j11) {
        return j11 == 1 ? this : new Duration(FieldUtils.safeMultiply(getMillis(), j11));
    }

    public Duration plus(ReadableDuration readableDuration) {
        return readableDuration == null ? this : withDurationAdded(readableDuration.getMillis(), 1);
    }

    public Duration(ReadableInstant readableInstant, ReadableInstant readableInstant2) {
        super(readableInstant, readableInstant2);
    }

    public Duration abs() {
        if (getMillis() < 0) {
            return negated();
        }
        return this;
    }

    public long getStandardDays() {
        return getMillis() / 86400000;
    }

    public long getStandardHours() {
        return getMillis() / 3600000;
    }

    public long getStandardMinutes() {
        return getMillis() / 60000;
    }

    public long getStandardSeconds() {
        return getMillis() / 1000;
    }

    public Duration negated() {
        if (getMillis() != Long.MIN_VALUE) {
            return new Duration(-getMillis());
        }
        throw new ArithmeticException("Negation of this duration would overflow");
    }

    public Days toStandardDays() {
        return Days.days(FieldUtils.safeToInt(getStandardDays()));
    }

    public Hours toStandardHours() {
        return Hours.hours(FieldUtils.safeToInt(getStandardHours()));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(FieldUtils.safeToInt(getStandardMinutes()));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(FieldUtils.safeToInt(getStandardSeconds()));
    }

    public Duration withMillis(long j11) {
        if (j11 == getMillis()) {
            return this;
        }
        return new Duration(j11);
    }

    public Duration(Object obj) {
        super(obj);
    }

    public Duration withDurationAdded(ReadableDuration readableDuration, int i11) {
        return (readableDuration == null || i11 == 0) ? this : withDurationAdded(readableDuration.getMillis(), i11);
    }

    @Override // org.joda.time.base.AbstractDuration, org.joda.time.ReadableDuration
    public Duration toDuration() {
        return this;
    }
}
