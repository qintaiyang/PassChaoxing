package cn.fly.mcl;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import cn.fly.apc.C2774a;
import cn.fly.mcl.p048a.C2887a;
import cn.fly.mcl.p049b.C2890b;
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
public class C2886a {
    /* renamed from: a */
    public static HttpConnection m3722a(final C2890b c2890b) {
        return new HttpConnection() { // from class: cn.fly.mcl.Tmpc$1
            @Override // cn.fly.tools.network.HttpConnection
            public InputStream getErrorStream() throws IOException {
                return c2890b.m3770d();
            }

            @Override // cn.fly.tools.network.HttpConnection
            public Map<String, List<String>> getHeaderFields() throws IOException {
                return c2890b.m3771e();
            }

            @Override // cn.fly.tools.network.HttpConnection
            public InputStream getInputStream() throws IOException {
                return c2890b.m3769c();
            }

            @Override // cn.fly.tools.network.HttpConnection
            public int getResponseCode() throws IOException {
                return c2890b.m3768b();
            }
        };
    }

    /* renamed from: a */
    public static HttpResponseCallback m3723a(String str, final C2774a c2774a) {
        return new HttpResponseCallback() { // from class: cn.fly.mcl.Tmpc$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // cn.fly.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                if (httpConnection instanceof C2890b) {
                    Bundle bundle = new Bundle();
                    String str2 = C2887a.f3511a;
                    new HashonHelper();
                    bundle.putString(str2, HashonHelper.fromHashMap(((C2890b) httpConnection).m3767a()));
                    c2774a.f2912e = bundle;
                }
            }
        };
    }

    /* renamed from: a */
    public static ActivityTracker.Tracker m3724a(final a aVar) {
        return new ActivityTracker.Tracker() { // from class: cn.fly.mcl.Tmpc$3

            /* renamed from: b */
            private long f3509b;

            /* renamed from: c */
            private String f3510c;

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    if (this.f3509b == 0) {
                        this.f3509b = SystemClock.elapsedRealtime();
                        aVar.mo3725a();
                    }
                    this.f3510c = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    String str = this.f3510c;
                    if (str != null) {
                        if (!str.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    this.f3509b = 0L;
                    this.f3510c = null;
                    aVar.mo3726b();
                } catch (Throwable unused) {
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onPaused(Activity activity) {
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onStarted(Activity activity) {
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onCreated(Activity activity, Bundle bundle) {
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }
        };
    }

    /* renamed from: cn.fly.mcl.a$a */
    public static class a {
        /* renamed from: a */
        public void mo3725a() {
        }

        /* renamed from: b */
        public void mo3726b() {
        }
    }
}
