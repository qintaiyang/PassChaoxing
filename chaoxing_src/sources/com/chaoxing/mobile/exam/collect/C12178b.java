package com.chaoxing.mobile.exam.collect;

import com.chaoxing.android.log.C6335d;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.collect.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12178b {

    /* renamed from: c */
    public static C12178b f41908c;

    /* renamed from: a */
    public String f41909a;

    /* renamed from: b */
    public String f41910b = "exam_face_collect";

    /* renamed from: d */
    public static C12178b m46969d() {
        if (f41908c == null) {
            synchronized (C12178b.class) {
                try {
                    if (f41908c == null) {
                        f41908c = new C12178b();
                    }
                } finally {
                }
            }
        }
        return f41908c;
    }

    /* renamed from: a */
    public void m46970a(String uniqueId, String log) {
        this.f41909a = uniqueId;
        if (Objects.equals(uniqueId, uniqueId)) {
            C6335d.m22919d().m23008u().mo22905d(this.f41910b, log);
        }
    }

    /* renamed from: c */
    public void m46972c() {
        this.f41909a = "";
    }

    /* renamed from: e */
    public String m46973e() {
        return this.f41909a;
    }

    /* renamed from: b */
    public void m46971b(String uniqueId, String log) {
        C6335d.m22919d().m23008u().mo22905d(this.f41910b, log);
    }
}
