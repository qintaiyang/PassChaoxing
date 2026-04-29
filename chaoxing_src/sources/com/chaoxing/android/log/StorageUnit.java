package com.chaoxing.android.log;

import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
enum StorageUnit {
    BITS { // from class: com.chaoxing.android.log.StorageUnit.1
        @Override // com.chaoxing.android.log.StorageUnit
        public double toBytesF(long j11) {
            return Math.ceil(((j11 / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toGigabytesF(long j11) {
            return Math.ceil((((((j11 / 1024.0d) / 1024.0d) / 1024.0d) / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toKilobytesF(long j11) {
            return Math.ceil((((j11 / 1024.0d) / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toMegabytesF(long j11) {
            return Math.ceil(((((j11 / 1024.0d) / 1024.0d) / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public String size(long j11) {
            StorageUnit storageUnit = StorageUnit.BITS;
            return StorageUnit.size(storageUnit.toGigabytesF(j11), storageUnit.toMegabytesF(j11), storageUnit.toKilobytesF(j11), storageUnit.toBytesF(j11), storageUnit.toBits(j11));
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBytes(long j11) {
            return j11 / 8;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toGigabytes(long j11) {
            return (((j11 / 1024) / 1024) / 1024) / 8;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toKilobytes(long j11) {
            return (j11 / 1024) / 8;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toMegabytes(long j11) {
            return ((j11 / 1024) / 1024) / 8;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBits(long j11) {
            return j11;
        }
    },
    BYTES { // from class: com.chaoxing.android.log.StorageUnit.2
        @Override // com.chaoxing.android.log.StorageUnit
        public double toBytesF(long j11) {
            return j11;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toGigabytesF(long j11) {
            return Math.ceil(((((j11 / 1024.0d) / 1024.0d) / 1024.0d) / 1.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toKilobytesF(long j11) {
            return Math.ceil(((j11 / 1024.0d) / 1.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toMegabytesF(long j11) {
            return Math.ceil((((j11 / 1024.0d) / 1024.0d) / 1.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public String size(long j11) {
            StorageUnit storageUnit = StorageUnit.BYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(j11), storageUnit.toMegabytesF(j11), storageUnit.toKilobytesF(j11), storageUnit.toBytesF(j11), storageUnit.toBits(j11));
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBits(long j11) {
            return j11 * 8;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toGigabytes(long j11) {
            return ((j11 / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toKilobytes(long j11) {
            return j11 / 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toMegabytes(long j11) {
            return (j11 / 1024) / 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBytes(long j11) {
            return j11;
        }
    },
    KILOBYTES { // from class: com.chaoxing.android.log.StorageUnit.3
        @Override // com.chaoxing.android.log.StorageUnit
        public double toGigabytesF(long j11) {
            return Math.ceil(((j11 / 1024.0d) / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toMegabytesF(long j11) {
            return Math.ceil((j11 / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public String size(long j11) {
            StorageUnit storageUnit = StorageUnit.KILOBYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(j11), storageUnit.toMegabytesF(j11), storageUnit.toKilobytesF(j11), storageUnit.toBytesF(j11), storageUnit.toBits(j11));
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBits(long j11) {
            return j11 * 8192;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBytes(long j11) {
            return j11 * 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toGigabytes(long j11) {
            return ((j11 / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toMegabytes(long j11) {
            return (j11 / 1024) / 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toBytesF(long j11) {
            return toBytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toKilobytesF(long j11) {
            return toKilobytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toKilobytes(long j11) {
            return j11;
        }
    },
    MEGABYTES { // from class: com.chaoxing.android.log.StorageUnit.4
        @Override // com.chaoxing.android.log.StorageUnit
        public double toGigabytesF(long j11) {
            return Math.ceil((j11 / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public String size(long j11) {
            StorageUnit storageUnit = StorageUnit.MEGABYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(j11), storageUnit.toMegabytesF(j11), storageUnit.toKilobytesF(j11), storageUnit.toBytesF(j11), storageUnit.toBits(j11));
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toGigabytes(long j11) {
            return j11 / 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toKilobytes(long j11) {
            return j11 * 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBits(long j11) {
            return j11 * 8388608;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBytes(long j11) {
            return j11 * 1048576;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toBytesF(long j11) {
            return toBytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toKilobytesF(long j11) {
            return toKilobytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toMegabytesF(long j11) {
            return toMegabytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toMegabytes(long j11) {
            return j11;
        }
    },
    GIGABYTES { // from class: com.chaoxing.android.log.StorageUnit.5
        @Override // com.chaoxing.android.log.StorageUnit
        public double toGigabytesF(long j11) {
            return j11;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public String size(long j11) {
            StorageUnit storageUnit = StorageUnit.GIGABYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(j11), storageUnit.toMegabytesF(j11), storageUnit.toKilobytesF(j11), storageUnit.toBytesF(j11), storageUnit.toBits(j11));
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toMegabytes(long j11) {
            return j11 * 1024;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBytes(long j11) {
            return j11 * 1073741824;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toBytesF(long j11) {
            return toBytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toKilobytes(long j11) {
            return j11 * 1048576;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toKilobytesF(long j11) {
            return toKilobytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public double toMegabytesF(long j11) {
            return toMegabytes(j11);
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toBits(long j11) {
            return j11 * 8589934592L;
        }

        @Override // com.chaoxing.android.log.StorageUnit
        public long toGigabytes(long j11) {
            return j11;
        }
    };


    /* renamed from: C0 */
    static final long f19475C0 = 8;

    /* renamed from: C1 */
    static final long f19476C1 = 1;

    /* renamed from: C2 */
    static final long f19477C2 = 1024;

    /* renamed from: C3 */
    static final long f19478C3 = 1024;

    /* renamed from: C4 */
    static final long f19479C4 = 1024;

    public String size(long j11) {
        throw new AbstractMethodError();
    }

    public static String size(double d11, double d12, double d13, double d14, long j11) {
        if (d11 >= 1.0d) {
            return d11 + "GB";
        }
        if (d12 >= 0.1d) {
            return d12 + NBSSpanMetricUnit.Megabytes;
        }
        if (d13 >= 1.0d) {
            return d13 + NBSSpanMetricUnit.Kilobytes;
        }
        if (d14 >= 1.0d) {
            return d14 + "Byte";
        }
        return j11 + "bit";
    }

    public long toBits(long j11) {
        throw new AbstractMethodError();
    }

    public long toBytes(long j11) {
        throw new AbstractMethodError();
    }

    public double toBytesF(long j11) {
        throw new AbstractMethodError();
    }

    public long toGigabytes(long j11) {
        throw new AbstractMethodError();
    }

    public double toGigabytesF(long j11) {
        throw new AbstractMethodError();
    }

    public long toKilobytes(long j11) {
        throw new AbstractMethodError();
    }

    public double toKilobytesF(long j11) {
        throw new AbstractMethodError();
    }

    public long toMegabytes(long j11) {
        throw new AbstractMethodError();
    }

    public double toMegabytesF(long j11) {
        throw new AbstractMethodError();
    }
}
