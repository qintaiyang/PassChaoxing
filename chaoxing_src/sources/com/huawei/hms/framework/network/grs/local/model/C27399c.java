package com.huawei.hms.framework.network.grs.local.model;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.local.model.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27399c {

    /* renamed from: a */
    private String f103170a;

    /* renamed from: b */
    private final Map<String, C27400d> f103171b = new ConcurrentHashMap(16);

    /* renamed from: c */
    private List<C27398b> f103172c = new ArrayList(16);

    /* renamed from: a */
    public C27400d m110090a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.f103171b.get(str);
        }
        Logger.m109882w("Service", "In servings.getServing(String groupId), the groupId is Empty or null");
        return null;
    }

    /* renamed from: b */
    public String m110094b() {
        return this.f103170a;
    }

    /* renamed from: a */
    public List<C27398b> m110091a() {
        return this.f103172c;
    }

    /* renamed from: b */
    public void m110095b(String str) {
    }

    /* renamed from: c */
    public void m110096c(String str) {
        this.f103170a = str;
    }

    /* renamed from: a */
    public void m110092a(String str, C27400d c27400d) {
        if (TextUtils.isEmpty(str) || c27400d == null) {
            return;
        }
        this.f103171b.put(str, c27400d);
    }

    /* renamed from: a */
    public void m110093a(List<C27398b> list) {
        this.f103172c = list;
    }
}
