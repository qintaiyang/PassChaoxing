package com.chaoxing.mobile.exam.upload;

import com.chaoxing.mobile.webapp.bean.CollectData;
import com.fanzhou.loader.Result;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.upload.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12216b {

    /* renamed from: e */
    public static volatile C12216b f42052e;

    /* renamed from: c */
    public a f42055c;

    /* renamed from: d */
    public String f42056d;

    /* renamed from: b */
    public Map<String, List<CollectData>> f42054b = new HashMap();

    /* renamed from: a */
    public ScreenMonitorUploadDispatcher f42053a = new ScreenMonitorUploadDispatcher();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.b$a */
    public interface a {
        /* renamed from: a */
        void mo47177a(Result<List<CollectData>> data);
    }

    /* renamed from: f */
    public static C12216b m47170f() {
        if (f42052e == null) {
            synchronized (C12216b.class) {
                try {
                    if (f42052e == null) {
                        f42052e = new C12216b();
                    }
                } finally {
                }
            }
        }
        return f42052e;
    }

    /* renamed from: a */
    public void m47171a(String uniqueId, CollectData data) {
        this.f42056d = uniqueId;
        List<CollectData> listRemove = this.f42054b.remove(uniqueId);
        if (listRemove == null) {
            listRemove = new ArrayList<>();
        }
        if (data != null) {
            listRemove.add(data);
        }
        this.f42054b.put(uniqueId, listRemove);
    }

    /* renamed from: b */
    public void m47172b(String uploadParams, String uploadConfig, String faceUploadParams) {
        Map<String, List<CollectData>> map = this.f42054b;
        if (map == null || map.isEmpty() || !C33960f.m137139o(this.f42056d)) {
            return;
        }
        m47173c(this.f42056d, uploadConfig, uploadParams, faceUploadParams, this.f42054b.get(this.f42056d));
    }

    /* renamed from: c */
    public void m47173c(String uniqueId, String uploadConfig, String uploadParams, String faceUploadParams, List<CollectData> data) {
        this.f42056d = uniqueId;
        List<CollectData> listRemove = this.f42054b.remove(uniqueId);
        if (listRemove == null) {
            listRemove = new ArrayList<>();
        }
        listRemove.addAll(data);
        this.f42053a.m47156f(uploadConfig, uploadParams, faceUploadParams, listRemove);
    }

    /* renamed from: d */
    public void m47174d() {
        this.f42054b.clear();
        this.f42056d = "";
        this.f42055c = null;
    }

    /* renamed from: e */
    public a m47175e() {
        return this.f42055c;
    }

    /* renamed from: g */
    public void m47176g(a resultCallBack) {
        this.f42055c = resultCallBack;
    }
}
