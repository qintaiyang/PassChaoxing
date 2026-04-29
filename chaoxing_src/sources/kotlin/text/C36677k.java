package kotlin.text;

import j50.InterfaceC35063f;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36675j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nHexFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexFormat.kt\nkotlin/text/HexFormatKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,845:1\n1088#2,2:846\n*S KotlinDebug\n*F\n+ 1 HexFormat.kt\nkotlin/text/HexFormatKt\n*L\n843#1:846,2\n*E\n"})
/* renamed from: kotlin.text.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36677k {
    /* renamed from: c */
    public static final boolean m150078c(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (C35645f0.m144280t(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC35332b1(version = "2.2")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35063f
    /* renamed from: a */
    public static final C36675j m150076a(InterfaceC39210l<? super C36675j.a, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        C36675j.a aVar = new C36675j.a();
        builderAction.invoke(aVar);
        return aVar.m150021a();
    }
}
