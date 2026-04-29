package com.baidu.mshield.p136x0.p144i;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p126d.C4511a;
import com.baidu.mshield.p122b.p128f.C4521d;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.utility.C4540c;
import java.net.URLEncoder;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.i.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4571c extends C4511a {

    /* renamed from: c */
    public C4570b f12710c;

    /* renamed from: a */
    public boolean m12406a(String str) {
        C4510a.m12010b("j=" + str);
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            byte[] bArrM12328d = C4555d.m12328d();
            String strM12405b = this.f12710c.m12405b(URLEncoder.encode(Base64.encodeToString(C4521d.m12056d(bArrM12328d, C4522e.m12059a(C4540c.m12255b(this.f12548b)).getBytes()), 0)));
            byte[] bArrM12404a = this.f12710c.m12404a(bArrM12328d, str);
            if (bArrM12404a == null) {
                return true;
            }
            try {
                String strM12013a = m12013a(strM12405b, bArrM12404a);
                if (TextUtils.isEmpty(strM12013a)) {
                    return false;
                }
                try {
                    new JSONObject(strM12013a).getInt("response");
                    return true;
                } catch (Throwable th) {
                    C4555d.m12313a(th);
                    return true;
                }
            } catch (Throwable th2) {
                C4555d.m12313a(th2);
                return false;
            }
        } catch (Throwable th3) {
            C4555d.m12313a(th3);
            return true;
        }
    }

    public C4571c(Context context, Handler handler) {
        super(context, handler);
        this.f12548b = context;
        this.f12710c = C4570b.m12399a(context);
    }
}
