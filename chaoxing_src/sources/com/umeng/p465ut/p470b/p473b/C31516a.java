package com.umeng.p465ut.p470b.p473b;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.p465ut.p466a.C31496a;
import com.umeng.p465ut.p466a.p468b.RunnableC31505g;
import com.umeng.p465ut.p466a.p469c.C31506a;
import com.umeng.p465ut.p466a.p469c.C31510e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.b.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31516a {

    /* renamed from: a */
    private static final C31516a f120956a = new C31516a();

    /* renamed from: c */
    private static long f120957c = 3000;

    /* renamed from: c */
    private String f120958c = "";

    public synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.f120958c)) {
            return this.f120958c;
        }
        try {
            String value = C31519d.m127289a(context).getValue();
            if (TextUtils.isEmpty(value)) {
                return "ffffffffffffffffffffffff";
            }
            this.f120958c = value;
            m127284d();
            return this.f120958c;
        } catch (Throwable th2) {
            C31510e.m127264a("AppUtdid", th2, new Object[0]);
            return "ffffffffffffffffffffffff";
        }
    }

    /* renamed from: i */
    public synchronized String m127285i() {
        return this.f120958c;
    }

    /* renamed from: a */
    public static C31516a m127282a() {
        return f120956a;
    }

    /* renamed from: b */
    public static long m127283b() {
        return f120957c;
    }

    private C31516a() {
    }

    /* renamed from: d */
    private void m127284d() {
        C31510e.m127269c();
        if (!TextUtils.isEmpty(this.f120958c)) {
            try {
                Context contextM127238a = C31496a.m127236a().m127238a();
                if (!C31506a.m127251a(contextM127238a)) {
                    return;
                }
                new Thread(new RunnableC31505g(contextM127238a)).start();
            } catch (Throwable th2) {
                C31510e.m127265a("", th2);
            }
        }
    }
}
