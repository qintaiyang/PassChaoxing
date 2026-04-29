package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p156a.C5032e;
import com.baidu.mshield.p155b.p156a.C5034g;
import com.baidu.mshield.p155b.p157b.C5035a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.xclient.gdid.jni.C5391c;
import com.baidu.xclient.gdid.p204g.C5379a;
import com.baidu.xclient.gdid.p206j.C5385c;
import com.baidu.xclient.gdid.p206j.C5386d;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5381h {

    /* renamed from: a */
    public static volatile C5381h f15484a;

    /* renamed from: b */
    public AtomicBoolean f15485b = new AtomicBoolean(false);

    /* renamed from: a */
    public static C5381h m17100a() {
        if (f15484a == null) {
            synchronized (C5381h.class) {
                try {
                    if (f15484a == null) {
                        f15484a = new C5381h();
                    }
                } finally {
                }
            }
        }
        return f15484a;
    }

    /* renamed from: a */
    public final JSONObject m17101a(Context context, StringBuilder sb2) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = C5374d.m16988a().m17008d()[0];
            String str2 = "";
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("15028", str);
            String strM17126a = C5385c.m17126a("02018", C5374d.m16988a().m17006c("arid"), sb2);
            if (!TextUtils.isEmpty(strM17126a)) {
                str2 = strM17126a;
            }
            jSONObject.put("02018", str2);
            jSONObject.put("15003", C5035a.m15285a(context));
            jSONObject.put("02003", C5374d.m16988a().m17006c("mod"));
            jSONObject.put("02002", C5391c.m17163a(context).m17176f());
            String strM15282b = C5034g.m15282b(context);
            String strM15284c = C5034g.m15284c(context);
            jSONObject.put("15029", strM15282b);
            jSONObject.put("15030", strM15284c);
            jSONObject.put("p", C5032e.m15274c() ? "1" : "0");
            jSONObject.put("02020", C5386d.m17133b());
            jSONObject.put("02015", C5374d.m16988a().m17006c("arv"));
            jSONObject.put("s", C5391c.m17163a(context).m17165a());
            return jSONObject;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public void m17102a(Context context) {
        if (this.f15485b.get()) {
            return;
        }
        try {
            this.f15485b.set(true);
            if (!C5377e.m17018e().m17087x() && C5386d.m17131a(context) && C5041a.m15321d(context)) {
                long jM17077n = C5377e.m17018e().m17077n();
                long jM17078o = C5377e.m17018e().m17078o();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jM17077n >= jM17078o) {
                    StringBuilder sb2 = new StringBuilder();
                    JSONObject jSONObjectM17101a = m17101a(context, sb2);
                    jSONObjectM17101a.put("15057", sb2);
                    JSONObject jSONObjectM17129a = C5386d.m17129a(context, jSONObjectM17101a, "1072102");
                    if (jSONObjectM17129a != null && new C5379a(context, null).m17091a(jSONObjectM17129a) != null) {
                        C5377e.m17018e().m17043d();
                        C5377e.m17018e().m17059g(jCurrentTimeMillis);
                    }
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
