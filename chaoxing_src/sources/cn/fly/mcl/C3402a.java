package cn.fly.mcl;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import cn.fly.apc.C3290a;
import cn.fly.mcl.p081a.C3403a;
import cn.fly.mcl.p082b.C3406b;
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
public class C3402a {
    /* renamed from: a */
    public static HttpConnection m7013a(final C3406b c3406b) {
        return new HttpConnection() { // from class: cn.fly.mcl.Tmpc$1
            @Override // cn.fly.tools.network.HttpConnection
            public InputStream getErrorStream() throws IOException {
                return c3406b.m7061d();
            }

            @Override // cn.fly.tools.network.HttpConnection
            public Map<String, List<String>> getHeaderFields() throws IOException {
                return c3406b.m7062e();
            }

            @Override // cn.fly.tools.network.HttpConnection
            public InputStream getInputStream() throws IOException {
                return c3406b.m7060c();
            }

            @Override // cn.fly.tools.network.HttpConnection
            public int getResponseCode() throws IOException {
                return c3406b.m7059b();
            }
        };
    }

    /* renamed from: a */
    public static HttpResponseCallback m7014a(String str, final C3290a c3290a) {
        return new HttpResponseCallback() { // from class: cn.fly.mcl.Tmpc$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // cn.fly.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                if (httpConnection instanceof C3406b) {
                    Bundle bundle = new Bundle();
                    String str2 = C3403a.f5218a;
                    new HashonHelper();
                    bundle.putString(str2, HashonHelper.fromHashMap(((C3406b) httpConnection).m7058a()));
                    c3290a.f4619e = bundle;
                }
            }
        };
    }

    /* renamed from: a */
    public static ActivityTracker.Tracker m7015a(final a aVar) {
        return new ActivityTracker.Tracker() { // from class: cn.fly.mcl.Tmpc$3

            /* renamed from: b */
            private long f5216b;

            /* renamed from: c */
            private String f5217c;

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    if (this.f5216b == 0) {
                        this.f5216b = SystemClock.elapsedRealtime();
                        aVar.mo7016a();
                    }
                    this.f5217c = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    String str = this.f5217c;
                    if (str != null) {
                        if (!str.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    this.f5216b = 0L;
                    this.f5217c = null;
                    aVar.mo7017b();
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
        public void mo7016a() {
        }

        /* renamed from: b */
        public void mo7017b() {
        }
    }
}
