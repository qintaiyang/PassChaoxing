package com.baidu.location.p102b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.text.TextUtils;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import p284n2.C6273f;

/* renamed from: com.baidu.location.b.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4173x {

    /* renamed from: a */
    private b f9369a;

    /* renamed from: b */
    private long f9370b = 0;

    /* renamed from: c */
    private long f9371c = 0;

    /* renamed from: com.baidu.location.b.x$a */
    public static class a {

        /* renamed from: a */
        private static C4173x f9372a = new C4173x();
    }

    /* renamed from: com.baidu.location.b.x$b */
    public class b extends AbstractC4278g {

        /* renamed from: d */
        private boolean f9376d = false;

        /* renamed from: e */
        private String f9377e = null;

        /* renamed from: a */
        public boolean f9373a = false;

        /* renamed from: b */
        public long f9374b = 0;

        /* renamed from: a */
        public void m9897a(String str, long j9) {
            if (this.f9376d) {
                return;
            }
            this.f9376d = true;
            this.f9377e = str;
            this.f9374b = j9;
            ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
            if (executorServiceM9890c != null) {
                m10578a(executorServiceM9890c, "https://ofloc.map.baidu.com/locnu");
            } else {
                m10582e("https://ofloc.map.baidu.com/locnu");
            }
        }

        public b() {
            this.f10042dR = new HashMap();
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) {
            if (z9 && this.f10040dP != null) {
                try {
                    new JSONObject(this.f10040dP);
                    this.f9373a = true;
                } catch (Throwable unused) {
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            this.f9376d = false;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            String strM10550d = C4271b.m10541a().m10550d();
            if (strM10550d != null) {
                strM10550d = strM10550d + "&gnsst=" + this.f9374b;
            }
            String strM9752a = C4162m.m9751a().m9752a(strM10550d);
            String strReplaceAll = !TextUtils.isEmpty(strM9752a) ? strM9752a.trim().replaceAll("\r|\n", "") : "null";
            String strM9752a2 = C4162m.m9751a().m9752a(this.f9377e);
            String strReplaceAll2 = TextUtils.isEmpty(strM9752a2) ? "null" : strM9752a2.trim().replaceAll("\r|\n", "");
            try {
                this.f10042dR.put("info", URLEncoder.encode(strReplaceAll, "utf-8"));
                this.f10042dR.put("enl", URLEncoder.encode(strReplaceAll2, "utf-8"));
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        public boolean m9898a() {
            return this.f9376d;
        }
    }

    /* renamed from: a */
    public static C4173x m9893a() {
        return a.f9372a;
    }

    @TargetApi(24)
    /* renamed from: a */
    public void m9894a(GnssNavigationMessage gnssNavigationMessage, long j9) throws NumberFormatException {
        C4168s.m9847a().m9849a(gnssNavigationMessage, j9);
        this.f9370b = System.currentTimeMillis();
        this.f9371c = j9;
    }

    /* renamed from: b */
    public void m9895b() {
        ArrayList<String> arrayListM9850b;
        if (this.f9370b == 0 || Math.abs(System.currentTimeMillis() - this.f9370b) >= 20000) {
            return;
        }
        if (this.f9369a == null) {
            this.f9369a = new b();
        }
        b bVar = this.f9369a;
        if (bVar == null || bVar.m9898a() || (arrayListM9850b = C4168s.m9847a().m9850b()) == null || arrayListM9850b.size() <= 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayListM9850b.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            i9++;
            if (i9 != arrayListM9850b.size()) {
                stringBuffer.append(C6273f.f19308b);
            }
        }
        this.f9369a.m9897a(stringBuffer.toString(), this.f9371c);
    }
}
