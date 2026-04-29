package com.ksyun.media.streamer.filter.imgbuf;

import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ImgBufFilterBase {
    protected static final int DEFAULT_SINKPIN_NUM = 1;
    protected static final int DEFAULT_SRCPIN_NUM = 1;

    /* renamed from: a */
    private static final String f107578a = "ImgBufFilterBase";

    /* renamed from: e */
    private ImgBufFormat f107582e;
    protected ImgPreProcessWrap mImagePreProcess;
    protected ImgBufFrame[] mInputFrames;
    protected ImgBufFrame mOutPutFrame;
    protected int mMainSinkPinIndex = 0;

    /* renamed from: d */
    private boolean f107581d = false;

    /* renamed from: b */
    private final List<SinkPin<ImgBufFrame>> f107579b = new LinkedList();

    /* renamed from: c */
    private final SrcPin<ImgBufFrame> f107580c = new SrcPin<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase$a */
    public class C28374a extends SinkPin<ImgBufFrame> {

        /* renamed from: b */
        private int f107584b;

        public C28374a(int i11) {
            this.f107584b = i11;
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(ImgBufFrame imgBufFrame) {
            ImgBufFilterBase imgBufFilterBase = ImgBufFilterBase.this;
            ImgBufFrame[] imgBufFrameArr = imgBufFilterBase.mInputFrames;
            int i11 = this.f107584b;
            imgBufFrameArr[i11] = imgBufFrame;
            if (i11 == imgBufFilterBase.mMainSinkPinIndex) {
                imgBufFilterBase.doFilter();
                ImgBufFilterBase imgBufFilterBase2 = ImgBufFilterBase.this;
                ImgBufFormat imgBufFormat = imgBufFilterBase2.mOutPutFrame.format;
                if (imgBufFilterBase2.f107582e == null || !imgBufFormat.equals(ImgBufFilterBase.this.f107582e)) {
                    ImgBufFilterBase.this.f107582e = imgBufFormat;
                    ImgBufFilterBase.this.f107580c.onFormatChanged(imgBufFormat);
                }
                ImgBufFilterBase.this.f107580c.onFrameAvailable(ImgBufFilterBase.this.mOutPutFrame);
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            int i11 = this.f107584b;
            ImgBufFilterBase imgBufFilterBase = ImgBufFilterBase.this;
            if (i11 == imgBufFilterBase.mMainSinkPinIndex && z11) {
                imgBufFilterBase.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            ImgBufFilterBase.this.onFormatChanged(this.f107584b, (ImgBufFormat) obj);
            int i11 = this.f107584b;
            ImgBufFilterBase imgBufFilterBase = ImgBufFilterBase.this;
            if (i11 == imgBufFilterBase.mMainSinkPinIndex) {
                ImgBufFilterBase.this.f107580c.onFormatChanged(imgBufFilterBase.getSrcPinFormat());
            }
        }
    }

    public ImgBufFilterBase(ImgPreProcessWrap imgPreProcessWrap) {
        for (int i11 = 0; i11 < getSinkPinNum(); i11++) {
            this.f107579b.add(new C28374a(i11));
        }
        this.mInputFrames = new ImgBufFrame[getSinkPinNum()];
        this.mImagePreProcess = imgPreProcessWrap;
    }

    public abstract void doFilter();

    public SinkPin<ImgBufFrame> getSinkPin() {
        return getSinkPin(this.mMainSinkPinIndex);
    }

    public abstract int getSinkPinNum();

    public abstract ImgBufFormat getSrcPinFormat();

    public synchronized void release() {
        if (!this.f107581d) {
            this.f107579b.clear();
            this.f107580c.disconnect(true);
            this.f107581d = true;
        }
    }

    public final int getMainSinkPinIndex() {
        return this.mMainSinkPinIndex;
    }

    public SinkPin<ImgBufFrame> getSinkPin(int i11) {
        if (this.f107579b.size() > i11) {
            return this.f107579b.get(i11);
        }
        return null;
    }

    public SrcPin<ImgBufFrame> getSrcPin() {
        return this.f107580c;
    }

    public final void setMainSinkPinIndex(int i11) {
        this.mMainSinkPinIndex = i11;
    }

    public ImgBufFilterBase() {
        for (int i11 = 0; i11 < getSinkPinNum(); i11++) {
            this.f107579b.add(new C28374a(i11));
        }
        this.mInputFrames = new ImgBufFrame[getSinkPinNum()];
        this.mImagePreProcess = new ImgPreProcessWrap();
    }

    public void onFormatChanged(int i11, ImgBufFormat imgBufFormat) {
    }
}
