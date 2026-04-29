package com.baidu.mshield.p181x6.p184d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p181x6.p183c.C5109b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.C5127h;
import com.baidu.mshield.utility.C5066c;
import java.net.URLEncoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5111b {

    /* renamed from: a */
    public Context f14486a;

    /* renamed from: b */
    public String f14487b = "";

    /* renamed from: a */
    public static synchronized C5111b m15891a(Context context) {
        return new C5111b(context);
    }

    /* renamed from: a */
    public final String m15892a() {
        if (!TextUtils.isEmpty(this.f14487b)) {
            return this.f14487b;
        }
        String strM15974f = C5125f.m15974f(this.f14486a);
        if (!TextUtils.isEmpty(strM15974f)) {
            this.f14487b = strM15974f;
        }
        return this.f14487b;
    }

    /* renamed from: b */
    public String m15894b(String str) {
        return m15892a() + m15897e("f/2/sig") + "?skey=" + m15896d(str);
    }

    /* renamed from: c */
    public String m15895c(String str) {
        return m15892a() + m15897e("c/11/z") + "?skey=" + m15896d(str);
    }

    /* renamed from: d */
    public String m15896d(String str) {
        return URLEncoder.encode(Base64.encodeToString(C5127h.m15983d(str.getBytes(), C5048e.m15340a(C5066c.m15536b(this.f14486a)).getBytes()), 0));
    }

    /* renamed from: e */
    public final String m15897e(String str) {
        String strM15956a;
        try {
            String strM15953a = C5125f.m15953a();
            String strM15963b = C5125f.m15963b();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strM15956a = C5125f.m15956a(strM15953a, strM15963b, jCurrentTimeMillis);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
                strM15956a = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append("/" + strM15953a);
            stringBuffer.append("/" + jCurrentTimeMillis);
            stringBuffer.append("/" + strM15956a);
            return stringBuffer.toString();
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
            return "";
        }
    }

    public C5111b(Context context) {
        this.f14486a = context;
    }

    /* renamed from: a */
    public String m15893a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m15892a());
        if (C5109b.m15887b()) {
            sb2.append(m15897e("f/2/ejc"));
        } else {
            sb2.append(m15897e("f/2/jc"));
        }
        sb2.append("?skey=");
        sb2.append(m15896d(str));
        return sb2.toString();
    }
}
