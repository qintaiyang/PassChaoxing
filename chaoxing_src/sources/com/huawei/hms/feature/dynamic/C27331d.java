package com.huawei.hms.feature.dynamic;

import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27331d {

    /* renamed from: b */
    public static final String f103010b = "d";

    /* renamed from: c */
    public static final C27331d f103011c = new C27331d();

    /* renamed from: a */
    public Set<String> f103012a;

    /* renamed from: a */
    public static C27331d m109834a() {
        return f103011c;
    }

    /* renamed from: a */
    public void m109835a(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("installed_module_name");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            Logger.m109759w(f103010b, "Get installed module name failed.");
            this.f103012a = new HashSet();
            return;
        }
        Logger.m109755i(f103010b, "Installed module name:" + stringArrayList);
        this.f103012a = new HashSet(stringArrayList);
    }
}
