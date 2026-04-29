package com.ksyun.media.streamer.filter.imgtex;

import android.os.ConditionVariable;
import com.ksyun.media.streamer.capture.ImgTexSrcPin;
import com.ksyun.media.streamer.encoder.ColorFormatConvert;
import com.ksyun.media.streamer.encoder.ImgTexToBuf;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.gles.GLRender;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ImgTexBufFilter extends ImgFilterBase {

    /* renamed from: a */
    private static final String f107744a = "ImgTexBufFilter";

    /* renamed from: b */
    private SinkPin<ImgTexFrame> f107745b;

    /* renamed from: c */
    private ImgTexToBuf f107746c;

    /* renamed from: d */
    private ImgTexSrcPin f107747d;

    /* renamed from: e */
    private ConditionVariable f107748e;

    /* renamed from: f */
    private ImgBufFrame f107749f;

    /* renamed from: g */
    private int f107750g;

    /* renamed from: h */
    private ImgBufFormat f107751h;

    /* renamed from: i */
    private ByteBuffer f107752i;

    public abstract ByteBuffer doFilter(ByteBuffer byteBuffer, int[] iArr, int i11, int i12);

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public int getSinkPinNum() {
        return 1;
    }

    public abstract void onSizeChanged(int[] iArr, int i11, int i12);

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SinkPin<ImgTexFrame> getSinkPin(int i11) {
        return this.f107745b;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgFilterBase
    public SrcPin<ImgTexFrame> getSrcPin() {
        return this.f107747d;
    }

    public ImgTexBufFilter(GLRender gLRender, int i11) {
        this.f107750g = 5;
        if (i11 != 3 && i11 != 5) {
            throw new IllegalArgumentException("only PIX_FMT_RGBA or PIX_FMT_I420 supported!");
        }
        this.f107748e = new ConditionVariable(true);
        this.f107745b = new SinkPin<ImgTexFrame>() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexBufFilter.1
            @Override // com.ksyun.media.streamer.framework.SinkPin
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onFrameAvailable(ImgTexFrame imgTexFrame) {
                ImgTexBufFilter.this.f107748e.close();
                ImgTexBufFilter.this.f107746c.mSinkPin.onFrameAvailable(imgTexFrame);
                ImgTexBufFilter.this.f107748e.block();
                if (ImgTexBufFilter.this.f107749f != null) {
                    ImgTexBufFilter.this.f107747d.updateFrame(ImgTexBufFilter.this.f107749f.buf, ImgTexBufFilter.this.f107749f.format.stride[0], ImgTexBufFilter.this.f107749f.format.width, ImgTexBufFilter.this.f107749f.format.height, ImgTexBufFilter.this.f107749f.pts);
                }
                ImgTexBufFilter.this.f107749f = null;
            }

            @Override // com.ksyun.media.streamer.framework.SinkPin
            public void onDisconnect(boolean z11) {
                ImgTexBufFilter.this.f107748e.open();
                ImgTexBufFilter.this.f107746c.mSinkPin.onDisconnect(z11);
            }

            @Override // com.ksyun.media.streamer.framework.SinkPin
            public void onFormatChanged(Object obj) {
                ImgTexBufFilter.this.f107746c.mSinkPin.onFormatChanged(obj);
                ImgTexBufFilter.this.f107747d.reset();
            }
        };
        this.f107746c = new ImgTexToBuf(gLRender);
        this.f107747d = new ImgTexSrcPin(gLRender);
        SinkPin<ImgBufFrame> sinkPin = new SinkPin<ImgBufFrame>() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgTexBufFilter.2
            @Override // com.ksyun.media.streamer.framework.SinkPin
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onFrameAvailable(ImgBufFrame imgBufFrame) {
                if (ImgTexBufFilter.this.f107750g != 5) {
                    int iM114269a = ImgTexBufFilter.this.m114269a(imgBufFrame.format);
                    if (ImgTexBufFilter.this.f107752i != null && ImgTexBufFilter.this.f107752i.limit() < iM114269a) {
                        ImgTexBufFilter.this.f107752i = null;
                    }
                    if (ImgTexBufFilter.this.f107752i == null) {
                        ImgTexBufFilter.this.f107752i = ByteBuffer.allocateDirect(iM114269a);
                    }
                    if (ImgTexBufFilter.this.f107752i != null) {
                        ImgTexBufFilter.this.f107752i.clear();
                        ImgTexBufFilter.this.m114275a(imgBufFrame);
                        ImgTexBufFilter.this.f107752i.rewind();
                    }
                    ImgTexBufFilter imgTexBufFilter = ImgTexBufFilter.this;
                    ByteBuffer byteBufferDoFilter = imgTexBufFilter.doFilter(imgTexBufFilter.f107752i, ImgTexBufFilter.this.f107751h.stride, ImgTexBufFilter.this.f107751h.width, ImgTexBufFilter.this.f107751h.height);
                    imgBufFrame.buf.clear();
                    ImgTexBufFilter.this.m114276a(imgBufFrame, byteBufferDoFilter);
                    imgBufFrame.buf.rewind();
                } else {
                    ImgTexBufFilter imgTexBufFilter2 = ImgTexBufFilter.this;
                    ByteBuffer byteBuffer = imgBufFrame.buf;
                    ImgBufFormat imgBufFormat = imgBufFrame.format;
                    imgBufFrame.buf = imgTexBufFilter2.doFilter(byteBuffer, imgBufFormat.stride, imgBufFormat.width, imgBufFormat.height);
                }
                ImgTexBufFilter.this.f107749f = imgBufFrame;
                ImgTexBufFilter.this.f107748e.open();
            }

            @Override // com.ksyun.media.streamer.framework.SinkPin
            public void onDisconnect(boolean z11) {
                ImgTexBufFilter.this.f107747d.disconnect(z11);
            }

            @Override // com.ksyun.media.streamer.framework.SinkPin
            public void onFormatChanged(Object obj) {
                ImgBufFormat imgBufFormat = (ImgBufFormat) obj;
                if (ImgTexBufFilter.this.f107751h != null && (ImgTexBufFilter.this.f107751h.width != imgBufFormat.width || ImgTexBufFilter.this.f107751h.height != imgBufFormat.height)) {
                    ImgTexBufFilter.this.f107751h = null;
                }
                if (ImgTexBufFilter.this.f107751h == null) {
                    if (ImgTexBufFilter.this.f107750g != 5) {
                        int i12 = imgBufFormat.width;
                        int[] iArr = {i12, i12 / 2, i12 / 2};
                        ImgTexBufFilter imgTexBufFilter = ImgTexBufFilter.this;
                        imgTexBufFilter.f107751h = new ImgBufFormat(imgTexBufFilter.f107750g, imgBufFormat.width, imgBufFormat.height, imgBufFormat.orientation, iArr);
                    } else {
                        ImgTexBufFilter.this.f107751h = imgBufFormat;
                    }
                }
                ImgTexBufFilter imgTexBufFilter2 = ImgTexBufFilter.this;
                imgTexBufFilter2.onSizeChanged(imgTexBufFilter2.f107751h.stride, ImgTexBufFilter.this.f107751h.width, ImgTexBufFilter.this.f107751h.height);
            }
        };
        this.f107750g = i11;
        this.f107746c.setOutputColorFormat(5);
        this.f107746c.mSrcPin.connect(sinkPin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m114269a(ImgBufFormat imgBufFormat) {
        if (this.f107750g == 3) {
            return ((imgBufFormat.width * imgBufFormat.height) * 3) / 2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114275a(ImgBufFrame imgBufFrame) {
        if (this.f107750g == 3) {
            ByteBuffer byteBuffer = imgBufFrame.buf;
            ImgBufFormat imgBufFormat = imgBufFrame.format;
            ColorFormatConvert.RGBAToI420(byteBuffer, imgBufFormat.stride[0], imgBufFormat.width, imgBufFormat.height, this.f107752i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114276a(ImgBufFrame imgBufFrame, ByteBuffer byteBuffer) {
        if (this.f107750g == 3) {
            ImgBufFormat imgBufFormat = imgBufFrame.format;
            ColorFormatConvert.I420ToRGBA(byteBuffer, imgBufFormat.stride[0], imgBufFormat.width, imgBufFormat.height, imgBufFrame.buf);
        }
    }
}
