package kotlinx.coroutines.debug.internal;

import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.debug.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36843b {

    /* renamed from: a */
    public static final int f136859a = -1640531527;

    /* renamed from: b */
    public static final int f136860b = 16;

    /* renamed from: c */
    @NotNull
    public static final C37063p0 f136861c = new C37063p0("REHASH");

    /* renamed from: d */
    @NotNull
    public static final C36849h f136862d = new C36849h(null);

    /* renamed from: e */
    @NotNull
    public static final C36849h f136863e = new C36849h(Boolean.TRUE);

    /* renamed from: d */
    public static final C36849h m151722d(Object obj) {
        return obj == null ? f136862d : C35645f0.m144267g(obj, Boolean.TRUE) ? f136863e : new C36849h(obj);
    }

    /* renamed from: e */
    public static final Void m151723e() {
        throw new UnsupportedOperationException("not implemented");
    }
}
