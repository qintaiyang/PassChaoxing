package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.internal.C35645f0;
import org.apache.commons.codec.CharEncoding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36665e {

    /* renamed from: a */
    @NotNull
    public static final C36665e f136434a = new C36665e();

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public static final Charset f136435b;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public static final Charset f136436c;

    /* renamed from: d */
    @InterfaceC38922g
    @NotNull
    public static final Charset f136437d;

    /* renamed from: e */
    @InterfaceC38922g
    @NotNull
    public static final Charset f136438e;

    /* renamed from: f */
    @InterfaceC38922g
    @NotNull
    public static final Charset f136439f;

    /* renamed from: g */
    @InterfaceC38922g
    @NotNull
    public static final Charset f136440g;

    /* renamed from: h */
    @Nullable
    public static volatile Charset f136441h;

    /* renamed from: i */
    @Nullable
    public static volatile Charset f136442i;

    /* renamed from: j */
    @Nullable
    public static volatile Charset f136443j;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        C35645f0.m144275o(charsetForName, "forName(...)");
        f136435b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        C35645f0.m144275o(charsetForName2, "forName(...)");
        f136436c = charsetForName2;
        Charset charsetForName3 = Charset.forName(CharEncoding.UTF_16BE);
        C35645f0.m144275o(charsetForName3, "forName(...)");
        f136437d = charsetForName3;
        Charset charsetForName4 = Charset.forName(CharEncoding.UTF_16LE);
        C35645f0.m144275o(charsetForName4, "forName(...)");
        f136438e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        C35645f0.m144275o(charsetForName5, "forName(...)");
        f136439f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        C35645f0.m144275o(charsetForName6, "forName(...)");
        f136440g = charsetForName6;
    }

    @InterfaceC38925j(name = "UTF32")
    @NotNull
    /* renamed from: a */
    public final Charset m149802a() {
        Charset charset = f136441h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32");
        C35645f0.m144275o(charsetForName, "forName(...)");
        f136441h = charsetForName;
        return charsetForName;
    }

    @InterfaceC38925j(name = "UTF32_BE")
    @NotNull
    /* renamed from: b */
    public final Charset m149803b() {
        Charset charset = f136443j;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        C35645f0.m144275o(charsetForName, "forName(...)");
        f136443j = charsetForName;
        return charsetForName;
    }

    @InterfaceC38925j(name = "UTF32_LE")
    @NotNull
    /* renamed from: c */
    public final Charset m149804c() {
        Charset charset = f136442i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        C35645f0.m144275o(charsetForName, "forName(...)");
        f136442i = charsetForName;
        return charsetForName;
    }
}
