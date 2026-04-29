package com.huawei.hms.scankit.p319p;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27802x5 implements InterfaceC27628f4 {

    /* renamed from: a */
    private List<InterfaceC27628f4> f104906a = new ArrayList();

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27628f4
    /* renamed from: a */
    public void mo111338a(@NonNull C27793w5 c27793w5, long j11) {
        Iterator<InterfaceC27628f4> it = this.f104906a.iterator();
        while (it.hasNext()) {
            it.next().mo111338a(c27793w5, j11);
        }
    }

    /* renamed from: a */
    public void m112367a(@NonNull InterfaceC27628f4 interfaceC27628f4) {
        if (this.f104906a == null) {
            this.f104906a = new ArrayList();
        }
        this.f104906a.add(interfaceC27628f4);
    }
}
