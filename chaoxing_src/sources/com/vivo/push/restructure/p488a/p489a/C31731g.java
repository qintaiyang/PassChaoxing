package com.vivo.push.restructure.p488a.p489a;

import android.os.SystemClock;
import com.vivo.push.restructure.p488a.InterfaceC31724a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31731g extends AbstractC31725a<InterfaceC31724a> {

    /* renamed from: b */
    private long f121544b;

    @Override // com.vivo.push.restructure.p488a.p489a.AbstractC31725a
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ int mo127933a(InterfaceC31724a interfaceC31724a) {
        return 0;
    }

    @Override // com.vivo.push.restructure.p488a.p489a.AbstractC31725a
    /* renamed from: b */
    public final synchronized String mo127937b() {
        m127935a(this.f121544b);
        return super.mo127937b();
    }

    public C31731g(InterfaceC31724a interfaceC31724a, InterfaceC31733i interfaceC31733i) {
        super("IPCNode", interfaceC31724a, interfaceC31733i);
        this.f121544b = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMo127922d = interfaceC31724a.mo127922d();
        if (jMo127922d <= 0 || jElapsedRealtime <= jMo127922d) {
            return;
        }
        this.f121544b = jElapsedRealtime - jMo127922d;
    }
}
