package cn.fly.mcl;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import cn.fly.apc.C2691a;
import cn.fly.mcl.p033a.C2804a;
import cn.fly.mcl.p034b.C2807b;
import cn.fly.tools.network.HttpConnection;
import cn.fly.tools.network.HttpResponseCallback;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.HashonHelper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.mcl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2803a {
    /* renamed from: a */
    public static HttpConnection m3457a(final C2807b c2807b) {
        return new HttpConnection() { // from class: cn.fly.mcl.Tmpc$1
            public InputStream getErrorStream() throws IOException {
                return c2807b.m3531d();
            }

            public Map<String, List<String>> getHeaderFields() throws IOException {
                return c2807b.m3532e();
            }

            public InputStream getInputStream() throws IOException {
                return c2807b.m3530c();
            }

            public int getResponseCode() throws IOException {
                return c2807b.m3529b();
            }
        };
    }

    /* renamed from: a */
    public static HttpResponseCallback m3458a(String str, final C2691a c2691a) {
        return new HttpResponseCallback() { // from class: cn.fly.mcl.Tmpc$2
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                if (httpConnection instanceof C2807b) {
                    Bundle bundle = new Bundle();
                    String str2 = C2804a.f3269a;
                    new HashonHelper();
                    bundle.putString(str2, HashonHelper.fromHashMap(((C2807b) httpConnection).m3528a()));
                    c2691a.f2670e = bundle;
                }
            }
        };
    }

    /* renamed from: a */
    public static ActivityTracker.Tracker m3459a(final a aVar) {
        return new ActivityTracker.Tracker() { // from class: cn.fly.mcl.Tmpc$3

            /* renamed from: b */
            private long f3267b;

            /* renamed from: c */
            private String f3268c;

            public void onResumed(Activity activity) {
                try {
                    if (this.f3267b == 0) {
                        this.f3267b = SystemClock.elapsedRealtime();
                        aVar.mo3460a();
                    }
                    this.f3268c = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            public void onStopped(Activity activity) {
                try {
                    String str = this.f3268c;
                    if (str != null) {
                        if (!str.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    this.f3267b = 0L;
                    this.f3268c = null;
                    aVar.mo3461b();
                } catch (Throwable unused) {
                }
            }

            public void onDestroyed(Activity activity) {
            }

            public void onPaused(Activity activity) {
            }

            public void onStarted(Activity activity) {
            }

            public void onCreated(Activity activity, Bundle bundle) {
            }

            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }
        };
    }

    /* renamed from: cn.fly.mcl.a$a */
    public static class a {
        /* renamed from: a */
        public void mo3460a() {
        }

        /* renamed from: b */
        public void mo3461b() {
        }
    }
}
