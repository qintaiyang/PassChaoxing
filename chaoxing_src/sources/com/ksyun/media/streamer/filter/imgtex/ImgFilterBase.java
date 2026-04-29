package com.ksyun.media.streamer.filter.imgtex;

import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ImgFilterBase {
    protected OnErrorListener mErrorListener;
    protected int mMainSinkPinIndex;
    protected float mGrindRatio = 0.5f;
    protected float mWhitenRatio = 0.5f;
    protected float mRuddyRatio = 0.5f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnErrorListener {
        void onError(ImgTexFilterBase imgTexFilterBase, int i11);
    }

    public SinkPin<ImgTexFrame> getSinkPin() {
        return getSinkPin(this.mMainSinkPinIndex);
    }

    public abstract SinkPin<ImgTexFrame> getSinkPin(int i11);

    public abstract int getSinkPinNum();

    public abstract SrcPin<ImgTexFrame> getSrcPin();

    public boolean isGrindRatioSupported() {
        return false;
    }

    public boolean isRuddyRatioSupported() {
        return false;
    }

    public boolean isWhitenRatioSupported() {
        return false;
    }

    public float getGrindRatio() {
        return this.mGrindRatio;
    }

    public float getRuddyRatio() {
        return this.mRuddyRatio;
    }

    public String getVersion() {
        return "1.0";
    }

    public float getWhitenRatio() {
        return this.mWhitenRatio;
    }

    public void setGrindRatio(float f11) {
        this.mGrindRatio = f11;
    }

    public final void setMainSinkPinIndex(int i11) {
        this.mMainSinkPinIndex = i11;
    }

    public void setOnErrorListener(OnErrorListener onErrorListener) {
        this.mErrorListener = onErrorListener;
    }

    public void setRuddyRatio(float f11) {
        this.mRuddyRatio = f11;
    }

    public void setWhitenRatio(float f11) {
        this.mWhitenRatio = f11;
    }

    public void release() {
    }
}
