package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p123a.C4506e;
import com.baidu.mshield.p122b.p123a.C4508g;
import com.baidu.mshield.p122b.p124b.C4509a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.xclient.gdid.jni.C4865c;
import com.baidu.xclient.gdid.p171g.C4853a;
import com.baidu.xclient.gdid.p173j.C4859c;
import com.baidu.xclient.gdid.p173j.C4860d;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4855h {

    /* renamed from: a */
    public static volatile C4855h f13757a;

    /* renamed from: b */
    public AtomicBoolean f13758b = new AtomicBoolean(false);

    /* renamed from: a */
    public static C4855h m13819a() {
        if (f13757a == null) {
            synchronized (C4855h.class) {
                try {
                    if (f13757a == null) {
                        f13757a = new C4855h();
                    }
                } finally {
                }
            }
        }
        return f13757a;
    }

    /* renamed from: a */
    public final JSONObject m13820a(Context context, StringBuilder sb) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = C4848d.m13707a().m13727d()[0];
            String str2 = "";
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("15028", str);
            String strM13845a = C4859c.m13845a("02018", C4848d.m13707a().m13725c("arid"), sb);
            if (!TextUtils.isEmpty(strM13845a)) {
                str2 = strM13845a;
            }
            jSONObject.put("02018", str2);
            jSONObject.put("15003", C4509a.m12004a(context));
            jSONObject.put("02003", C4848d.m13707a().m13725c("mod"));
            jSONObject.put("02002", C4865c.m13882a(context).m13895f());
            String strM12001b = C4508g.m12001b(context);
            String strM12003c = C4508g.m12003c(context);
            jSONObject.put("15029", strM12001b);
            jSONObject.put("15030", strM12003c);
            jSONObject.put("p", C4506e.m11993c() ? "1" : "0");
            jSONObject.put("02020", C4860d.m13852b());
            jSONObject.put("02015", C4848d.m13707a().m13725c("arv"));
            jSONObject.put("s", C4865c.m13882a(context).m13884a());
            return jSONObject;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }

    /* renamed from: a */
    public void m13821a(Context context) {
        if (this.f13758b.get()) {
            return;
        }
        try {
            this.f13758b.set(true);
            if (!C4851e.m13737e().m13806x() && C4860d.m13850a(context) && C4515a.m12040d(context)) {
                long jM13796n = C4851e.m13737e().m13796n();
                long jM13797o = C4851e.m13737e().m13797o();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jM13796n >= jM13797o) {
                    StringBuilder sb = new StringBuilder();
                    JSONObject jSONObjectM13820a = m13820a(context, sb);
                    jSONObjectM13820a.put("15057", sb);
                    JSONObject jSONObjectM13848a = C4860d.m13848a(context, jSONObjectM13820a, "1072102");
                    if (jSONObjectM13848a != null && new C4853a(context, null).m13810a(jSONObjectM13848a) != null) {
                        C4851e.m13737e().m13762d();
                        C4851e.m13737e().m13778g(jCurrentTimeMillis);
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
