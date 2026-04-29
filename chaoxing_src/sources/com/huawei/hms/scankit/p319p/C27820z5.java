package com.huawei.hms.scankit.p319p;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.z5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27820z5 implements InterfaceC27638g4 {

    /* renamed from: a */
    private List<InterfaceC27638g4> f104975a = new ArrayList();

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27638g4
    /* renamed from: a */
    public void mo111045a(@NonNull C27793w5 c27793w5) {
        Iterator<InterfaceC27638g4> it = this.f104975a.iterator();
        while (it.hasNext()) {
            it.next().mo111045a(c27793w5);
        }
    }

    /* renamed from: a */
    public void m112459a(@NonNull InterfaceC27638g4 interfaceC27638g4) {
        if (this.f104975a == null) {
            this.f104975a = new ArrayList();
        }
        this.f104975a.add(interfaceC27638g4);
    }
}
