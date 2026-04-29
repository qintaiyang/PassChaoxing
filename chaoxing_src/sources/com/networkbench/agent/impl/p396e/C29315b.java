package com.networkbench.agent.impl.p396e;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.com.google.gson.JsonObject;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29315b implements InterfaceC29309a {

    /* renamed from: a */
    protected static final InterfaceC29242e f110729a = C29243f.m117462a();

    /* renamed from: b */
    protected HashMap<String, JsonObject> f110730b;

    /* renamed from: c */
    private EnumC29327f f110731c;

    /* renamed from: d */
    private long f110732d;

    /* renamed from: a */
    public void m117984a(EnumC29327f enumC29327f) {
        this.f110731c = enumC29327f;
    }

    /* renamed from: a */
    public void m117983a(long j11) {
        this.f110732d = j11;
    }

    @Override // com.networkbench.agent.impl.p396e.InterfaceC29309a
    /* renamed from: b */
    public long mo117970b() {
        return this.f110732d;
    }

    public String toString() {
        return "BaseMeasurement{type=" + this.f110731c + "'', startTime=" + this.f110732d + '}';
    }

    public C29315b(EnumC29327f enumC29327f) {
        m117984a(enumC29327f);
        this.f110730b = new HashMap<>();
    }

    @Override // com.networkbench.agent.impl.p396e.InterfaceC29309a
    /* renamed from: a */
    public EnumC29327f mo117969a() {
        return this.f110731c;
    }

    /* renamed from: a */
    public void m117985a(HashMap<String, JsonObject> map) {
        this.f110730b = map;
    }
}
