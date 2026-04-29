package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36854e2 extends JobSupport implements InterfaceC36778a0 {

    /* renamed from: a */
    public final boolean f136888a;

    public C36854e2(@Nullable InterfaceC36798c2 interfaceC36798c2) {
        super(true);
        initParentJob(interfaceC36798c2);
        this.f136888a = m151748k0();
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC36778a0
    /* renamed from: a */
    public boolean mo151084a(@NotNull Throwable th2) {
        return makeCompleting$kotlinx_coroutines_core(new C36796c0(th2, false, 2, null));
    }

    @Override // kotlinx.coroutines.InterfaceC36778a0
    public boolean complete() {
        return makeCompleting$kotlinx_coroutines_core(C35487h2.f133515a);
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getHandlesException$kotlinx_coroutines_core() {
        return this.f136888a;
    }

    /* renamed from: k0 */
    public final boolean m151748k0() {
        C37225v c37225v;
        JobSupport jobSupportM152391B;
        C37225v c37225v2;
        InterfaceC37221u parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core instanceof C37225v) {
            c37225v = (C37225v) parentHandle$kotlinx_coroutines_core;
        } else {
            c37225v = null;
        }
        if (c37225v != null && (jobSupportM152391B = c37225v.m152391B()) != null) {
            while (!jobSupportM152391B.getHandlesException$kotlinx_coroutines_core()) {
                InterfaceC37221u parentHandle$kotlinx_coroutines_core2 = jobSupportM152391B.getParentHandle$kotlinx_coroutines_core();
                if (parentHandle$kotlinx_coroutines_core2 instanceof C37225v) {
                    c37225v2 = (C37225v) parentHandle$kotlinx_coroutines_core2;
                } else {
                    c37225v2 = null;
                }
                if (c37225v2 == null || (jobSupportM152391B = c37225v2.m152391B()) == null) {
                }
            }
            return true;
        }
        return false;
    }
}
