package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27458u {

    /* renamed from: a */
    private List<C27407b1> f103353a;

    /* renamed from: b */
    private String f103354b;

    /* renamed from: c */
    private String f103355c;

    /* renamed from: d */
    private String f103356d;

    /* renamed from: a */
    public void m110461a() {
        if (!"_default_config_tag".equals(this.f103355c)) {
            m110460a(this.f103353a, this.f103355c, this.f103354b);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C27407b1 c27407b1 : this.f103353a) {
            String strM110138c = c27407b1.m110138c();
            if (TextUtils.isEmpty(strM110138c) || "oper".equals(strM110138c)) {
                arrayList4.add(c27407b1);
            } else if ("maint".equals(strM110138c)) {
                arrayList.add(c27407b1);
            } else if ("preins".equals(strM110138c)) {
                arrayList2.add(c27407b1);
            } else if ("diffprivacy".equals(strM110138c)) {
                arrayList3.add(c27407b1);
            }
        }
        m110460a(arrayList4, "oper", "_default_config_tag");
        m110460a(arrayList, "maint", "_default_config_tag");
        m110460a(arrayList2, "preins", "_default_config_tag");
        m110460a(arrayList3, "diffprivacy", "_default_config_tag");
    }

    /* renamed from: a */
    private void m110460a(List<C27407b1> list, String str, String str2) {
        String str3;
        String str4;
        if (list.isEmpty()) {
            return;
        }
        int size = (list.size() / 500) + 1;
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 * 500;
            List<C27407b1> listSubList = list.subList(i12, Math.min(list.size(), i12 + 500));
            String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM110109b = AbstractC27404a1.m110109b(str2, str) * 86400000;
            ArrayList arrayList = new ArrayList();
            for (C27407b1 c27407b1 : listSubList) {
                if (!C27409c0.m110149a(c27407b1.m110136b(), jCurrentTimeMillis, jM110109b)) {
                    arrayList.add(c27407b1);
                }
            }
            if (arrayList.size() > 0) {
                str3 = str;
                str4 = str2;
                new C27436l0(str4, str3, this.f103356d, arrayList, strReplace).m110307a();
            } else {
                str3 = str;
                str4 = str2;
                C27460v.m110478e("hmsSdk", "No data to report handler");
            }
            i11++;
            str2 = str4;
            str = str3;
        }
    }

    public C27458u(List<C27407b1> list, String str, String str2, String str3) {
        this.f103353a = list;
        this.f103354b = str;
        this.f103355c = str2;
        this.f103356d = str3;
    }
}
