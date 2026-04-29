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
public class ImgShake70sFilter extends ImgEffectFilterBase {

    /* renamed from: a */
    private static final String f107728a = "fstep";

    /* renamed from: b */
    private static final String f107729b = "aspectRatio";

    /* renamed from: c */
    private int f107730c;

    /* renamed from: d */
    private float[] f107731d;

    /* renamed from: e */
    private float f107732e;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public int getVSinkPinNum() {
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public float[] getGradientValue() {
        this.f107731d[0] = getGradientFactorValue();
        return this.f107731d;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        int i11 = this.f107730c;
        if (i11 >= 0) {
            GLES20.glUniform1f(i11, this.f107732e);
        }
        super.onDrawArraysPre();
    }

    public ImgShake70sFilter(GLRender gLRender) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        super(gLRender);
        this.f107730c = -1;
        this.f107731d = new float[1];
        setGradientName(f107728a);
        setFragment(34);
        setMAXGradientFactorValue(7.0f);
        setGradientFactorFrameCount(700);
        setEffectAuto(true);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        if (getSrcPinFormat().width > getSrcPinFormat().height) {
            this.f107732e = getSrcPinFormat().width / getSrcPinFormat().height;
        } else {
            this.f107732e = getSrcPinFormat().height / getSrcPinFormat().width;
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        super.onInitialized();
        try {
            this.f107730c = getUniformLocation(f107729b);
        } catch (RuntimeException unused) {
        }
    }
}
