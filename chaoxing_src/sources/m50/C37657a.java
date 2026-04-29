package m50;

import j50.InterfaceC35063f;
import java.nio.charset.Charset;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.encoding.Base64;
import kotlin.text.C36665e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37657a {
    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35063f
    /* renamed from: a */
    public static final byte[] m154723a(Base64 base64, CharSequence source, int i11, int i12) {
        C35645f0.m144276p(base64, "<this>");
        C35645f0.m144276p(source, "source");
        if (!(source instanceof String)) {
            return base64.m143768f(source, i11, i12);
        }
        String str = (String) source;
        base64.m143771i(str.length(), i11, i12);
        String strSubstring = str.substring(i11, i12);
        C35645f0.m144275o(strSubstring, "substring(...)");
        Charset charset = C36665e.f136440g;
        C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes = strSubstring.getBytes(charset);
        C35645f0.m144275o(bytes, "getBytes(...)");
        return bytes;
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35063f
    /* renamed from: b */
    public static final int m154724b(Base64 base64, byte[] source, byte[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(base64, "<this>");
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(destination, "destination");
        return base64.m143780x(source, destination, i11, i12, i13);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35063f
    /* renamed from: c */
    public static final byte[] m154725c(Base64 base64, byte[] source, int i11, int i12) {
        C35645f0.m144276p(base64, "<this>");
        C35645f0.m144276p(source, "source");
        return base64.m143758D(source, i11, i12);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35063f
    /* renamed from: d */
    public static final String m154726d(Base64 base64, byte[] source, int i11, int i12) {
        C35645f0.m144276p(base64, "<this>");
        C35645f0.m144276p(source, "source");
        return new String(base64.m143758D(source, i11, i12), C36665e.f136440g);
    }
}
