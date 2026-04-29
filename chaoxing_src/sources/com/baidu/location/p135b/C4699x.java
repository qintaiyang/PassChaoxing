package com.baidu.location.p135b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.text.TextUtils;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import p921rh.C39569b;

/* renamed from: com.baidu.location.b.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4699x {

    /* renamed from: a */
    private b f11096a;

    /* renamed from: b */
    private long f11097b = 0;

    /* renamed from: c */
    private long f11098c = 0;

    /* renamed from: com.baidu.location.b.x$a */
    public static class a {

        /* renamed from: a */
        private static C4699x f11099a = new C4699x();
    }

    /* renamed from: com.baidu.location.b.x$b */
    public class b extends AbstractC4804g {

        /* renamed from: d */
        private boolean f11103d = false;

        /* renamed from: e */
        private String f11104e = null;

        /* renamed from: a */
        public boolean f11100a = false;

        /* renamed from: b */
        public long f11101b = 0;

        /* renamed from: a */
        public void m13178a(String str, long j11) {
            if (this.f11103d) {
                return;
            }
            this.f11103d = true;
            this.f11104e = str;
            this.f11101b = j11;
            ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
            if (executorServiceM13171c != null) {
                m13859a(executorServiceM13171c, "https://ofloc.map.baidu.com/locnu");
            } else {
                m13863e("https://ofloc.map.baidu.com/locnu");
            }
        }

        public b() {
            this.f11769dR = new HashMap();
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) {
            if (z11 && this.f11767dP != null) {
                try {
                    new JSONObject(this.f11767dP);
                    this.f11100a = true;
                } catch (Throwable unused) {
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            this.f11103d = false;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            String strM13831d = C4797b.m13822a().m13831d();
            if (strM13831d != null) {
                strM13831d = strM13831d + "&gnsst=" + this.f11101b;
            }
            String strM13033a = C4688m.m13032a().m13033a(strM13831d);
            String strReplaceAll = !TextUtils.isEmpty(strM13033a) ? strM13033a.trim().replaceAll("\r|\n", "") : "null";
            String strM13033a2 = C4688m.m13032a().m13033a(this.f11104e);
            String strReplaceAll2 = TextUtils.isEmpty(strM13033a2) ? "null" : strM13033a2.trim().replaceAll("\r|\n", "");
            try {
                this.f11769dR.put(C39569b.a.f143600m, URLEncoder.encode(strReplaceAll, "utf-8"));
                this.f11769dR.put("enl", URLEncoder.encode(strReplaceAll2, "utf-8"));
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        public boolean m13179a() {
            return this.f11103d;
        }
    }

    /* renamed from: a */
    public static C4699x m13174a() {
        return a.f11099a;
    }

    @TargetApi(24)
    /* renamed from: a */
    public void m13175a(GnssNavigationMessage gnssNavigationMessage, long j11) throws NumberFormatException {
        C4694s.m13128a().m13130a(gnssNavigationMessage, j11);
        this.f11097b = System.currentTimeMillis();
        this.f11098c = j11;
    }

    /* renamed from: b */
    public void m13176b() {
        ArrayList<String> arrayListM13131b;
        if (this.f11097b == 0 || Math.abs(System.currentTimeMillis() - this.f11097b) >= 20000) {
            return;
        }
        if (this.f11096a == null) {
            this.f11096a = new b();
        }
        b bVar = this.f11096a;
        if (bVar == null || bVar.m13179a() || (arrayListM13131b = C4694s.m13128a().m13131b()) == null || arrayListM13131b.size() <= 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayListM13131b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            i11++;
            if (i11 != arrayListM13131b.size()) {
                stringBuffer.append(";");
            }
        }
        this.f11096a.m13178a(stringBuffer.toString(), this.f11098c);
    }
}
