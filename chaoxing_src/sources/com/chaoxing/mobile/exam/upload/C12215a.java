package com.chaoxing.mobile.exam.upload;

import com.chaoxing.mobile.webapp.bean.CollectData;
import com.fanzhou.loader.Result;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.upload.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12215a {

    /* renamed from: e */
    public static volatile C12215a f42047e;

    /* renamed from: c */
    public a f42050c;

    /* renamed from: d */
    public String f42051d;

    /* renamed from: b */
    public Map<String, List<CollectData>> f42049b = new HashMap();

    /* renamed from: a */
    public ExamUploadDispatcher f42048a = new ExamUploadDispatcher();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.a$a */
    public interface a {
        /* renamed from: a */
        void mo46957a(Result<List<CollectData>> data);
    }

    /* renamed from: f */
    public static C12215a m47163f() {
        if (f42047e == null) {
            synchronized (C12215a.class) {
                try {
                    if (f42047e == null) {
                        f42047e = new C12215a();
                    }
                } finally {
                }
            }
        }
        return f42047e;
    }

    /* renamed from: a */
    public void m47164a(String uniqueId, CollectData data) {
        this.f42051d = uniqueId;
        List<CollectData> listRemove = this.f42049b.remove(uniqueId);
        if (listRemove == null) {
            listRemove = new ArrayList<>();
        }
        if (data != null) {
            listRemove.add(data);
        }
        this.f42049b.put(uniqueId, listRemove);
    }

    /* renamed from: b */
    public void m47165b(String uploadParams, String uploadConfig, String faceUploadParams) {
        Map<String, List<CollectData>> map = this.f42049b;
        if (map == null || map.isEmpty() || !C33960f.m137139o(this.f42051d)) {
            return;
        }
        m47166c(this.f42051d, uploadConfig, uploadParams, faceUploadParams, this.f42049b.get(this.f42051d));
    }

    /* renamed from: c */
    public void m47166c(String uniqueId, String uploadConfig, String uploadParams, String faceUploadParams, List<CollectData> data) {
        this.f42051d = uniqueId;
        List<CollectData> listRemove = this.f42049b.remove(uniqueId);
        if (listRemove == null) {
            listRemove = new ArrayList<>();
        }
        listRemove.addAll(data);
        this.f42048a.m47145f(uploadConfig, uploadParams, faceUploadParams, listRemove);
    }

    /* renamed from: d */
    public void m47167d() {
        this.f42049b.clear();
        this.f42051d = "";
        this.f42050c = null;
    }

    /* renamed from: e */
    public a m47168e() {
        return this.f42050c;
    }

    /* renamed from: g */
    public void m47169g(a resultCallBack) {
        this.f42050c = resultCallBack;
    }
}
