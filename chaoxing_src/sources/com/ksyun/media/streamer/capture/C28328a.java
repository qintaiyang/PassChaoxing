package com.ksyun.media.streamer.capture;

import android.graphics.Bitmap;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.SrcPin;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.capture.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28328a extends SrcPin<ImgBufFrame> {

    /* renamed from: a */
    private int[] f107011a;

    /* renamed from: e */
    private ByteBuffer f107012e;

    /* renamed from: f */
    private ImgBufFrame f107013f;

    /* renamed from: a */
    public synchronized void m113888a(Bitmap bitmap, boolean z11) {
        ImgBufFormat imgBufFormat;
        boolean z12;
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    ImgBufFrame imgBufFrame = this.f107013f;
                    if (imgBufFrame != null && imgBufFrame.format.width == bitmap.getWidth() && this.f107013f.format.height == bitmap.getHeight()) {
                        imgBufFormat = this.f107013f.format;
                        z12 = false;
                    } else {
                        imgBufFormat = new ImgBufFormat(4, bitmap.getWidth(), bitmap.getHeight(), 0);
                        z12 = true;
                    }
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    int i11 = width * height;
                    int i12 = i11 * 4;
                    if (this.f107011a == null) {
                        this.f107011a = new int[i11];
                    }
                    if (this.f107011a.length < i11) {
                        this.f107011a = null;
                        this.f107011a = new int[i11];
                    }
                    bitmap.getPixels(this.f107011a, 0, width, 0, 0, width, height);
                    if (z11) {
                        bitmap.recycle();
                    }
                    if (this.f107012e == null) {
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i12);
                        this.f107012e = byteBufferAllocateDirect;
                        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                    }
                    if (this.f107012e.capacity() < i12) {
                        this.f107012e = null;
                        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i12);
                        this.f107012e = byteBufferAllocateDirect2;
                        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
                    }
                    this.f107012e.clear();
                    this.f107012e.asIntBuffer().put(this.f107011a, 0, i11);
                    if (z12) {
                        onFormatChanged(imgBufFormat);
                        this.f107013f = new ImgBufFrame(imgBufFormat, this.f107012e, 0L);
                    }
                    if (isConnected()) {
                        onFrameAvailable(this.f107013f);
                    }
                    return;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f107013f == null) {
            return;
        }
        this.f107013f = null;
        if (isConnected()) {
            onFrameAvailable(null);
        }
    }

    /* renamed from: a */
    public synchronized void m113887a() {
        disconnect(true);
        this.f107011a = null;
        this.f107012e = null;
    }
}
