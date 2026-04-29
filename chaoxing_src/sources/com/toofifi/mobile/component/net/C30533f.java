package com.toofifi.mobile.component.net;

import android.text.TextUtils;
import android.util.Log;
import fi.iki.elonen.NanoHTTPD;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.net.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30533f extends NanoHTTPD {

    /* renamed from: m */
    public String f116324m;

    /* renamed from: n */
    public a f116325n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.f$a */
    public interface a {
        /* renamed from: a */
        void m123858a(int i11, String str);
    }

    public C30533f() {
        super(6896);
        this.f116324m = "SnapshotWebServer";
    }

    @Override // fi.iki.elonen.NanoHTTPD
    /* renamed from: d */
    public NanoHTTPD.Response mo123857d(NanoHTTPD.InterfaceC33082m interfaceC33082m) {
        NanoHTTPD.C33081l c33081l = (NanoHTTPD.C33081l) interfaceC33082m;
        if (!NanoHTTPD.Method.POST.equals(c33081l.m134389b())) {
            return NanoHTTPD.m134340c(NanoHTTPD.Response.Status.OK, "text/html", "Sorry, only response the POST method!");
        }
        HashMap map = new HashMap();
        Map<String, String> mapM134392e = c33081l.m134392e();
        String str = mapM134392e.get("http-client-ip");
        String str2 = mapM134392e.get("sessionid");
        Log.d(this.f116324m, "client-ip = " + str);
        if (!C40428h.f147602n.equals(str) && !str2.equals("respone_snap")) {
            return NanoHTTPD.m134340c(NanoHTTPD.Response.Status.OK, "text/html", "Sorry, ip illegal or sessionid is wrong !");
        }
        try {
            c33081l.m134397j(map);
            String str3 = (String) map.get("postData");
            Log.d(this.f116324m, "param : " + str3);
            Log.d(this.f116324m, "header : " + mapM134392e);
            String str4 = this.f116324m;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("body : ");
            sb2.append(((HashMap) c33081l.m134400m()).size());
            Log.d(str4, sb2.toString());
            if (!TextUtils.isEmpty(str3)) {
                String str5 = str3.split("byteStart")[1].split("byteEnd")[0];
                int iIntValue = Integer.valueOf(str3.split("snapId")[1]).intValue();
                Log.d(this.f116324m, "get  byteArr, length = " + str5.length() + " , snapId = " + iIntValue);
                a aVar = this.f116325n;
                if (aVar != null) {
                    aVar.m123858a(iIntValue, str5);
                }
            }
        } catch (NanoHTTPD.ResponseException | IOException e11) {
            e11.printStackTrace();
        }
        return NanoHTTPD.m134340c(NanoHTTPD.Response.Status.OK, "text/html", "Post Success!");
    }

    static {
        NanoHTTPD.m134345i();
    }
}
