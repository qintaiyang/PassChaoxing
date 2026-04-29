package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.AbstractC32004fa;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C31925cc;
import com.xiaomi.push.C31929cg;
import com.xiaomi.push.C31964do;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.C31991eo;
import com.xiaomi.push.C31992ep;
import com.xiaomi.push.C32027fx;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.EnumC31985ei;
import com.xiaomi.push.InterfaceC31928cf;
import com.xiaomi.push.service.C32170ax;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ao */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32161ao extends C32170ax.a implements C31929cg.a {

    /* renamed from: a */
    private long f124048a;

    /* renamed from: a */
    private XMPushService f124049a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ao$a */
    public static class a implements C31929cg.b {
        @Override // com.xiaomi.push.C31929cg.b
        /* renamed from: a */
        public String mo128979a(String str) throws IOException {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("sdkver", String.valueOf(48));
            builderBuildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            builderBuildUpon.appendQueryParameter("os", C32027fx.m129782a(Build.VERSION.INCREMENTAL));
            builderBuildUpon.appendQueryParameter("mi", String.valueOf(C32106r.m130595a()));
            String string = builderBuildUpon.toString();
            AbstractC31818b.m128239c("fetch bucket from : " + string);
            URL url = new URL(string);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM128671a = C31889au.m128671a(C32106r.m130596a(), url);
                C31992ep.m129554a(url.getHost() + Constants.COLON_SEPARATOR + port, (int) (System.currentTimeMillis() - jCurrentTimeMillis), null);
                return strM128671a;
            } catch (IOException e11) {
                C31992ep.m129554a(url.getHost() + Constants.COLON_SEPARATOR + port, -1, e11);
                throw e11;
            }
        }
    }

    @Override // com.xiaomi.push.service.C32170ax.a
    /* renamed from: a */
    public void mo130866a(C31964do.a aVar) {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ao$b */
    public static class b extends C31929cg {
        public b(Context context, InterfaceC31928cf interfaceC31928cf, C31929cg.b bVar, String str) {
            super(context, interfaceC31928cf, bVar, str);
        }

        @Override // com.xiaomi.push.C31929cg
        /* renamed from: a */
        public String mo128959a(ArrayList<String> arrayList, String str, String str2, boolean z11) throws IOException {
            try {
                if (C31991eo.m129538a().m129545a()) {
                    str2 = C32170ax.m130900a();
                }
                return super.mo128959a(arrayList, str, str2, z11);
            } catch (IOException e11) {
                C31992ep.m129551a(0, EnumC31985ei.GSLB_ERR.m129481a(), 1, null, C31889au.m128682b(C31929cg.f122142a) ? 1 : 0);
                throw e11;
            }
        }
    }

    /* renamed from: a */
    public static void m130865a(XMPushService xMPushService) {
        C32161ao c32161ao = new C32161ao(xMPushService);
        C32170ax.m130899a().m130911a(c32161ao);
        synchronized (C31929cg.class) {
            C31929cg.m128952a(c32161ao);
            C31929cg.m128951a(xMPushService, null, new a(), "0", "push", "2.2");
        }
    }

    public C32161ao(XMPushService xMPushService) {
        this.f124049a = xMPushService;
    }

    @Override // com.xiaomi.push.service.C32170ax.a
    /* renamed from: a */
    public void mo129547a(C31965dp.b bVar) {
        C31925cc c31925ccM128965b;
        if (bVar.m129259b() && bVar.m129257a() && System.currentTimeMillis() - this.f124048a > 3600000) {
            AbstractC31818b.m128227a("fetch bucket :" + bVar.m129257a());
            this.f124048a = System.currentTimeMillis();
            C31929cg c31929cgM128947a = C31929cg.m128947a();
            c31929cgM128947a.m128961a();
            c31929cgM128947a.m128967b();
            AbstractC32004fa abstractC32004faM130672a = this.f124049a.m130672a();
            if (abstractC32004faM130672a == null || (c31925ccM128965b = c31929cgM128947a.m128965b(abstractC32004faM130672a.m129642a().m129674c())) == null) {
                return;
            }
            ArrayList<String> arrayListM128915a = c31925ccM128965b.m128915a();
            Iterator<String> it = arrayListM128915a.iterator();
            while (it.hasNext()) {
                if (it.next().equals(abstractC32004faM130672a.mo129643a())) {
                    return;
                }
            }
            if (arrayListM128915a.isEmpty()) {
                return;
            }
            AbstractC31818b.m128227a("bucket changed, force reconnect");
            this.f124049a.m130676a(0, (Exception) null);
            this.f124049a.m130684a(false);
        }
    }

    @Override // com.xiaomi.push.C31929cg.a
    /* renamed from: a */
    public C31929cg mo128978a(Context context, InterfaceC31928cf interfaceC31928cf, C31929cg.b bVar, String str) {
        return new b(context, interfaceC31928cf, bVar, str);
    }
}
