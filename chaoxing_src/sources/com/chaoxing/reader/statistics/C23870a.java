package com.chaoxing.reader.statistics;

import as.C2796a;
import com.chaoxing.reader.CReader;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import ie.C33960f;
import java.util.HashMap;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.statistics.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23870a {

    /* renamed from: a */
    public static final String f89513a = "readPoint";

    /* renamed from: b */
    public static final String f89514b = "2.1";

    /* renamed from: a */
    public static void m96829a(String r11, String t11, int s11, int l11, int f11, int p11, int tp2, int wc2, String ext) {
        try {
            HashMap map = new HashMap();
            map.put("r", r11);
            map.put("t", t11);
            map.put("s", Integer.valueOf(s11));
            map.put(NotifyType.LIGHTS, Integer.valueOf(l11));
            map.put("h", 0);
            if (f11 != 0) {
                map.put(C39598f.f143720f, Integer.valueOf(f11));
            }
            map.put("p", Integer.valueOf(p11));
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_REQUEST_TYPE, Integer.valueOf(tp2));
            if (wc2 >= 0) {
                map.put("wc", Integer.valueOf(wc2));
            }
            if (C33960f.m137137m(ext)) {
                map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
            }
            map.put("v", "2.1");
            C2796a.m2924b(f89513a, CReader.get().getUserPuid(), map);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
