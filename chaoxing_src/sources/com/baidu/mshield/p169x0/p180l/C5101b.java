package com.baidu.mshield.p169x0.p180l;

import com.baidu.mshield.p169x0.p171d.C5081d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.l.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5101b {

    /* renamed from: a */
    public String f14448a;

    /* renamed from: b */
    public String f14449b;

    /* renamed from: c */
    public String f14450c;

    /* renamed from: d */
    public String f14451d;

    /* renamed from: e */
    public String f14452e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        try {
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        C5101b c5101b = (C5101b) obj;
        String str = this.f14451d;
        if (str == null) {
            if (c5101b.f14451d != null) {
                return false;
            }
        } else if (!str.equals(c5101b.f14451d)) {
            return false;
        }
        String str2 = this.f14452e;
        if (str2 == null) {
            if (c5101b.f14452e != null) {
                return false;
            }
        } else if (!str2.equals(c5101b.f14452e)) {
            return false;
        }
        String str3 = this.f14449b;
        if (str3 == null) {
            if (c5101b.f14449b != null) {
                return false;
            }
        } else if (!str3.equals(c5101b.f14449b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 1;
        try {
            String str = this.f14451d;
            int iHashCode2 = 0;
            int iHashCode3 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f14452e;
            iHashCode = (str2 == null ? 0 : str2.hashCode()) + iHashCode3;
            int i11 = iHashCode * 31;
            String str3 = this.f14449b;
            if (str3 != null) {
                iHashCode2 = str3.hashCode();
            }
            return i11 + iHashCode2;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return iHashCode;
        }
    }

    /* renamed from: a */
    public static C5101b m15743a(String str) {
        C5101b c5101b = new C5101b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c5101b.f14448a = jSONObject.optString("0");
            c5101b.f14450c = jSONObject.optString("1");
            c5101b.f14451d = jSONObject.optString("2");
            c5101b.f14452e = jSONObject.optString("3");
            c5101b.f14449b = jSONObject.optString("4");
            return c5101b;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return null;
        }
    }
}
