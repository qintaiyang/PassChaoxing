package y30;

import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41536m {

    /* renamed from: a */
    public final WeakReference<TextView> f150901a;

    @Nullable
    /* renamed from: d */
    public static TextView m168031d(@NonNull CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return m168030c((Spanned) charSequence);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public TextView m168032b() {
        return this.f150901a.get();
    }

    public C41536m(@NonNull TextView textView) {
        this.f150901a = new WeakReference<>(textView);
    }

    /* renamed from: a */
    public static void m168029a(@NonNull Spannable spannable, @NonNull TextView textView) {
        C41536m[] c41536mArr = (C41536m[]) spannable.getSpans(0, spannable.length(), C41536m.class);
        if (c41536mArr != null) {
            for (C41536m c41536m : c41536mArr) {
                spannable.removeSpan(c41536m);
            }
        }
        spannable.setSpan(new C41536m(textView), 0, spannable.length(), 18);
    }

    @Nullable
    /* renamed from: c */
    public static TextView m168030c(@NonNull Spanned spanned) {
        C41536m[] c41536mArr = (C41536m[]) spanned.getSpans(0, spanned.length(), C41536m.class);
        if (c41536mArr != null && c41536mArr.length > 0) {
            return c41536mArr[0].m168032b();
        }
        return null;
    }
}
