package com.ksyun.media.streamer.filter.imgtex;

import com.ksyun.media.streamer.util.gles.GLRender;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgShakeColorFilter extends ImgEffectFilterBase {

    /* renamed from: a */
    private static final String f107733a = "fstep";

    /* renamed from: b */
    private float[] f107734b;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public int getVSinkPinNum() {
        return 0;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public float[] getGradientValue() {
        this.f107734b[0] = getGradientFactorValue();
        return this.f107734b;
    }

    public ImgShakeColorFilter(GLRender gLRender) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        super(gLRender);
        this.f107734b = new float[1];
        setGradientName(f107733a);
        setFragment(31);
        setMAXGradientFactorValue(0.1f);
        setGradientFactorFrameCount(10);
        setEffectAuto(true);
    }
}
