package com.baidu.geofence.p133a;

import android.text.TextUtils;
import com.baidu.location.Jni;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.google.android.material.timepicker.TimeModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import p921rh.C39569b;

/* renamed from: com.baidu.geofence.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4634d extends AbstractC4804g {

    /* renamed from: a */
    private int f10284a;

    /* renamed from: b */
    private List<String> f10285b = null;

    /* renamed from: c */
    private boolean f10286c = false;

    /* renamed from: d */
    private boolean f10287d = false;

    /* renamed from: e */
    private ArrayList<StringBuilder> f10288e;

    /* renamed from: f */
    private a f10289f;

    /* renamed from: com.baidu.geofence.a.d$a */
    public interface a {
        void clear();
    }

    /* renamed from: a */
    public void m12667a(a aVar) {
        this.f10289f = aVar;
    }

    /* renamed from: a */
    public void m12668a(ArrayList<StringBuilder> arrayList) {
        this.f10288e = arrayList;
    }

    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: b */
    public void mo12654b() {
        Map<String, Object> map;
        String str;
        String string;
        this.f11769dR.clear();
        this.f11769dR.put("qt", "cltrw");
        this.f11765dN = C4806i.m13891d();
        for (int i11 = 0; i11 < this.f10285b.size(); i11++) {
            ArrayList<StringBuilder> arrayList = this.f10288e;
            if (arrayList == null || arrayList.isEmpty() || TextUtils.isEmpty(this.f10288e.get(i11).toString())) {
                map = this.f11769dR;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("cltr[");
                sb2.append(i11);
                sb2.append("]");
                string = sb2.toString();
                str = this.f10285b.get(i11);
                map.put(string, str);
            } else {
                map = this.f11769dR;
                string = "cltr[" + i11 + "]";
                str = this.f10285b.get(i11) + "&" + Jni.encode(this.f10288e.get(i11).toString());
                map.put(string, str);
            }
        }
        this.f11769dR.put(C39569b.a.f143600m, Jni.encode(C4797b.m13822a().m13832e() + "&isgeofence=1"));
        this.f11769dR.put("trtm", String.format(Locale.CHINA, TimeModel.NUMBER_FORMAT, Long.valueOf(System.currentTimeMillis())));
        this.f10285b.clear();
    }

    public C4634d() {
        this.f11769dR = new HashMap();
        this.f10284a = 0;
    }

    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: a */
    public void mo12653a(boolean z11) {
        String str;
        this.f10287d = false;
        if (z11 && (str = this.f11767dP) != null) {
            try {
                new JSONObject(str);
                a aVar = this.f10289f;
                if (aVar != null) {
                    aVar.clear();
                }
                this.f10287d = true;
            } catch (Exception unused) {
            }
        }
        boolean z12 = this.f10287d;
        if (!z12) {
            this.f10284a++;
        }
        if (z12) {
            this.f10284a = 0;
        }
        this.f10285b.clear();
        this.f10286c = false;
    }

    /* renamed from: a */
    public boolean m12669a(String[] strArr) {
        if (!this.f10286c && this.f10284a < 10) {
            if (strArr != null) {
                for (String str : strArr) {
                    if (this.f10285b == null) {
                        this.f10285b = new ArrayList();
                    }
                    this.f10285b.add(Jni.encode(str));
                }
            }
            List<String> list = this.f10285b;
            if (list != null && list.size() > 0) {
                this.f10286c = true;
                ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
                if (executorServiceM13171c != null) {
                    m13859a(executorServiceM13171c, C4806i.m13891d());
                } else {
                    m13863e(C4806i.m13891d());
                }
                return true;
            }
        }
        return false;
    }
}
