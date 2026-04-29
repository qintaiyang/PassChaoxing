package com.chaoxing.input;

import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.input.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7617f {

    /* renamed from: a */
    public final Map<WeakReference<LifecycleOwner>, C7620i> f24576a = new HashMap();

    /* renamed from: b */
    public void m28651b() {
        this.f24576a.clear();
    }

    /* renamed from: c */
    public C7620i m28652c() {
        C7620i c7620i;
        for (WeakReference<LifecycleOwner> weakReference : this.f24576a.keySet()) {
            if (weakReference != null && weakReference.get() != null && (c7620i = this.f24576a.get(weakReference)) != null && c7620i.isActive()) {
                return c7620i;
            }
        }
        return null;
    }

    /* renamed from: d */
    public boolean m28653d() {
        return this.f24576a.size() > 0;
    }

    /* renamed from: e */
    public void m28654e(LifecycleOwner lifecycleOwner) {
        Iterator<WeakReference<LifecycleOwner>> it = this.f24576a.keySet().iterator();
        while (it.hasNext()) {
            WeakReference<LifecycleOwner> next = it.next();
            if (next == null) {
                it.remove();
            } else if (next.get() == lifecycleOwner) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public void m28650a(LifecycleOwner lifecycleOwner, C7620i c7620i) {
        m28654e(lifecycleOwner);
        this.f24576a.put(new WeakReference<>(lifecycleOwner), c7620i);
    }
}
