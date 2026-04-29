package androidx.profileinstaller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    public long getValue() {
        return this.mValue;
    }

    FileSectionType(long j11) {
        this.mValue = j11;
    }

    public static FileSectionType fromValue(long j11) {
        FileSectionType[] fileSectionTypeArrValues = values();
        for (int i11 = 0; i11 < fileSectionTypeArrValues.length; i11++) {
            if (fileSectionTypeArrValues[i11].getValue() == j11) {
                return fileSectionTypeArrValues[i11];
            }
        }
        throw new IllegalArgumentException("Unsupported FileSection Type " + j11);
    }
}
