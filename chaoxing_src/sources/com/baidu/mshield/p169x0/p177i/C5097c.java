package com.baidu.mshield.p169x0.p177i;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p159d.C5037a;
import com.baidu.mshield.p155b.p161f.C5047d;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.utility.C5066c;
import java.net.URLEncoder;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.i.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5097c extends C5037a {

    /* renamed from: c */
    public C5096b f14437c;

    /* renamed from: a */
    public boolean m15687a(String str) {
        C5036a.m15291b("j=" + str);
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            byte[] bArrM15609d = C5081d.m15609d();
            String strM15686b = this.f14437c.m15686b(URLEncoder.encode(Base64.encodeToString(C5047d.m15337d(bArrM15609d, C5048e.m15340a(C5066c.m15536b(this.f14275b)).getBytes()), 0)));
            byte[] bArrM15685a = this.f14437c.m15685a(bArrM15609d, str);
            if (bArrM15685a == null) {
                return true;
            }
            try {
                String strM15294a = m15294a(strM15686b, bArrM15685a);
                if (TextUtils.isEmpty(strM15294a)) {
                    return false;
                }
                try {
                    new JSONObject(strM15294a).getInt("response");
                    return true;
                } catch (Throwable th2) {
                    C5081d.m15594a(th2);
                    return true;
                }
            } catch (Throwable th3) {
                C5081d.m15594a(th3);
                return false;
            }
        } catch (Throwable th4) {
            C5081d.m15594a(th4);
            return true;
        }
    }

    public C5097c(Context context, Handler handler) {
        super(context, handler);
        this.f14275b = context;
        this.f14437c = C5096b.m15680a(context);
    }
}
