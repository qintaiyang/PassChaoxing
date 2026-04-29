package com.chaoxing.download.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.text.TextUtils;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.InterfaceC6842a;
import org.apache.http.Header;
import org.apache.http.client.HttpClient;
import p064cb.C3171b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DownloadService extends Service {

    /* renamed from: a */
    public C6857d f21546a;

    /* renamed from: b */
    public BinderC6861a f21547b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.service.DownloadService$a */
    public class BinderC6861a extends Binder {
        public BinderC6861a() {
        }

        /* renamed from: b */
        public void m25163b(String taskId, String url, String path, HttpClient httpClient, InterfaceC6842a... listener) {
            DownloadService.this.f21546a.m25102e(taskId, url, path, httpClient, null, listener);
        }

        /* renamed from: c */
        public void m25164c(String taskId, String url, String path, InterfaceC6842a... listener) {
            DownloadService.this.f21546a.m25102e(taskId, url, path, null, null, listener);
        }

        /* renamed from: d */
        public void m25165d(String taskId, String url, String path, Header[] header, InterfaceC6842a... listener) {
            DownloadService.this.f21546a.m25102e(taskId, url, path, null, header, listener);
        }

        /* renamed from: a */
        public void m25162a(String taskId, InterfaceC6842a listener) {
            C6857d.m25086c(taskId, listener);
        }

        /* renamed from: e */
        public void m25166e(String taskId) {
            C6857d.m25087g(taskId);
        }

        /* renamed from: f */
        public void m25167f(String taskId) {
            C6857d.m25088h(taskId);
        }

        /* renamed from: g */
        public boolean m25168g(String taskId) {
            return C6857d.m25097q(taskId);
        }

        /* renamed from: h */
        public void m25169h(String taskId, InterfaceC6842a listener) {
            C6857d.m25099t(taskId, listener);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f21547b;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.getAction() != null && intent.getAction().equals(C3171b.f3822a)) {
            int intExtra = intent.getIntExtra("type", -1);
            String stringExtra = intent.getStringExtra("id");
            if (intExtra != 3) {
                if (intExtra != 4) {
                    if (intExtra == 6) {
                        String stringExtra2 = intent.getStringExtra("url");
                        String stringExtra3 = intent.getStringExtra("path");
                        if (!TextUtils.isEmpty(stringExtra) && !C6857d.m25097q(stringExtra)) {
                            this.f21546a.m25103f(stringExtra, stringExtra2, stringExtra3, new InterfaceC6842a[0]);
                        }
                    }
                } else if (!TextUtils.isEmpty(stringExtra)) {
                    C6857d.m25088h(stringExtra);
                }
            } else if (!TextUtils.isEmpty(stringExtra)) {
                C6857d.m25087g(stringExtra);
            }
        }
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f21546a = new C6857d(this);
        this.f21547b = new BinderC6861a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C6857d.m25100v();
        super.onDestroy();
    }
}
