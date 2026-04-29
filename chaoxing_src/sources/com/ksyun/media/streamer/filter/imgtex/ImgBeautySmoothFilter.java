package com.ksyun.media.streamer.filter.imgtex;

import android.content.Context;
import android.util.Log;
import com.ksyun.media.streamer.filter.imgtex.ImgFilterBase;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.PinAdapter;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.gles.GLRender;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautySmoothFilter extends ImgFilterBase {

    /* renamed from: a */
    private static final String f107665a = "ImgBeautyFaceFilter";

    /* renamed from: b */
    private PinAdapter<ImgTexFrame> f107666b;

    /* renamed from: c */
    private PinAdapter<ImgTexFrame> f107667c;

    /* renamed from: d */
    private ImgBeautySkinDetectFilter f107668d;

    /* renamed from: e */
    private ImgBeautyGrindFaceFilter f107669e;

    /* renamed from: f */
    private ImgBeautySpecialEffectsFilter f107670f;

    public ImgBeautySmoothFilter(GLRender gLRender) {
        m114251a(gLRender, null);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public int getSinkPinNum() {
        return 1;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isGrindRatioSupported() {
        return true;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isWhitenRatioSupported() {
        return true;
    }

    /* renamed from: a */
    private void m114251a(GLRender gLRender, Context context) {
        this.f107666b = new PinAdapter<>();
        this.f107667c = new PinAdapter<>();
        this.f107668d = new ImgBeautySkinDetectFilter(gLRender);
        this.f107669e = new ImgBeautyGrindFaceFilter(gLRender);
        try {
            this.f107670f = new ImgBeautySpecialEffectsFilter(gLRender, context, 3);
        } catch (Exception unused) {
            Log.e(f107665a, "KSYResource missing, ruddy is unusable!");
        }
        this.f107666b.mSrcPin.connect(this.f107668d.getSinkPin());
        this.f107666b.mSrcPin.connect(this.f107669e.getSinkPin(0));
        this.f107668d.getSrcPin().connect(this.f107669e.getSinkPin(1));
        if (this.f107670f != null) {
            this.f107669e.getSrcPin().connect(this.f107670f.getSinkPin());
            this.f107670f.getSrcPin().connect(this.f107667c.mSinkPin);
        } else {
            this.f107669e.getSrcPin().connect(this.f107667c.mSinkPin);
        }
        setGrindRatio(0.4f);
        setWhitenRatio(0.2f);
        setRuddyRatio(0.8f);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SinkPin<ImgTexFrame> getSinkPin(int i11) {
        return this.f107666b.mSinkPin;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SrcPin<ImgTexFrame> getSrcPin() {
        return this.f107667c.mSrcPin;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public String getVersion() {
        return "1.2";
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isRuddyRatioSupported() {
        return this.f107670f != null;
    }

    public void setGLRender(GLRender gLRender) {
        this.f107668d.setGLRender(gLRender);
        this.f107669e.setGLRender(gLRender);
        ImgBeautySpecialEffectsFilter imgBeautySpecialEffectsFilter = this.f107670f;
        if (imgBeautySpecialEffectsFilter != null) {
            imgBeautySpecialEffectsFilter.setGLRender(gLRender);
        }
    }

    public ImgBeautySmoothFilter(GLRender gLRender, Context context) {
        m114251a(gLRender, context);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setGrindRatio(float f11) {
        super.setGrindRatio(f11);
        this.f107669e.setGrindRatio(f11);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setOnErrorListener(ImgFilterBase.OnErrorListener onErrorListener) {
        super.setOnErrorListener(onErrorListener);
        this.f107668d.setOnErrorListener(this.mErrorListener);
        this.f107669e.setOnErrorListener(this.mErrorListener);
        ImgBeautySpecialEffectsFilter imgBeautySpecialEffectsFilter = this.f107670f;
        if (imgBeautySpecialEffectsFilter != null) {
            imgBeautySpecialEffectsFilter.setOnErrorListener(this.mErrorListener);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setRuddyRatio(float f11) {
        super.setRuddyRatio(f11);
        ImgBeautySpecialEffectsFilter imgBeautySpecialEffectsFilter = this.f107670f;
        if (imgBeautySpecialEffectsFilter != null) {
            imgBeautySpecialEffectsFilter.setIntensity(f11);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setWhitenRatio(float f11) {
        super.setWhitenRatio(f11);
        this.f107669e.setWhitenRatio(f11);
    }
}
