package com.ksyun.media.streamer.capture;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.ConditionVariable;
import android.util.Log;
import android.view.View;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ViewCapture {
    public static final String TAG = "ViewCapture";

    /* renamed from: a */
    private ImgTexSrcPin f106965a;

    /* renamed from: c */
    private int f106967c;

    /* renamed from: d */
    private int f106968d;

    /* renamed from: e */
    private Timer f106969e;

    /* renamed from: f */
    private View f106970f;

    /* renamed from: g */
    private Bitmap f106971g;

    /* renamed from: h */
    private Canvas f106972h;

    /* renamed from: j */
    private ByteBuffer f106974j;

    /* renamed from: l */
    private Bitmap f106976l;

    /* renamed from: b */
    private float f106966b = 15.0f;

    /* renamed from: i */
    private Object f106973i = new Object();

    /* renamed from: k */
    private ConditionVariable f106975k = new ConditionVariable();

    public SrcPin<ImgTexFrame> getSrcPin() {
        return this.f106965a;
    }

    public int getTargetHeight() {
        return this.f106968d;
    }

    public int getTargetWidth() {
        return this.f106967c;
    }

    public float getUpdateFps() {
        return this.f106966b;
    }

    public void setTargetResolution(int i11, int i12) {
        this.f106967c = i11;
        this.f106968d = i12;
    }

    public void setUpdateFps(float f11) {
        this.f106966b = f11;
    }

    public void start(View view) {
        if (view == null) {
            return;
        }
        this.f106970f = view;
        float f11 = this.f106966b;
        if (f11 > 0.0f) {
            Timer timer = new Timer("ViewRepeat");
            this.f106969e = timer;
            timer.schedule(new TimerTask() { // from class: com.ksyun.media.streamer.capture.ViewCapture.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    ViewCapture.this.f106975k.close();
                    ViewCapture.this.f106976l = null;
                    ViewCapture.this.f106970f.post(new Runnable() { // from class: com.ksyun.media.streamer.capture.ViewCapture.1.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            ViewCapture viewCapture = ViewCapture.this;
                            viewCapture.f106976l = viewCapture.m113861a(viewCapture.f106970f);
                            ViewCapture.this.f106975k.open();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    ViewCapture.this.f106975k.block();
                    ViewCapture viewCapture = ViewCapture.this;
                    viewCapture.m113865a(viewCapture.f106976l);
                }
            }, 40L, (long) (1000.0f / f11));
        }
    }

    public void stop() {
        this.f106975k.open();
        Timer timer = this.f106969e;
        if (timer != null) {
            timer.cancel();
            this.f106969e = null;
        }
        this.f106965a.updateFrame(null, false);
        synchronized (this.f106973i) {
            this.f106974j = null;
        }
        Bitmap bitmap = this.f106971g;
        if (bitmap != null) {
            bitmap.recycle();
            this.f106971g = null;
        }
    }

    public ViewCapture(GLRender gLRender) {
        ImgTexSrcPin imgTexSrcPin = new ImgTexSrcPin(gLRender);
        this.f106965a = imgTexSrcPin;
        imgTexSrcPin.setUseSyncMode(true);
    }

    public void release() {
        stop();
        this.f106965a.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Bitmap m113861a(View view) {
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        Bitmap bitmap = this.f106971g;
        if (bitmap == null || bitmap.isRecycled()) {
            int width = view.getWidth();
            int height = view.getHeight();
            int i11 = this.f106967c;
            if (i11 > 0 || this.f106968d > 0) {
                if (i11 == 0) {
                    this.f106967c = (this.f106968d * width) / height;
                }
                if (this.f106968d == 0) {
                    this.f106968d = (this.f106967c * height) / width;
                }
                width = this.f106967c;
                height = this.f106968d;
            }
            float width2 = width / view.getWidth();
            float height2 = height / view.getHeight();
            Log.d(TAG, "init bitmap " + width + "x" + height + " scale: " + width2 + "x" + height2);
            this.f106971g = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f106971g);
            this.f106972h = canvas;
            canvas.scale(width2, height2);
        }
        this.f106971g.eraseColor(0);
        view.draw(this.f106972h);
        return this.f106971g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113865a(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i11 = width * 4;
            synchronized (this.f106973i) {
                try {
                    if (this.f106974j == null) {
                        this.f106974j = ByteBuffer.allocate(i11 * height);
                    }
                    this.f106974j.clear();
                    bitmap.copyPixelsToBuffer(this.f106974j);
                    this.f106974j.flip();
                    this.f106965a.updateFrame(this.f106974j, i11, width, height);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        this.f106965a.updateFrame(null, false);
    }
}
