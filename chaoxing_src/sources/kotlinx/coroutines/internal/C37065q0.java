package kotlinx.coroutines.internal;

import kotlin.jvm.internal.C35639c0;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37065q0 {
    @InterfaceC37239y1
    /* renamed from: b */
    public static final <T> T m152557b(@NotNull Object obj, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        T tInvoke;
        synchronized (obj) {
            try {
                tInvoke = interfaceC39199a.invoke();
                C35639c0.m144233d(1);
            } catch (Throwable th2) {
                C35639c0.m144233d(1);
                C35639c0.m144232c(1);
                throw th2;
            }
        }
        C35639c0.m144232c(1);
        return tInvoke;
    }

    @InterfaceC37239y1
    /* renamed from: a */
    public static /* synthetic */ void m152556a() {
    }
}
