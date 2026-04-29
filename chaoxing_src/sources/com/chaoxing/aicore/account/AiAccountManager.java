package com.chaoxing.aicore.account;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAccountManager {

    /* renamed from: c */
    public static volatile AiAccountManager f16857c;

    /* renamed from: a */
    public final CopyOnWriteArrayList<InterfaceC5672a> f16858a = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    public AiAccount f16859b = m18916b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.account.AiAccountManager$a */
    public interface InterfaceC5672a {
        /* renamed from: a */
        void m18925a();

        /* renamed from: b */
        void m18926b();
    }

    /* renamed from: b */
    public static AiAccount m18916b() {
        AiAccount aiAccount = new AiAccount();
        aiAccount.setUid("");
        aiAccount.setAvatar("");
        aiAccount.setUserName("");
        return aiAccount;
    }

    /* renamed from: c */
    public static AiAccountManager m18917c() {
        if (f16857c == null) {
            synchronized (AiAccountManager.class) {
                try {
                    if (f16857c == null) {
                        f16857c = new AiAccountManager();
                    }
                } finally {
                }
            }
        }
        return f16857c;
    }

    /* renamed from: a */
    public void m18918a(LifecycleOwner owner, final InterfaceC5672a listener) {
        if (owner == null || listener == null) {
            return;
        }
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.aicore.account.AiAccountManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner owner2) {
                owner2.getLifecycle().removeObserver(this);
                AiAccountManager.this.m18923h(listener);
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
        this.f16858a.add(listener);
    }

    /* renamed from: d */
    public AiAccount m18919d() {
        if (this.f16859b == null) {
            this.f16859b = m18916b();
        }
        return this.f16859b;
    }

    /* renamed from: e */
    public boolean m18920e() {
        AiAccount aiAccount = this.f16859b;
        return aiAccount == null || aiAccount.getUid() == null || TextUtils.isEmpty(this.f16859b.getUid().trim());
    }

    /* renamed from: f */
    public final void m18921f() {
        Iterator<InterfaceC5672a> it = this.f16858a.iterator();
        while (it.hasNext()) {
            InterfaceC5672a next = it.next();
            if (next != null) {
                try {
                    next.m18925a();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: g */
    public final void m18922g() {
        Iterator<InterfaceC5672a> it = this.f16858a.iterator();
        while (it.hasNext()) {
            InterfaceC5672a next = it.next();
            if (next != null) {
                try {
                    next.m18926b();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: h */
    public void m18923h(InterfaceC5672a listener) {
        this.f16858a.remove(listener);
    }

    /* renamed from: i */
    public void m18924i(AiAccount user) {
        this.f16859b = user;
        if (!m18920e()) {
            m18921f();
        } else {
            this.f16859b = m18916b();
            m18922g();
        }
    }
}
