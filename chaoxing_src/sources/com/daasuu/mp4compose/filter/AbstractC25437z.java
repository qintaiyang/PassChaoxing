package com.daasuu.mp4compose.filter;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Size;
import com.baidu.platform.comapi.bmsdk.BmLocated;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25437z extends C25411i {

    /* renamed from: v */
    public static final String f96949v = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform lowp sampler2D sTexture;\nuniform lowp sampler2D oTexture;\nvoid main() {\n   lowp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n   lowp vec4 textureColor2 = texture2D(oTexture, vTextureCoord);\n   \n   gl_FragColor = mix(textureColor, textureColor2, textureColor2.a);\n}\n";

    /* renamed from: s */
    public int[] f96950s;

    /* renamed from: t */
    public Bitmap f96951t;

    /* renamed from: u */
    public Size f96952u;

    /* renamed from: m */
    public abstract void mo103901m(Canvas canvas);

    public AbstractC25437z() {
        super(C25411i.f96855j, f96949v);
        this.f96950s = new int[1];
        this.f96951t = null;
        this.f96952u = new Size(1280, 720);
    }

    /* renamed from: n */
    public static void m104016n(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        if (this.f96951t == null) {
            m104017l();
        }
        if (this.f96951t.getWidth() != this.f96952u.getWidth() || this.f96951t.getHeight() != this.f96952u.getHeight()) {
            m104017l();
        }
        this.f96951t.eraseColor(Color.argb(0, 0, 0, 0));
        Canvas canvas = new Canvas(this.f96951t);
        canvas.scale(1.0f, -1.0f, canvas.getWidth() / 2, canvas.getHeight() / 2);
        mo103901m(canvas);
        int iM103944c = m103944c("oTexture");
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.f96950s[0]);
        Bitmap bitmap = this.f96951t;
        if (bitmap != null && !bitmap.isRecycled()) {
            GLUtils.texImage2D(3553, 0, 6408, this.f96951t, 0);
        }
        GLES20.glUniform1i(iM103944c, 3);
    }

    /* renamed from: l */
    public final void m104017l() {
        m104016n(this.f96951t);
        this.f96951t = Bitmap.createBitmap(this.f96952u.getWidth(), this.f96952u.getHeight(), Bitmap.Config.ARGB_8888);
    }

    /* renamed from: o */
    public void m104018o(Size size) {
        this.f96952u = size;
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: i */
    public void mo103909i(int i11, int i12) {
        super.mo103909i(i11, i12);
        m104018o(new Size(i11, i12));
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: j */
    public void mo103949j() {
        super.mo103949j();
        GLES20.glGenTextures(1, this.f96950s, 0);
        GLES20.glBindTexture(3553, this.f96950s[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        m104017l();
    }
}
