package com.ksyun.media.streamer.filter.imgtex;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.ksyun.media.streamer.util.BitmapLoader;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyLookUpFilter extends ImgTexFilter {

    /* renamed from: a */
    private final Object f107645a;

    /* renamed from: b */
    private Context f107646b;

    /* renamed from: c */
    private String f107647c;

    /* renamed from: d */
    private Bitmap f107648d;

    /* renamed from: e */
    private int[] f107649e;

    /* renamed from: f */
    private float f107650f;

    /* renamed from: g */
    private int f107651g;

    /* renamed from: h */
    private int f107652h;

    public ImgBeautyLookUpFilter(GLRender gLRender, Context context) {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", 10);
        this.f107645a = new Object();
        this.f107649e = new int[]{-1};
        this.f107650f = 0.5f;
        this.f107646b = context;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        synchronized (this.f107645a) {
            try {
                Bitmap bitmap = this.f107648d;
                if (bitmap != null && !bitmap.isRecycled()) {
                    int[] iArr = this.f107649e;
                    iArr[0] = GlUtil.loadTexture(this.f107648d, iArr[0]);
                    this.f107648d.recycle();
                    this.f107648d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.f107649e[0]);
        GLES20.glUniform1i(this.f107651g, 2);
        GLES20.glUniform1f(this.f107652h, this.f107650f);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        this.f107651g = getUniformLocation("lookUpTexture");
        this.f107652h = getUniformLocation("intensity");
        synchronized (this.f107645a) {
            try {
                Bitmap bitmap = this.f107648d;
                if (bitmap == null || bitmap.isRecycled()) {
                    Bitmap bitmapLoadBitmap = BitmapLoader.loadBitmap(this.f107646b, this.f107647c, 0, 0);
                    this.f107648d = bitmapLoadBitmap;
                    if (bitmapLoadBitmap == null || bitmapLoadBitmap.isRecycled()) {
                        throw new IllegalArgumentException("Resource bitmap not valid!");
                    }
                }
                this.f107649e[0] = GlUtil.loadTexture(this.f107648d, -1);
                this.f107648d.recycle();
                this.f107648d = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setIntensity(float f11) {
        this.f107650f = f11;
    }

    public void setLookupBitmap(String str) throws Throwable {
        Bitmap bitmapLoadBitmap = BitmapLoader.loadBitmap(this.f107646b, str, 0, 0);
        if (bitmapLoadBitmap == null || bitmapLoadBitmap.isRecycled()) {
            throw new IllegalArgumentException("Resource bitmap not valid!");
        }
        synchronized (this.f107645a) {
            this.f107647c = str;
            this.f107648d = bitmapLoadBitmap;
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysAfter() {
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        GLES20.glDeleteTextures(1, this.f107649e, 0);
        this.f107649e[0] = -1;
    }
}
