package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p186f.C5125f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5113b {

    /* renamed from: a */
    public Context f14488a;

    /* renamed from: b */
    public C5106b f14489b;

    /* renamed from: a */
    public void m15904a() {
        try {
            String strM15838r = this.f14489b.m15838r();
            String propertyByType = EngineImpl.getInstance(this.f14488a).getPropertyByType("arid");
            TextUtils.isEmpty("");
            if (TextUtils.isEmpty(propertyByType)) {
                propertyByType = "";
            }
            if (TextUtils.isEmpty(strM15838r)) {
                String strM15340a = C5048e.m15340a("" + propertyByType);
                if (!TextUtils.isEmpty(strM15340a)) {
                    this.f14489b.m15793c(strM15340a);
                }
            } else {
                String strM15340a2 = C5048e.m15340a("" + propertyByType);
                if (!TextUtils.equals(strM15838r, strM15340a2)) {
                    this.f14489b.m15793c(strM15340a2);
                    C5119h.m15921a(this.f14488a).m15925a(3, true);
                }
            }
            this.f14489b.m15794c(true);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    public C5113b(Context context) {
        this.f14488a = context;
        this.f14489b = new C5106b(this.f14488a);
    }
}
