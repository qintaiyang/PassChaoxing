package j40;

import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j40.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C35046g extends Spannable.Factory {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j40.g$a */
    public static class a {

        /* renamed from: a */
        public static final C35046g f132536a = new C35046g();
    }

    @Override // android.text.Spannable.Factory
    public Spannable newSpannable(CharSequence charSequence) {
        return charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
    }

    @NonNull
    /* renamed from: a */
    public static C35046g m139088a() {
        return a.f132536a;
    }
}
