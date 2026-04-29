package com.chaoxing.mobile.rklive;

import android.os.Handler;
import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rklive.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21743q {

    /* renamed from: a */
    public InterfaceC21719i f80233a;

    /* renamed from: b */
    public Handler f80234b;

    @JavascriptInterface
    public void agreeMeeting(final String jsonInfo) {
        if (this.f80233a != null) {
            this.f80234b.post(new Runnable() { // from class: com.chaoxing.mobile.rklive.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80199a.f80233a.mo85477w3(jsonInfo);
                }
            });
        }
    }

    @JavascriptInterface
    public void applyTimeout() {
        if (this.f80233a != null) {
            this.f80234b.post(new Runnable() { // from class: com.chaoxing.mobile.rklive.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80189a.f80233a.mo85439I3();
                }
            });
        }
    }

    /* renamed from: h */
    public void m86064h(InterfaceC21719i jsBridgeListener, Handler handler) {
        this.f80234b = handler;
        this.f80233a = jsBridgeListener;
    }

    @JavascriptInterface
    public void meetingEvent(final int status) {
        if (this.f80233a != null) {
            this.f80234b.post(new Runnable() { // from class: com.chaoxing.mobile.rklive.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80203a.f80233a.mo85478w4(status);
                }
            });
        }
    }

    @JavascriptInterface
    public void postMsg(final String str) {
        if (this.f80233a != null) {
            this.f80234b.post(new Runnable() { // from class: com.chaoxing.mobile.rklive.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80207a.f80233a.mo85452Y1(str);
                }
            });
        }
    }

    @JavascriptInterface
    public void postNativeMsg(final String str) {
        if (this.f80233a != null) {
            this.f80234b.post(new Runnable() { // from class: com.chaoxing.mobile.rklive.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80222a.f80233a.mo85450X2(str);
                }
            });
        }
    }

    @JavascriptInterface
    public void pushStatusCb(final boolean isPushOk) {
        if (this.f80233a != null) {
            this.f80234b.post(new Runnable() { // from class: com.chaoxing.mobile.rklive.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80211a.f80233a.mo85441L2(isPushOk);
                }
            });
        }
    }

    @JavascriptInterface
    public void showView(final boolean show) {
        if (this.f80233a != null) {
            this.f80234b.post(new Runnable() { // from class: com.chaoxing.mobile.rklive.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80195a.f80233a.mo85437H0(show);
                }
            });
        }
    }
}
