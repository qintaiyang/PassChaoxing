package com.chaoxing.mobile.resource;

import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21592x {

    /* renamed from: b */
    public static C21592x f79682b = new C21592x();

    /* renamed from: c */
    public static List<Resource> f79683c = new ArrayList();

    /* renamed from: a */
    public a f79684a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.x$a */
    public interface a {
        /* renamed from: a */
        void mo4479a(List<Resource> selectedResource);
    }

    /* renamed from: d */
    public static synchronized C21592x m85366d() {
        try {
            if (f79682b == null) {
                synchronized (C21592x.class) {
                    try {
                        if (f79682b == null) {
                            f79682b = new C21592x();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f79682b;
    }

    /* renamed from: a */
    public void m85367a(Resource addResource) {
        if (addResource == null) {
            return;
        }
        ArrayList<Resource> arrayList = new ArrayList();
        arrayList.add(addResource);
        boolean z11 = false;
        for (Resource resource : arrayList) {
            Iterator<Resource> it = f79683c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                f79683c.add(resource);
            }
        }
    }

    /* renamed from: c */
    public void m85369c() {
        List<Resource> list = f79683c;
        if (list != null) {
            list.clear();
        }
        if (this.f79684a != null) {
            this.f79684a = null;
        }
    }

    /* renamed from: e */
    public List<Resource> m85370e() {
        return f79683c;
    }

    /* renamed from: f */
    public a m85371f() {
        return this.f79684a;
    }

    /* renamed from: g */
    public void m85372g(Resource resource) {
        Iterator<Resource> it = f79683c.iterator();
        while (it.hasNext()) {
            Resource next = it.next();
            if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: h */
    public void m85373h(List<Resource> selectedResource) {
        a aVar = this.f79684a;
        if (aVar != null) {
            aVar.mo4479a(selectedResource);
        }
        this.f79684a = null;
    }

    /* renamed from: i */
    public void m85374i(a selectorCallback) {
        this.f79684a = selectorCallback;
    }

    /* renamed from: b */
    public void m85368b(List<Resource> list) {
        boolean z11 = false;
        for (Resource resource : list) {
            Iterator<Resource> it = f79683c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                f79683c.add(resource);
            }
        }
    }
}
