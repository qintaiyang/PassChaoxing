package com.umeng.message.proguard;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.UMConfigure;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31244t2 {
    /* renamed from: a */
    public static void m126823a(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context can't be null");
        }
        if (AbstractC31236s5.f120233a == null) {
            AbstractC31236s5.f120233a = (Application) context.getApplicationContext();
            try {
                Method declaredMethod = UMConfigure.class.getDeclaredMethod("setModuleTag", UMConfigure.BS_TYPE.class, String.class, String.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, UMConfigure.BS_TYPE.PUSH, C30777bt.f117964aN, AbstractC31235s4.f120230a);
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Utils"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            }
            C31063c8.m126694a(context);
        }
    }

    /* renamed from: a */
    public static void m126824a(ArrayList arrayList) {
        AbstractC31238s7.f120234a.getClass();
        C31118h8 c31118h8M126746b = C31118h8.m126746b();
        c31118h8M126746b.getClass();
        HashSet hashSet = new HashSet();
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                Class cls = (Class) obj;
                if (cls != null) {
                    hashSet.add(cls.getName());
                }
            }
        }
        c31118h8M126746b.f119943b = hashSet;
        synchronized (c31118h8M126746b) {
            C31240s9 c31240s9 = c31118h8M126746b.f119942a;
            c31240s9.getClass();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                C31240s9.m126819b(c31240s9.m126820a(C30761bd.f117881t), jSONArray.toString());
            } catch (Throwable unused) {
            }
        }
    }
}
