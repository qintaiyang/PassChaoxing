package com.ksyun.media.streamer.encoder;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageReader;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.encoder.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28364a extends ImgTexToBuf {

    /* renamed from: d */
    private static final String f107465d = "ImgTexToBitmap";

    /* renamed from: e */
    private boolean f107466e;

    /* renamed from: f */
    private float f107467f;

    /* renamed from: g */
    private GLRender.ScreenShotListener f107468g;

    /* renamed from: h */
    private Thread f107469h;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    @Override // com.ksyun.media.streamer.encoder.ImgTexToBuf
    @TargetApi(19)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo114123a(ImageReader imageReader) {
        C28364a c28364a;
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        if (this.f107466e) {
            if (imageAcquireNextImage != null) {
                Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                final ByteBuffer buffer = planes[0].getBuffer();
                if (buffer != null) {
                    final int width = imageAcquireNextImage.getWidth();
                    final int height = imageAcquireNextImage.getHeight();
                    final int pixelStride = planes[0].getPixelStride();
                    final int rowStride = planes[0].getRowStride() - (pixelStride * width);
                    c28364a = this;
                    Thread thread = new Thread(new Runnable() { // from class: com.ksyun.media.streamer.encoder.a.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width + (rowStride / pixelStride), height, Bitmap.Config.ARGB_8888);
                            bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
                            if (C28364a.this.f107467f != 1.0d) {
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) (width * C28364a.this.f107467f), (int) (height * C28364a.this.f107467f), true);
                                if (C28364a.this.f107468g != null) {
                                    C28364a.this.f107468g.onBitmapAvailable(bitmapCreateScaledBitmap);
                                }
                                if (bitmapCreateScaledBitmap != null) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                            } else {
                                if (C28364a.this.f107468g != null) {
                                    C28364a.this.f107468g.onBitmapAvailable(bitmapCreateBitmap);
                                }
                                bitmapCreateBitmap.recycle();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    c28364a.f107469h = thread;
                    thread.start();
                } else {
                    c28364a = this;
                }
                c28364a.f107466e = false;
                c28364a.f107384a = false;
            }
        }
        imageAcquireNextImage.close();
    }

    @Override // com.ksyun.media.streamer.encoder.ImgTexToBuf
    public SinkPin<ImgTexFrame> getSinkPin() {
        return this.mSinkPin;
    }

    @Override // com.ksyun.media.streamer.encoder.ImgTexToBuf
    public void release() {
        Thread thread = this.f107469h;
        if (thread == null || !thread.isAlive()) {
            return;
        }
        this.f107469h.interrupt();
        this.f107469h = null;
    }

    public C28364a(GLRender gLRender) {
        super(gLRender);
        this.f107466e = false;
        this.f107467f = 1.0f;
        this.f107468g = null;
        this.f107469h = null;
        setOutputColorFormat(5);
    }

    /* renamed from: a */
    private void m114148a(float f11) {
        this.f107467f = Math.min(Math.max(0.0f, f11), 1.0f);
    }

    /* renamed from: a */
    public void m114151a(GLRender.ScreenShotListener screenShotListener) {
        m114150a(1.0f, screenShotListener);
    }

    /* renamed from: a */
    public void m114150a(float f11, GLRender.ScreenShotListener screenShotListener) {
        m114148a(f11);
        this.f107384a = true;
        this.f107466e = true;
        this.f107468g = screenShotListener;
    }
}
