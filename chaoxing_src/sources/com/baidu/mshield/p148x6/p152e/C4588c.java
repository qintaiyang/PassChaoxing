package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.C4600g;
import com.baidu.mshield.p148x6.p153f.C4605l;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4588c {

    /* renamed from: a */
    public Context f12763a;

    /* renamed from: b */
    public C4592g f12764b;

    /* renamed from: c */
    public C4580b f12765c;

    /* renamed from: d */
    public int f12766d;

    /* renamed from: b */
    public void m12625b() {
        JSONObject jSONObjectM12678a;
        try {
            C4510a.m12008a("report static alive for start");
            JSONObject jSONObjectM12636a = this.f12764b.m12636a();
            if (jSONObjectM12636a != null) {
                jSONObjectM12678a = C4599f.m12678a(this.f12763a, jSONObjectM12636a, C4600g.f12795c, true);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("11111", "-1");
                jSONObjectM12678a = C4599f.m12678a(this.f12763a, jSONObject, C4600g.f12795c, true);
            }
            C4510a.m12008a("sendJson:" + jSONObjectM12678a);
        } finally {
            try {
            } finally {
            }
        }
        if (!C4505d.m11989b(this.f12763a)) {
            C4593h.f12779c = false;
            return;
        }
        int iM12709a = C4605l.m12709a(this.f12763a, jSONObjectM12678a.toString());
        C4510a.m12011c("result: " + iM12709a);
        if (iM12709a == 0) {
            this.f12765c.m12560s(C4599f.m12687c());
            this.f12765c.m12508b(true);
            this.f12765c.m12522e(false);
        } else {
            long jM12624a = m12624a();
            if (C4505d.m11989b(this.f12763a) && jM12624a > 0) {
                C4591f.m12632b(this.f12763a).m12633a(jM12624a);
            }
        }
    }

    public C4588c(Context context, int i9) {
        this.f12763a = context;
        this.f12766d = i9;
        this.f12764b = new C4592g(context, i9);
        this.f12765c = new C4580b(this.f12763a);
    }

    /* renamed from: a */
    public final long m12624a() {
        long j9 = 300000;
        try {
            int i9 = C4593h.f12780d;
            if (i9 == 0 || i9 == 1 || i9 == 2) {
                j9 = 5000;
            } else if ((i9 < 3 || i9 >= 10) && i9 >= 10) {
                j9 = -1;
            }
            C4593h.f12780d = i9 + 1;
            return j9;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return j9;
        }
    }
}
