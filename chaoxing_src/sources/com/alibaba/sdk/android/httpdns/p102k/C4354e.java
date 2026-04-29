package com.alibaba.sdk.android.httpdns.p102k;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4354e {

    /* renamed from: a */
    private int f9234a;

    /* renamed from: a */
    private RequestIpType f9235a;

    /* renamed from: a */
    private String f9236a;

    /* renamed from: a */
    private boolean f9237a;

    /* renamed from: b */
    private int f9238b;

    /* renamed from: b */
    private RequestIpType f9239b;

    /* renamed from: b */
    private String f9240b;

    /* renamed from: b */
    private boolean f9241b;

    /* renamed from: c */
    private String f9242c;

    /* renamed from: d */
    private String f9243d;

    /* renamed from: e */
    private String f9244e;

    public C4354e(String str, String str2, int i11, String str3, int i12, RequestIpType requestIpType) {
        this.f9236a = "http://";
        this.f9238b = 2000;
        RequestIpType requestIpType2 = RequestIpType.v4;
        this.f9243d = "";
        this.f9237a = false;
        this.f9241b = false;
        this.f9236a = str;
        this.f9240b = str2;
        this.f9234a = i11;
        this.f9242c = str3;
        this.f9238b = i12;
        this.f9235a = requestIpType;
    }

    /* renamed from: a */
    public int m11553a() {
        return this.f9234a;
    }

    /* renamed from: b */
    public int m11561b() {
        return this.f9238b;
    }

    /* renamed from: c */
    public String m11566c() {
        return this.f9236a;
    }

    public C4354e(String str, String str2, int i11, String str3, int i12, RequestIpType requestIpType, boolean z11) {
        this.f9236a = "http://";
        this.f9238b = 2000;
        RequestIpType requestIpType2 = RequestIpType.v4;
        this.f9243d = "";
        this.f9237a = false;
        this.f9236a = str;
        this.f9240b = str2;
        this.f9234a = i11;
        this.f9242c = str3;
        this.f9238b = i12;
        this.f9235a = requestIpType;
        this.f9241b = z11;
    }

    /* renamed from: a */
    public RequestIpType m11554a() {
        return this.f9235a;
    }

    /* renamed from: b */
    public RequestIpType m11562b() {
        return this.f9239b;
    }

    /* renamed from: c */
    public void m11567c(String str) {
        this.f9243d = str;
    }

    /* renamed from: d */
    public String m11568d() {
        return this.f9243d;
    }

    /* renamed from: e */
    public String m11569e() {
        StringBuilder sb2;
        if (this.f9235a != RequestIpType.v6) {
            sb2 = new StringBuilder();
        } else {
            if (TextUtils.isEmpty(this.f9240b) || !this.f9240b.contains(C3734b.f7400h)) {
                sb2 = new StringBuilder();
                sb2.append(this.f9236a);
                sb2.append("[");
                sb2.append(this.f9240b);
                sb2.append("]:");
                sb2.append(this.f9234a);
                sb2.append(this.f9242c);
                return sb2.toString();
            }
            sb2 = new StringBuilder();
        }
        sb2.append(this.f9236a);
        sb2.append(this.f9240b);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(this.f9234a);
        sb2.append(this.f9242c);
        return sb2.toString();
    }

    /* renamed from: a */
    public String m11555a() {
        return this.f9240b;
    }

    /* renamed from: b */
    public String m11563b() {
        return this.f9244e;
    }

    /* renamed from: a */
    public void m11556a() {
        this.f9237a = true;
    }

    /* renamed from: b */
    public void m11564b(String str) {
        this.f9244e = str;
    }

    /* renamed from: a */
    public void m11557a(int i11) {
        this.f9234a = i11;
    }

    /* renamed from: b */
    public boolean m11565b() {
        return this.f9241b;
    }

    /* renamed from: a */
    public void m11558a(RequestIpType requestIpType) {
        this.f9239b = requestIpType;
    }

    /* renamed from: a */
    public void m11559a(String str) {
        this.f9240b = str;
    }

    /* renamed from: a */
    public boolean m11560a() {
        return this.f9237a;
    }
}
