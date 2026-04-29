package a40;

import androidx.annotation.NonNull;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0076a {
    /* renamed from: a */
    public static void m269a(@NonNull Appendable appendable, char c11) throws IOException {
        try {
            appendable.append(c11);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: b */
    public static void m270b(@NonNull Appendable appendable, @NonNull CharSequence charSequence) throws IOException {
        try {
            appendable.append(charSequence);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: c */
    public static void m271c(@NonNull Appendable appendable, @NonNull CharSequence charSequence, int i11, int i12) throws IOException {
        try {
            appendable.append(charSequence, i11, i12);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }
}
