package com.chaoxing.aivoiceui.image.camera;

import android.hardware.Camera;
import android.view.View;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5966c {

    /* renamed from: a */
    public final a f17566a;

    /* renamed from: b */
    public final AbstractC5969f f17567b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.c$a */
    public interface a {
        /* renamed from: a */
        void mo20356a();

        /* renamed from: b */
        void mo20357b(byte[] bArr);

        /* renamed from: c */
        void mo20358c();

        /* renamed from: d */
        void mo20359d(byte[] bArr);

        /* renamed from: e */
        void mo20360e();

        /* renamed from: f */
        void mo20361f();

        /* renamed from: g */
        void mo20362g(Exception exc);

        /* renamed from: n0 */
        void mo20366n0(int i11);

        void onCameraClosed();
    }

    /* renamed from: a */
    public abstract AspectRatio mo20383a();

    /* renamed from: b */
    public abstract boolean mo20384b();

    /* renamed from: c */
    public abstract Camera mo20385c();

    /* renamed from: d */
    public abstract int mo20386d();

    /* renamed from: e */
    public abstract int mo20387e();

    /* renamed from: f */
    public abstract int mo20388f();

    /* renamed from: g */
    public abstract int mo20389g();

    /* renamed from: h */
    public abstract Set<AspectRatio> mo20390h();

    /* renamed from: j */
    public abstract boolean mo20391j();

    /* renamed from: k */
    public abstract boolean mo20392k(AspectRatio aspectRatio);

    /* renamed from: l */
    public abstract void mo20393l(boolean z11);

    /* renamed from: m */
    public abstract void mo20394m(int i11);

    /* renamed from: n */
    public abstract void mo20395n(boolean z11);

    /* renamed from: o */
    public abstract void mo20396o(int i11);

    /* renamed from: p */
    public abstract void mo20397p(int i11);

    /* renamed from: q */
    public abstract void mo20398q(boolean z11);

    /* renamed from: r */
    public abstract void mo20399r(C5970g c5970g);

    /* renamed from: s */
    public abstract void mo20400s(C5970g c5970g);

    /* renamed from: t */
    public abstract boolean mo20401t();

    /* renamed from: u */
    public abstract void mo20402u();

    /* renamed from: v */
    public abstract void mo20403v();

    /* renamed from: i */
    public View m20414i() {
        return this.f17567b.mo20427h();
    }

    public AbstractC5966c(a aVar, AbstractC5969f abstractC5969f) {
        this.f17566a = aVar;
        this.f17567b = abstractC5969f;
    }
}
