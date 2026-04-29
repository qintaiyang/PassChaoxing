package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.model.C31716a;
import com.vivo.push.util.C31791j;
import com.vivo.push.util.C31802u;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.cache.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31652e extends AbstractC31650c<C31716a> {
    @Override // com.vivo.push.cache.AbstractC31650c
    /* renamed from: a */
    public final List<C31716a> mo127738a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.trim().split("@#")) {
            String strTrim = str2.trim();
            String[] strArrSplit = strTrim.trim().split(",");
            if (strArrSplit.length >= 2) {
                try {
                    String str3 = strArrSplit[0];
                    arrayList.add(new C31716a(str3, strTrim.substring(str3.length() + 1)));
                } catch (Exception e11) {
                    C31802u.m128151d("PushConfigSettings", "str2Clients E: ".concat(String.valueOf(e11)));
                }
            }
        }
        return arrayList;
    }

    @Override // com.vivo.push.cache.AbstractC31650c
    /* renamed from: b */
    public final String mo127740b(String str) throws Exception {
        return new String(C31791j.m128102a(C31791j.m128101a(m127749e()), C31791j.m128101a(m127750f()), Base64.decode(str, 2)), "utf-8");
    }

    /* renamed from: c */
    public final String m127751c(String str) {
        synchronized (AbstractC31650c.f121377a) {
            try {
                for (T t11 : this.f121378b) {
                    if (!TextUtils.isEmpty(t11.m127899a()) && t11.m127899a().equals(str)) {
                        return t11.m127900b();
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C31652e(Context context) {
        super(context);
    }

    @Override // com.vivo.push.cache.AbstractC31650c
    /* renamed from: a */
    public final String mo127737a() {
        return "com.vivo.pushservice.other";
    }
}
