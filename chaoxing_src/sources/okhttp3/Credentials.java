package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.C35645f0;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Credentials {

    @NotNull
    public static final Credentials INSTANCE = new Credentials();

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    public static final String basic(@NotNull String username, @NotNull String password) {
        C35645f0.m144276p(username, "username");
        C35645f0.m144276p(password, "password");
        return basic$default(username, password, null, 4, null);
    }

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    public static final String basic(@NotNull String username, @NotNull String password, @NotNull Charset charset) {
        C35645f0.m144276p(username, "username");
        C35645f0.m144276p(password, "password");
        C35645f0.m144276p(charset, "charset");
        return "Basic " + ByteString.Companion.m157182j(username + ':' + password, charset).base64();
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset ISO_8859_1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            ISO_8859_1 = StandardCharsets.ISO_8859_1;
            C35645f0.m144275o(ISO_8859_1, "ISO_8859_1");
        }
        return basic(str, str2, ISO_8859_1);
    }

    private Credentials() {
    }
}
