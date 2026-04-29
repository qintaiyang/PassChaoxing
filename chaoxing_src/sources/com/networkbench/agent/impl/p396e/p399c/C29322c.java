package com.networkbench.agent.impl.p396e.p399c;

import com.networkbench.agent.impl.p396e.EnumC29327f;
import com.networkbench.agent.impl.p396e.InterfaceC29309a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29322c implements InterfaceC29321b {

    /* renamed from: a */
    private final EnumC29327f f110765a;

    /* renamed from: b */
    private final ArrayList<InterfaceC29309a> f110766b = new ArrayList<>();

    @Override // com.networkbench.agent.impl.p396e.p399c.InterfaceC29321b
    /* renamed from: a */
    public EnumC29327f mo118031a() {
        return this.f110765a;
    }

    @Override // com.networkbench.agent.impl.p396e.p399c.InterfaceC29321b
    /* renamed from: a */
    public void mo118032a(InterfaceC29309a interfaceC29309a) {
        synchronized (this.f110766b) {
            if (interfaceC29309a != null) {
                try {
                    this.f110766b.add(interfaceC29309a);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.networkbench.agent.impl.p396e.p399c.InterfaceC29321b
    /* renamed from: b */
    public Collection<InterfaceC29309a> mo118033b() {
        synchronized (this.f110766b) {
            try {
                if (this.f110766b.size() == 0) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList = new ArrayList(this.f110766b);
                this.f110766b.clear();
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C29322c(EnumC29327f enumC29327f) {
        this.f110765a = enumC29327f;
    }
}
