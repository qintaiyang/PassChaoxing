package com.alibaba.sdk.android.httpdns.p061c;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3788b {

    /* renamed from: a */
    private String f7332a;

    /* renamed from: a */
    private int[] f7333a;

    /* renamed from: a */
    private String[] f7334a;

    /* renamed from: b */
    private int[] f7335b;

    /* renamed from: b */
    private String[] f7336b;

    /* renamed from: a */
    public String m8077a() {
        return this.f7332a;
    }

    /* renamed from: b */
    public int[] m8084b() {
        return this.f7333a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3788b c3788b = (C3788b) obj;
            if (Arrays.equals(this.f7334a, c3788b.f7334a) && Arrays.equals(this.f7333a, c3788b.f7333a) && Arrays.equals(this.f7336b, c3788b.f7336b) && Arrays.equals(this.f7335b, c3788b.f7335b) && CommonUtil.equals(this.f7332a, c3788b.f7332a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m8078a(C3788b c3788b) {
        return Arrays.equals(this.f7334a, c3788b.f7334a) && Arrays.equals(this.f7333a, c3788b.f7333a) && Arrays.equals(this.f7336b, c3788b.f7336b) && Arrays.equals(this.f7335b, c3788b.f7335b) && CommonUtil.equals(this.f7332a, c3788b.f7332a);
    }

    /* renamed from: b */
    public String[] m8085b() {
        return this.f7334a;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(new Object[]{this.f7332a}) * 31) + Arrays.hashCode(this.f7334a)) * 31) + Arrays.hashCode(this.f7333a)) * 31) + Arrays.hashCode(this.f7336b)) * 31) + Arrays.hashCode(this.f7335b);
    }

    public C3788b(String[] strArr, int[] iArr, String[] strArr2, int[] iArr2, String str) {
        this.f7334a = strArr == null ? new String[0] : strArr;
        this.f7333a = iArr;
        this.f7332a = str;
        this.f7336b = strArr2 == null ? new String[0] : strArr2;
        this.f7335b = iArr2;
    }

    /* renamed from: a */
    public boolean m8079a(String str, String[] strArr, int[] iArr) {
        if (CommonUtil.isSameServer(this.f7334a, this.f7333a, strArr, iArr) && str.equals(this.f7332a)) {
            return false;
        }
        this.f7332a = str;
        this.f7334a = strArr;
        this.f7333a = iArr;
        return true;
    }

    /* renamed from: a */
    public boolean m8080a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        boolean zIsSameServer = CommonUtil.isSameServer(this.f7334a, this.f7333a, strArr, iArr);
        boolean zIsSameServer2 = CommonUtil.isSameServer(this.f7336b, this.f7335b, strArr2, iArr2);
        if (zIsSameServer && zIsSameServer2 && str.equals(this.f7332a)) {
            return false;
        }
        this.f7332a = str;
        this.f7334a = strArr;
        this.f7333a = iArr;
        this.f7336b = strArr2;
        this.f7335b = iArr2;
        return true;
    }

    /* renamed from: a */
    public boolean m8081a(String[] strArr, int[] iArr) {
        if (CommonUtil.isSameServer(this.f7336b, this.f7335b, strArr, iArr)) {
            return false;
        }
        this.f7336b = strArr;
        this.f7335b = iArr;
        return true;
    }

    /* renamed from: a */
    public int[] m8082a() {
        return this.f7335b;
    }

    /* renamed from: a */
    public String[] m8083a() {
        return this.f7336b;
    }
}
