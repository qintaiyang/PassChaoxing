package com.chaoxing.mobile.course.shot;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import androidx.window.layout.C2589d;
import androidx.window.layout.WindowMetrics;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.mobile.exam.collect.C12183g;
import com.hyphenate.util.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33959e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MediaProjectionService extends Service {

    /* renamed from: j */
    public static final WindowManager f39903j = (WindowManager) C8104e.m30969l().m30979m().getSystemService("window");

    /* renamed from: k */
    public static AtomicInteger f39904k = new AtomicInteger(0);

    /* renamed from: l */
    public static final String f39905l = "screen_capture_temp";

    /* renamed from: m */
    public static final String f39906m = "screen_capture_";

    /* renamed from: a */
    public MediaProjection f39907a;

    /* renamed from: b */
    public VirtualDisplay f39908b;

    /* renamed from: c */
    public int f39909c;

    /* renamed from: d */
    public Intent f39910d;

    /* renamed from: e */
    public ImageReader f39911e;

    /* renamed from: f */
    public String f39912f;

    /* renamed from: g */
    public String f39913g;

    /* renamed from: h */
    public boolean f39914h = false;

    /* renamed from: i */
    public final MediaProjection.Callback f39915i = new C11626a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.shot.MediaProjectionService$a */
    public class C11626a extends MediaProjection.Callback {
        public C11626a() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            super.onStop();
            MediaProjectionService.this.f39914h = true;
            C11632b.m44894n().m44910s();
            C6335d.m22919d().mo22952m("MediaProjection.Callback onStop");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.shot.MediaProjectionService$b */
    public class RunnableC11627b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11627b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Image imageAcquireLatestImage;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                try {
                    imageAcquireLatestImage = MediaProjectionService.this.f39911e.acquireLatestImage();
                } catch (Exception e11) {
                    e11.printStackTrace();
                    imageAcquireLatestImage = null;
                }
                MediaProjectionService.this.m44878w(imageAcquireLatestImage);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.shot.MediaProjectionService$c */
    public class C11628c implements InterfaceC40499d<String> {
        public C11628c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String localUrl) {
            if (localUrl == null) {
                C11632b.m44894n().m44909r("截屏出错");
            } else {
                C11632b.m44894n().m44913v(localUrl);
            }
            MediaProjectionService.this.m44876u();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C11632b.m44894n().m44909r("截屏出错");
            MediaProjectionService.this.m44876u();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.shot.MediaProjectionService$d */
    public class C11629d implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ Image f39918a;

        public C11629d(final Image val$image) {
            this.f39918a = val$image;
        }

        /* renamed from: a */
        public String m44883a() {
            Bitmap bitmapDecodeStream;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                int width = this.f39918a.getWidth();
                int height = this.f39918a.getHeight();
                Image.Plane[] planes = this.f39918a.getPlanes();
                ByteBuffer buffer = planes[0].getBuffer();
                int pixelStride = planes[0].getPixelStride();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((planes[0].getRowStride() - (pixelStride * width)) / pixelStride) + width, height, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
                this.f39918a.close();
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width, height);
                bitmapCreateBitmap.recycle();
                Bitmap bitmapM46988c = C12183g.m46988c(bitmapCreateBitmap2, 540, ImageUtils.SCALE_IMAGE_HEIGHT);
                bitmapCreateBitmap2.recycle();
                File file = null;
                if (!TextUtils.isEmpty(MediaProjectionService.this.f39913g)) {
                    File file2 = new File(MediaProjectionService.this.f39913g);
                    if (file2.exists()) {
                        try {
                            bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(new FileInputStream(file2));
                        } catch (FileNotFoundException e11) {
                            e11.printStackTrace();
                            bitmapDecodeStream = null;
                        }
                        if (bitmapDecodeStream != null) {
                            bitmapM46988c = MediaProjectionService.this.m44866i(bitmapM46988c, bitmapDecodeStream);
                            bitmapDecodeStream.recycle();
                        }
                    }
                }
                try {
                    if (bitmapM46988c != null) {
                        try {
                            if (TextUtils.isEmpty(MediaProjectionService.this.f39912f)) {
                                MediaProjectionService.this.f39912f = C39258a.m159707i(MediaProjectionService.this.getApplicationContext(), "screenshot", new String[0]).getDirectory().getAbsoluteFile() + File.separator + SystemClock.currentThreadTimeMillis() + ".png";
                            }
                            File file3 = new File(MediaProjectionService.this.f39912f);
                            if (!file3.exists()) {
                                file3.createNewFile();
                            }
                            C33959e.m137124e(bitmapM46988c, file3, Bitmap.CompressFormat.JPEG, 60);
                            if (!bitmapCreateBitmap.isRecycled()) {
                                bitmapCreateBitmap.recycle();
                            }
                            if (!bitmapCreateBitmap2.isRecycled()) {
                                bitmapCreateBitmap2.recycle();
                            }
                            if (!bitmapM46988c.isRecycled()) {
                                bitmapM46988c.recycle();
                            }
                            file = file3;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            if (!bitmapCreateBitmap.isRecycled()) {
                                bitmapCreateBitmap.recycle();
                            }
                            if (!bitmapCreateBitmap2.isRecycled()) {
                                bitmapCreateBitmap2.recycle();
                            }
                            if (!bitmapM46988c.isRecycled()) {
                                bitmapM46988c.recycle();
                            }
                        }
                    }
                    if (file != null) {
                        String str = MediaProjectionService.this.f39912f;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return str;
                    }
                } catch (Throwable th2) {
                    if (!bitmapCreateBitmap.isRecycled()) {
                        bitmapCreateBitmap.recycle();
                    }
                    if (!bitmapCreateBitmap2.isRecycled()) {
                        bitmapCreateBitmap2.recycle();
                    }
                    if (!bitmapM46988c.isRecycled()) {
                        bitmapM46988c.recycle();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
            String str2 = MediaProjectionService.this.f39912f;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return str2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM44883a = m44883a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM44883a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.shot.MediaProjectionService$e */
    public class BinderC11630e extends Binder {
        public BinderC11630e() {
        }

        /* renamed from: a */
        public MediaProjectionService m44884a() {
            return MediaProjectionService.this;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 1;
    }

    /* renamed from: t */
    public final synchronized void m44875t() {
        f39904k.set(1);
    }

    /* renamed from: u */
    public final synchronized void m44876u() {
        f39904k.set(0);
    }

    /* renamed from: m */
    public static DisplayMetrics m44861m() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        f39903j.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: h */
    public final void m44865h() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM23248a = C6402c.m23248a("screenshot_service_channel", "考试截屏服务", 2);
            notificationChannelM23248a.setDescription("用于考试截屏的通知");
            notificationChannelM23248a.setShowBadge(false);
            notificationChannelM23248a.enableLights(false);
            notificationChannelM23248a.enableVibration(false);
            notificationChannelM23248a.setSound(null, null);
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelM23248a);
            }
        }
    }

    /* renamed from: j */
    public final void m44867j(int width, int height, int dpi) {
        if (this.f39908b == null) {
            this.f39908b = this.f39907a.createVirtualDisplay("screen-mirror", width, height, dpi, 16, this.f39911e.getSurface(), null, null);
        }
    }

    /* renamed from: l */
    public final NotificationCompat.Builder m44869l() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "screenshot_service_channel");
        builder.setContentTitle("截屏服务");
        builder.setContentText("截屏服务正在后台运行");
        builder.setPriority(-1);
        builder.setOngoing(true);
        builder.setOnlyAlertOnce(true);
        builder.setAutoCancel(false);
        builder.setShowWhen(false);
        builder.setSmallIcon(C8175R.drawable.study_screencast_ic_launcher);
        return builder;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new BinderC11630e();
    }

    /* renamed from: q */
    public final boolean m44872q() {
        return f39904k.get() == 1;
    }

    /* renamed from: r */
    public boolean m44873r() {
        return (this.f39907a == null || this.f39910d == null) ? false : true;
    }

    /* renamed from: s */
    public boolean m44874s() {
        return this.f39914h;
    }

    /* renamed from: v */
    public void m44877v() {
        VirtualDisplay virtualDisplay = this.f39908b;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.f39908b = null;
        }
        MediaProjection mediaProjection = this.f39907a;
        if (mediaProjection != null) {
            mediaProjection.unregisterCallback(this.f39915i);
            this.f39907a.stop();
            this.f39907a = null;
        }
        MediaProjection mediaProjection2 = this.f39907a;
        if (mediaProjection2 != null) {
            mediaProjection2.stop();
            this.f39907a = null;
        }
        this.f39910d = null;
        this.f39909c = 0;
        this.f39914h = false;
        this.f39911e = null;
    }

    /* renamed from: x */
    public void m44879x(String logoUrl) {
        this.f39913g = logoUrl;
    }

    /* renamed from: y */
    public void m44880y(int resultCode, Intent resultData) {
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
        try {
            int iM44871o = m44871o();
            int iM44870n = m44870n();
            int iM44868k = m44868k();
            Intent intent = this.f39910d;
            if (intent != null) {
                try {
                    this.f39907a = mediaProjectionManager.getMediaProjection(this.f39909c, intent);
                    this.f39911e = ImageReader.newInstance(iM44871o, iM44870n, 1, 1);
                    m44867j(iM44871o, iM44870n, iM44868k);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                if (resultData == null) {
                    C11632b.m44894n().m44909r("截屏出错了");
                    return;
                }
                this.f39907a = mediaProjectionManager.getMediaProjection(resultCode, resultData);
                this.f39909c = resultCode;
                this.f39910d = resultData;
                this.f39911e = ImageReader.newInstance(iM44871o, iM44870n, 1, 1);
                m44867j(iM44871o, iM44870n, iM44868k);
            }
            this.f39907a.registerCallback(this.f39915i, null);
        } catch (Exception e12) {
            e12.printStackTrace();
            C6335d.m22919d().mo22952m("MediaProjection.create error==" + e12.getMessage());
        }
    }

    /* renamed from: z */
    public void m44881z(String shotPath) {
        this.f39912f = shotPath;
    }

    /* renamed from: p */
    public static WindowMetrics m44862p() {
        return C2589d.m2331c().computeMaximumWindowMetrics(C8104e.m30969l().m30979m());
    }

    /* renamed from: A */
    public void m44863A() {
        if (m44872q()) {
            return;
        }
        C11632b.m44894n().m44912u();
        if (this.f39914h) {
            C11632b.m44894n().m44910s();
            C11632b.m44894n().m44909r("截屏出错了");
            return;
        }
        m44875t();
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC11627b(), 500L);
        } catch (Exception e11) {
            e11.printStackTrace();
            C11632b.m44894n().m44910s();
            C11632b.m44894n().m44909r("截屏出错了");
        }
    }

    /* renamed from: B */
    public boolean m44864B() {
        m44877v();
        C11632b.m44894n().m44913v(this.f39912f);
        return true;
    }

    /* renamed from: i */
    public Bitmap m44866i(Bitmap p12, Bitmap p22) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(p12.getWidth(), p12.getHeight() + p22.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(p12, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(p22, 0.0f, p12.getHeight(), (Paint) null);
        return bitmapCreateBitmap;
    }

    /* renamed from: k */
    public final int m44868k() {
        return m44861m().densityDpi;
    }

    /* renamed from: n */
    public final int m44870n() {
        return m44862p().getBounds().height();
    }

    /* renamed from: o */
    public final int m44871o() {
        return m44862p().getBounds().width();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m44865h();
        startForeground(4097, m44869l().build());
    }

    @Override // android.app.Service
    public void onDestroy() {
        m44877v();
        stopForeground(true);
        super.onDestroy();
    }

    /* renamed from: w */
    public final void m44878w(Image image) {
        C40496a.m164887c().mo31222a(new C11629d(image)).mo31205b(new C11628c());
    }
}
