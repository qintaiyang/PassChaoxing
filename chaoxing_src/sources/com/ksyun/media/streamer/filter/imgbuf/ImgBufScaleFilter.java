package com.ksyun.media.streamer.filter.imgbuf;

import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import java.nio.ByteBuffer;
import java.util.UnknownFormatFlagsException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBufScaleFilter extends ImgBufFilterBase {

    /* renamed from: a */
    private ImgBufFormat f107591a;

    public ImgBufScaleFilter(ImgPreProcessWrap imgPreProcessWrap) {
        super(imgPreProcessWrap);
        this.f107591a = new ImgBufFormat(3, 0, 0, 0);
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public int getSinkPinNum() {
        return 1;
    }

    public void setOutputFormat(int i11) {
        if (i11 != 3 && i11 != 5) {
            throw new UnknownFormatFlagsException("format should be I420 or RGBA");
        }
        this.f107591a.pixFmt = i11;
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public void doFilter() {
        ImgBufFrame imgBufFrame = this.mInputFrames[this.mMainSinkPinIndex];
        if (imgBufFrame.format.equals(this.f107591a)) {
            this.mOutPutFrame = imgBufFrame;
            return;
        }
        ByteBuffer byteBuffer = imgBufFrame.buf;
        if (byteBuffer == null || byteBuffer.limit() == 0) {
            ImgBufFrame imgBufFrame2 = new ImgBufFrame(imgBufFrame);
            this.mOutPutFrame = imgBufFrame2;
            imgBufFrame2.format = this.f107591a;
            return;
        }
        int i11 = this.f107591a.pixFmt;
        if (i11 == 3) {
            this.mOutPutFrame = this.mImagePreProcess.m114240a(imgBufFrame);
        } else if (i11 == 5) {
            this.mOutPutFrame = this.mImagePreProcess.m114246b(this.mInputFrames[this.mMainSinkPinIndex]);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public ImgBufFormat getSrcPinFormat() {
        return this.f107591a;
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public void onFormatChanged(int i11, ImgBufFormat imgBufFormat) {
        ImgBufFormat imgBufFormat2 = this.f107591a;
        if (imgBufFormat2.width == 0 || imgBufFormat2.height == 0) {
            imgBufFormat2.width = imgBufFormat.width;
            imgBufFormat2.height = imgBufFormat.height;
        }
    }

    public void setMirror(boolean z11) {
        this.mImagePreProcess.m114245a(z11);
    }

    public void setTargetSize(int i11, int i12) {
        this.mImagePreProcess.m114244a(i11, i12);
        ImgBufFormat imgBufFormat = this.f107591a;
        imgBufFormat.width = i11;
        imgBufFormat.height = i12;
    }

    public ImgBufScaleFilter() {
        this.f107591a = new ImgBufFormat(3, 0, 0, 0);
    }

    @Override // com.ksyun.media.streamer.filter.imgbuf.ImgBufFilterBase
    public void release() {
        super.release();
    }
}
