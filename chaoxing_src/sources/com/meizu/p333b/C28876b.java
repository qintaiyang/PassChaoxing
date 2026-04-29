package com.meizu.p333b;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p362p0.C29007e;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28876b {

    /* renamed from: d */
    private static final String f108723d = "b";

    /* renamed from: a */
    private final HashMap<String, String> f108724a;

    /* renamed from: b */
    private final HashMap<String, Object> f108725b;

    /* renamed from: c */
    private final HashMap<String, Object> f108726c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.b.b$b */
    public static class b {

        /* renamed from: a */
        private Context f108727a = null;

        /* renamed from: a */
        public b m115443a(Context context) {
            this.f108727a = context;
            return this;
        }

        /* renamed from: a */
        public C28876b m115444a() {
            return new C28876b(this);
        }
    }

    private C28876b(b bVar) throws NoSuchMethodException, SecurityException {
        this.f108724a = new HashMap<>();
        this.f108725b = new HashMap<>();
        this.f108726c = new HashMap<>();
        m115436d();
        if (bVar.f108727a != null) {
            m115437d(bVar.f108727a);
            m115441c(bVar.f108727a);
            m115434b(bVar.f108727a);
            m115430a(bVar.f108727a);
        }
        DebugLogger.m115485i(f108723d, "Subject created successfully.");
    }

    /* renamed from: d */
    private void m115436d() {
        m115433a(BrightRemindSetting.BRIGHT_REMIND, Build.BRAND);
        m115433a(SocializeProtocolConstants.PROTOCOL_KEY_DESCRIPTOR, Build.MODEL);
        m115433a("ot", Build.VERSION.RELEASE);
        m115433a("ov", Build.DISPLAY);
        m115433a("ll", MzSystemUtils.getCurrentLanguage());
    }

    /* renamed from: a */
    public Map<String, Object> m115438a() {
        return this.f108725b;
    }

    /* renamed from: b */
    public Map<String, String> m115439b() {
        return this.f108724a;
    }

    /* renamed from: c */
    public Map<String, Object> m115440c() {
        return this.f108726c;
    }

    /* renamed from: a */
    private void m115430a(Context context) {
        m115432a("pn", (Object) context.getPackageName());
        m115432a("pv", (Object) MzSystemUtils.getAppVersionName(context));
        m115432a("pvc", Integer.valueOf(MzSystemUtils.getAppVersionCode(context)));
        m115432a("st", Integer.valueOf(!TextUtils.isEmpty(MzSystemUtils.findReceiver(context, "com.meizu.ups.push.intent.MESSAGE", context.getPackageName())) ? 1 : 0));
    }

    /* renamed from: b */
    private void m115434b(Context context) {
        m115435b("nt", MzSystemUtils.getNetWorkType(context));
    }

    /* renamed from: d */
    private void m115437d(Context context) {
        m115433a("op", C29007e.m116098c(context));
    }

    /* renamed from: c */
    public void m115441c(Context context) throws NoSuchMethodException, SecurityException {
        Point pointM116096b = C29007e.m116096b(context);
        if (pointM116096b == null) {
            DebugLogger.m115483e(f108723d, "screen information not available.");
        } else {
            m115431a("ss", pointM116096b.x, pointM116096b.y);
        }
    }

    /* renamed from: a */
    private void m115431a(String str, int i11, int i12) {
        this.f108724a.put(str, i11 + C3734b.f7400h + i12);
    }

    /* renamed from: b */
    private void m115435b(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        if ((obj instanceof String) && ((String) obj).isEmpty()) {
            return;
        }
        this.f108726c.put(str, obj);
    }

    /* renamed from: a */
    private void m115432a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        if ((obj instanceof String) && ((String) obj).isEmpty()) {
            return;
        }
        this.f108725b.put(str, obj);
    }

    /* renamed from: a */
    private void m115433a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f108724a.put(str, str2);
    }
}
