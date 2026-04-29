package j40;

import android.text.Layout;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j40.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC35044e {

    /* renamed from: a */
    public static final float f132534a = 0.0f;

    /* renamed from: b */
    public static final float f132535b = 1.0f;

    /* renamed from: b */
    public static int m139084b(@NonNull Layout layout, int i11) {
        return layout.getLineTop(i11 + 1) - layout.getLineTop(i11);
    }

    /* renamed from: a */
    public static int m139083a(@NonNull Layout layout, int i11) {
        boolean z11;
        int lineBottom = layout.getLineBottom(i11);
        if (i11 == layout.getLineCount() - 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        float spacingAdd = layout.getSpacingAdd();
        float spacingMultiplier = layout.getSpacingMultiplier();
        if ((spacingAdd != 0.0f || spacingMultiplier != 1.0f) && !z11) {
            if (Float.compare(1.0f, spacingMultiplier) != 0) {
                float fM139084b = m139084b(layout, i11);
                spacingAdd = fM139084b - ((fM139084b - spacingAdd) / spacingMultiplier);
            }
            lineBottom = (int) ((lineBottom - spacingAdd) + 0.5f);
        }
        if (z11 && i11 == layout.getLineCount() - 1) {
            return lineBottom - layout.getBottomPadding();
        }
        return lineBottom;
    }

    /* renamed from: c */
    public static int m139085c(@NonNull Layout layout, int i11) {
        int lineTop = layout.getLineTop(i11);
        if (i11 == 0) {
            return lineTop - layout.getTopPadding();
        }
        return lineTop;
    }
}
