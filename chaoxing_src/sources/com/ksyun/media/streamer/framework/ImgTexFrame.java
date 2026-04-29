package com.ksyun.media.streamer.framework;

import android.opengl.Matrix;
import com.ksyun.media.streamer.util.gles.FboManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexFrame extends AVFrameBase {
    public static final int NO_TEXTURE = -1;

    /* renamed from: a */
    private static final float[] f107836a = new float[16];

    /* renamed from: b */
    private FboManager f107837b;
    public ImgTexFormat format;
    public final float[] texMatrix;
    public int textureId;

    public ImgTexFrame(ImgTexFormat imgTexFormat, FboManager fboManager, int i11, float[] fArr, long j11) {
        this(imgTexFormat, i11, fArr, j11);
        this.f107837b = fboManager;
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public synchronized void ref() {
        if (isRefCounted()) {
            this.f107837b.lock(this.textureId);
        }
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public synchronized void unref() {
        if (isRefCounted()) {
            this.f107837b.unlock(this.textureId);
        }
    }

    @Override // com.ksyun.media.streamer.framework.AVFrameBase
    public boolean isRefCounted() {
        return (this.f107837b == null || this.textureId == -1) ? false : true;
    }

    public ImgTexFrame(ImgTexFormat imgTexFormat, int i11, float[] fArr, long j11) {
        this.f107837b = null;
        this.format = imgTexFormat;
        this.textureId = i11;
        this.pts = j11;
        this.flags = 0;
        if (fArr != null && fArr.length == 16) {
            this.texMatrix = fArr;
            return;
        }
        float[] fArr2 = f107836a;
        this.texMatrix = fArr2;
        Matrix.setIdentityM(fArr2, 0);
    }

    public ImgTexFrame(ImgTexFrame imgTexFrame) {
        this.f107837b = null;
        this.format = imgTexFrame.format;
        this.textureId = imgTexFrame.textureId;
        this.texMatrix = imgTexFrame.texMatrix;
        this.pts = imgTexFrame.pts;
        this.flags = imgTexFrame.flags;
        if (imgTexFrame.isRefCounted()) {
            FboManager fboManager = imgTexFrame.f107837b;
            this.f107837b = fboManager;
            fboManager.lock(imgTexFrame.textureId);
        }
    }
}
