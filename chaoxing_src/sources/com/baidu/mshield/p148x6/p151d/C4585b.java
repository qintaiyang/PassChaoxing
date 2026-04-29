package com.baidu.mshield.p148x6.p151d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p148x6.p150c.C4583b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.C4601h;
import com.baidu.mshield.utility.C4540c;
import java.net.URLEncoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4585b {

    /* renamed from: a */
    public Context f12759a;

    /* renamed from: b */
    public String f12760b = "";

    /* renamed from: a */
    public static synchronized C4585b m12610a(Context context) {
        return new C4585b(context);
    }

    /* renamed from: a */
    public final String m12611a() {
        if (!TextUtils.isEmpty(this.f12760b)) {
            return this.f12760b;
        }
        String strM12693f = C4599f.m12693f(this.f12759a);
        if (!TextUtils.isEmpty(strM12693f)) {
            this.f12760b = strM12693f;
        }
        return this.f12760b;
    }

    /* renamed from: b */
    public String m12613b(String str) {
        return m12611a() + m12616e("f/2/sig") + "?skey=" + m12615d(str);
    }

    /* renamed from: c */
    public String m12614c(String str) {
        return m12611a() + m12616e("c/11/z") + "?skey=" + m12615d(str);
    }

    /* renamed from: d */
    public String m12615d(String str) {
        return URLEncoder.encode(Base64.encodeToString(C4601h.m12702d(str.getBytes(), C4522e.m12059a(C4540c.m12255b(this.f12759a)).getBytes()), 0));
    }

    /* renamed from: e */
    public final String m12616e(String str) {
        String strM12675a;
        try {
            String strM12672a = C4599f.m12672a();
            String strM12682b = C4599f.m12682b();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strM12675a = C4599f.m12675a(strM12672a, strM12682b, jCurrentTimeMillis);
            } catch (Throwable th) {
                C4599f.m12685b(th);
                strM12675a = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append("/" + strM12672a);
            stringBuffer.append("/" + jCurrentTimeMillis);
            stringBuffer.append("/" + strM12675a);
            return stringBuffer.toString();
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
            return "";
        }
    }

    public C4585b(Context context) {
        this.f12759a = context;
    }

    /* renamed from: a */
    public String m12612a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(m12611a());
        if (C4583b.m12606b()) {
            sb.append(m12616e("f/2/ejc"));
        } else {
            sb.append(m12616e("f/2/jc"));
        }
        sb.append("?skey=");
        sb.append(m12615d(str));
        return sb.toString();
    }
}
