package com.chaoxing.mobile.webapp;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UploadService extends Service {

    /* renamed from: a */
    public C23280m f84459a;

    /* renamed from: b */
    public BinderC22874a f84460b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.UploadService$a */
    public class BinderC22874a extends Binder {
        public BinderC22874a() {
        }

        /* renamed from: b */
        public void m91847b(String taskId, String url, Map<String, String> textEntry, Map<String, File> fileEntry, Map<String, String> heads, int flag, InterfaceC23282o... listener) throws Throwable {
            UploadService.this.f84459a.m93261e(taskId, url, textEntry, fileEntry, heads, flag, listener);
        }

        /* renamed from: a */
        public void m91846a(String taskId, InterfaceC23282o listener) {
            C23280m.m93246c(taskId, listener);
        }

        /* renamed from: c */
        public void m91848c(String taskId) {
            C23280m.m93247f(taskId);
        }

        /* renamed from: d */
        public void m91849d(String taskId) {
            C23280m.m93248g(taskId);
        }

        /* renamed from: e */
        public boolean m91850e(String taskId) {
            return C23280m.m93256o(taskId);
        }

        /* renamed from: f */
        public void m91851f(String taskId, InterfaceC23282o listener) {
            C23280m.m93258r(taskId, listener);
        }

        /* renamed from: g */
        public void m91852g() {
            C23280m.m93259t();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f84460b;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f84459a = new C23280m(this);
        this.f84460b = new BinderC22874a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C23280m.m93259t();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
