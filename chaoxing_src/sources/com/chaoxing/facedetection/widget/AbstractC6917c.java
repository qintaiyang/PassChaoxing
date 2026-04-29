package com.chaoxing.facedetection.widget;

import android.hardware.Camera;
import android.view.View;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6917c {

    /* renamed from: a */
    public final a f21776a;

    /* renamed from: b */
    public final AbstractC6920f f21777b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.c$a */
    public interface a {
        /* renamed from: a */
        void mo25495a();

        /* renamed from: b */
        void mo25496b(byte[] bArr);

        /* renamed from: c */
        void mo25497c();

        /* renamed from: d */
        void mo25498d(byte[] bArr);

        /* renamed from: e */
        void mo25499e();

        /* renamed from: f */
        void mo25500f();

        /* renamed from: g */
        void mo25501g(Exception exc);

        void onCameraClosed();
    }

    /* renamed from: a */
    public abstract AspectRatio mo25521a();

    /* renamed from: b */
    public abstract boolean mo25522b();

    /* renamed from: c */
    public abstract Camera mo25523c();

    /* renamed from: d */
    public abstract int mo25524d();

    /* renamed from: e */
    public abstract int mo25525e();

    /* renamed from: f */
    public abstract int mo25526f();

    /* renamed from: g */
    public abstract int mo25527g();

    /* renamed from: h */
    public abstract Set<AspectRatio> mo25528h();

    /* renamed from: j */
    public abstract boolean mo25529j();

    /* renamed from: k */
    public abstract boolean mo25530k(AspectRatio aspectRatio);

    /* renamed from: l */
    public abstract void mo25531l(boolean z11);

    /* renamed from: m */
    public abstract void mo25532m(int i11);

    /* renamed from: n */
    public abstract void mo25533n(boolean z11);

    /* renamed from: o */
    public abstract void mo25534o(int i11);

    /* renamed from: p */
    public abstract void mo25535p(int i11);

    /* renamed from: q */
    public abstract void mo25536q(boolean z11);

    /* renamed from: r */
    public abstract void mo25537r(C6921g c6921g);

    /* renamed from: s */
    public abstract void mo25538s(C6921g c6921g);

    /* renamed from: t */
    public abstract boolean mo25539t();

    /* renamed from: u */
    public abstract void mo25540u();

    /* renamed from: v */
    public abstract void mo25541v();

    /* renamed from: i */
    public View m25552i() {
        return this.f21777b.mo25564h();
    }

    public AbstractC6917c(a aVar, AbstractC6920f abstractC6920f) {
        this.f21776a = aVar;
        this.f21777b = abstractC6920f;
    }
}
