package com.chaoxing.aivoiceui.image.camera;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5972i extends AbstractC5969f {

    /* renamed from: d */
    public final TextureView f17590d;

    /* renamed from: e */
    public int f17591e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.i$a */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            C5972i.this.m20433n(i11, i12);
            C5972i.this.m20443o();
            C5972i.this.m20421b();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C5972i.this.m20433n(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            C5972i.this.m20433n(i11, i12);
            C5972i.this.m20443o();
            C5972i.this.m20420a();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f
    /* renamed from: d */
    public Class mo20423d() {
        return SurfaceTexture.class;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f
    /* renamed from: e */
    public Surface mo20424e() {
        return new Surface(this.f17590d.getSurfaceTexture());
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f
    /* renamed from: h */
    public View mo20427h() {
        return this.f17590d;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f
    /* renamed from: j */
    public boolean mo20429j() {
        return this.f17590d.getSurfaceTexture() != null;
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f
    /* renamed from: k */
    public void mo20430k(int i11, int i12) {
        this.f17590d.getSurfaceTexture().setDefaultBufferSize(i11, i12);
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f
    /* renamed from: m */
    public void mo20432m(int i11) {
        this.f17591e = i11;
        m20443o();
    }

    /* renamed from: o */
    public void m20443o() {
        Matrix matrix = new Matrix();
        int i11 = this.f17591e;
        if (i11 % 180 == 90) {
            float fM20428i = m20428i();
            float fM20422c = m20422c();
            matrix.setPolyToPoly(new float[]{0.0f, 0.0f, fM20428i, 0.0f, 0.0f, fM20422c, fM20428i, fM20422c}, 0, this.f17591e == 90 ? new float[]{0.0f, fM20422c, 0.0f, 0.0f, fM20428i, fM20422c, fM20428i, 0.0f} : new float[]{fM20428i, 0.0f, fM20428i, fM20422c, 0.0f, 0.0f, 0.0f, fM20422c}, 0, 4);
        } else if (i11 == 180) {
            matrix.postRotate(180.0f, m20428i() / 2, m20422c() / 2);
        }
        this.f17590d.setTransform(matrix);
    }

    @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5969f
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public SurfaceTexture mo20426g() {
        return this.f17590d.getSurfaceTexture();
    }

    public C5972i(Context context, ViewGroup viewGroup) {
        TextureView textureView = (TextureView) View.inflate(context, C5947R.layout.cxai_camera_texture_view, viewGroup).findViewById(C5947R.id.texture_view);
        this.f17590d = textureView;
        textureView.setSurfaceTextureListener(new a());
    }
}
