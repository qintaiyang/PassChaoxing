package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.al */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30742al {

    /* renamed from: a */
    private String f117739a;

    /* renamed from: e */
    private boolean f117743e = false;

    /* renamed from: d */
    private int f117742d = -1;

    /* renamed from: c */
    private int f117741c = -1;

    /* renamed from: b */
    private int f117740b = -1;

    /* renamed from: a */
    private void m125139a() {
        try {
            if (!this.f117739a.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                this.f117742d = Integer.valueOf(this.f117739a).intValue();
                this.f117743e = false;
                return;
            }
            String[] strArrSplit = this.f117739a.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit.length == 2) {
                this.f117740b = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                this.f117741c = iIntValue;
                if (this.f117740b < 1) {
                    this.f117740b = 1;
                }
                if (iIntValue > 24) {
                    this.f117741c = 24;
                }
            }
            this.f117743e = true;
        } catch (Throwable unused) {
        }
    }

    public C30742al(String str) {
        this.f117739a = str;
        if (!TextUtils.isEmpty(str)) {
            m125139a();
        }
    }

    /* renamed from: a */
    public boolean m125140a(int i11) {
        int i12;
        if (this.f117743e) {
            int i13 = this.f117740b;
            return i13 != -1 && (i12 = this.f117741c) != -1 && i11 >= i13 && i11 <= i12;
        }
        int i14 = this.f117742d;
        return i14 != -1 && i11 == i14;
    }
}
