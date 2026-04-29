package j40;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import y30.C41535l;
import y30.C41536m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j40.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC35048i {
    /* renamed from: a */
    public static int m139091a(@NonNull Canvas canvas, @NonNull CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Layout layoutM168026c = C41535l.m168026c(spanned);
            if (layoutM168026c != null) {
                return layoutM168026c.getWidth();
            }
            TextView textViewM168030c = C41536m.m168030c(spanned);
            if (textViewM168030c != null) {
                return (textViewM168030c.getWidth() - textViewM168030c.getPaddingLeft()) - textViewM168030c.getPaddingRight();
            }
        }
        return canvas.getWidth();
    }
}
