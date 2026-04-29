package com.networkbench.agent.impl.coulometry.p384c;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29186a {

    /* renamed from: a */
    protected Map<String, C29211e> f110111a = new HashMap(10);

    /* renamed from: b */
    protected ConcurrentHashMap<Integer, C29208d> f110112b = new ConcurrentHashMap<>();

    /* renamed from: a */
    public ConcurrentHashMap<Integer, C29208d> m117206a() {
        return this.f110112b;
    }

    /* renamed from: b */
    public abstract void mo117207b();

    /* renamed from: a */
    public C29211e m117205a(Method method) {
        if (method != null) {
            return this.f110111a.get(method.getName());
        }
        return null;
    }

    public AbstractC29186a() {
        mo117207b();
    }
}
