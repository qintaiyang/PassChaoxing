package com.chaoxing.webkit.layer;

import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public enum StorageUnit {
    BITS { // from class: com.chaoxing.webkit.layer.StorageUnit.1
        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toBytesF(long d11) {
            return Math.ceil(((d11 / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toGigabytesF(long bits) {
            return Math.ceil((((((bits / 1024.0d) / 1024.0d) / 1024.0d) / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toKilobytesF(long d11) {
            return Math.ceil((((d11 / 1024.0d) / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toMegabytesF(long d11) {
            return Math.ceil(((((d11 / 1024.0d) / 1024.0d) / 1.0d) / 8.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public String size(long d11) {
            StorageUnit storageUnit = StorageUnit.BITS;
            return StorageUnit.size(storageUnit.toGigabytesF(d11), storageUnit.toMegabytesF(d11), storageUnit.toKilobytesF(d11), storageUnit.toBytesF(d11), storageUnit.toBits(d11));
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBytez(long bits) {
            return bits / 8;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toGigabytes(long bits) {
            return (((bits / 1024) / 1024) / 1024) / 8;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toKilobytes(long bits) {
            return (bits / 1024) / 8;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toMegabytes(long bits) {
            return ((bits / 1024) / 1024) / 8;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBits(long bits) {
            return bits;
        }
    },
    BYTES { // from class: com.chaoxing.webkit.layer.StorageUnit.2
        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toBytesF(long d11) {
            return d11;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toGigabytesF(long d11) {
            return Math.ceil(((((d11 / 1024.0d) / 1024.0d) / 1024.0d) / 1.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toKilobytesF(long d11) {
            return Math.ceil(((d11 / 1024.0d) / 1.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toMegabytesF(long d11) {
            return Math.ceil((((d11 / 1024.0d) / 1024.0d) / 1.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public String size(long d11) {
            StorageUnit storageUnit = StorageUnit.BYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(d11), storageUnit.toMegabytesF(d11), storageUnit.toKilobytesF(d11), storageUnit.toBytesF(d11), storageUnit.toBits(d11));
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBits(long bytes) {
            return bytes * 8;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toGigabytes(long bytes) {
            return ((bytes / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toKilobytes(long bytes) {
            return bytes / 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toMegabytes(long bytes) {
            return (bytes / 1024) / 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBytez(long bytes) {
            return bytes;
        }
    },
    KILOBYTES { // from class: com.chaoxing.webkit.layer.StorageUnit.3
        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toGigabytesF(long d11) {
            return Math.ceil(((d11 / 1024.0d) / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toMegabytesF(long d11) {
            return Math.ceil((d11 / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public String size(long d11) {
            StorageUnit storageUnit = StorageUnit.KILOBYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(d11), storageUnit.toMegabytesF(d11), storageUnit.toKilobytesF(d11), storageUnit.toBytesF(d11), storageUnit.toBits(d11));
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBits(long kb2) {
            return kb2 * 8192;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBytez(long kb2) {
            return kb2 * 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toGigabytes(long kb2) {
            return ((kb2 / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toMegabytes(long kb2) {
            return (kb2 / 1024) / 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toBytesF(long d11) {
            return toBytez(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toKilobytesF(long d11) {
            return toKilobytes(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toKilobytes(long kb2) {
            return kb2;
        }
    },
    MEGABYTES { // from class: com.chaoxing.webkit.layer.StorageUnit.4
        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toGigabytesF(long d11) {
            return Math.ceil((d11 / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public String size(long d11) {
            StorageUnit storageUnit = StorageUnit.MEGABYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(d11), storageUnit.toMegabytesF(d11), storageUnit.toKilobytesF(d11), storageUnit.toBytesF(d11), storageUnit.toBits(d11));
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toGigabytes(long mb2) {
            return mb2 / 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toKilobytes(long mb2) {
            return mb2 * 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBits(long mb2) {
            return mb2 * 8388608;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toBytesF(long d11) {
            return toBytez(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBytez(long mb2) {
            return mb2 * 1048576;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toKilobytesF(long d11) {
            return toKilobytes(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toMegabytesF(long d11) {
            return toMegabytes(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toMegabytes(long mb2) {
            return mb2;
        }
    },
    GIGABYTES { // from class: com.chaoxing.webkit.layer.StorageUnit.5
        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toGigabytesF(long d11) {
            return d11;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public String size(long d11) {
            StorageUnit storageUnit = StorageUnit.GIGABYTES;
            return StorageUnit.size(storageUnit.toGigabytesF(d11), storageUnit.toMegabytesF(d11), storageUnit.toKilobytesF(d11), storageUnit.toBytesF(d11), storageUnit.toBits(d11));
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toMegabytes(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toBytesF(long d11) {
            return toBytez(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBytez(long d11) {
            return d11 * 1073741824;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toKilobytes(long d11) {
            return d11 * 1048576;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toKilobytesF(long d11) {
            return toKilobytes(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public double toMegabytesF(long d11) {
            return toMegabytes(d11);
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toBits(long d11) {
            return d11 * 8589934592L;
        }

        @Override // com.chaoxing.webkit.layer.StorageUnit
        public long toGigabytes(long d11) {
            return d11;
        }
    };


    /* renamed from: C0 */
    static final long f95518C0 = 8;

    /* renamed from: C1 */
    static final long f95519C1 = 1;

    /* renamed from: C2 */
    static final long f95520C2 = 1024;

    /* renamed from: C3 */
    static final long f95521C3 = 1024;

    /* renamed from: C4 */
    static final long f95522C4 = 1024;

    public String size(long d11) {
        throw new AbstractMethodError();
    }

    public static String size(double gb2, double mb2, double kb2, double bytes, long bits) {
        if (gb2 >= 1.0d) {
            return gb2 + "GB";
        }
        if (mb2 >= 0.1d) {
            return mb2 + NBSSpanMetricUnit.Megabytes;
        }
        if (kb2 >= 1.0d) {
            return kb2 + " KB";
        }
        if (bytes >= 1.0d) {
            return bytes + "Byte";
        }
        return bits + "Bit";
    }

    public long toBits(long d11) {
        throw new AbstractMethodError();
    }

    public double toBytesF(long d11) {
        throw new AbstractMethodError();
    }

    public long toBytez(long d11) {
        throw new AbstractMethodError();
    }

    public long toGigabytes(long d11) {
        throw new AbstractMethodError();
    }

    public double toGigabytesF(long d11) {
        throw new AbstractMethodError();
    }

    public long toKilobytes(long d11) {
        throw new AbstractMethodError();
    }

    public double toKilobytesF(long d11) {
        throw new AbstractMethodError();
    }

    public long toMegabytes(long d11) {
        throw new AbstractMethodError();
    }

    public double toMegabytesF(long d11) {
        throw new AbstractMethodError();
    }
}
