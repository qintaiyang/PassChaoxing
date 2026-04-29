package org.joda.time;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface ReadWritableInstant extends ReadableInstant {
    void add(long j11);

    void add(DurationFieldType durationFieldType, int i11);

    void add(ReadableDuration readableDuration);

    void add(ReadableDuration readableDuration, int i11);

    void add(ReadablePeriod readablePeriod);

    void add(ReadablePeriod readablePeriod, int i11);

    void set(DateTimeFieldType dateTimeFieldType, int i11);

    void setChronology(Chronology chronology);

    void setMillis(long j11);

    void setMillis(ReadableInstant readableInstant);

    void setZone(DateTimeZone dateTimeZone);

    void setZoneRetainFields(DateTimeZone dateTimeZone);
}
