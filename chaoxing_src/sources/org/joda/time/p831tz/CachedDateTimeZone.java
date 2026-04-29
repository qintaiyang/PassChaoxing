package org.joda.time.p831tz;

import org.joda.time.DateTimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CachedDateTimeZone extends DateTimeZone {
    private static final int cInfoCacheMask;
    private static final long serialVersionUID = 5472298452022250685L;
    private final transient Info[] iInfoCache;
    private final DateTimeZone iZone;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Info {
        private String iNameKey;
        Info iNextInfo;
        public final long iPeriodStart;
        public final DateTimeZone iZoneRef;
        private int iOffset = Integer.MIN_VALUE;
        private int iStandardOffset = Integer.MIN_VALUE;

        public String getNameKey(long j11) {
            Info info = this.iNextInfo;
            if (info != null && j11 >= info.iPeriodStart) {
                return info.getNameKey(j11);
            }
            if (this.iNameKey == null) {
                this.iNameKey = this.iZoneRef.getNameKey(this.iPeriodStart);
            }
            return this.iNameKey;
        }

        public int getOffset(long j11) {
            Info info = this.iNextInfo;
            if (info != null && j11 >= info.iPeriodStart) {
                return info.getOffset(j11);
            }
            if (this.iOffset == Integer.MIN_VALUE) {
                this.iOffset = this.iZoneRef.getOffset(this.iPeriodStart);
            }
            return this.iOffset;
        }

        public int getStandardOffset(long j11) {
            Info info = this.iNextInfo;
            if (info != null && j11 >= info.iPeriodStart) {
                return info.getStandardOffset(j11);
            }
            if (this.iStandardOffset == Integer.MIN_VALUE) {
                this.iStandardOffset = this.iZoneRef.getStandardOffset(this.iPeriodStart);
            }
            return this.iStandardOffset;
        }

        public Info(DateTimeZone dateTimeZone, long j11) {
            this.iPeriodStart = j11;
            this.iZoneRef = dateTimeZone;
        }
    }

    static {
        Integer integer;
        int i11;
        try {
            integer = Integer.getInteger("org.joda.time.tz.CachedDateTimeZone.size");
        } catch (SecurityException unused) {
            integer = null;
        }
        if (integer == null) {
            i11 = 512;
        } else {
            int i12 = 0;
            for (int iIntValue = integer.intValue() - 1; iIntValue > 0; iIntValue >>= 1) {
                i12++;
            }
            i11 = 1 << i12;
        }
        cInfoCacheMask = i11 - 1;
    }

    public static CachedDateTimeZone forZone(DateTimeZone dateTimeZone) {
        return dateTimeZone instanceof CachedDateTimeZone ? (CachedDateTimeZone) dateTimeZone : new CachedDateTimeZone(dateTimeZone);
    }

    private Info getInfo(long j11) {
        int i11 = (int) (j11 >> 32);
        Info[] infoArr = this.iInfoCache;
        int i12 = cInfoCacheMask & i11;
        Info info = infoArr[i12];
        if (info != null && ((int) (info.iPeriodStart >> 32)) == i11) {
            return info;
        }
        Info infoCreateInfo = createInfo(j11);
        infoArr[i12] = infoCreateInfo;
        return infoCreateInfo;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CachedDateTimeZone) {
            return this.iZone.equals(((CachedDateTimeZone) obj).iZone);
        }
        return false;
    }

    public DateTimeZone getUncachedZone() {
        return this.iZone;
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return this.iZone.hashCode();
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return this.iZone.isFixed();
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j11) {
        return this.iZone.nextTransition(j11);
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j11) {
        return this.iZone.previousTransition(j11);
    }

    private CachedDateTimeZone(DateTimeZone dateTimeZone) {
        super(dateTimeZone.getID());
        this.iInfoCache = new Info[cInfoCacheMask + 1];
        this.iZone = dateTimeZone;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j11) {
        return getInfo(j11).getNameKey(j11);
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j11) {
        return getInfo(j11).getOffset(j11);
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j11) {
        return getInfo(j11).getStandardOffset(j11);
    }

    private Info createInfo(long j11) {
        long j12 = j11 & (-4294967296L);
        Info info = new Info(this.iZone, j12);
        long j13 = 4294967295L | j12;
        Info info2 = info;
        while (true) {
            long jNextTransition = this.iZone.nextTransition(j12);
            if (jNextTransition == j12 || jNextTransition > j13) {
                break;
            }
            Info info3 = new Info(this.iZone, jNextTransition);
            info2.iNextInfo = info3;
            info2 = info3;
            j12 = jNextTransition;
        }
        return info;
    }
}
