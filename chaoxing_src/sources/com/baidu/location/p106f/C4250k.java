package com.baidu.location.p106f;

import android.net.wifi.ScanResult;
import android.text.TextUtils;
import com.baidu.location.p106f.p107a.C4194b;
import java.util.List;

/* renamed from: com.baidu.location.f.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4250k {

    /* renamed from: a */
    public List<ScanResult> f9912a;

    /* renamed from: b */
    public long f9913b;

    /* renamed from: c */
    public long f9914c;

    /* renamed from: e */
    public boolean f9916e;

    /* renamed from: d */
    public boolean f9915d = false;

    /* renamed from: f */
    public String f9917f = null;

    /* renamed from: g */
    public String f9918g = null;

    /* renamed from: a */
    public int m10502a() {
        List<ScanResult> list = this.f9912a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public boolean m10503a(C4250k c4250k) {
        List<ScanResult> list = this.f9912a;
        if (list == null || c4250k == null || c4250k.f9912a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), c4250k.f9912a.size());
        for (int i9 = 0; i9 < iMin; i9++) {
            if (this.f9912a.get(i9) != null) {
                String str = this.f9912a.get(i9).BSSID;
                int i10 = this.f9912a.get(i9).level;
                String str2 = c4250k.f9912a.get(i9).BSSID;
                int i11 = c4250k.f9912a.get(i9).level;
                if ((!TextUtils.isEmpty(str) && !str.equals(str2)) || i10 != i11) {
                    return false;
                }
            }
        }
        return true;
    }

    public C4250k(List<ScanResult> list, long j9) {
        this.f9914c = 0L;
        this.f9913b = j9;
        this.f9912a = list;
        this.f9914c = System.currentTimeMillis();
        try {
            m10501d();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* renamed from: d */
    private void m10501d() {
        /*
            r7 = this;
            int r0 = r7.m10502a()
            r1 = 1
            if (r0 >= r1) goto L8
            goto L60
        L8:
            java.util.List<android.net.wifi.ScanResult> r0 = r7.f9912a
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
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f9912a
            java.lang.Object r4 = r4.get(r2)
            if (r4 == 0) goto L59
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f9912a
            int r5 = r2 + 1
            java.lang.Object r4 = r4.get(r5)
            if (r4 == 0) goto L59
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f9912a
            java.lang.Object r4 = r4.get(r2)
            android.net.wifi.ScanResult r4 = (android.net.wifi.ScanResult) r4
            int r4 = r4.level
            java.util.List<android.net.wifi.ScanResult> r6 = r7.f9912a
            java.lang.Object r6 = r6.get(r5)
            android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
            int r6 = r6.level
            if (r4 >= r6) goto L59
            java.util.List<android.net.wifi.ScanResult> r3 = r7.f9912a
            java.lang.Object r3 = r3.get(r5)
            android.net.wifi.ScanResult r3 = (android.net.wifi.ScanResult) r3
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f9912a
            java.lang.Object r6 = r4.get(r2)
            android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
            r4.set(r5, r6)
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f9912a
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
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.p106f.C4250k.m10501d():void");
    }

    /* renamed from: a */
    public boolean m10504a(C4250k c4250k, float f10) {
        return C4194b.m10252a(c4250k, this, f10);
    }

    /* renamed from: b */
    public boolean m10505b() {
        if (System.currentTimeMillis() - this.f9914c > 0 && System.currentTimeMillis() - this.f9914c < 5000) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public boolean m10506c() {
        if (System.currentTimeMillis() - this.f9913b > 0 && System.currentTimeMillis() - this.f9913b < 5000) {
            return true;
        }
        return false;
    }
}
