package com.networkbench.agent.impl.asyncaction;

import androidx.core.app.NotificationCompat;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29119i {

    /* renamed from: a */
    private static final InterfaceC29242e f109803a = C29243f.m117462a();

    /* renamed from: b */
    private static final List<String> f109804b;

    /* renamed from: c */
    private List<InterfaceC29114d> f109805c = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.asyncaction.i$a */
    public class a implements InvocationHandler {

        /* renamed from: b */
        private Object f109807b;

        public a(Object obj) {
            this.f109807b = obj;
        }

        /* renamed from: b */
        private void m116851b(String str) {
            Iterator it = C29119i.this.f109805c.iterator();
            while (it.hasNext()) {
                ((InterfaceC29114d) it.next()).preMethod();
            }
        }

        /* renamed from: c */
        private void m116852c(String str) {
            Iterator it = C29119i.this.f109805c.iterator();
            while (it.hasNext()) {
                ((InterfaceC29114d) it.next()).sufMethod();
            }
        }

        /* renamed from: a */
        private boolean m116850a(String str) {
            if (C29119i.f109804b.contains(str)) {
                return true;
            }
            return false;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            if (m116850a(name)) {
                m116851b(name);
            }
            Object objInvoke = method.invoke(this.f109807b, objArr);
            if (m116850a(name)) {
                m116852c(name);
            }
            return objInvoke;
        }
    }

    /* renamed from: b */
    public void m116849b(InterfaceC29114d interfaceC29114d) {
        if (interfaceC29114d == null) {
            throw new IllegalArgumentException("error handler can not null");
        }
        this.f109805c.remove(interfaceC29114d);
    }

    static {
        ArrayList arrayList = new ArrayList();
        f109804b = arrayList;
        arrayList.add("run");
        arrayList.add(NotificationCompat.CATEGORY_CALL);
    }

    /* renamed from: a */
    public void m116848a(InterfaceC29114d interfaceC29114d) {
        if (interfaceC29114d != null) {
            this.f109805c.add(interfaceC29114d);
            return;
        }
        throw new IllegalArgumentException("error handler can not null");
    }

    /* renamed from: a */
    public Object m116847a(Object obj) {
        return Proxy.newProxyInstance(obj.getClass().getClassLoader(), obj.getClass().getInterfaces(), new a(obj));
    }
}
