package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC37102m2;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MainDispatchersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37037c0 {

    /* renamed from: a */
    @NotNull
    public static final String f137188a = "kotlinx.coroutines.fast.service.loader";

    /* renamed from: b */
    public static final boolean f137189b = false;

    /* renamed from: a */
    public static final C37039d0 m152443a(Throwable th2, String str) throws Throwable {
        if (th2 != null) {
            throw th2;
        }
        m152447e();
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public static /* synthetic */ C37039d0 m152444b(Throwable th2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            th2 = null;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return m152443a(th2, str);
    }

    @NotNull
    /* renamed from: e */
    public static final Void m152447e() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @InterfaceC37239y1
    /* renamed from: d */
    public static final boolean m152446d(@NotNull AbstractC37102m2 abstractC37102m2) {
        return abstractC37102m2.mo151094l0() instanceof C37039d0;
    }

    @InterfaceC37239y1
    @NotNull
    /* renamed from: f */
    public static final AbstractC37102m2 m152448f(@NotNull InterfaceC37031a0 interfaceC37031a0, @NotNull List<? extends InterfaceC37031a0> list) {
        try {
            return interfaceC37031a0.mo151100c(list);
        } catch (Throwable th2) {
            return m152443a(th2, interfaceC37031a0.mo151099b());
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m152445c() {
    }
}
