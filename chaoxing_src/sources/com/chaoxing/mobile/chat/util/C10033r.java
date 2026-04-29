package com.chaoxing.mobile.chat.util;

import android.text.TextUtils;
import com.chaoxing.mobile.common.C10881c;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10033r {

    /* renamed from: b */
    public static C10033r f33549b;

    /* renamed from: c */
    public static Executor f33550c = C10881c.m41482b(2, 3, 5);

    /* renamed from: a */
    public List<c> f33551a = Collections.synchronizedList(new ArrayList());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.r$a */
    public class a implements InterfaceC40499d<c> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f33552a;

        public a(final InterfaceC26057a val$listener) {
            this.f33552a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(c cacheBean) {
            InterfaceC26057a interfaceC26057a = this.f33552a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(cacheBean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f33552a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.r$b */
    public class b implements InterfaceC40498c<c> {

        /* renamed from: a */
        public final /* synthetic */ String f33554a;

        /* renamed from: b */
        public final /* synthetic */ Class f33555b;

        public b(final String val$json, final Class val$tClass) {
            this.f33554a = val$json;
            this.f33555b = val$tClass;
        }

        /* renamed from: a */
        public c m38328a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10033r.this.m38321c();
            c cVar = new c(C10033r.this, null);
            cVar.f33557a = this.f33554a;
            cVar.f33558b = this.f33555b;
            cVar.f33560d = System.currentTimeMillis();
            C10033r.this.f33551a.add(cVar);
            cVar.f33559c = C41243d.m166798a().m107935r(this.f33554a, this.f33555b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cVar;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ c doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            c cVarM38328a = m38328a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cVarM38328a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.r$c */
    public class c<T> {

        /* renamed from: a */
        public String f33557a;

        /* renamed from: b */
        public Class<T> f33558b;

        /* renamed from: c */
        public T f33559c;

        /* renamed from: d */
        public long f33560d;

        public c() {
        }

        public /* synthetic */ c(C10033r c10033r, a aVar) {
            this();
        }
    }

    /* renamed from: d */
    public synchronized void m38322d() {
        this.f33551a.clear();
    }

    /* renamed from: e */
    public final synchronized void m38323e() {
        int i11 = 0;
        while (!this.f33551a.isEmpty()) {
            this.f33551a.remove(0);
            i11++;
            if (i11 > 200) {
                return;
            }
        }
    }

    /* renamed from: h */
    public <T> T m38325h(String str, Class<T> cls) {
        a aVar;
        c cVar;
        int i11 = 0;
        while (true) {
            aVar = null;
            if (i11 >= this.f33551a.size()) {
                cVar = null;
                break;
            }
            cVar = this.f33551a.get(i11);
            if (cls == cVar.f33558b && TextUtils.equals(str, cVar.f33557a)) {
                cVar.f33560d = System.currentTimeMillis();
                if (cVar.f33559c != null) {
                    return (T) cVar.f33559c;
                }
            } else {
                i11++;
            }
        }
        m38321c();
        if (cVar == null) {
            cVar = new c(this, aVar);
            cVar.f33557a = str;
            cVar.f33558b = cls;
            cVar.f33560d = System.currentTimeMillis();
            this.f33551a.add(cVar);
        }
        T t11 = (T) C41243d.m166798a().m107935r(str, cls);
        cVar.f33559c = t11;
        return t11;
    }

    /* renamed from: i */
    public <T> T m38326i(String str, Class<T> cls, InterfaceC26057a interfaceC26057a) {
        for (int i11 = 0; i11 < this.f33551a.size(); i11++) {
            c cVar = this.f33551a.get(i11);
            if (cVar != null && cls == cVar.f33558b && TextUtils.equals(str, cVar.f33557a)) {
                cVar.f33560d = System.currentTimeMillis();
                return (T) cVar.f33559c;
            }
        }
        C40496a.m164887c().m31224b(new b(str, cls), f33550c).mo31205b(new a(interfaceC26057a));
        return null;
    }

    /* renamed from: g */
    public static C10033r m38320g() {
        if (f33549b == null) {
            f33549b = new C10033r();
        }
        return f33549b;
    }

    /* renamed from: c */
    public final void m38321c() {
        if (this.f33551a.size() >= 1000) {
            m38323e();
        }
    }

    /* renamed from: f */
    public <T> List<T> m38324f(Class<T> clazz) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                for (c cVar : this.f33551a) {
                    if (cVar.f33558b == clazz && cVar.f33559c != null) {
                        arrayList.add(cVar.f33559c);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }
}
