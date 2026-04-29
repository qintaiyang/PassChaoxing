package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uz.C40592d;
import w60.C41138a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\npropertiesConventionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n766#2:103\n857#2,2:104\n*S KotlinDebug\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n*L\n90#1:103\n90#1:104,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36089w {
    @NotNull
    /* renamed from: a */
    public static final List<C36206f> m146459a(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        String strM147338b = name.m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        return C36041s.m146328c(strM147338b) ? C35381h0.m142543R(m146460b(name)) : C36041s.m146329d(strM147338b) ? m146464f(name) : C35983c.f134593a.m145951b(name);
    }

    @Nullable
    /* renamed from: b */
    public static final C36206f m146460b(@NotNull C36206f methodName) {
        C35645f0.m144276p(methodName, "methodName");
        C36206f c36206fM146463e = m146463e(methodName, C40592d.f148095f, false, null, 12, null);
        return c36206fM146463e == null ? m146463e(methodName, "is", false, null, 8, null) : c36206fM146463e;
    }

    @Nullable
    /* renamed from: c */
    public static final C36206f m146461c(@NotNull C36206f methodName, boolean z11) {
        C35645f0.m144276p(methodName, "methodName");
        return m146463e(methodName, C40592d.f148097h, false, z11 ? "is" : null, 4, null);
    }

    /* renamed from: e */
    public static /* synthetic */ C36206f m146463e(C36206f c36206f, String str, boolean z11, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        return m146462d(c36206f, str, z11, str2);
    }

    @NotNull
    /* renamed from: f */
    public static final List<C36206f> m146464f(@NotNull C36206f methodName) {
        C35645f0.m144276p(methodName, "methodName");
        return C35381h0.m142544S(m146461c(methodName, false), m146461c(methodName, true));
    }

    /* renamed from: d */
    public static final C36206f m146462d(C36206f c36206f, String str, boolean z11, String str2) {
        if (c36206f.m147341i()) {
            return null;
        }
        String strM147340d = c36206f.m147340d();
        C35645f0.m144275o(strM147340d, "methodName.identifier");
        if (!C36670g0.m149884J2(strM147340d, str, false, 2, null) || strM147340d.length() == str.length()) {
            return null;
        }
        char cCharAt = strM147340d.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return C36206f.m147335h(str2 + C36680l0.m150246x4(strM147340d, str));
        }
        if (!z11) {
            return c36206f;
        }
        String strM166428c = C41138a.m166428c(C36680l0.m150246x4(strM147340d, str), true);
        if (!C36206f.m147336j(strM166428c)) {
            return null;
        }
        return C36206f.m147335h(strM166428c);
    }
}
