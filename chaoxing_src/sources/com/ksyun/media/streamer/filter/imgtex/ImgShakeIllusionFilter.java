package com.ksyun.media.streamer.filter.imgtex;

import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.util.gles.GLRender;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgShakeIllusionFilter extends ImgEffectFilterBase {

    /* renamed from: a */
    private static final String f107735a = "temperature";

    /* renamed from: b */
    private static final float f107736b = 3500.0f;

    /* renamed from: c */
    private float[] f107737c;

    /* renamed from: d */
    private float f107738d;

    /* renamed from: e */
    private final float f107739e;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public int getVSinkPinNum() {
        return 1;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase
    public float[] getGradientValue() {
        float f11 = this.f107738d + 5.0f;
        this.f107738d = f11;
        if (f11 > 7500.0f) {
            this.f107738d = f107736b;
        }
        float f12 = this.f107738d;
        float f13 = (f12 - 5000.0f) * (f12 < 5000.0f ? 4.0E-4f : 6.0E-5f);
        float[] fArr = this.f107737c;
        fArr[0] = f13;
        return fArr;
    }

    public ImgShakeIllusionFilter(GLRender gLRender) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        super(gLRender);
        this.f107737c = new float[1];
        this.f107739e = 5.0f;
        setGradientName(f107735a);
        setFragment(36);
        setEffectAuto(false);
        this.f107738d = f107736b;
        getSrcPin().connect(getVSinkPin(0));
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onDisconnect(boolean z11) {
        super.onDisconnect(z11);
        getSrcPin().disconnect(getVSinkPin(0), false);
        this.f107738d = f107736b;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgEffectFilterBase, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        getSrcPin().connect(getVSinkPin(0));
        this.f107738d = f107736b;
    }
}
