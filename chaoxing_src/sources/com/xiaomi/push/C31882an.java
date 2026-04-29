package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.Map;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.an */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31882an implements InterfaceC31877ai {

    /* renamed from: a */
    private static volatile C31882an f121963a;

    /* renamed from: a */
    private int f121964a = C31881am.f121962a;

    /* renamed from: a */
    private long f121965a;

    /* renamed from: a */
    private Context f121966a;

    /* renamed from: a */
    private InterfaceC31877ai f121967a;

    /* renamed from: a */
    private String f121968a;

    /* renamed from: a */
    public void m128638a() {
    }

    /* renamed from: b */
    public String m128640b() {
        return null;
    }

    /* renamed from: c */
    public String m128641c() {
        return null;
    }

    /* renamed from: d */
    public String m128642d() {
        return null;
    }

    /* renamed from: a */
    public static C31882an m128636a(Context context) {
        if (f121963a == null) {
            synchronized (C31882an.class) {
                try {
                    if (f121963a == null) {
                        f121963a = new C31882an(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f121963a;
    }

    private C31882an(Context context) {
        this.f121966a = context.getApplicationContext();
        this.f121967a = C31881am.m128635a(context);
        AbstractC31818b.m128227a("create id manager is: " + this.f121964a);
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public boolean mo128618a() {
        return this.f121967a.mo128618a();
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public String mo128617a() {
        if (C32097j.m130562a(this.f121966a)) {
            return m128637a(this.f121967a.mo128617a());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f121965a) > 86400000) {
            this.f121965a = jCurrentTimeMillis;
            String strM128637a = m128637a(this.f121967a.mo128617a());
            this.f121968a = strM128637a;
            return strM128637a;
        }
        return m128637a(this.f121968a);
    }

    /* renamed from: a */
    public void m128639a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strM128640b = m128640b();
        if (!TextUtils.isEmpty(strM128640b)) {
            map.put("udid", strM128640b);
        }
        String strMo128617a = mo128617a();
        if (!TextUtils.isEmpty(strMo128617a)) {
            map.put(C41468i.f150785a, strMo128617a);
        }
        String strM128641c = m128641c();
        if (!TextUtils.isEmpty(strM128641c)) {
            map.put("vaid", strM128641c);
        }
        String strM128642d = m128642d();
        if (!TextUtils.isEmpty(strM128642d)) {
            map.put("aaid", strM128642d);
        }
        map.put("oaid_type", String.valueOf(this.f121964a));
    }

    /* renamed from: a */
    private String m128637a(String str) {
        return str == null ? "" : str;
    }
}
