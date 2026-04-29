package androidx.core.text;

import android.text.Spanned;
import android.text.SpannedString;
import androidx.exifinterface.media.ExifInterface;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SpannedStringKt {
    public static final /* synthetic */ <T> T[] getSpans(Spanned spanned, int i11, int i12) {
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T[]) spanned.getSpans(i11, i12, Object.class);
    }

    public static /* synthetic */ Object[] getSpans$default(Spanned spanned, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = spanned.length();
        }
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return spanned.getSpans(i11, i12, Object.class);
    }

    @NotNull
    public static final Spanned toSpanned(@NotNull CharSequence charSequence) {
        return SpannedString.valueOf(charSequence);
    }
}
