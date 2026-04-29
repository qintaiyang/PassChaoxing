package com.chaoxing.upload.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.upload.entity.UploadFileInfo;
import p524dt.C32654b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UploadService extends Service {

    /* renamed from: a */
    public C32654b f94575a;

    /* renamed from: b */
    public BinderC24881a f94576b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.upload.service.UploadService$a */
    public class BinderC24881a extends Binder {
        public BinderC24881a() {
        }

        /* renamed from: b */
        public void m101704b(UploadFileInfo uploadFileInfo, InterfaceC6842a... listener) {
            UploadService.this.f94575a.m132776e(uploadFileInfo, listener);
        }

        /* renamed from: a */
        public void m101703a(String taskId, InterfaceC6842a listener) {
            C32654b.m132762d(taskId, listener);
        }

        /* renamed from: c */
        public void m101705c(String taskId) {
            C32654b.m132763g(taskId);
        }

        /* renamed from: d */
        public void m101706d(String taskId) {
            C32654b.m132764h(taskId);
        }

        /* renamed from: e */
        public boolean m101707e(String taskId) {
            return C32654b.m132772p(taskId);
        }

        /* renamed from: f */
        public void m101708f(String taskId, InterfaceC6842a listener) {
            C32654b.m132774s(taskId, listener);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f94576b;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f94575a = new C32654b(this);
        this.f94576b = new BinderC24881a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C32654b.m132775u();
        super.onDestroy();
    }

    @Override // android.app.Service
    @Deprecated
    public void onStart(Intent intent, int startId) {
        super.onStart(intent, startId);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
