package com.chaoxing.mobile.course.shot;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.course.shot.MediaProjectionService;
import com.chaoxing.mobile.exam.collect.C12183g;
import com.hyphenate.util.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33959e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.shot.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11632b {

    /* renamed from: j */
    public static volatile C11632b f39921j;

    /* renamed from: a */
    public MediaProjectionService f39922a;

    /* renamed from: b */
    public List<d> f39923b = new ArrayList();

    /* renamed from: c */
    public String f39924c;

    /* renamed from: d */
    public int f39925d;

    /* renamed from: e */
    public Intent f39926e;

    /* renamed from: f */
    public String f39927f;

    /* renamed from: g */
    public d f39928g;

    /* renamed from: h */
    public String f39929h;

    /* renamed from: i */
    public ServiceConnection f39930i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.shot.b$a */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            C11632b.this.f39922a = ((MediaProjectionService.BinderC11630e) service).m44884a();
            C11632b.this.f39922a.m44881z(C11632b.this.f39927f);
            C11632b.this.f39922a.m44880y(C11632b.this.f39925d, C11632b.this.f39926e);
            C11632b c11632b = C11632b.this;
            c11632b.m44911t(c11632b.f39922a);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            C11632b.this.f39930i = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.shot.b$b */
    public class b implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ String f39932a;

        public b(final String val$localUrl) {
            this.f39932a = val$localUrl;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            String str = this.f39932a;
            if (str == null) {
                C11632b.this.m44909r("截屏出错了");
            } else {
                C11632b.this.m44913v(str);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C11632b.this.m44909r("截屏出错了");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.shot.b$c */
    public class c implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f39934a;

        /* renamed from: b */
        public final /* synthetic */ Activity f39935b;

        /* renamed from: c */
        public final /* synthetic */ String f39936c;

        public c(final Bitmap val$bitmap, final Activity val$mActivity, final String val$localUrl) {
            this.f39934a = val$bitmap;
            this.f39935b = val$mActivity;
            this.f39936c = val$localUrl;
        }

        /* renamed from: a */
        public String m44919a() {
            File file;
            Bitmap bitmapDecodeStream;
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM46988c = C12183g.m46988c(this.f39934a, 540, ImageUtils.SCALE_IMAGE_HEIGHT);
            this.f39934a.recycle();
            if (!TextUtils.isEmpty(C11632b.this.f39924c)) {
                File file2 = new File(C11632b.this.f39924c);
                if (file2.exists()) {
                    try {
                        bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(new FileInputStream(file2));
                    } catch (FileNotFoundException e11) {
                        e11.printStackTrace();
                        bitmapDecodeStream = null;
                    }
                    if (bitmapDecodeStream != null) {
                        bitmapM46988c = C11632b.this.m44904k(bitmapM46988c, bitmapDecodeStream);
                        bitmapDecodeStream.recycle();
                    }
                }
            }
            try {
                if (bitmapM46988c != null) {
                    try {
                        if (TextUtils.isEmpty(C11632b.this.f39927f)) {
                            C11632b.this.f39927f = C39258a.m159707i(this.f39935b, "screenshot", new String[0]).getDirectory().getAbsoluteFile() + File.separator + SystemClock.currentThreadTimeMillis() + ".png";
                        }
                        file = new File(this.f39936c);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        C33959e.m137124e(bitmapM46988c, file, Bitmap.CompressFormat.JPEG, 60);
                        Bitmap bitmap = this.f39934a;
                        if (bitmap != null && !bitmap.isRecycled()) {
                            this.f39934a.recycle();
                        }
                        if (!bitmapM46988c.isRecycled()) {
                            bitmapM46988c.recycle();
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        Bitmap bitmap2 = this.f39934a;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            this.f39934a.recycle();
                        }
                        if (!bitmapM46988c.isRecycled()) {
                            bitmapM46988c.recycle();
                        }
                    }
                } else {
                    file = null;
                }
                if (file != null) {
                    String str = C11632b.this.f39927f;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return str;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            } catch (Throwable th2) {
                Bitmap bitmap3 = this.f39934a;
                if (bitmap3 != null && !bitmap3.isRecycled()) {
                    this.f39934a.recycle();
                }
                if (!bitmapM46988c.isRecycled()) {
                    bitmapM46988c.recycle();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM44919a = m44919a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM44919a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.shot.b$d */
    public interface d {
        /* renamed from: a */
        void mo44920a(String msg);

        /* renamed from: b */
        void mo44921b(MediaProjectionService mMediaProjectionService);

        /* renamed from: c */
        void mo44922c();

        /* renamed from: d */
        void mo44923d();

        /* renamed from: e */
        void mo44924e(String videoPath);
    }

    /* renamed from: o */
    public static boolean m44895o() {
        return true;
    }

    /* renamed from: n */
    public static C11632b m44894n() {
        if (f39921j == null) {
            synchronized (C11632b.class) {
                try {
                    if (f39921j == null) {
                        f39921j = new C11632b();
                    }
                } finally {
                }
            }
        }
        return f39921j;
    }

    /* renamed from: A */
    public void m44896A(String shotPath) {
        this.f39927f = shotPath;
    }

    /* renamed from: B */
    public void m44897B(d tag) {
        this.f39928g = tag;
    }

    /* renamed from: C */
    public void m44898C(Activity mActivity, String localUrl) {
        this.f39927f = localUrl;
        m44912u();
        if (mActivity == null) {
            m44909r("截屏出错了");
            return;
        }
        View decorView = mActivity.getWindow().getDecorView();
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(decorView.getDrawingCache(), 0, 0, decorView.getMeasuredWidth(), decorView.getMeasuredHeight());
        decorView.setDrawingCacheEnabled(false);
        decorView.destroyDrawingCache();
        C40496a.m164886b().mo31222a(new c(bitmapCreateBitmap, mActivity, localUrl)).mo31205b(new b(localUrl));
    }

    /* renamed from: F */
    public final void m44901F() {
        if (this.f39930i != null && m44907p()) {
            C8104e.m30969l().m30979m().unbindService(this.f39930i);
        }
        this.f39930i = null;
    }

    /* renamed from: i */
    public void m44902i(d listener) {
        if (listener == null || this.f39923b.contains(listener)) {
            return;
        }
        this.f39923b.add(listener);
    }

    /* renamed from: j */
    public final void m44903j() {
        if (this.f39930i != null) {
            m44901F();
        }
        this.f39930i = new a();
        Application applicationM30979m = C8104e.m30969l().m30979m();
        applicationM30979m.bindService(new Intent(applicationM30979m, (Class<?>) MediaProjectionService.class), this.f39930i, 1);
        Log.d("xxxxxx::", "bindScreenRecordService");
    }

    /* renamed from: m */
    public String m44906m() {
        return this.f39929h;
    }

    /* renamed from: r */
    public void m44909r(String msg) {
        if (this.f39923b.size() > 0) {
            for (d dVar : this.f39923b) {
                if (this.f39928g == dVar) {
                    dVar.mo44920a(msg);
                }
            }
        }
    }

    /* renamed from: s */
    public void m44910s() {
        if (this.f39923b.size() > 0) {
            for (d dVar : this.f39923b) {
                if (this.f39928g == dVar) {
                    dVar.mo44923d();
                }
            }
        }
    }

    /* renamed from: t */
    public void m44911t(MediaProjectionService mMediaProjectionService) {
        if (this.f39923b.size() > 0) {
            for (d dVar : this.f39923b) {
                if (this.f39928g == dVar) {
                    dVar.mo44921b(mMediaProjectionService);
                }
            }
        }
    }

    /* renamed from: u */
    public void m44912u() {
        if (this.f39923b.size() > 0) {
            for (d dVar : this.f39923b) {
                if (this.f39928g == dVar) {
                    dVar.mo44922c();
                }
            }
        }
    }

    /* renamed from: v */
    public void m44913v(String videoPath) {
        if (this.f39923b.size() > 0) {
            for (d dVar : this.f39923b) {
                if (this.f39928g == dVar) {
                    dVar.mo44924e(videoPath);
                }
            }
        }
    }

    /* renamed from: w */
    public void m44914w(d listener) {
        if (listener == null || !this.f39923b.contains(listener)) {
            return;
        }
        this.f39923b.remove(listener);
    }

    /* renamed from: x */
    public void m44915x(String config) {
        this.f39929h = config;
    }

    /* renamed from: y */
    public void m44916y(String logoUrl) {
        this.f39924c = logoUrl;
    }

    /* renamed from: D */
    public void m44899D() {
        if (m44895o()) {
            MediaProjectionService mediaProjectionService = this.f39922a;
            if (mediaProjectionService != null) {
                mediaProjectionService.m44879x(this.f39924c);
                this.f39922a.m44863A();
            } else {
                m44903j();
            }
        }
    }

    /* renamed from: E */
    public void m44900E() {
        MediaProjectionService mediaProjectionService;
        if (m44895o() && (mediaProjectionService = this.f39922a) != null) {
            mediaProjectionService.m44864B();
        }
    }

    /* renamed from: k */
    public Bitmap m44904k(Bitmap p12, Bitmap p22) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(p12.getWidth(), p12.getHeight() + p22.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(p12, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(p22, 0.0f, p12.getHeight(), (Paint) null);
        return bitmapCreateBitmap;
    }

    /* renamed from: l */
    public void m44905l() {
        MediaProjectionService mediaProjectionService;
        if (m44895o() && (mediaProjectionService = this.f39922a) != null) {
            mediaProjectionService.m44877v();
            m44901F();
            this.f39922a = null;
            this.f39925d = 0;
            this.f39926e = null;
        }
        List<d> list = this.f39923b;
        if (list != null && !list.isEmpty()) {
            this.f39923b.clear();
        }
        this.f39928g = null;
        this.f39929h = "";
    }

    /* renamed from: p */
    public final boolean m44907p() {
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) C8104e.m30969l().m30979m().getSystemService("activity")).getRunningServices(1000).iterator();
        while (it.hasNext()) {
            if (MediaProjectionService.class.getName().equals(it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public boolean m44908q() {
        MediaProjectionService mediaProjectionService;
        if (m44895o() && (mediaProjectionService = this.f39922a) != null && this.f39926e != null) {
            return mediaProjectionService.m44873r();
        }
        return false;
    }

    /* renamed from: z */
    public void m44917z(int resultCode, Intent resultData) {
        if (m44895o()) {
            if (resultCode == -1 && resultData != null) {
                this.f39925d = resultCode;
                this.f39926e = resultData;
            }
            m44903j();
        }
    }
}
