package kotlinx.coroutines;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37025i2 extends AbstractC36852e0 implements InterfaceC37014g1, InterfaceC37231w1 {

    /* renamed from: d */
    public JobSupport f137163d;

    @Override // kotlinx.coroutines.InterfaceC37231w1
    @Nullable
    /* renamed from: b */
    public C37107n2 mo151065b() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC37231w1
    public boolean isActive() {
        return true;
    }

    @NotNull
    /* renamed from: B */
    public final JobSupport m152391B() {
        JobSupport jobSupport = this.f137163d;
        if (jobSupport != null) {
            return jobSupport;
        }
        C35645f0.m144260S("job");
        return null;
    }

    /* renamed from: C */
    public final void m152392C(@NotNull JobSupport jobSupport) {
        this.f137163d = jobSupport;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    @NotNull
    public String toString() {
        return C37125r0.m152748a(this) + '@' + C37125r0.m152749b(this) + "[job@" + C37125r0.m152749b(m152391B()) + ']';
    }

    @Override // kotlinx.coroutines.InterfaceC37014g1
    public void dispose() {
        m152391B().removeNode$kotlinx_coroutines_core(this);
    }
}
