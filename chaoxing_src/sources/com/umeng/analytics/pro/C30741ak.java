package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30741ak {

    /* renamed from: a */
    private String f117737a;

    /* renamed from: b */
    private ArrayList<C30742al> f117738b = new ArrayList<>();

    /* renamed from: a */
    private void m125137a() {
        try {
            if (!this.f117737a.contains(",")) {
                String str = this.f117737a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String strTrim = str.trim();
                if (this.f117738b != null) {
                    this.f117738b.add(new C30742al(strTrim));
                    return;
                }
                return;
            }
            for (String str2 : this.f117737a.split(",")) {
                if (!TextUtils.isEmpty(str2)) {
                    String strTrim2 = str2.trim();
                    if (this.f117738b != null) {
                        this.f117738b.add(new C30742al(strTrim2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public C30741ak(String str) {
        this.f117737a = "";
        this.f117737a = str;
        if (!TextUtils.isEmpty(str)) {
            m125137a();
        }
    }

    /* renamed from: a */
    public boolean m125138a(int i11) {
        try {
            ArrayList<C30742al> arrayList = this.f117738b;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    C30742al c30742al = this.f117738b.get(i12);
                    if (c30742al != null && c30742al.m125140a(i11)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
