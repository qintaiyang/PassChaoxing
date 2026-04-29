package com.chaoxing.facedetection.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.facedetection.C6868R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(14)
/* renamed from: com.chaoxing.facedetection.widget.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6923i extends AbstractC6920f {

    /* renamed from: d */
    public final TextureView f21800d;

    /* renamed from: e */
    public int f21801e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.i$a */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            C6923i.this.m25570n(i11, i12);
            C6923i.this.m25580o();
            C6923i.this.m25558b();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C6923i.this.m25570n(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            C6923i.this.m25570n(i11, i12);
            C6923i.this.m25580o();
            C6923i.this.m25557a();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6920f
    /* renamed from: d */
    public Class mo25560d() {
        return SurfaceTexture.class;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6920f
    /* renamed from: e */
    public Surface mo25561e() {
        return new Surface(this.f21800d.getSurfaceTexture());
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6920f
    /* renamed from: h */
    public View mo25564h() {
        return this.f21800d;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6920f
    /* renamed from: j */
    public boolean mo25566j() {
        return this.f21800d.getSurfaceTexture() != null;
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6920f
    @TargetApi(15)
    /* renamed from: k */
    public void mo25567k(int i11, int i12) {
        this.f21800d.getSurfaceTexture().setDefaultBufferSize(i11, i12);
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6920f
    /* renamed from: m */
    public void mo25569m(int i11) {
        this.f21801e = i11;
        m25580o();
    }

    /* renamed from: o */
    public void m25580o() {
        Matrix matrix = new Matrix();
        int i11 = this.f21801e;
        if (i11 % 180 == 90) {
            float fM25565i = m25565i();
            float fM25559c = m25559c();
            matrix.setPolyToPoly(new float[]{0.0f, 0.0f, fM25565i, 0.0f, 0.0f, fM25559c, fM25565i, fM25559c}, 0, this.f21801e == 90 ? new float[]{0.0f, fM25559c, 0.0f, 0.0f, fM25565i, fM25559c, fM25565i, 0.0f} : new float[]{fM25565i, 0.0f, fM25565i, fM25559c, 0.0f, 0.0f, 0.0f, fM25559c}, 0, 4);
        } else if (i11 == 180) {
            matrix.postRotate(180.0f, m25565i() / 2, m25559c() / 2);
        }
        this.f21800d.setTransform(matrix);
    }

    @Override // com.chaoxing.facedetection.widget.AbstractC6920f
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public SurfaceTexture mo25563g() {
        return this.f21800d.getSurfaceTexture();
    }

    public C6923i(Context context, ViewGroup viewGroup) {
        TextureView textureView = (TextureView) View.inflate(context, C6868R.layout.face_texture_view, viewGroup).findViewById(C6868R.id.texture_view);
        this.f21800d = textureView;
        textureView.setSurfaceTextureListener(new a());
    }
}
