package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.C5126g;
import com.baidu.mshield.p181x6.p186f.C5131l;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5114c {

    /* renamed from: a */
    public Context f14490a;

    /* renamed from: b */
    public C5118g f14491b;

    /* renamed from: c */
    public C5106b f14492c;

    /* renamed from: d */
    public int f14493d;

    /* renamed from: b */
    public void m15906b() {
        JSONObject jSONObjectM15959a;
        try {
            C5036a.m15289a("report static alive for start");
            JSONObject jSONObjectM15917a = this.f14491b.m15917a();
            if (jSONObjectM15917a != null) {
                jSONObjectM15959a = C5125f.m15959a(this.f14490a, jSONObjectM15917a, C5126g.f14522c, true);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("11111", "-1");
                jSONObjectM15959a = C5125f.m15959a(this.f14490a, jSONObject, C5126g.f14522c, true);
            }
            C5036a.m15289a("sendJson:" + jSONObjectM15959a);
        } finally {
            try {
            } finally {
            }
        }
        if (!C5031d.m15270b(this.f14490a)) {
            C5119h.f14506c = false;
            return;
        }
        int iM15990a = C5131l.m15990a(this.f14490a, jSONObjectM15959a.toString());
        C5036a.m15292c("result: " + iM15990a);
        if (iM15990a == 0) {
            this.f14492c.m15841s(C5125f.m15968c());
            this.f14492c.m15789b(true);
            this.f14492c.m15803e(false);
        } else {
            long jM15905a = m15905a();
            if (C5031d.m15270b(this.f14490a) && jM15905a > 0) {
                C5117f.m15913b(this.f14490a).m15914a(jM15905a);
            }
        }
    }

    public C5114c(Context context, int i11) {
        this.f14490a = context;
        this.f14493d = i11;
        this.f14491b = new C5118g(context, i11);
        this.f14492c = new C5106b(this.f14490a);
    }

    /* renamed from: a */
    public final long m15905a() {
        long j11 = 300000;
        try {
            int i11 = C5119h.f14507d;
            if (i11 == 0 || i11 == 1 || i11 == 2) {
                j11 = 5000;
            } else if ((i11 < 3 || i11 >= 10) && i11 >= 10) {
                j11 = -1;
            }
            C5119h.f14507d = i11 + 1;
            return j11;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return j11;
        }
    }
}
