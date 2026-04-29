package y30;

import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41535l {

    /* renamed from: a */
    public final WeakReference<Layout> f150900a;

    @Nullable
    /* renamed from: d */
    public static Layout m168027d(@NonNull CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return m168026c((Spanned) charSequence);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public Layout m168028b() {
        return this.f150900a.get();
    }

    public C41535l(@NonNull Layout layout) {
        this.f150900a = new WeakReference<>(layout);
    }

    /* renamed from: a */
    public static void m168025a(@NonNull Spannable spannable, @NonNull Layout layout) {
        C41535l[] c41535lArr = (C41535l[]) spannable.getSpans(0, spannable.length(), C41535l.class);
        if (c41535lArr != null) {
            for (C41535l c41535l : c41535lArr) {
                spannable.removeSpan(c41535l);
            }
        }
        spannable.setSpan(new C41535l(layout), 0, spannable.length(), 18);
    }

    @Nullable
    /* renamed from: c */
    public static Layout m168026c(@NonNull Spanned spanned) {
        C41535l[] c41535lArr = (C41535l[]) spanned.getSpans(0, spanned.length(), C41535l.class);
        if (c41535lArr != null && c41535lArr.length > 0) {
            return c41535lArr[0].m168028b();
        }
        return null;
    }
}
