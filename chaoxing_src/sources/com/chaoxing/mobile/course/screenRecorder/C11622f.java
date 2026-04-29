package com.chaoxing.mobile.course.screenRecorder;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.projection.MediaProjectionManager;
import android.os.IBinder;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.course.screenRecorder.ScreenRecordService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.screenRecorder.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11622f {

    /* renamed from: e */
    public static volatile C11622f f39887e;

    /* renamed from: a */
    public ScreenRecordService f39888a;

    /* renamed from: b */
    public List<b> f39889b = new ArrayList();

    /* renamed from: c */
    public String f39890c;

    /* renamed from: d */
    public ServiceConnection f39891d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.f$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        public final /* synthetic */ int f39892a;

        /* renamed from: b */
        public final /* synthetic */ Intent f39893b;

        public a(final int val$resultCode, final Intent val$resultData) {
            this.f39892a = val$resultCode;
            this.f39893b = val$resultData;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            C11622f.this.f39888a = ((ScreenRecordService.BinderC11616b) service).m44755a();
            C11622f.this.f39888a.m44751l();
            C11622f.this.f39888a.m44749j(this.f39892a, this.f39893b);
            C11622f.this.m44841u();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            C11622f.this.f39891d = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.f$b */
    public interface b {
        /* renamed from: a */
        void mo44813a(String msg);

        /* renamed from: b */
        void mo44814b();

        /* renamed from: c */
        void mo44815c(String timeTip);

        /* renamed from: d */
        void mo44816d(String videoPath);
    }

    /* renamed from: l */
    public static boolean m44826l() {
        return true;
    }

    /* renamed from: i */
    public static C11622f m44825i() {
        if (f39887e == null) {
            synchronized (C11622f.class) {
                try {
                    if (f39887e == null) {
                        f39887e = new C11622f();
                    }
                } finally {
                }
            }
        }
        return f39887e;
    }

    /* renamed from: e */
    public void m44827e(b listener) {
        if (listener == null || this.f39889b.contains(listener)) {
            return;
        }
        this.f39889b.add(listener);
    }

    /* renamed from: f */
    public final void m44828f(int resultCode, Intent resultData) {
        this.f39891d = new a(resultCode, resultData);
        Application applicationM30979m = C8104e.m30969l().m30979m();
        applicationM30979m.bindService(new Intent(applicationM30979m, (Class<?>) ScreenRecordService.class), this.f39891d, 1);
    }

    /* renamed from: h */
    public String m44830h() {
        ScreenRecordService screenRecordService = this.f39888a;
        return screenRecordService == null ? "" : screenRecordService.m44741b();
    }

    /* renamed from: n */
    public void m44834n(String msg) {
        if (this.f39889b.size() > 0) {
            Iterator<b> it = this.f39889b.iterator();
            while (it.hasNext()) {
                it.next().mo44813a(msg);
            }
        }
    }

    /* renamed from: o */
    public void m44835o() {
        if (this.f39889b.size() > 0) {
            Iterator<b> it = this.f39889b.iterator();
            while (it.hasNext()) {
                it.next().mo44814b();
            }
        }
    }

    /* renamed from: p */
    public void m44836p(String videoPath) {
        if (this.f39889b.size() > 0) {
            Iterator<b> it = this.f39889b.iterator();
            while (it.hasNext()) {
                it.next().mo44816d(videoPath);
            }
        }
    }

    /* renamed from: q */
    public void m44837q(String timeTip) {
        if (this.f39889b.size() > 0) {
            Iterator<b> it = this.f39889b.iterator();
            while (it.hasNext()) {
                it.next().mo44815c(timeTip);
            }
        }
    }

    /* renamed from: r */
    public void m44838r(Activity activity, String fileName, int requestCode) {
        this.f39890c = fileName;
        if (m44826l()) {
            ScreenRecordService screenRecordService = this.f39888a;
            if (screenRecordService != null && screenRecordService.m44743d()) {
                m44841u();
                return;
            }
            MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) activity.getSystemService("media_projection");
            if (mediaProjectionManager != null) {
                Intent intentCreateScreenCaptureIntent = mediaProjectionManager.createScreenCaptureIntent();
                if (activity.getPackageManager().resolveActivity(intentCreateScreenCaptureIntent, 65536) != null) {
                    activity.startActivityForResult(intentCreateScreenCaptureIntent, requestCode);
                } else {
                    C6518a.m23606k(activity, "暂时无法录制").m23623s();
                }
            }
        }
    }

    /* renamed from: s */
    public void m44839s(b listener) {
        if (listener == null || !this.f39889b.contains(listener)) {
            return;
        }
        this.f39889b.remove(listener);
    }

    /* renamed from: w */
    public final void m44843w() {
        if (this.f39891d != null && m44833m()) {
            C8104e.m30969l().m30979m().unbindService(this.f39891d);
        }
        this.f39891d = null;
    }

    /* renamed from: g */
    public void m44829g() {
        if (m44826l() && this.f39888a != null) {
            m44843w();
            this.f39888a = null;
        }
        List<b> list = this.f39889b;
        if (list != null && list.size() > 0) {
            this.f39889b.clear();
        }
    }

    /* renamed from: j */
    public boolean m44831j() {
        ScreenRecordService screenRecordService;
        if (m44826l() && (screenRecordService = this.f39888a) != null) {
            return screenRecordService.m44744e();
        }
        return false;
    }

    /* renamed from: k */
    public boolean m44832k() {
        ScreenRecordService screenRecordService;
        if (m44826l() && (screenRecordService = this.f39888a) != null) {
            return screenRecordService.m44743d();
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m44833m() {
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) C8104e.m30969l().m30979m().getSystemService("activity")).getRunningServices(1000).iterator();
        while (it.hasNext()) {
            if (ScreenRecordService.class.getName().equals(it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t */
    public void m44840t(int resultCode, Intent resultData) {
        if (m44826l() && resultCode == -1 && resultData != null) {
            m44828f(resultCode, resultData);
        }
    }

    /* renamed from: u */
    public final void m44841u() {
        ScreenRecordService screenRecordService;
        if (m44826l() && (screenRecordService = this.f39888a) != null && !screenRecordService.m44744e()) {
            this.f39888a.m44748i(this.f39890c);
            this.f39888a.m44752m();
        }
    }

    /* renamed from: v */
    public void m44842v() {
        ScreenRecordService screenRecordService;
        if (m44826l() && (screenRecordService = this.f39888a) != null && screenRecordService.m44744e()) {
            this.f39888a.m44753n();
        }
    }
}
