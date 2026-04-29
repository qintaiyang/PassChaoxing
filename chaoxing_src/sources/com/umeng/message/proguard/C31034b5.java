package com.umeng.message.proguard;

import android.app.Application;
import android.content.res.Resources;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.b5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31034b5 {

    /* renamed from: f */
    public static final C31034b5 f119786f = new C31034b5();

    /* renamed from: a */
    public String f119787a;

    /* renamed from: b */
    public Class f119788b;

    /* renamed from: c */
    public Class f119789c;

    /* renamed from: d */
    public Class f119790d;

    /* renamed from: e */
    public Class f119791e;

    /* renamed from: a */
    public static int m126667a(String str) {
        C31034b5 c31034b5 = f119786f;
        if (c31034b5.f119789c == null) {
            try {
                c31034b5.f119789c = Class.forName(c31034b5.m126671a() + ".R$drawable");
            } catch (ClassNotFoundException e11) {
                UPLog.m126629w("R2", UPLog.getStackTrace(e11));
                UMLog.m125946aq(AbstractC31212q3.f120169b, 0, "\\|");
            }
        }
        return c31034b5.m126670a(c31034b5.f119789c, str);
    }

    /* renamed from: b */
    public static int m126668b(String str) {
        C31034b5 c31034b5 = f119786f;
        if (c31034b5.f119788b == null) {
            try {
                c31034b5.f119788b = Class.forName(c31034b5.m126671a() + ".R$id");
            } catch (ClassNotFoundException e11) {
                UPLog.m126629w("R2", UPLog.getStackTrace(e11));
            }
        }
        return c31034b5.m126670a(c31034b5.f119788b, str);
    }

    /* renamed from: c */
    public static int m126669c(String str) {
        C31034b5 c31034b5 = f119786f;
        if (c31034b5.f119791e == null) {
            try {
                c31034b5.f119791e = Class.forName(c31034b5.m126671a() + ".R$raw");
            } catch (ClassNotFoundException e11) {
                UPLog.m126629w("R2", UPLog.getStackTrace(e11));
            }
        }
        return c31034b5.m126670a(c31034b5.f119791e, str);
    }

    /* renamed from: a */
    public final String m126671a() {
        if (!TextUtils.isEmpty(this.f119787a)) {
            return this.f119787a;
        }
        Application applicationM126914a = AbstractC31313z5.m126914a();
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126875a("res_pkg"), "");
        if (TextUtils.isEmpty(strM126871a)) {
            strM126871a = applicationM126914a.getPackageName();
        }
        this.f119787a = strM126871a;
        UPLog.m126627i("R2", "resPackage:", strM126871a);
        return this.f119787a;
    }

    /* renamed from: a */
    public final int m126670a(Class cls, String str) {
        if (cls != null) {
            return cls.getField(str).getInt(str);
        }
        UPLog.m126626e("R2", "getRes(null,", str, ")");
        throw new Resources.NotFoundException(m126671a() + ".R$* field=" + str + " not exist.");
    }
}
