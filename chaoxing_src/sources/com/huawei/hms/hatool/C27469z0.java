package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27469z0 {

    /* renamed from: a */
    private String f103368a;

    /* renamed from: b */
    public C27437l1 f103369b;

    /* renamed from: b */
    private C27455s0 m110521b(int i11) {
        if (i11 == 0) {
            return this.f103369b.m110313c();
        }
        if (i11 == 1) {
            return this.f103369b.m110311b();
        }
        if (i11 == 2) {
            return this.f103369b.m110314d();
        }
        if (i11 != 3) {
            return null;
        }
        return this.f103369b.m110308a();
    }

    /* renamed from: c */
    private boolean m110522c(int i11) {
        String str;
        if (i11 != 2) {
            C27455s0 c27455s0M110521b = m110521b(i11);
            if (c27455s0M110521b != null && !TextUtils.isEmpty(c27455s0M110521b.m110444h())) {
                return true;
            }
            str = "verifyURL(): URL check failed. type: " + i11;
        } else {
            if ("_default_config_tag".equals(this.f103368a)) {
                return true;
            }
            str = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        C27460v.m110478e("hmsSdk", str);
        return false;
    }

    /* renamed from: a */
    public void m110523a(int i11) {
        C27460v.m110476d("hmsSdk", "onReport. TAG: " + this.f103368a + ", TYPE: " + i11);
        C27421g0.m110196a().m110200a(this.f103368a, i11);
    }

    /* renamed from: a */
    public void m110524a(int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        C27460v.m110476d("hmsSdk", "onEvent. TAG: " + this.f103368a + ", TYPE: " + i11 + ", eventId : " + str);
        if (C27416e1.m110186a(str) || !m110522c(i11)) {
            C27460v.m110478e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f103368a + ", TYPE: " + i11);
            return;
        }
        if (!C27416e1.m110189a(linkedHashMap)) {
            C27460v.m110478e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f103368a + ", TYPE: " + i11);
            linkedHashMap = null;
        }
        C27421g0.m110196a().m110201a(this.f103368a, i11, str, linkedHashMap);
    }

    /* renamed from: b */
    public void m110527b(int i11, String str, LinkedHashMap<String, String> linkedHashMap) {
        C27460v.m110476d("hmsSdk", "onStreamEvent. TAG: " + this.f103368a + ", TYPE: " + i11 + ", eventId : " + str);
        if (C27416e1.m110186a(str) || !m110522c(i11)) {
            C27460v.m110478e("hmsSdk", "onStreamEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f103368a + ", TYPE: " + i11);
            return;
        }
        if (!C27416e1.m110189a(linkedHashMap)) {
            C27460v.m110478e("hmsSdk", "onStreamEvent() parameter mapValue will be cleared.TAG: " + this.f103368a + ", TYPE: " + i11);
            linkedHashMap = null;
        }
        C27421g0.m110196a().m110203b(this.f103368a, i11, str, linkedHashMap);
    }

    public C27469z0(String str) {
        this.f103368a = str;
        this.f103369b = new C27437l1(str);
        C27454s.m110415c().m110419a(this.f103368a, this.f103369b);
    }

    /* renamed from: a */
    public void m110525a(Context context, String str, String str2) {
        C27460v.m110476d("hmsSdk", "onEvent(context). TAG: " + this.f103368a + ", eventId : " + str);
        if (context == null) {
            C27460v.m110478e("hmsSdk", "context is null in onevent ");
            return;
        }
        if (C27416e1.m110186a(str) || !m110522c(0)) {
            C27460v.m110478e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f103368a);
            return;
        }
        if (!C27416e1.m110187a("value", str2, 65536)) {
            C27460v.m110478e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f103368a);
            str2 = "";
        }
        C27421g0.m110196a().m110202a(this.f103368a, context, str, str2);
    }

    /* renamed from: b */
    public void m110528b(C27455s0 c27455s0) {
        C27460v.m110474c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f103368a);
        if (c27455s0 != null) {
            this.f103369b.m110312b(c27455s0);
        } else {
            this.f103369b.m110312b(null);
            C27460v.m110478e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    /* renamed from: a */
    public void m110526a(C27455s0 c27455s0) {
        C27460v.m110474c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f103368a);
        if (c27455s0 != null) {
            this.f103369b.m110310a(c27455s0);
        } else {
            C27460v.m110478e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.f103369b.m110310a((C27455s0) null);
        }
    }
}
