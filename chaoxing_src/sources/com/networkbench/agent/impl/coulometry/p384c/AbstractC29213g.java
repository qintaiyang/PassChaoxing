package com.networkbench.agent.impl.coulometry.p384c;

import android.content.Context;
import com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b;
import com.networkbench.agent.impl.p391d.C29245h;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29213g extends AbstractC29212f {
    /* renamed from: c */
    public abstract String mo117210c();

    /* renamed from: d */
    public abstract String mo117211d();

    /* renamed from: a */
    public void m117248a(Method method, Object[] objArr) {
        try {
            C29211e c29211eM117205a = this.f110149a.m117205a(method);
            if (c29211eM117205a != null) {
                c29211eM117205a.m117246a(method, objArr);
            }
        } catch (Throwable th2) {
            C29245h.m117499z("ServiceProxyHook invoke error:" + th2.getMessage());
        }
    }

    public AbstractC29213g(Context context, AbstractC29175b abstractC29175b) {
        super(context, abstractC29175b);
    }

    /* renamed from: e */
    public String m117249e() {
        return mo117210c();
    }
}
