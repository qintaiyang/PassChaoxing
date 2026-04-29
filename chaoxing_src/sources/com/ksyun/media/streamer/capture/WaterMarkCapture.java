package com.ksyun.media.streamer.capture;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.BitmapLoader;
import com.ksyun.media.streamer.util.C28431e;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WaterMarkCapture {

    /* renamed from: a */
    private static final String f106979a = "WaterMarkCapture";

    /* renamed from: b */
    private static final int f106980b = 512;

    /* renamed from: c */
    private Timer f106981c;

    /* renamed from: d */
    private GLRender f106982d;

    /* renamed from: i */
    private Runnable f106987i;

    /* renamed from: j */
    private int f106988j;

    /* renamed from: k */
    private String f106989k;

    /* renamed from: l */
    private float f106990l;

    /* renamed from: m */
    private float f106991m;
    public ImgTexSrcPin mLogoTexSrcPin;
    public ImgTexSrcPin mTimeTexSrcPin;

    /* renamed from: n */
    private Bitmap f106992n;

    /* renamed from: e */
    private int f106983e = 0;

    /* renamed from: f */
    private int f106984f = 0;

    /* renamed from: g */
    private int f106985g = 0;

    /* renamed from: h */
    private int f106986h = 0;

    /* renamed from: o */
    private final Object f106993o = new Object();

    /* renamed from: p */
    private GLRender.OnReadyListener f106994p = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.capture.WaterMarkCapture.5
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
        public void onReady() {
            WaterMarkCapture.this.f106982d.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.capture.WaterMarkCapture.5.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    synchronized (WaterMarkCapture.this.f106993o) {
                        try {
                            if (WaterMarkCapture.this.f106992n != null) {
                                WaterMarkCapture waterMarkCapture = WaterMarkCapture.this;
                                waterMarkCapture.m113873a(waterMarkCapture.f106992n, WaterMarkCapture.this.mLogoTexSrcPin, false);
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    if (WaterMarkCapture.this.f106981c != null) {
                        WaterMarkCapture waterMarkCapture2 = WaterMarkCapture.this;
                        waterMarkCapture2.m113871a(waterMarkCapture2.f106988j, WaterMarkCapture.this.f106989k, WaterMarkCapture.this.f106990l, WaterMarkCapture.this.f106991m);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    };
    public C28328a mLogoBufSrcPin = new C28328a();
    public C28328a mTimeBufSrcPin = new C28328a();

    public void showLogo(final Context context, final String str, final float f11, final float f12) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.ksyun.media.streamer.capture.WaterMarkCapture.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WaterMarkCapture.this.m113872a(context, str, f11, f12);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        if (m113879a()) {
            this.f106982d.queueEvent(runnable);
        } else {
            this.f106987i = runnable;
        }
    }

    public C28328a getLogoBufSrcPin() {
        return this.mLogoBufSrcPin;
    }

    public ImgTexSrcPin getLogoTexSrcPin() {
        return this.mLogoTexSrcPin;
    }

    public C28328a getTimeBufSrcPin() {
        return this.mTimeBufSrcPin;
    }

    public ImgTexSrcPin getTimeTexSrcPin() {
        return this.mTimeTexSrcPin;
    }

    public void hideLogo() {
        synchronized (this.f106993o) {
            try {
                Bitmap bitmap = this.f106992n;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.f106992n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f106982d.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.capture.WaterMarkCapture.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WaterMarkCapture.this.mLogoBufSrcPin.m113888a(null, false);
                WaterMarkCapture.this.mLogoTexSrcPin.updateFrame(null, false);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        if (this.f106987i != null) {
            this.f106987i = null;
        }
    }

    public void hideTime() {
        Timer timer = this.f106981c;
        if (timer != null) {
            timer.cancel();
            this.f106981c = null;
        }
        this.mTimeBufSrcPin.m113888a(null, false);
        this.mTimeTexSrcPin.updateFrame(null, false);
    }

    public void release() {
        Timer timer = this.f106981c;
        if (timer != null) {
            timer.cancel();
            this.f106981c = null;
        }
        synchronized (this.f106993o) {
            try {
                Bitmap bitmap = this.f106992n;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.f106992n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mLogoTexSrcPin.release();
        this.mLogoBufSrcPin.m113887a();
        this.mTimeTexSrcPin.release();
        this.mTimeBufSrcPin.m113887a();
        this.f106982d.removeListener(this.f106994p);
    }

    public void setPreviewSize(int i11, int i12) {
        Runnable runnable;
        this.f106983e = i11;
        this.f106984f = i12;
        if (!m113879a() || (runnable = this.f106987i) == null) {
            return;
        }
        this.f106982d.queueEvent(runnable);
        this.f106987i = null;
    }

    public void setTargetSize(int i11, int i12) {
        Runnable runnable;
        this.f106985g = i11;
        this.f106986h = i12;
        if (!m113879a() || (runnable = this.f106987i) == null) {
            return;
        }
        this.f106982d.queueEvent(runnable);
        this.f106987i = null;
    }

    public void showTime(final int i11, final String str, final float f11, final float f12) {
        if (this.f106981c != null) {
            return;
        }
        this.f106988j = i11;
        this.f106989k = str;
        this.f106990l = f11;
        this.f106991m = f12;
        Timer timer = new Timer();
        this.f106981c = timer;
        timer.schedule(new TimerTask() { // from class: com.ksyun.media.streamer.capture.WaterMarkCapture.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                WaterMarkCapture.this.m113871a(i11, str, f11, f12);
            }
        }, 0L, 1000L);
        StatsLogReport.getInstance().updateFunctionPoint("watermark");
    }

    public WaterMarkCapture(GLRender gLRender) {
        this.mLogoTexSrcPin = new ImgTexSrcPin(gLRender);
        this.mTimeTexSrcPin = new ImgTexSrcPin(gLRender);
        this.mLogoTexSrcPin.setUseSyncMode(true);
        this.mTimeTexSrcPin.setUseSyncMode(true);
        this.f106982d = gLRender;
        gLRender.addListener(this.f106994p);
    }

    /* renamed from: a */
    private boolean m113879a() {
        return (this.f106983e == 0 || this.f106984f == 0 || this.f106985g == 0 || this.f106986h == 0) ? false : true;
    }

    public void showLogo(Bitmap bitmap, final float f11, final float f12) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        synchronized (this.f106993o) {
            try {
                Bitmap bitmap2 = this.f106992n;
                if (bitmap2 != null && bitmap2 != bitmap) {
                    bitmap2.recycle();
                }
                this.f106992n = bitmap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Runnable runnable = new Runnable() { // from class: com.ksyun.media.streamer.capture.WaterMarkCapture.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WaterMarkCapture.this.m113870a(f11, f12);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        if (m113879a()) {
            this.f106982d.queueEvent(runnable);
        } else {
            this.f106987i = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113872a(Context context, String str, float f11, float f12) {
        int i11 = (((int) (this.f106983e * f11)) / 2) * 2;
        int i12 = (((int) (this.f106984f * f12)) / 2) * 2;
        if (i11 == 0 && i12 == 0) {
            i11 = 512;
            i12 = 512;
        }
        synchronized (this.f106993o) {
            try {
                Bitmap bitmap = this.f106992n;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.f106992n = BitmapLoader.loadBitmap(context, str, i11, i12);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m113870a(f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113870a(float f11, float f12) {
        synchronized (this.f106993o) {
            try {
                Bitmap bitmap = this.f106992n;
                if (bitmap != null) {
                    m113874a(bitmap, this.mLogoBufSrcPin, f11, f12);
                    m113873a(this.f106992n, this.mLogoTexSrcPin, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        StatsLogReport.getInstance().updateFunctionPoint("watermark");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113871a(int i11, String str, float f11, float f12) {
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        Bitmap bitmapM114558a = C28431e.m114558a(new SimpleDateFormat(str, Locale.getDefault()).format(new Date()), i11, 32.0f);
        m113874a(bitmapM114558a, this.mTimeBufSrcPin, f11, f12);
        m113873a(bitmapM114558a, this.mTimeTexSrcPin, true);
    }

    /* renamed from: a */
    private void m113874a(Bitmap bitmap, C28328a c28328a, float f11, float f12) {
        boolean z11;
        if (!c28328a.isConnected() || bitmap == null) {
            return;
        }
        int width = (((int) (f11 * this.f106985g)) / 2) * 2;
        int height = (((int) (f12 * this.f106986h)) / 2) * 2;
        if (width == 0 && height == 0) {
            return;
        }
        if (width == 0) {
            width = (((bitmap.getWidth() * height) / bitmap.getHeight()) / 2) * 2;
        } else if (height == 0) {
            height = (((bitmap.getHeight() * width) / bitmap.getWidth()) / 2) * 2;
        }
        if (width == bitmap.getWidth() && height == bitmap.getHeight()) {
            z11 = false;
        } else {
            bitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
            z11 = true;
        }
        c28328a.m113888a(bitmap, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113873a(Bitmap bitmap, ImgTexSrcPin imgTexSrcPin, boolean z11) {
        if (imgTexSrcPin.isConnected()) {
            imgTexSrcPin.updateFrame(bitmap, z11);
        } else if (z11) {
            bitmap.recycle();
        }
    }
}
