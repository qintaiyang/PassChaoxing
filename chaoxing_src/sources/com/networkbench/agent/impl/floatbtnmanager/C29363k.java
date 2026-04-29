package com.networkbench.agent.impl.floatbtnmanager;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29363k implements InterfaceC29356d {

    /* renamed from: a */
    private final InterfaceC29242e f110942a = C29243f.m117462a();

    /* renamed from: b */
    private List<FloatingViewItem> f110943b = new ArrayList();

    /* renamed from: c */
    private WeakReference<Activity> f110944c;

    @Override // com.networkbench.agent.impl.floatbtnmanager.InterfaceC29356d
    /* renamed from: a */
    public void mo118160a(WeakReference<Activity> weakReference) {
        if (this.f110943b != null) {
            this.f110943b = null;
        }
        this.f110943b = C29361i.m118181a(weakReference.get(), this);
        this.f110944c = weakReference;
        m118184c();
    }

    /* renamed from: b */
    public List<FloatingViewItem> m118183b() {
        return this.f110943b;
    }

    /* renamed from: c */
    public void m118184c() {
        View decorView = this.f110944c.get().getWindow().getDecorView();
        for (FloatingViewItem floatingViewItem : this.f110943b) {
            if (decorView instanceof FrameLayout) {
                ((FrameLayout) decorView).addView(floatingViewItem, new ViewGroup.LayoutParams(-1, -1));
            }
            floatingViewItem.m118089h();
        }
    }

    /* renamed from: d */
    public void m118185d() {
        View decorView = this.f110944c.get().getWindow().getDecorView();
        for (FloatingViewItem floatingViewItem : this.f110943b) {
            floatingViewItem.m118090i();
            if (decorView instanceof FrameLayout) {
                ((FrameLayout) decorView).removeView(floatingViewItem);
            }
        }
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.InterfaceC29356d
    /* renamed from: a */
    public void mo118159a() {
        m118185d();
    }
}
