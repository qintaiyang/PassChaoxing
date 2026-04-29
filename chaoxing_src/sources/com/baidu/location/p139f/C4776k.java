package com.baidu.location.p139f;

import android.net.wifi.ScanResult;
import android.text.TextUtils;
import com.baidu.location.p139f.p140a.C4720b;
import java.util.List;

/* renamed from: com.baidu.location.f.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4776k {

    /* renamed from: a */
    public List<ScanResult> f11639a;

    /* renamed from: b */
    public long f11640b;

    /* renamed from: c */
    public long f11641c;

    /* renamed from: e */
    public boolean f11643e;

    /* renamed from: d */
    public boolean f11642d = false;

    /* renamed from: f */
    public String f11644f = null;

    /* renamed from: g */
    public String f11645g = null;

    /* renamed from: a */
    public int m13783a() {
        List<ScanResult> list = this.f11639a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public boolean m13784a(C4776k c4776k) {
        List<ScanResult> list = this.f11639a;
        if (list == null || c4776k == null || c4776k.f11639a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), c4776k.f11639a.size());
        for (int i11 = 0; i11 < iMin; i11++) {
            if (this.f11639a.get(i11) != null) {
                String str = this.f11639a.get(i11).BSSID;
                int i12 = this.f11639a.get(i11).level;
                String str2 = c4776k.f11639a.get(i11).BSSID;
                int i13 = c4776k.f11639a.get(i11).level;
                if ((!TextUtils.isEmpty(str) && !str.equals(str2)) || i12 != i13) {
                    return false;
                }
            }
        }
        return true;
    }

    public C4776k(List<ScanResult> list, long j11) {
        this.f11641c = 0L;
        this.f11640b = j11;
        this.f11639a = list;
        this.f11641c = System.currentTimeMillis();
        try {
            m13782d();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* renamed from: d */
    private void m13782d() {
        /*
            r7 = this;
            int r0 = r7.m13783a()
            r1 = 1
            if (r0 >= r1) goto L8
            goto L60
        L8:
            java.util.List<android.net.wifi.ScanResult> r0 = r7.f11639a
            int r0 = r0.size()
            int r0 = r0 - r1
            r2 = 1
        L10:
            if (r0 < r1) goto L60
            if (r2 == 0) goto L60
            r2 = 0
            r3 = 0
        L16:
            if (r2 >= r0) goto L5c
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f11639a
            java.lang.Object r4 = r4.get(r2)
            if (r4 == 0) goto L59
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f11639a
            int r5 = r2 + 1
            java.lang.Object r4 = r4.get(r5)
            if (r4 == 0) goto L59
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f11639a
            java.lang.Object r4 = r4.get(r2)
            android.net.wifi.ScanResult r4 = (android.net.wifi.ScanResult) r4
            int r4 = r4.level
            java.util.List<android.net.wifi.ScanResult> r6 = r7.f11639a
            java.lang.Object r6 = r6.get(r5)
            android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
            int r6 = r6.level
            if (r4 >= r6) goto L59
            java.util.List<android.net.wifi.ScanResult> r3 = r7.f11639a
            java.lang.Object r3 = r3.get(r5)
            android.net.wifi.ScanResult r3 = (android.net.wifi.ScanResult) r3
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f11639a
            java.lang.Object r6 = r4.get(r2)
            android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
            r4.set(r5, r6)
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f11639a
            r4.set(r2, r3)
            r3 = 1
        L59:
            int r2 = r2 + 1
            goto L16
        L5c:
            int r0 = r0 + (-1)
            r2 = r3
            goto L10
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.p139f.C4776k.m13782d():void");
    }

    /* renamed from: a */
    public boolean m13785a(C4776k c4776k, float f11) {
        return C4720b.m13533a(c4776k, this, f11);
    }

    /* renamed from: b */
    public boolean m13786b() {
        if (System.currentTimeMillis() - this.f11641c > 0 && System.currentTimeMillis() - this.f11641c < 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public boolean m13787c() {
        if (System.currentTimeMillis() - this.f11640b > 0 && System.currentTimeMillis() - this.f11640b < 5000) {
            return true;
        }
        return false;
    }
}
