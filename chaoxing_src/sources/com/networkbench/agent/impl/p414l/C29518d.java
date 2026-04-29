package com.networkbench.agent.impl.p414l;

import android.content.Context;
import com.networkbench.agent.impl.crash.C29230j;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29703n;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.l.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29518d {

    /* renamed from: a */
    public static int f111327a = 5242880;

    /* renamed from: b */
    private C29230j f111328b;

    /* renamed from: c */
    private Context f111329c;

    /* renamed from: a */
    public void m118679a(String str, long j11) {
        try {
            if (m118674c() == -1) {
                this.f111328b.m117385b(j11 + "", str);
                return;
            }
            if (str.length() >= f111327a) {
                C29245h.m117490q("single store Info over max_sp_size, storeInfo length is " + str.length() + ", and max_sp_size is " + f111327a);
                return;
            }
            if (m118674c() + C29703n.m119809b(str).length() > f111327a) {
                long length = 0;
                while (length < str.length()) {
                    if (this.f111328b.mo117382e() == null) {
                        return;
                    }
                    length += this.f111328b.m117388e(r3).length();
                    C29230j c29230j = this.f111328b;
                    c29230j.mo117376a(C29703n.m119810c(c29230j.mo117382e()));
                }
            }
            this.f111328b.m117385b(j11 + "", str);
            C29429a.m118448a().m118451a(C29429a.f111162c, 1, true);
        } catch (Throwable unused) {
            C29429a.m118448a().m118451a(C29429a.f111162c, 0, true);
        }
    }

    /* renamed from: c */
    private long m118674c() {
        C29245h.m117490q("sp file path:" + m118675d());
        File file = new File(m118675d());
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    /* renamed from: d */
    private String m118675d() {
        return "/data/data/" + this.f111329c.getPackageName() + "/shared_prefs/" + this.f111328b.m117389f() + ".xml";
    }

    /* renamed from: b */
    public void m118680b() {
        this.f111328b.mo117381d();
    }

    public C29518d(Context context, String str) {
        this.f111328b = new C29230j(context, str);
        this.f111329c = context;
        if (C29682ag.m119624b(context)) {
            this.f111328b.m117386c(str);
            return;
        }
        this.f111328b.m117386c(str + "_" + ConfigurationName.processName);
    }

    /* renamed from: a */
    public Map<String, ?> m118677a() {
        return this.f111328b.mo117378b();
    }

    /* renamed from: a */
    public String m118676a(long j11) {
        return this.f111328b.m117387d(j11 + "");
    }

    /* renamed from: a */
    public void m118678a(String str) {
        this.f111328b.mo117376a(str);
    }
}
