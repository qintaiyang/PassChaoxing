package com.chaoxing.aivoiceui.image.camera;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.aivoiceui.C5421R;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5446i extends AbstractC5443f {

    /* renamed from: d */
    public final TextureView f15863d;

    /* renamed from: e */
    public int f15864e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.i$a */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i9, int i10) {
            C5446i.this.m17174n(i9, i10);
            C5446i.this.m17184o();
            C5446i.this.m17162b();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C5446i.this.m17174n(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i9, int i10) {
            C5446i.this.m17174n(i9, i10);
            C5446i.this.m17184o();
            C5446i.this.m17161a();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f
    /* renamed from: d */
    public Class mo17164d() {
        return SurfaceTexture.class;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f
    /* renamed from: e */
    public Surface mo17165e() {
        return new Surface(this.f15863d.getSurfaceTexture());
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f
    /* renamed from: h */
    public View mo17168h() {
        return this.f15863d;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f
    /* renamed from: j */
    public boolean mo17170j() {
        return this.f15863d.getSurfaceTexture() != null;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f
    /* renamed from: k */
    public void mo17171k(int i9, int i10) {
        this.f15863d.getSurfaceTexture().setDefaultBufferSize(i9, i10);
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f
    /* renamed from: m */
    public void mo17173m(int i9) {
        this.f15864e = i9;
        m17184o();
    }

    /* renamed from: o */
    public void m17184o() {
        Matrix matrix = new Matrix();
        int i9 = this.f15864e;
        if (i9 % InterfaceC5687r.f17547g1 == 90) {
            float fM17169i = m17169i();
            float fM17163c = m17163c();
            matrix.setPolyToPoly(new float[]{0.0f, 0.0f, fM17169i, 0.0f, 0.0f, fM17163c, fM17169i, fM17163c}, 0, this.f15864e == 90 ? new float[]{0.0f, fM17163c, 0.0f, 0.0f, fM17169i, fM17163c, fM17169i, 0.0f} : new float[]{fM17169i, 0.0f, fM17169i, fM17163c, 0.0f, 0.0f, 0.0f, fM17163c}, 0, 4);
        } else if (i9 == 180) {
            matrix.postRotate(180.0f, m17169i() / 2, m17163c() / 2);
        }
        this.f15863d.setTransform(matrix);
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5443f
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public SurfaceTexture mo17167g() {
        return this.f15863d.getSurfaceTexture();
    }

    public C5446i(Context context, ViewGroup viewGroup) {
        TextureView textureView = (TextureView) View.inflate(context, C5421R.layout.cxai_camera_texture_view, viewGroup).findViewById(C5421R.id.texture_view);
        this.f15863d = textureView;
        textureView.setSurfaceTextureListener(new a());
    }
}
