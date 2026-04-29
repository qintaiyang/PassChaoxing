package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Challenge {

    @NotNull
    private final Map<String, String> authParams;

    @NotNull
    private final String scheme;

    public Challenge(@NotNull String scheme, @NotNull Map<String, String> authParams) {
        String lowerCase;
        C35645f0.m144276p(scheme, "scheme");
        C35645f0.m144276p(authParams, "authParams");
        this.scheme = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : authParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale US = Locale.US;
                C35645f0.m144275o(US, "US");
                lowerCase = key.toLowerCase(US);
                C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C35645f0.m144275o(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.authParams = mapUnmodifiableMap;
    }

    @InterfaceC38925j(name = "-deprecated_authParams")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "authParams", imports = {}))
    @NotNull
    /* renamed from: -deprecated_authParams, reason: not valid java name */
    public final Map<String, String> m170546deprecated_authParams() {
        return this.authParams;
    }

    @InterfaceC38925j(name = "-deprecated_scheme")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "scheme", imports = {}))
    @NotNull
    /* renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m170549deprecated_scheme() {
        return this.scheme;
    }

    @InterfaceC38925j(name = "authParams")
    @NotNull
    public final Map<String, String> authParams() {
        return this.authParams;
    }

    @InterfaceC38925j(name = "charset")
    @NotNull
    public final Charset charset() {
        String str = this.authParams.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                C35645f0.m144275o(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        C35645f0.m144275o(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge = (Challenge) obj;
        return C35645f0.m144267g(challenge.scheme, this.scheme) && C35645f0.m144267g(challenge.authParams, this.authParams);
    }

    public int hashCode() {
        return ((899 + this.scheme.hashCode()) * 31) + this.authParams.hashCode();
    }

    @InterfaceC38925j(name = "realm")
    @Nullable
    public final String realm() {
        return this.authParams.get("realm");
    }

    @InterfaceC38925j(name = "scheme")
    @NotNull
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    public String toString() {
        return this.scheme + " authParams=" + this.authParams;
    }

    @NotNull
    public final Challenge withCharset(@NotNull Charset charset) {
        C35645f0.m144276p(charset, "charset");
        Map mapM142617J0 = C35391k1.m142617J0(this.authParams);
        String strName = charset.name();
        C35645f0.m144275o(strName, "charset.name()");
        mapM142617J0.put("charset", strName);
        return new Challenge(this.scheme, (Map<String, String>) mapM142617J0);
    }

    @InterfaceC38925j(name = "-deprecated_charset")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "charset", imports = {}))
    @NotNull
    /* renamed from: -deprecated_charset, reason: not valid java name */
    public final Charset m170547deprecated_charset() {
        return charset();
    }

    @InterfaceC38925j(name = "-deprecated_realm")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "realm", imports = {}))
    @Nullable
    /* renamed from: -deprecated_realm, reason: not valid java name */
    public final String m170548deprecated_realm() {
        return realm();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Challenge(@NotNull String scheme, @NotNull String realm) {
        C35645f0.m144276p(scheme, "scheme");
        C35645f0.m144276p(realm, "realm");
        Map mapSingletonMap = Collections.singletonMap("realm", realm);
        C35645f0.m144275o(mapSingletonMap, "singletonMap(\"realm\", realm)");
        this(scheme, (Map<String, String>) mapSingletonMap);
    }
}
