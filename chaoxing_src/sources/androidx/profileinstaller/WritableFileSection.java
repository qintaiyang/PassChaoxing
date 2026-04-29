package androidx.profileinstaller;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class WritableFileSection {
    final byte[] mContents;
    final int mExpectedInflateSize;
    final boolean mNeedsCompression;
    final FileSectionType mType;

    public WritableFileSection(@NonNull FileSectionType fileSectionType, int i11, @NonNull byte[] bArr, boolean z11) {
        this.mType = fileSectionType;
        this.mExpectedInflateSize = i11;
        this.mContents = bArr;
        this.mNeedsCompression = z11;
    }
}
