package com.networkbench.agent.impl.plugin.p421f;

import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.EnumC29586e;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29705p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29599i {

    /* renamed from: d */
    protected static InterfaceC29242e f111763d = C29243f.m117462a();

    /* renamed from: e */
    public EnumC29586e f111766e;

    /* renamed from: b */
    List<AbstractC29614h> f111764b = new CopyOnWriteArrayList();

    /* renamed from: c */
    protected Map<String, Object> f111765c = new HashMap();

    /* renamed from: f */
    protected AtomicInteger f111767f = new AtomicInteger(0);

    /* renamed from: a */
    public abstract void mo119049a();

    /* renamed from: a */
    public void m119062a(AbstractC29614h abstractC29614h, Boolean bool) {
        if (abstractC29614h != null) {
            synchronized (this.f111764b) {
                try {
                    if (bool.booleanValue() && m119060b(abstractC29614h)) {
                        return;
                    }
                    this.f111764b.add(abstractC29614h);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: f */
    public synchronized void m119068f() {
        try {
            for (AbstractC29614h abstractC29614h : this.f111764b) {
                if (abstractC29614h.f111860l && !abstractC29614h.f111861m && !abstractC29614h.f111857i.m117729a()) {
                    if (!C29705p.f112227p) {
                        C29680ae.m119551a(abstractC29614h);
                    }
                    abstractC29614h.f111861m = true;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private boolean m119060b(AbstractC29614h abstractC29614h) {
        Iterator<AbstractC29614h> it = this.f111764b.iterator();
        while (it.hasNext()) {
            if (it.next().m119127d().equals(abstractC29614h.m119127d())) {
                C29245h.m117478e("这个pluginObserver已经注册过类似的了.." + abstractC29614h.toString());
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public List<AbstractC29614h> m119065c() {
        return this.f111764b;
    }

    /* renamed from: d */
    public void m119066d() {
        C29245h.m117478e("PluginObserver  notifyObservers  list.size():" + this.f111764b.size());
        if (this.f111764b.size() <= 0) {
            mo119049a();
            return;
        }
        for (AbstractC29614h abstractC29614h : this.f111764b) {
            C29245h.m117478e("PluginObserver  notifyObservers    pluginObserver.getClass().getSimpleName()" + abstractC29614h.getClass().getSimpleName());
            abstractC29614h.m119128e();
        }
    }

    /* renamed from: e */
    public Map<String, Object> m119067e() {
        return this.f111765c;
    }

    public AbstractC29599i(EnumC29586e enumC29586e) {
        this.f111766e = enumC29586e;
    }

    /* renamed from: a */
    public void m119061a(AbstractC29614h abstractC29614h) {
        if (abstractC29614h != null) {
            this.f111764b.remove(abstractC29614h);
        }
    }

    /* renamed from: a */
    public void m119064a(String str, Object obj) {
        this.f111765c.put(str, obj);
    }

    /* renamed from: a */
    public void m119063a(String str) {
        C29595e c29595e;
        if (this.f111767f.incrementAndGet() == this.f111764b.size()) {
            mo119049a();
        }
        m119068f();
        C29245h.m117478e("onResponse  执行完一个task Id :  " + str);
        if (TextUtils.isEmpty(str) || (c29595e = C29598h.f111762i.get(str)) == null) {
            return;
        }
        c29595e.f111753b = false;
        C29245h.m117478e("onResponse  执行完一个task Id observerData state:  false");
    }
}
