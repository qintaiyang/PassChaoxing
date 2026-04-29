package kotlin.text;

import j50.InterfaceC35063f;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C35645f0;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "CharsetsKt")
/* renamed from: kotlin.text.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36667f {
    @InterfaceC35063f
    /* renamed from: a */
    public static final Charset m149839a(String charsetName) {
        C35645f0.m144276p(charsetName, "charsetName");
        Charset charsetForName = Charset.forName(charsetName);
        C35645f0.m144275o(charsetForName, "forName(...)");
        return charsetForName;
    }
}
