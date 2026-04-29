package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p153f.C4599f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4587b {

    /* renamed from: a */
    public Context f12761a;

    /* renamed from: b */
    public C4580b f12762b;

    /* renamed from: a */
    public void m12623a() {
        try {
            String strM12557r = this.f12762b.m12557r();
            String propertyByType = EngineImpl.getInstance(this.f12761a).getPropertyByType("arid");
            TextUtils.isEmpty("");
            if (TextUtils.isEmpty(propertyByType)) {
                propertyByType = "";
            }
            if (TextUtils.isEmpty(strM12557r)) {
                String strM12059a = C4522e.m12059a("" + propertyByType);
                if (!TextUtils.isEmpty(strM12059a)) {
                    this.f12762b.m12512c(strM12059a);
                }
            } else {
                String strM12059a2 = C4522e.m12059a("" + propertyByType);
                if (!TextUtils.equals(strM12557r, strM12059a2)) {
                    this.f12762b.m12512c(strM12059a2);
                    C4593h.m12640a(this.f12761a).m12644a(3, true);
                }
            }
            this.f12762b.m12513c(true);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    public C4587b(Context context) {
        this.f12761a = context;
        this.f12762b = new C4580b(this.f12761a);
    }
}
