package com.alibaba.android.arouter.core;

import android.content.Context;
import android.util.LruCache;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.utils.C3734b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Route(path = "/arouter/service/autowired")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AutowiredServiceImpl implements AutowiredService {

    /* renamed from: a */
    public LruCache<String, ISyringe> f7348a;

    /* renamed from: b */
    public List<String> f7349b;

    @Override // com.alibaba.android.arouter.facade.service.AutowiredService
    public void autowire(Object obj) {
        m9652o(obj, null);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.f7348a = new LruCache<>(50);
        this.f7349b = new ArrayList();
    }

    /* renamed from: o */
    public final void m9652o(Object obj, Class<?> cls) {
        if (cls == null) {
            cls = obj.getClass();
        }
        ISyringe iSyringeM9653p = m9653p(cls);
        if (iSyringeM9653p != null) {
            iSyringeM9653p.inject(obj);
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass.getName().startsWith("android")) {
            return;
        }
        m9652o(obj, superclass);
    }

    /* renamed from: p */
    public final ISyringe m9653p(Class<?> cls) {
        String name = cls.getName();
        try {
            if (!this.f7349b.contains(name)) {
                ISyringe iSyringe = this.f7348a.get(name);
                if (iSyringe == null) {
                    iSyringe = (ISyringe) Class.forName(cls.getName() + C3734b.f7399g).getConstructor(null).newInstance(null);
                }
                this.f7348a.put(name, iSyringe);
                return iSyringe;
            }
        } catch (Exception unused) {
            this.f7349b.add(name);
        }
        return null;
    }
}
