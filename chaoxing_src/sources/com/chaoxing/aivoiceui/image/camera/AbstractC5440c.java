package com.chaoxing.aivoiceui.image.camera;

import android.hardware.Camera;
import android.view.View;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5440c {

    /* renamed from: a */
    public final a f15839a;

    /* renamed from: b */
    public final AbstractC5443f f15840b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.c$a */
    public interface a {
        /* renamed from: a */
        void mo17097a();

        /* renamed from: b */
        void mo17098b(byte[] bArr);

        /* renamed from: c */
        void mo17099c();

        /* renamed from: d */
        void mo17100d(byte[] bArr);

        /* renamed from: e */
        void mo17101e();

        /* renamed from: f */
        void mo17102f();

        /* renamed from: g */
        void mo17103g(Exception exc);

        /* renamed from: n0 */
        void mo17107n0(int i9);

        void onCameraClosed();
    }

    /* renamed from: a */
    public abstract AspectRatio mo17124a();

    /* renamed from: b */
    public abstract boolean mo17125b();

    /* renamed from: c */
    public abstract Camera mo17126c();

    /* renamed from: d */
    public abstract int mo17127d();

    /* renamed from: e */
    public abstract int mo17128e();

    /* renamed from: f */
    public abstract int mo17129f();

    /* renamed from: g */
    public abstract int mo17130g();

    /* renamed from: h */
    public abstract Set<AspectRatio> mo17131h();

    /* renamed from: j */
    public abstract boolean mo17132j();

    /* renamed from: k */
    public abstract boolean mo17133k(AspectRatio aspectRatio);

    /* renamed from: l */
    public abstract void mo17134l(boolean z9);

    /* renamed from: m */
    public abstract void mo17135m(int i9);

    /* renamed from: n */
    public abstract void mo17136n(boolean z9);

    /* renamed from: o */
    public abstract void mo17137o(int i9);

    /* renamed from: p */
    public abstract void mo17138p(int i9);

    /* renamed from: q */
    public abstract void mo17139q(boolean z9);

    /* renamed from: r */
    public abstract void mo17140r(C5444g c5444g);

    /* renamed from: s */
    public abstract void mo17141s(C5444g c5444g);

    /* renamed from: t */
    public abstract boolean mo17142t();

    /* renamed from: u */
    public abstract void mo17143u();

    /* renamed from: v */
    public abstract void mo17144v();

    /* renamed from: i */
    public View m17155i() {
        return this.f15840b.mo17168h();
    }

    public AbstractC5440c(a aVar, AbstractC5443f abstractC5443f) {
        this.f15839a = aVar;
        this.f15840b = abstractC5443f;
    }
}
