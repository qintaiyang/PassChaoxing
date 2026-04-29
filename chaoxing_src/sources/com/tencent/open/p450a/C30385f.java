package com.tencent.open.p450a;

import android.os.Build;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.C30419g;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30422j;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30385f {

    /* renamed from: a */
    private static C30385f f115659a;

    /* renamed from: b */
    private C30422j f115660b;

    /* renamed from: c */
    private InterfaceC30380a f115661c;

    /* renamed from: a */
    public static C30385f m123036a() {
        if (f115659a == null) {
            synchronized (C30385f.class) {
                try {
                    if (f115659a == null) {
                        f115659a = new C30385f();
                    }
                } finally {
                }
            }
        }
        f115659a.m123038c();
        return f115659a;
    }

    /* renamed from: b */
    private void m123037b() {
        String str = "AndroidSDK_" + Build.VERSION.SDK + "_" + C30419g.m123206a().m123210b(C30420h.m123213a()) + "_" + Build.VERSION.RELEASE;
        try {
            this.f115661c = new C30384e(str);
        } catch (NoClassDefFoundError e11) {
            SLog.m123117e("openSDK_LOG.OpenHttpService", "initClient okHttp catch error", e11);
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.OpenHttpService", "initClient okHttp catch throwable", th2);
        }
        if (this.f115661c == null) {
            this.f115661c = new C30381b(str);
        }
    }

    /* renamed from: c */
    private void m123038c() {
        C30422j c30422j = this.f115660b;
        if (c30422j == null) {
            return;
        }
        int iM123233a = c30422j.m123233a("Common_HttpConnectionTimeout");
        if (iM123233a == 0) {
            iM123233a = 15000;
        }
        int iM123233a2 = this.f115660b.m123233a("Common_SocketConnectionTimeout");
        if (iM123233a2 == 0) {
            iM123233a2 = 30000;
        }
        m123042a(iM123233a, iM123233a2);
    }

    public C30385f() {
        m123037b();
    }

    /* renamed from: a */
    public void m123043a(C30422j c30422j) {
        this.f115660b = c30422j;
        m123038c();
    }

    /* renamed from: b */
    public InterfaceC30386g m123044b(String str, Map<String, String> map) throws IOException {
        SLog.m123118i("openSDK_LOG.OpenHttpService", "post data");
        return this.f115661c.mo123021a(str, map);
    }

    /* renamed from: a */
    public void m123042a(long j11, long j12) {
        InterfaceC30380a interfaceC30380a = this.f115661c;
        if (interfaceC30380a != null) {
            interfaceC30380a.mo123023a(j11, j12);
        }
    }

    /* renamed from: a */
    public InterfaceC30386g m123040a(String str, Map<String, String> map) throws IOException {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb2 = new StringBuilder("");
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                if (str3 != null) {
                    sb2.append(URLEncoder.encode(str2, "UTF-8"));
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(str3, "UTF-8"));
                    sb2.append("&");
                }
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return m123039a(str, sb2.toString());
        }
        return m123039a(str, "");
    }

    /* renamed from: a */
    public InterfaceC30386g m123039a(String str, String str2) throws IOException {
        SLog.m123118i("openSDK_LOG.OpenHttpService", "get.");
        return this.f115661c.mo123020a(str, str2);
    }

    /* renamed from: a */
    public InterfaceC30386g m123041a(String str, Map<String, String> map, Map<String, byte[]> map2) throws IOException {
        if (map2 != null && map2.size() != 0) {
            return this.f115661c.mo123022a(str, map, map2);
        }
        return m123044b(str, map);
    }
}
