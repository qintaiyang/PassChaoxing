package kotlin.text;

import j50.InterfaceC35063f;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36660b0 extends C36658a0 {
    @InterfaceC35063f
    /* renamed from: A */
    public static final Regex m149705A(String str, Set<? extends RegexOption> options) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(options, "options");
        return new Regex(str, options);
    }

    @InterfaceC35063f
    /* renamed from: B */
    public static final Regex m149706B(String str, RegexOption option) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(option, "option");
        return new Regex(str, option);
    }

    @InterfaceC35063f
    /* renamed from: z */
    public static final Regex m149707z(String str) {
        C35645f0.m144276p(str, "<this>");
        return new Regex(str);
    }
}
