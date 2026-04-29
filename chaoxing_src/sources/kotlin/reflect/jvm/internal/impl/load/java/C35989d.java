package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35989d {
    /* renamed from: c */
    public static final C36203c m145994c(C36203c c36203c, String str) {
        C36203c c36203cM147304c = c36203c.m147304c(C36206f.m147335h(str));
        C35645f0.m144275o(c36203cM147304c, "child(Name.identifier(name))");
        return c36203cM147304c;
    }

    /* renamed from: d */
    public static final C36203c m145995d(C36204d c36204d, String str) {
        C36203c c36203cM147324l = c36204d.m147315c(C36206f.m147335h(str)).m147324l();
        C35645f0.m144275o(c36203cM147324l, "child(Name.identifier(name)).toSafe()");
        return c36203cM147324l;
    }
}
