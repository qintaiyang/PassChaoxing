package com.chaoxing.android.cxfile;

import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum StorageUnit {
    BIT { // from class: com.chaoxing.android.cxfile.StorageUnit.1
        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toBit(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toByte(double d11) {
            return (long) (d11 / 8.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toByteF(double d11) {
            return ((long) ((d11 / 8.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toGigabyte(double d11) {
            return (long) ((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toGigabyteF(double d11) {
            return ((long) (((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toKilobyte(double d11) {
            return (long) ((d11 / 8.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toKilobyteF(double d11) {
            return ((long) (((d11 / 8.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toMegabyte(double d11) {
            return (long) (((d11 / 8.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toMegabyteF(double d11) {
            return ((long) ((((d11 / 8.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toTerabyte(double d11) {
            return (long) (((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toTerabyteF(double d11) {
            return ((long) ((((((d11 / 8.0d) / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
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
            if (toByte(d11) > 0) {
                if (toByte(d11) == toByteF(d11)) {
                    return toByte(d11) + "Byte";
                }
                return toByteF(d11) + "Byte";
            }
            return toBit(d11) + "bit";
        }
    },
    BYTE { // from class: com.chaoxing.android.cxfile.StorageUnit.2
        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toByte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toBit(double d11) {
            return (long) (d11 * 8.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toGigabyte(double d11) {
            return (long) (((d11 / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toGigabyteF(double d11) {
            return ((long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toKilobyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toKilobyteF(double d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toMegabyte(double d11) {
            return (long) ((d11 / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toMegabyteF(double d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toTerabyte(double d11) {
            return (long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toTerabyteF(double d11) {
            return ((long) (((((d11 / 1024.0d) / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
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
            if (toByte(d11) > 0) {
                if (toByte(d11) == toByteF(d11)) {
                    return toByte(d11) + "Byte";
                }
                return toByteF(d11) + "Byte";
            }
            return toBit(d11) + "bit";
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toByteF(double d11) {
            return d11;
        }
    },
    KILOBYTE { // from class: com.chaoxing.android.cxfile.StorageUnit.3
        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toKilobyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toByteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toGigabyte(double d11) {
            return (long) ((d11 / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toGigabyteF(double d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toMegabyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toMegabyteF(double d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toTerabyte(double d11) {
            return (long) (((d11 / 1024.0d) / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toTerabyteF(double d11) {
            return ((long) ((((d11 / 1024.0d) / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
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
            if (toByte(d11) > 0) {
                if (toByte(d11) == toByteF(d11)) {
                    return toByte(d11) + "Byte";
                }
                return toByteF(d11) + "Byte";
            }
            return toBit(d11) + "bit";
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toKilobyteF(double d11) {
            return d11;
        }
    },
    MEGABYTE { // from class: com.chaoxing.android.cxfile.StorageUnit.4
        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toMegabyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toByteF(double d11) {
            return d11 * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toGigabyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toGigabyteF(double d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toKilobyte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toKilobyteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toTerabyte(double d11) {
            return (long) ((d11 / 1024.0d) / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toTerabyteF(double d11) {
            return ((long) (((d11 / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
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
            if (toByte(d11) > 0) {
                if (toByte(d11) == toByteF(d11)) {
                    return toByte(d11) + "Byte";
                }
                return toByteF(d11) + "Byte";
            }
            return toBit(d11) + "bit";
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toMegabyteF(double d11) {
            return d11;
        }
    },
    GIGABYTE { // from class: com.chaoxing.android.cxfile.StorageUnit.5
        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toGigabyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toByteF(double d11) {
            return d11 * 1024.0d * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toKilobyte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toKilobyteF(double d11) {
            return d11 * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toMegabyte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toMegabyteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toTerabyte(double d11) {
            return (long) (d11 / 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toTerabyteF(double d11) {
            return ((long) ((d11 / 1024.0d) * 100.0d)) / 100.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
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
            if (toByte(d11) > 0) {
                if (toByte(d11) == toByteF(d11)) {
                    return toByte(d11) + "Byte";
                }
                return toByteF(d11) + "Byte";
            }
            return toBit(d11) + "bit";
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toGigabyteF(double d11) {
            return d11;
        }
    },
    TERABYTE { // from class: com.chaoxing.android.cxfile.StorageUnit.6
        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toTerabyte(double d11) {
            return (long) d11;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toBit(double d11) {
            return (long) (d11 * 8.0d * 1024.0d * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toByte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toByteF(double d11) {
            return d11 * 1024.0d * 1024.0d * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toGigabyte(double d11) {
            return (long) (d11 * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toGigabyteF(double d11) {
            return d11 * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toKilobyte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toKilobyteF(double d11) {
            return d11 * 1024.0d * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public long toMegabyte(double d11) {
            return (long) (d11 * 1024.0d * 1024.0d);
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toMegabyteF(double d11) {
            return d11 * 1024.0d * 1024.0d;
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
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
            if (toByte(d11) > 0) {
                if (toByte(d11) == toByteF(d11)) {
                    return toByte(d11) + "Byte";
                }
                return toByteF(d11) + "Byte";
            }
            return toBit(d11) + "bit";
        }

        @Override // com.chaoxing.android.cxfile.StorageUnit
        public double toTerabyteF(double d11) {
            return d11;
        }
    };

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
