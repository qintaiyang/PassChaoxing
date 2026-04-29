package com.ksyun.media.streamer.capture;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.BitmapLoader;
import com.ksyun.media.streamer.util.gles.GLRender;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImageCapture {
    public static final String TAG = "ImageCapture";

    /* renamed from: a */
    private ImgTexSrcPin f106927a;

    /* renamed from: b */
    private float f106928b = 0.0f;

    /* renamed from: c */
    private Timer f106929c;

    public void start(Context context, String str) {
        start(BitmapLoader.loadBitmap(context, str), true);
    }

    public float getRepeatFps() {
        return this.f106928b;
    }

    public SrcPin<ImgTexFrame> getSrcPin() {
        return this.f106927a;
    }

    public void setRepeatFps(float f11) {
        this.f106928b = f11;
    }

    public void stop() {
        Timer timer = this.f106929c;
        if (timer != null) {
            timer.cancel();
            this.f106929c = null;
        }
        this.f106927a.updateFrame(null, false);
    }

    public ImageCapture(GLRender gLRender) {
        this.f106927a = new ImgTexSrcPin(gLRender);
    }

    public void release() {
        stop();
    }

    public void start(Bitmap bitmap, boolean z11) {
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f106927a.updateFrame(bitmap, z11);
            float f11 = this.f106928b;
            if (f11 > 0.0f) {
                long j11 = (long) (1000.0f / f11);
                Timer timer = new Timer("ImageRepeat");
                this.f106929c = timer;
                timer.schedule(new TimerTask() { // from class: com.ksyun.media.streamer.capture.ImageCapture.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        ImageCapture.this.f106927a.repeatFrame();
                    }
                }, j11, j11);
                return;
            }
            return;
        }
        Log.e(TAG, "invalid bitmap, start failed!");
    }
}
