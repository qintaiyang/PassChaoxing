package com.huawei.hms.scankit.p319p;

import android.os.Bundle;
import com.huawei.hms.feature.DynamicModuleInitializer;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27800x3 extends AbstractC27773u3 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.x3$a */
    public class a extends LinkedHashMap<String, String> {
        public a() {
            C27800x3.this.m112143g();
            putAll(C27800x3.this.f104762b);
        }
    }

    /* renamed from: c */
    public void m112356c(Bundle bundle) {
        if (bundle == null || !m112142a()) {
            return;
        }
        try {
            if (bundle.containsKey("scanType") && (bundle.get("scanType") instanceof Integer)) {
                bundle.putString("scanType", AbstractC27773u3.m112133a(bundle.getInt("scanType")));
            }
            a aVar = new a();
            for (String str : bundle.keySet()) {
                aVar.put(str, String.valueOf(bundle.get(str)));
            }
            C27578a4.m111023b().m111027b("60002", aVar);
        } catch (RuntimeException unused) {
            C27718o4.m111792b("HaLog60002", "RuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b("HaLog60002", "Exception");
        }
    }

    public C27800x3() {
        super(null, DynamicModuleInitializer.getContext());
    }
}
