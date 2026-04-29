package com.baidu.geofence.p100a;

import android.text.TextUtils;
import com.baidu.location.Jni;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* renamed from: com.baidu.geofence.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4108d extends AbstractC4278g {

    /* renamed from: a */
    private int f8557a;

    /* renamed from: b */
    private List<String> f8558b = null;

    /* renamed from: c */
    private boolean f8559c = false;

    /* renamed from: d */
    private boolean f8560d = false;

    /* renamed from: e */
    private ArrayList<StringBuilder> f8561e;

    /* renamed from: f */
    private a f8562f;

    /* renamed from: com.baidu.geofence.a.d$a */
    public interface a {
        void clear();
    }

    /* renamed from: a */
    public void m9386a(a aVar) {
        this.f8562f = aVar;
    }

    /* renamed from: a */
    public void m9387a(ArrayList<StringBuilder> arrayList) {
        this.f8561e = arrayList;
    }

    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: b */
    public void mo9373b() {
        Map<String, Object> map;
        String str;
        String string;
        this.f10042dR.clear();
        this.f10042dR.put("qt", "cltrw");
        this.f10038dN = C4280i.m10610d();
        for (int i9 = 0; i9 < this.f8558b.size(); i9++) {
            ArrayList<StringBuilder> arrayList = this.f8561e;
            if (arrayList == null || arrayList.isEmpty() || TextUtils.isEmpty(this.f8561e.get(i9).toString())) {
                map = this.f10042dR;
                StringBuilder sb = new StringBuilder();
                sb.append("cltr[");
                sb.append(i9);
                sb.append("]");
                string = sb.toString();
                str = this.f8558b.get(i9);
                map.put(string, str);
            } else {
                map = this.f10042dR;
                string = "cltr[" + i9 + "]";
                str = this.f8558b.get(i9) + "&" + Jni.encode(this.f8561e.get(i9).toString());
                map.put(string, str);
            }
        }
        this.f10042dR.put("info", Jni.encode(C4271b.m10541a().m10551e() + "&isgeofence=1"));
        this.f10042dR.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        this.f8558b.clear();
    }

    public C4108d() {
        this.f10042dR = new HashMap();
        this.f8557a = 0;
    }

    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: a */
    public void mo9372a(boolean z9) {
        String str;
        this.f8560d = false;
        if (z9 && (str = this.f10040dP) != null) {
            try {
                new JSONObject(str);
                a aVar = this.f8562f;
                if (aVar != null) {
                    aVar.clear();
                }
                this.f8560d = true;
            } catch (Exception unused) {
            }
        }
        boolean z10 = this.f8560d;
        if (!z10) {
            this.f8557a++;
        }
        if (z10) {
            this.f8557a = 0;
        }
        this.f8558b.clear();
        this.f8559c = false;
    }

    /* renamed from: a */
    public boolean m9388a(String[] strArr) {
        if (!this.f8559c && this.f8557a < 10) {
            if (strArr != null) {
                for (String str : strArr) {
                    if (this.f8558b == null) {
                        this.f8558b = new ArrayList();
                    }
                    this.f8558b.add(Jni.encode(str));
                }
            }
            List<String> list = this.f8558b;
            if (list != null && list.size() > 0) {
                this.f8559c = true;
                ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
                if (executorServiceM9890c != null) {
                    m10578a(executorServiceM9890c, C4280i.m10610d());
                } else {
                    m10582e(C4280i.m10610d());
                }
                return true;
            }
        }
        return false;
    }
}
