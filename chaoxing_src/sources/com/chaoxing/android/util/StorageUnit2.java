package com.chaoxing.android.util;

import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum StorageUnit2 {
    BIT { // from class: com.chaoxing.android.util.StorageUnit2.1
        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(long d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(double d11) {
            return (long) (d11 / 8.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(double d11) {
            return ((long) ((d11 / 8.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(double d11) {
            return (long) ((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(double d11) {
            return ((long) (((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(double d11) {
            return (long) ((d11 / 8.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(double d11) {
            return (((((long) d11) / 8.0d) / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(double d11) {
            return (long) (((d11 / 8.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(double d11) {
            return ((long) ((((d11 / 8.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(double d11) {
            return (long) (((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(double d11) {
            return ((long) ((((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(long d11) {
            return d11 / 8;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(long d11) {
            return ((long) ((d11 / 8.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(long d11) {
            return (((d11 / 8) / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(long d11) {
            return ((long) (((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(long d11) {
            return (d11 / 8) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(long d11) {
            return ((long) (((d11 / 8.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(long d11) {
            return ((d11 / 8) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(long d11) {
            return ((long) ((((d11 / 8.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(long d11) {
            return ((((d11 / 8) / 1024) / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(long d11) {
            return ((long) ((((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(double d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }
    },
    BYTE { // from class: com.chaoxing.android.util.StorageUnit2.2
        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(long d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(double d11) {
            return (long) (d11 * 8.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(double d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(double d11) {
            return (long) (((d11 / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(double d11) {
            return ((long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(double d11) {
            return ((((long) d11) / 1024.0d) * 100.0d) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(double d11) {
            return (long) ((d11 / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(double d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(double d11) {
            return (long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(double d11) {
            return ((long) (((((d11 / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(long d11) {
            return d11 * 8;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(long d11) {
            return ((d11 / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(long d11) {
            return ((long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(long d11) {
            return d11 / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(long d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(long d11) {
            return (d11 / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(long d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(long d11) {
            return (((d11 / 1024) / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(long d11) {
            return ((long) (((((d11 / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(double d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }
    },
    KILOBYTE { // from class: com.chaoxing.android.util.StorageUnit2.3
        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(long d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(double d11) {
            return (long) ((d11 / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(double d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(double d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(double d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(double d11) {
            return (long) (((d11 / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(double d11) {
            return ((long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(long d11) {
            return d11 * 8192;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(long d11) {
            return (d11 / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(long d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(long d11) {
            return d11 / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(long d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(long d11) {
            return ((d11 / 1024) / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(long d11) {
            return ((long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(double d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }
    },
    MEGABYTE { // from class: com.chaoxing.android.util.StorageUnit2.4
        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(long d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(double d11) {
            return d11 * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(double d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(double d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(double d11) {
            return (long) ((d11 / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(double d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(long d11) {
            return d11 * 8388608;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(long d11) {
            return d11 * 1048576;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(long d11) {
            return d11 * 1048576;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(long d11) {
            return d11 / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(long d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(long d11) {
            return (d11 / 1024) / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(long d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(double d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }
    },
    GIGABYTE { // from class: com.chaoxing.android.util.StorageUnit2.5
        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(long d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(double d11) {
            return d11 * 1024.0d * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(double d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(double d11) {
            return d11 * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(double d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(long d11) {
            return d11 * 8589934592L;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(long d11) {
            return d11 * 1073741824;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(long d11) {
            return d11 * 1073741824;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(long d11) {
            return d11 * 1048576;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(long d11) {
            return d11 * 1048576;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(long d11) {
            return d11 / 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(long d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(double d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }
    },
    TERABYTE { // from class: com.chaoxing.android.util.StorageUnit2.6
        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(long d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(double d11) {
            return d11 * 1024.0d * 1024.0d * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(double d11) {
            return d11 * 1024.0d * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(double d11) {
            return d11 * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(double d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toBit(long d11) {
            return d11 * 8796093022208L;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toByte(long d11) {
            return d11 * 1099511627776L;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toByteF(long d11) {
            return d11 * 1099511627776L;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toGigabyte(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toGigabyteF(long d11) {
            return d11 * 1024;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toKilobyte(long d11) {
            return d11 * 1073741824;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toKilobyteF(long d11) {
            return d11 * 1073741824;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toMegabyte(long d11) {
            return d11 * 1048576;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toMegabyteF(long d11) {
            return d11 * 1048576;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public long toTerabyte(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public double toTerabyteF(long d11) {
            return d11;
        }

        @Override // com.chaoxing.android.util.StorageUnit2
        public String size(double d11) {
            if (toTerabyte(d11) > 0) {
                if (toTerabyte(d11) == toTerabyteF(d11)) {
                    return toTerabyte(d11) + "TB";
                }
                return toTerabyteF(d11) + "TB";
            }
            if (toGigabyte(d11) > 0) {
                if (toGigabyte(d11) == toGigabyteF(d11)) {
                    return toGigabyte(d11) + "GB";
                }
                return toGigabyteF(d11) + "GB";
            }
            if (toMegabyte(d11) > 0) {
                if (toMegabyte(d11) == toMegabyteF(d11)) {
                    return toMegabyte(d11) + NBSSpanMetricUnit.Megabytes;
                }
                return toMegabyteF(d11) + NBSSpanMetricUnit.Megabytes;
            }
            if (toKilobyte(d11) > 0) {
                if (toKilobyte(d11) == toKilobyteF(d11)) {
                    return toKilobyte(d11) + NBSSpanMetricUnit.Kilobytes;
                }
                return toKilobyteF(d11) + NBSSpanMetricUnit.Kilobytes;
            }
            if (toByte(d11) <= 0) {
                return toBit(d11) + "bit";
            }
            if (toByte(d11) == toByteF(d11)) {
                return toByte(d11) + "Byte";
            }
            return toByteF(d11) + "Byte";
        }
    };

    public String size(long d11) {
        throw new AbstractMethodError();
    }

    public long toBit(long d11) {
        throw new AbstractMethodError();
    }

    public long toByte(long d11) {
        throw new AbstractMethodError();
    }

    public double toByteF(long d11) {
        throw new AbstractMethodError();
    }

    public long toGigabyte(long d11) {
        throw new AbstractMethodError();
    }

    public double toGigabyteF(long d11) {
        throw new AbstractMethodError();
    }

    public long toKilobyte(long d11) {
        throw new AbstractMethodError();
    }

    public double toKilobyteF(long d11) {
        throw new AbstractMethodError();
    }

    public long toMegabyte(long d11) {
        throw new AbstractMethodError();
    }

    public double toMegabyteF(long d11) {
        throw new AbstractMethodError();
    }

    public long toTerabyte(long d11) {
        throw new AbstractMethodError();
    }

    public double toTerabyteF(long d11) {
        throw new AbstractMethodError();
    }

    public String size(double d11) {
        throw new AbstractMethodError();
    }

    public long toBit(double d11) {
        throw new AbstractMethodError();
    }

    public long toByte(double d11) {
        throw new AbstractMethodError();
    }

    public double toByteF(double d11) {
        throw new AbstractMethodError();
    }

    public long toGigabyte(double d11) {
        throw new AbstractMethodError();
    }

    public double toGigabyteF(double d11) {
        throw new AbstractMethodError();
    }

    public long toKilobyte(double d11) {
        throw new AbstractMethodError();
    }

    public double toKilobyteF(double d11) {
        throw new AbstractMethodError();
    }

    public long toMegabyte(double d11) {
        throw new AbstractMethodError();
    }

    public double toMegabyteF(double d11) {
        throw new AbstractMethodError();
    }

    public long toTerabyte(double d11) {
        throw new AbstractMethodError();
    }

    public double toTerabyteF(double d11) {
        throw new AbstractMethodError();
    }
}
