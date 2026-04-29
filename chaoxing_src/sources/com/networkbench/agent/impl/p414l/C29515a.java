package com.networkbench.agent.impl.p414l;

import android.content.Context;
import com.networkbench.agent.impl.crash.C29230j;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29703n;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.l.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29515a {

    /* renamed from: c */
    private C29230j f111321c;

    /* renamed from: d */
    private String f111322d;

    /* renamed from: e */
    private Context f111323e;

    /* renamed from: b */
    private static final InterfaceC29242e f111320b = C29243f.m117462a();

    /* renamed from: a */
    public static int f111319a = 5242880;

    /* renamed from: a */
    public void m118665a(String str, long j11) {
        m118666a(str, String.valueOf(j11));
    }

    /* renamed from: b */
    public void m118668b(long j11) {
        this.f111321c.mo117376a(String.valueOf(j11));
    }

    /* renamed from: c */
    private long m118660c() {
        f111320b.mo117454a("sp file path:" + m118661d());
        File file = new File(m118661d());
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    /* renamed from: d */
    private String m118661d() {
        return "/data/data/" + this.f111323e.getPackageName() + "/shared_prefs/" + this.f111322d + ".xml";
    }

    /* renamed from: a */
    public void m118666a(String str, String str2) {
        long jM118660c = m118660c();
        InterfaceC29242e interfaceC29242e = f111320b;
        interfaceC29242e.mo117454a("current sp size " + jM118660c);
        if (jM118660c == -1) {
            this.f111321c.m117385b(str2, str);
            return;
        }
        if (C29703n.m119809b(str).length() >= f111319a) {
            interfaceC29242e.mo117454a("single store Info over max_sp_size, storeInfo length is " + str.length() + ", and max_sp_size is " + f111319a);
            return;
        }
        while (r3.length() + jM118660c > f111319a) {
            String strMo117382e = this.f111321c.mo117382e();
            if (strMo117382e == null) {
                return;
            }
            jM118660c -= this.f111321c.m117388e(strMo117382e).length();
            this.f111321c.mo117376a(C29703n.m119810c(strMo117382e));
        }
        this.f111321c.m117385b(str2, str);
    }

    /* renamed from: b */
    public void m118667b() {
        this.f111321c.mo117381d();
    }

    public C29515a(Context context, String str) {
        this.f111321c = new C29230j(context, str);
        this.f111323e = context;
        this.f111322d = str;
    }

    /* renamed from: a */
    public Map<String, ?> m118663a() {
        return this.f111321c.mo117378b();
    }

    /* renamed from: a */
    public String m118662a(long j11) {
        return this.f111321c.m117387d(j11 + "");
    }

    /* renamed from: a */
    public void m118664a(String str) {
        this.f111321c.mo117376a(str);
    }
}
