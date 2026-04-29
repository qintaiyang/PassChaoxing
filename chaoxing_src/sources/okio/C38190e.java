package okio;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(message = "changed in Okio 2.x")
/* renamed from: okio.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38190e {

    /* renamed from: a */
    @NotNull
    public static final C38190e f140992a = new C38190e();

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "string.utf8Size()", imports = {"okio.utf8Size"}))
    /* renamed from: a */
    public final long m157285a(@NotNull String string) {
        C35645f0.m144276p(string, "string");
        return C38219j1.m157628l(string, 0, 0, 3, null);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "string.utf8Size(beginIndex, endIndex)", imports = {"okio.utf8Size"}))
    /* renamed from: b */
    public final long m157286b(@NotNull String string, int i11, int i12) {
        C35645f0.m144276p(string, "string");
        return C38219j1.m157627k(string, i11, i12);
    }
}
