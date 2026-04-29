package com.ksyun.media.streamer.filter.imgbuf;

import android.graphics.RectF;
import com.ksyun.media.streamer.filter.imgbuf.ImgPreProcessWrap;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBufMixer extends ImgBufFilterBase {

    /* renamed from: a */
    private static final int f107585a = 8;

    /* renamed from: b */
    private RectF[] f107586b;

    /* renamed from: c */
    private ImgPreProcessWrap.ImgBufMixerConfig[] f107587c;

    /* renamed from: d */
    private boolean f107588d;

    /* renamed from: e */
    private int f107589e;

    /* renamed from: f */
    private int f107590f;

    /* renamed from: a */
    private boolean m114239a() {
        int i11 = 1;
        while (true) {
            ImgBufFrame[] imgBufFrameArr = this.mInputFrames;
            if (i11 >= imgBufFrameArr.length) {
                return false;
            }
            if (imgBufFrameArr[i11] != null) {
                return true;
            }
            i11++;
        }
    }

    public void setRenderRect(int i11, RectF rectF, float f11) {
        if (i11 < getSinkPinNum()) {
            this.f107586b[i11] = rectF;
            this.f107587c[i11] = new ImgPreProcessWrap.ImgBufMixerConfig((int) (rectF.left * this.f107589e), (int) (rectF.top * this.f107590f), (((int) (rectF.width() * this.f107589e)) / 2) * 2, (((int) (rectF.height() * this.f107590f)) / 2) * 2, (int) (f11 * 255.0f));
        }
        if (i11 > 0) {
            this.f107588d = true;
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public void doFilter() {
        if (this.f107588d && m114239a()) {
            this.mOutPutFrame = this.mImagePreProcess.m114241a(this.mInputFrames, this.f107587c);
        } else {
            this.mOutPutFrame = this.mInputFrames[this.mMainSinkPinIndex];
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public int getSinkPinNum() {
        return 8;
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public ImgBufFormat getSrcPinFormat() {
        return new ImgBufFormat(3, this.f107589e, this.f107590f, 0);
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public void onFormatChanged(int i11, ImgBufFormat imgBufFormat) {
        ImgPreProcessWrap.ImgBufMixerConfig imgBufMixerConfig = this.f107587c[i11];
        if (imgBufMixerConfig != null) {
            imgBufMixerConfig.f107596w = imgBufFormat.width;
            imgBufMixerConfig.f107595h = imgBufFormat.height;
        }
    }

    public void setTargetSize(int i11, int i12) {
        this.f107589e = i11;
        this.f107590f = i12;
        int i13 = 0;
        while (true) {
            RectF[] rectFArr = this.f107586b;
            if (i13 >= rectFArr.length) {
                return;
            }
            RectF rectF = rectFArr[i13];
            ImgPreProcessWrap.ImgBufMixerConfig imgBufMixerConfig = this.f107587c[i13];
            if (rectF != null && imgBufMixerConfig != null) {
                if (imgBufMixerConfig.f107597x == 0) {
                    imgBufMixerConfig.f107597x = (int) (rectF.left * this.f107589e);
                }
                if (imgBufMixerConfig.f107598y == 0) {
                    imgBufMixerConfig.f107598y = (int) (rectF.top * this.f107590f);
                }
                if (imgBufMixerConfig.f107596w == 0) {
                    imgBufMixerConfig.f107596w = (((int) (rectF.width() * this.f107589e)) / 2) * 2;
                }
                if (imgBufMixerConfig.f107595h == 0) {
                    imgBufMixerConfig.f107595h = (((int) (rectF.height() * this.f107590f)) / 2) * 2;
                }
            }
            i13++;
        }
    }

    public ImgBufMixer(ImgPreProcessWrap imgPreProcessWrap) {
        super(imgPreProcessWrap);
        this.f107586b = new RectF[getSinkPinNum()];
        this.f107587c = new ImgPreProcessWrap.ImgBufMixerConfig[getSinkPinNum()];
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public void release() {
        super.release();
    }

    public void setRenderRect(int i11, float f11, float f12, float f13, float f14, float f15) {
        setRenderRect(i11, new RectF(f11, f12, f13 + f11, f14 + f12), f15);
    }
}
