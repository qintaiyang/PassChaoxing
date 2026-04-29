package com.heytap.mcssdk.p298c;

import com.heytap.msp.push.mode.BaseMode;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.heytap.mcssdk.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27106b extends BaseMode {

    /* renamed from: a */
    private static final String f102043a = "&";

    /* renamed from: b */
    private String f102044b;

    /* renamed from: c */
    private String f102045c;

    /* renamed from: d */
    private String f102046d;

    /* renamed from: e */
    private String f102047e;

    /* renamed from: f */
    private int f102048f;

    /* renamed from: g */
    private String f102049g;

    /* renamed from: h */
    private int f102050h = -2;

    /* renamed from: i */
    private String f102051i;

    /* renamed from: j */
    private String f102052j;

    /* renamed from: a */
    public String m109106a() {
        return this.f102044b;
    }

    /* renamed from: b */
    public String m109109b() {
        return this.f102045c;
    }

    /* renamed from: c */
    public String m109112c() {
        return this.f102046d;
    }

    /* renamed from: d */
    public String m109114d() {
        return this.f102047e;
    }

    /* renamed from: e */
    public int m109116e() {
        return this.f102048f;
    }

    /* renamed from: f */
    public String m109118f() {
        return this.f102049g;
    }

    /* renamed from: g */
    public int m109120g() {
        return this.f102050h;
    }

    /* renamed from: a */
    public static <T> String m109105a(List<T> list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append("&");
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public void m109110b(int i11) {
        this.f102050h = i11;
    }

    /* renamed from: c */
    public void m109113c(String str) {
        this.f102046d = str;
    }

    /* renamed from: d */
    public void m109115d(String str) {
        this.f102047e = str;
    }

    /* renamed from: e */
    public void m109117e(String str) {
        this.f102049g = str;
    }

    /* renamed from: f */
    public void m109119f(String str) {
        this.f102052j = str;
    }

    /* renamed from: g */
    public void m109121g(String str) {
        this.f102051i = str;
    }

    @Override // com.heytap.msp.push.mode.BaseMode
    public int getType() {
        return 4105;
    }

    /* renamed from: h */
    public String m109122h() {
        return this.f102052j;
    }

    /* renamed from: i */
    public String m109123i() {
        return this.f102051i;
    }

    public String toString() {
        return "CallBackResult{, mRegisterID='" + this.f102046d + "', mSdkVersion='" + this.f102047e + "', mCommand=" + this.f102048f + "', mContent='" + this.f102049g + "', mAppPackage=" + this.f102051i + "', mResponseCode=" + this.f102050h + ", miniProgramPkg=" + this.f102052j + '}';
    }

    /* renamed from: a */
    public void m109107a(int i11) {
        this.f102048f = i11;
    }

    /* renamed from: b */
    public void m109111b(String str) {
        this.f102045c = str;
    }

    /* renamed from: a */
    public void m109108a(String str) {
        this.f102044b = str;
    }
}
