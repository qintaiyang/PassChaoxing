package okhttp3.logging;

import java.io.EOFException;
import kotlin.jvm.internal.C35645f0;
import okio.C38223l;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Utf8Kt {
    public static final boolean isProbablyUtf8(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        try {
            C38223l c38223l2 = new C38223l();
            c38223l.m157679l0(c38223l2, 0L, C41577u.m168254C(c38223l.size(), 64L));
            int i11 = 0;
            while (i11 < 16) {
                i11++;
                if (c38223l2.mo157153d0()) {
                    return true;
                }
                int iMo157138G = c38223l2.mo157138G();
                if (Character.isISOControl(iMo157138G) && !Character.isWhitespace(iMo157138G)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
