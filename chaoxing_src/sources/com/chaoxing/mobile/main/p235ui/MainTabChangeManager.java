package com.chaoxing.mobile.main.p235ui;

import androidx.annotation.NonNull;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MainTabChangeManager {

    /* renamed from: c */
    public static volatile MainTabChangeManager f60818c;

    /* renamed from: a */
    public String f60819a = MainTabActivity.f60734S;

    /* renamed from: b */
    public final Map<WeakReference<LifecycleOwner>, InterfaceC17060a> f60820b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabChangeManager$a */
    public interface InterfaceC17060a {
        /* renamed from: R8 */
        void mo66115R8(String tabId);
    }

    /* renamed from: g */
    public static MainTabChangeManager m66106g() {
        if (f60818c == null) {
            synchronized (MainTabChangeManager.class) {
                try {
                    if (f60818c == null) {
                        f60818c = new MainTabChangeManager();
                    }
                } finally {
                }
            }
        }
        return f60818c;
    }

    /* renamed from: h */
    public static boolean m66107h(String tabId) {
        return MainTabActivity.f60734S.equals(tabId);
    }

    /* renamed from: i */
    public static boolean m66108i(String tabId) {
        return MainTabActivity.f60736U.equals(tabId);
    }

    /* renamed from: c */
    public void m66109c(LifecycleOwner owner, InterfaceC17060a listener) {
        if (owner == null || listener == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.mobile.main.ui.MainTabChangeManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner owner2) {
                owner2.getLifecycle().removeObserver(this);
                WeakReference weakReferenceM66112f = MainTabChangeManager.this.m66112f(owner2);
                if (weakReferenceM66112f != null) {
                    MainTabChangeManager.this.f60820b.remove(weakReferenceM66112f);
                }
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                C1715c.m2025c(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                C1715c.m2026d(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                C1715c.m2027e(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                C1715c.m2028f(this, lifecycleOwner);
            }
        });
        WeakReference<LifecycleOwner> weakReferenceM66112f = m66112f(owner);
        if (weakReferenceM66112f != null) {
            this.f60820b.put(weakReferenceM66112f, listener);
        } else {
            this.f60820b.put(new WeakReference<>(owner), listener);
        }
    }

    /* renamed from: d */
    public boolean m66110d() {
        return m66107h(this.f60819a);
    }

    /* renamed from: e */
    public boolean m66111e() {
        return m66108i(this.f60819a);
    }

    /* renamed from: f */
    public final WeakReference<LifecycleOwner> m66112f(LifecycleOwner lifecycleOwner) {
        Iterator<WeakReference<LifecycleOwner>> it = this.f60820b.keySet().iterator();
        while (it.hasNext()) {
            WeakReference<LifecycleOwner> next = it.next();
            LifecycleOwner lifecycleOwner2 = next.get();
            if (lifecycleOwner2 == null) {
                it.remove();
            }
            if (lifecycleOwner2 == lifecycleOwner) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: j */
    public final void m66113j(String tabId) {
        Iterator<WeakReference<LifecycleOwner>> it = this.f60820b.keySet().iterator();
        while (it.hasNext()) {
            WeakReference<LifecycleOwner> next = it.next();
            if (next.get() == null) {
                it.remove();
            } else {
                InterfaceC17060a interfaceC17060a = this.f60820b.get(next);
                if (interfaceC17060a != null) {
                    interfaceC17060a.mo66115R8(tabId);
                }
            }
        }
    }

    /* renamed from: k */
    public void m66114k(String tabId) {
        this.f60819a = tabId;
        m66113j(tabId);
    }
}
