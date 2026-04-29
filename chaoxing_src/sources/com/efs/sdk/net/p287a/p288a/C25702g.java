package com.efs.sdk.net.p287a.p288a;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.net.p287a.C25695a;
import com.efs.sdk.net.p287a.C25706c;
import com.efs.sdk.net.p287a.p288a.InterfaceC25701f;
import com.huawei.hms.utils.FileUtil;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.Nullable;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25702g implements InterfaceC25701f {

    /* renamed from: a */
    private static AtomicInteger f98306a = new AtomicInteger(0);

    /* renamed from: c */
    private static C25702g f98307c;

    /* renamed from: b */
    private C25697b f98308b = new C25697b();

    @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f
    /* renamed from: a */
    public final void mo105106a(InterfaceC25701f.b bVar) {
        String str;
        Log.m104351d("NetTrace-Interceptor", "request will be sent");
        C25697b c25697b = this.f98308b;
        try {
            String strMo105076a = bVar.mo105076a();
            c25697b.f98297a.put(bVar.mo105076a(), Long.valueOf(System.currentTimeMillis()));
            Log.m104359i("NetTrace-Interceptor", "save request");
            C25706c c25706cM105093a = C25695a.m105091a().m105093a(strMo105076a);
            String strMo105078b = bVar.mo105078b();
            if (!TextUtils.isEmpty(strMo105078b)) {
                c25706cM105093a.f98320d = strMo105078b;
            }
            c25706cM105093a.f98321e = bVar.mo105080c();
            HashMap map = new HashMap();
            int iMo105082e = bVar.mo105082e();
            for (int i11 = 0; i11 < iMo105082e; i11++) {
                map.put(bVar.mo105077a(i11), bVar.mo105079b(i11));
            }
            if (NetManager.getNetConfigManager().getNetRequestHeaderCollectState()) {
                c25706cM105093a.f98322f = map;
            }
            c25706cM105093a.f98323g = C25697b.m105097a(bVar);
            if (NetManager.getNetConfigManager().getNetRequestBodyCollectState()) {
                String str2 = c25706cM105093a.f98321e;
                if ((str2 == null || !str2.equalsIgnoreCase(C40592d.f148095f)) && (str = c25706cM105093a.f98321e) != null && str.equalsIgnoreCase("post") && c25706cM105093a.f98323g < FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                    if (map.containsKey("Content-Type") || map.containsKey("content-type")) {
                        String str3 = (String) map.get("Content-Type");
                        if (TextUtils.isEmpty(str3)) {
                            str3 = (String) map.get("content-type");
                        }
                        if (str3 != null) {
                            if (str3.contains("application/json") || str3.contains("application/x-www-form-urlencoded")) {
                                c25706cM105093a.f98324h = new String(bVar.mo105081d());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static C25702g m105108b() {
        if (f98307c == null) {
            f98307c = new C25702g();
        }
        return f98307c;
    }

    private C25702g() {
    }

    @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f
    /* renamed from: a */
    public final void mo105107a(InterfaceC25701f.d dVar) {
        Log.m104351d("NetTrace-Interceptor", "response headers received");
        C25697b c25697b = this.f98308b;
        Log.m104359i("NetTrace-Interceptor", "save response");
        String strMo105083a = dVar.mo105083a();
        if (c25697b.f98297a != null) {
            C25706c c25706cM105093a = C25695a.m105091a().m105093a(strMo105083a);
            c25706cM105093a.f98325i = dVar.mo105084b();
            try {
                if (NetManager.getNetConfigManager().getNetResponseHeaderCollectState()) {
                    HashMap map = new HashMap();
                    int iMo105082e = dVar.mo105082e();
                    for (int i11 = 0; i11 < iMo105082e; i11++) {
                        map.put(dVar.mo105077a(i11), dVar.mo105079b(i11));
                    }
                    c25706cM105093a.f98328l = map;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f
    @Nullable
    /* renamed from: a */
    public final InputStream mo105104a(String str, @Nullable String str2, @Nullable String str3, @Nullable InputStream inputStream) {
        Log.m104351d("NetTrace-Interceptor", "interpret response stream");
        return C25697b.m105099a(str, str2, str3, inputStream);
    }

    @Override // com.efs.sdk.net.p287a.p288a.InterfaceC25701f
    /* renamed from: a */
    public final void mo105105a() {
        Log.m104351d("NetTrace-Interceptor", "data sent");
    }
}
