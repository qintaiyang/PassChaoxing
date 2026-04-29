package com.ksyun.media.streamer.filter.imgtex;

import android.opengl.GLES20;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.util.gles.GLRender;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgShaderXSingleFilter extends ImgEffectFilterBase {

    /* renamed from: a */
    private static final String f107723a = "fstep";

    /* renamed from: b */
    private static final String f107724b = "aspectRatio";

    /* renamed from: c */
    private int f107725c;

    /* renamed from: d */
    private float[] f107726d;

    /* renamed from: e */
    private float f107727e;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public int getVSinkPinNum() {
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public float[] getGradientValue() {
        this.f107726d[0] = getGradientFactorValue();
        return this.f107726d;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        int i11 = this.f107725c;
        if (i11 >= 0) {
            GLES20.glUniform1f(i11, this.f107727e);
        }
        super.onDrawArraysPre();
    }

    public ImgShaderXSingleFilter(GLRender gLRender) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        super(gLRender);
        this.f107725c = -1;
        this.f107726d = new float[1];
        setGradientName(f107723a);
        setFragment(35);
        setMAXGradientFactorValue(10.0f);
        setGradientFactorFrameCount(1000);
        setEffectAuto(true);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        if (getSrcPinFormat().width > getSrcPinFormat().height) {
            this.f107727e = getSrcPinFormat().width / getSrcPinFormat().height;
        } else {
            this.f107727e = getSrcPinFormat().height / getSrcPinFormat().width;
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        super.onInitialized();
        try {
            this.f107725c = getUniformLocation(f107724b);
        } catch (RuntimeException unused) {
        }
    }
}
