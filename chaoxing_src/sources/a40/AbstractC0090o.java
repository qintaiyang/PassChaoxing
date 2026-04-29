package a40;

import androidx.annotation.NonNull;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0090o {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.o$a */
    public static class a extends AbstractC0090o {
        @Override // a40.AbstractC0090o
        /* renamed from: a */
        public <T extends Appendable & CharSequence> void mo350a(@NonNull T t11, @NonNull String str) throws IOException {
            int length;
            T t12 = t11;
            int length2 = t12.length();
            int length3 = str.length();
            boolean z11 = false;
            for (int i11 = 0; i11 < length3; i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isWhitespace(cCharAt)) {
                    z11 = true;
                } else {
                    if (z11 && (length = t12.length()) > 0 && !Character.isWhitespace(t12.charAt(length - 1))) {
                        AbstractC0076a.m269a(t11, C34207e.f129636e);
                    }
                    AbstractC0076a.m269a(t11, cCharAt);
                    z11 = false;
                }
            }
            if (!z11 || length2 >= t12.length()) {
                return;
            }
            AbstractC0076a.m269a(t11, C34207e.f129636e);
        }
    }

    /* renamed from: a */
    public abstract <T extends Appendable & CharSequence> void mo350a(@NonNull T t11, @NonNull String str);

    @NonNull
    /* renamed from: b */
    public static AbstractC0090o m349b() {
        return new a();
    }
}
