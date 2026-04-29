package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30737ag implements InterfaceC30733ac {

    /* renamed from: a */
    private Set<Integer> f117733a;

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: c */
    public long mo125118c() {
        return 0L;
    }

    public C30737ag(Set<Integer> set) {
        this.f117733a = null;
        this.f117733a = new HashSet(set);
    }

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: a */
    public boolean mo125116a() {
        try {
            int i11 = Calendar.getInstance().get(11);
            Set<Integer> set = this.f117733a;
            if (set != null && set.contains(Integer.valueOf(i11))) {
                return true;
            }
            String str = "";
            Iterator<Integer> it = this.f117733a.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "HourOn skipped. hour of day: " + i11 + "; config: " + str);
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: b */
    public boolean mo125117b() {
        return !mo125116a();
    }
}
