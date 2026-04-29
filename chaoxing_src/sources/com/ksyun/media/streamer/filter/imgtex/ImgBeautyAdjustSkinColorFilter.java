package com.ksyun.media.streamer.filter.imgtex;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.ksyun.media.streamer.util.BitmapLoader;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyAdjustSkinColorFilter extends ImgTexFilter {

    /* renamed from: a */
    private Context f107599a;

    /* renamed from: b */
    private String f107600b;

    /* renamed from: c */
    private Bitmap f107601c;

    /* renamed from: d */
    private String f107602d;

    /* renamed from: e */
    private Bitmap f107603e;

    /* renamed from: f */
    private int[] f107604f;

    /* renamed from: g */
    private int[] f107605g;

    /* renamed from: h */
    private int f107606h;

    /* renamed from: i */
    private int f107607i;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isRuddyRatioSupported() {
        return true;
    }

    public ImgBeautyAdjustSkinColorFilter(GLRender gLRender, Context context, String str, String str2) throws Throwable {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", 12);
        this.f107604f = new int[]{-1};
        this.f107605g = new int[]{-1};
        Bitmap bitmapLoadBitmap = BitmapLoader.loadBitmap(context, str, 0, 0);
        this.f107601c = bitmapLoadBitmap;
        if (bitmapLoadBitmap == null || bitmapLoadBitmap.isRecycled()) {
            throw new IllegalStateException("Resource bitmap not valid!");
        }
        this.f107600b = str;
        this.f107599a = context;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() throws Throwable {
        this.f107606h = getUniformLocation("whitenTexture");
        this.f107607i = getUniformLocation("skinColorRatio");
        Bitmap bitmap = this.f107601c;
        if (bitmap == null || bitmap.isRecycled()) {
            Bitmap bitmapLoadBitmap = BitmapLoader.loadBitmap(this.f107599a, this.f107600b, 0, 0);
            this.f107601c = bitmapLoadBitmap;
            if (bitmapLoadBitmap == null || bitmapLoadBitmap.isRecycled()) {
                throw new IllegalStateException("Resource bitmap not valid!");
            }
        }
        this.f107604f[0] = GlUtil.loadTexture(this.f107601c, -1);
        this.f107601c.recycle();
        this.f107601c = null;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysAfter() {
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.f107604f[0]);
        GLES20.glUniform1i(this.f107606h, 2);
        GLES20.glUniform1f(this.f107607i, this.mRuddyRatio);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        GLES20.glDeleteTextures(1, this.f107604f, 0);
        this.f107604f[0] = -1;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setRuddyRatio(float f11) {
        super.setRuddyRatio(f11);
    }
}
