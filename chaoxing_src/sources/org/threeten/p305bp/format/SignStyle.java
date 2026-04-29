package org.threeten.p305bp.format;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public enum SignStyle {
    NORMAL,
    ALWAYS,
    NEVER,
    NOT_NEGATIVE,
    EXCEEDS_PAD;

    public boolean parse(boolean z9, boolean z10, boolean z11) {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 4) {
                return true;
            }
            if (z10 || z11) {
                return false;
            }
            return true;
        }
        if (z9 && z10) {
            return false;
        }
        return true;
    }
}
