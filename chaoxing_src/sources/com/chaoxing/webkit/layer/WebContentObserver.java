package com.chaoxing.webkit.layer;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebContentObserver implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    public WebView f95523a;

    /* renamed from: b */
    public int f95524b;

    /* renamed from: c */
    public InterfaceC25054a f95525c;

    /* renamed from: e */
    public boolean f95527e;

    /* renamed from: d */
    public Handler f95526d = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public Runnable f95528f = new Runnable() { // from class: com.chaoxing.webkit.layer.q
        @Override // java.lang.Runnable
        public final void run() {
            this.f95565a.m102722g();
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.WebContentObserver$a */
    public interface InterfaceC25054a {
        /* renamed from: a */
        void mo102727a();
    }

    /* renamed from: g */
    public final void m102722g() {
        InterfaceC25054a interfaceC25054a = this.f95525c;
        if (interfaceC25054a != null) {
            interfaceC25054a.mo102727a();
        }
    }

    /* renamed from: h */
    public final void m102723h(LifecycleOwner owner) {
        if (this.f95523a == null || owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.webkit.layer.WebContentObserver.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    WebContentObserver.this.f95526d.removeCallbacks(WebContentObserver.this.f95528f);
                    WebContentObserver.this.m102726k();
                    WebContentObserver.this.f95528f = null;
                    WebContentObserver.this.f95525c = null;
                    WebContentObserver.this.f95523a = null;
                    source.getLifecycle().removeObserver(this);
                }
            }
        });
    }

    /* renamed from: i */
    public void m102724i(InterfaceC25054a listener) {
        this.f95525c = listener;
    }

    /* renamed from: j */
    public void m102725j() {
        WebView webView = this.f95523a;
        if (webView == null || this.f95527e) {
            return;
        }
        this.f95524b = webView.getContentHeight();
        this.f95523a.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.f95527e = true;
    }

    /* renamed from: k */
    public void m102726k() {
        WebView webView = this.f95523a;
        if (webView != null) {
            webView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f95527e = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int contentHeight;
        WebView webView = this.f95523a;
        if (webView == null || this.f95524b == (contentHeight = webView.getContentHeight())) {
            return;
        }
        this.f95524b = contentHeight;
        this.f95526d.removeCallbacks(this.f95528f);
        this.f95526d.postDelayed(this.f95528f, 50L);
    }

    public WebContentObserver(LifecycleOwner owner, WebView webView) {
        this.f95523a = webView;
        m102723h(owner);
    }
}
