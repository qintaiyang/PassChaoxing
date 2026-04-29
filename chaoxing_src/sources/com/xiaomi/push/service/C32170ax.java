package com.xiaomi.push.service;

import android.content.SharedPreferences;
import android.util.Base64;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.AbstractC31931ci;
import com.xiaomi.push.C31874af;
import com.xiaomi.push.C31895b;
import com.xiaomi.push.C31922c;
import com.xiaomi.push.C31964do;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.C32028fy;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.C32217w;
import com.xiaomi.push.InterfaceC31888at;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ax */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32170ax {

    /* renamed from: a */
    private static C32170ax f124076a = new C32170ax();

    /* renamed from: a */
    private static String f124077a;

    /* renamed from: a */
    private C31874af.b f124078a;

    /* renamed from: a */
    private C31964do.a f124079a;

    /* renamed from: a */
    private List<a> f124080a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ax$a */
    public static abstract class a {
        /* renamed from: a */
        public void mo130866a(C31964do.a aVar) {
        }

        /* renamed from: a */
        public void mo129547a(C31965dp.b bVar) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m130905d() throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        Exception e11;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(C32106r.m130596a().openFileInput("XMCloudCfg"));
                try {
                    this.f124079a = C31964do.a.m129194b(C31895b.m128729a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Exception e12) {
                    e11 = e12;
                    AbstractC31818b.m128227a("load config failure: " + e11.getMessage());
                    C32217w.m131249a((Closeable) bufferedInputStream);
                    if (this.f124079a != null) {
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                C32217w.m131249a((Closeable) bufferedInputStream);
                throw th2;
            }
        } catch (Exception e13) {
            bufferedInputStream = null;
            e11 = e13;
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th2 = th4;
            C32217w.m131249a((Closeable) bufferedInputStream);
            throw th2;
        }
        C32217w.m131249a((Closeable) bufferedInputStream);
        if (this.f124079a != null) {
            this.f124079a = new C31964do.a();
        }
    }

    /* renamed from: b */
    private void m130903b() throws Throwable {
        if (this.f124079a == null) {
            m130905d();
        }
    }

    /* renamed from: c */
    private void m130904c() {
        if (this.f124078a != null) {
            return;
        }
        C31874af.b bVar = new C31874af.b() { // from class: com.xiaomi.push.service.ax.1

            /* renamed from: a */
            boolean f124082a = false;

            @Override // com.xiaomi.push.C31874af.b
            /* renamed from: c */
            public void mo128606c() {
                a[] aVarArr;
                C32170ax.this.f124078a = null;
                if (this.f124082a) {
                    synchronized (C32170ax.this) {
                        aVarArr = (a[]) C32170ax.this.f124080a.toArray(new a[C32170ax.this.f124080a.size()]);
                    }
                    for (a aVar : aVarArr) {
                        aVar.mo130866a(C32170ax.this.f124079a);
                    }
                }
            }

            @Override // com.xiaomi.push.C31874af.b
            /* renamed from: b */
            public void mo128605b() {
                try {
                    C31964do.a aVarM129193a = C31964do.a.m129193a(Base64.decode(AbstractC31931ci.m128988a(C32106r.m130596a(), "https://resolver.msg.xiaomi.net/psc/?t=a", (List<InterfaceC31888at>) null), 10));
                    if (aVarM129193a != null) {
                        C32170ax.this.f124079a = aVarM129193a;
                        this.f124082a = true;
                        C32170ax.this.m130906e();
                    }
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("fetch config failure: " + e11.getMessage());
                }
            }
        };
        this.f124078a = bVar;
        C32028fy.m129786a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m130906e() throws IOException {
        try {
            if (this.f124079a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(C32106r.m130596a().openFileOutput("XMCloudCfg", 0));
                C31922c c31922cM128871a = C31922c.m128871a(bufferedOutputStream);
                this.f124079a.mo129201a(c31922cM128871a);
                c31922cM128871a.m128883a();
                bufferedOutputStream.close();
            }
        } catch (Exception e11) {
            AbstractC31818b.m128227a("save config failure: " + e11.getMessage());
        }
    }

    private C32170ax() {
    }

    /* renamed from: a */
    public static C32170ax m130899a() {
        return f124076a;
    }

    /* renamed from: a */
    public synchronized void m130911a(a aVar) {
        this.f124080a.add(aVar);
    }

    /* renamed from: a */
    public synchronized void m130909a() {
        this.f124080a.clear();
    }

    /* renamed from: a */
    public int m130907a() throws Throwable {
        m130903b();
        C31964do.a aVar = this.f124079a;
        if (aVar != null) {
            return aVar.m129207c();
        }
        return 0;
    }

    /* renamed from: a */
    public C31964do.a m130908a() throws Throwable {
        m130903b();
        return this.f124079a;
    }

    /* renamed from: a */
    public void m130910a(C31965dp.b bVar) {
        a[] aVarArr;
        if (bVar.m129264d() && bVar.m129263d() > m130907a()) {
            m130904c();
        }
        synchronized (this) {
            List<a> list = this.f124080a;
            aVarArr = (a[]) list.toArray(new a[list.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.mo129547a(bVar);
        }
    }

    /* renamed from: a */
    public static synchronized String m130900a() {
        try {
            if (f124077a == null) {
                SharedPreferences sharedPreferences = C32106r.m130596a().getSharedPreferences("XMPushServiceConfig", 0);
                String string = sharedPreferences.getString("DeviceUUID", null);
                f124077a = string;
                if (string == null) {
                    String strM130516a = C32084i.m130516a(C32106r.m130596a(), false);
                    f124077a = strM130516a;
                    if (strM130516a != null) {
                        sharedPreferences.edit().putString("DeviceUUID", f124077a).commit();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f124077a;
    }
}
