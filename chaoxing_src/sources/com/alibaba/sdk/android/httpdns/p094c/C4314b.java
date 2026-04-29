package com.alibaba.sdk.android.httpdns.p094c;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4314b {

    /* renamed from: a */
    private String f9059a;

    /* renamed from: a */
    private int[] f9060a;

    /* renamed from: a */
    private String[] f9061a;

    /* renamed from: b */
    private int[] f9062b;

    /* renamed from: b */
    private String[] f9063b;

    /* renamed from: a */
    public String m11359a() {
        return this.f9059a;
    }

    /* renamed from: b */
    public int[] m11366b() {
        return this.f9060a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4314b c4314b = (C4314b) obj;
            if (Arrays.equals(this.f9061a, c4314b.f9061a) && Arrays.equals(this.f9060a, c4314b.f9060a) && Arrays.equals(this.f9063b, c4314b.f9063b) && Arrays.equals(this.f9062b, c4314b.f9062b) && CommonUtil.equals(this.f9059a, c4314b.f9059a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m11360a(C4314b c4314b) {
        return Arrays.equals(this.f9061a, c4314b.f9061a) && Arrays.equals(this.f9060a, c4314b.f9060a) && Arrays.equals(this.f9063b, c4314b.f9063b) && Arrays.equals(this.f9062b, c4314b.f9062b) && CommonUtil.equals(this.f9059a, c4314b.f9059a);
    }

    /* renamed from: b */
    public String[] m11367b() {
        return this.f9061a;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(new Object[]{this.f9059a}) * 31) + Arrays.hashCode(this.f9061a)) * 31) + Arrays.hashCode(this.f9060a)) * 31) + Arrays.hashCode(this.f9063b)) * 31) + Arrays.hashCode(this.f9062b);
    }

    public C4314b(String[] strArr, int[] iArr, String[] strArr2, int[] iArr2, String str) {
        this.f9061a = strArr == null ? new String[0] : strArr;
        this.f9060a = iArr;
        this.f9059a = str;
        this.f9063b = strArr2 == null ? new String[0] : strArr2;
        this.f9062b = iArr2;
    }

    /* renamed from: a */
    public boolean m11361a(String str, String[] strArr, int[] iArr) {
        if (CommonUtil.isSameServer(this.f9061a, this.f9060a, strArr, iArr) && str.equals(this.f9059a)) {
            return false;
        }
        this.f9059a = str;
        this.f9061a = strArr;
        this.f9060a = iArr;
        return true;
    }

    /* renamed from: a */
    public boolean m11362a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        boolean zIsSameServer = CommonUtil.isSameServer(this.f9061a, this.f9060a, strArr, iArr);
        boolean zIsSameServer2 = CommonUtil.isSameServer(this.f9063b, this.f9062b, strArr2, iArr2);
        if (zIsSameServer && zIsSameServer2 && str.equals(this.f9059a)) {
            return false;
        }
        this.f9059a = str;
        this.f9061a = strArr;
        this.f9060a = iArr;
        this.f9063b = strArr2;
        this.f9062b = iArr2;
        return true;
    }

    /* renamed from: a */
    public boolean m11363a(String[] strArr, int[] iArr) {
        if (CommonUtil.isSameServer(this.f9063b, this.f9062b, strArr, iArr)) {
            return false;
        }
        this.f9063b = strArr;
        this.f9062b = iArr;
        return true;
    }

    /* renamed from: a */
    public int[] m11364a() {
        return this.f9062b;
    }

    /* renamed from: a */
    public String[] m11365a() {
        return this.f9063b;
    }
}
