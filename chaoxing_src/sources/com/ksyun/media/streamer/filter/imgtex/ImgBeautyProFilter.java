package com.ksyun.media.streamer.filter.imgtex;

import android.content.Context;
import com.ksyun.media.streamer.filter.imgtex.ImgFilterBase;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.gles.GLRender;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyProFilter extends ImgFilterBase {

    /* renamed from: a */
    private static final String f107653a = "ImgBeautyProFilter";

    /* renamed from: b */
    private ImgFilterBase f107654b;

    public ImgBeautyProFilter(GLRender gLRender, Context context) {
        this(gLRender, context, 1);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public int getSinkPinNum() {
        return 1;
    }

    public ImgBeautyProFilter(GLRender gLRender, Context context, int i11) {
        if (i11 == 1) {
            this.f107654b = new ImgBeautySimpleFilter(gLRender, context);
            setGrindRatio(0.5f);
            ((ImgBeautySimpleFilter) this.f107654b).setScaleLumance(1.0f);
        } else if (i11 == 2) {
            this.f107654b = new ImgBeautyAdvanceFilter(gLRender, context);
            setGrindRatio(0.5f);
        } else if (i11 == 3) {
            this.f107654b = new ImgBeautySimpleFilter(gLRender, context);
            setGrindRatio(0.2f);
            ((ImgBeautySimpleFilter) this.f107654b).setScaleLumance(0.7f);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only type 1-4 supported!");
            }
            this.f107654b = new ImgBeautyAdvanceFilter(gLRender, context);
            setGrindRatio(0.3f);
        }
        setWhitenRatio(0.3f);
        setRuddyRatio(-0.3f);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SinkPin<ImgTexFrame> getSinkPin(int i11) {
        return this.f107654b.getSinkPin();
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SrcPin<ImgTexFrame> getSrcPin() {
        return this.f107654b.getSrcPin();
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public String getVersion() {
        return "2.4";
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isGrindRatioSupported() {
        return this.f107654b.isGrindRatioSupported();
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isRuddyRatioSupported() {
        return this.f107654b.isRuddyRatioSupported();
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public boolean isWhitenRatioSupported() {
        return this.f107654b.isWhitenRatioSupported();
    }

    public void setGLRender(GLRender gLRender) {
        ImgFilterBase imgFilterBase = this.f107654b;
        if (imgFilterBase instanceof ImgBeautySimpleFilter) {
            ((ImgBeautySimpleFilter) imgFilterBase).setGLRender(gLRender);
        } else if (imgFilterBase instanceof ImgBeautyAdvanceFilter) {
            ((ImgBeautyAdvanceFilter) imgFilterBase).setGLRender(gLRender);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setGrindRatio(float f11) {
        super.setGrindRatio(f11);
        this.f107654b.setGrindRatio(f11);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setOnErrorListener(ImgFilterBase.OnErrorListener onErrorListener) {
        super.setOnErrorListener(onErrorListener);
        this.f107654b.setOnErrorListener(onErrorListener);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setRuddyRatio(float f11) {
        super.setRuddyRatio(f11);
        this.f107654b.setRuddyRatio(f11);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public void setWhitenRatio(float f11) {
        super.setWhitenRatio(f11);
        this.f107654b.setWhitenRatio(f11);
    }
}
