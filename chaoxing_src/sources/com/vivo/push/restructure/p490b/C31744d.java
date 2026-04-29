package com.vivo.push.restructure.p490b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.vivo.push.PushConfig;
import com.vivo.push.model.C31717b;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31788g;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.C31807z;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31744d implements InterfaceC31741a {

    /* renamed from: a */
    private static Map<String, C31743c> f121560a = new ConcurrentHashMap();

    /* renamed from: b */
    private String f121561b;

    /* renamed from: c */
    private C31807z f121562c;

    /* renamed from: d */
    private volatile PushConfig f121563d;

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: a */
    public final String mo127954a(Context context, String str) {
        if (!TextUtils.isEmpty(this.f121561b)) {
            return this.f121561b;
        }
        if (context == null || TextUtils.isEmpty(str)) {
            C31802u.m128134a("PushRelyImpl", "getReceiverClassName() params error, context = " + context + ", action = " + str);
            return "";
        }
        String packageName = context.getPackageName();
        String strM127976a = m127976a(context, packageName, str);
        this.f121561b = strM127976a;
        if (TextUtils.isEmpty(strM127976a)) {
            C31802u.m128151d("PushRelyImpl", " reflectReceiver error: receiver for: " + str + " not found, package: " + packageName);
        }
        return this.f121561b;
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: b */
    public final void mo127957b() {
        mo127956a("");
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: c */
    public final String mo127959c() throws PackageManager.NameNotFoundException {
        C31743c c31743c = f121560a.get(C31723a.m127910a().m127912b().getPackageName());
        if (c31743c != null) {
            String strM127974b = c31743c.m127974b();
            if (!TextUtils.isEmpty(strM127974b)) {
                return strM127974b;
            }
        }
        String strM128161c = this.f121562c.m128161c();
        if (!TextUtils.isEmpty(strM128161c)) {
            if (c31743c == null) {
                c31743c = new C31743c();
            }
            c31743c.m127975b(strM128161c);
            f121560a.put(C31723a.m127910a().m127912b().getPackageName(), c31743c);
        }
        return strM128161c;
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: d */
    public final void mo127961d() {
        mo127958b("");
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: e */
    public final void mo127963e() {
        this.f121562c.m128080a();
        f121560a.clear();
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: b */
    public final void mo127958b(String str) {
        this.f121562c.m128085a("APP_APIKEY", str);
        C31743c c31743c = f121560a.get(C31723a.m127910a().m127912b().getPackageName());
        if (c31743c == null) {
            c31743c = new C31743c();
        }
        c31743c.m127975b(str);
        f121560a.put(C31723a.m127910a().m127912b().getPackageName(), c31743c);
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: d */
    public final void mo127962d(String str) {
        this.f121562c.m128085a("APP_TAGS", str);
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: f */
    public final String mo127965f() {
        return this.f121562c.m128088b("APP_TOKEN", (String) null);
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: g */
    public final String mo127966g() {
        return this.f121562c.m128088b("APP_TAGS", (String) null);
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: h */
    public final void mo127967h() {
        this.f121562c.m128082a("APP_TAGS");
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: i */
    public final String mo127968i() {
        return this.f121562c.m128088b("APP_ALIAS", (String) null);
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: j */
    public final void mo127969j() {
        this.f121562c.m128082a("APP_ALIAS");
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: l */
    public final PushConfig mo127971l() {
        if (this.f121563d != null) {
            return this.f121563d;
        }
        int iM128086b = this.f121562c.m128086b("PUSH_CLIENT_CONFIG", 1) & 1;
        return new PushConfig.Builder().agreePrivacyStatement(iM128086b != 0).openMultiUserMode(iM128086b != 0).build();
    }

    public C31744d(C31807z c31807z) {
        this.f121562c = c31807z;
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: k */
    public final String mo127970k() throws PackageManager.NameNotFoundException {
        C31717b c31717bM128021a = C31776aa.m128021a(C31723a.m127910a().m127912b(), C31723a.m127910a().m127916f());
        if (c31717bM128021a != null && !c31717bM128021a.m127908c()) {
            return c31717bM128021a.m127901a();
        }
        return null;
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: e */
    public final void mo127964e(String str) {
        this.f121562c.m128085a("APP_ALIAS", str);
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: c */
    public final void mo127960c(String str) {
        this.f121562c.m128085a("APP_TOKEN", str);
    }

    /* renamed from: a */
    private static String m127976a(Context context, String str, String str2) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Intent intent = new Intent(str2);
            intent.setPackage(str);
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 64)) == null || listQueryBroadcastReceivers.size() <= 0) {
                    return null;
                }
                return listQueryBroadcastReceivers.get(0).activityInfo.name;
            } catch (Exception e11) {
                C31802u.m128134a("PushRelyImpl", "error  " + e11.getMessage());
            }
        }
        return null;
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: a */
    public final String mo127953a() throws PackageManager.NameNotFoundException {
        C31743c c31743c = f121560a.get(C31723a.m127910a().m127912b().getPackageName());
        if (c31743c != null) {
            String strM127972a = c31743c.m127972a();
            if (!TextUtils.isEmpty(strM127972a)) {
                return strM127972a;
            }
        }
        String strM128160b = this.f121562c.m128160b();
        if (!TextUtils.isEmpty(strM128160b)) {
            if (c31743c == null) {
                c31743c = new C31743c();
            }
            c31743c.m127973a(strM128160b);
            f121560a.put(C31723a.m127910a().m127912b().getPackageName(), c31743c);
        }
        return strM128160b;
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: a */
    public final void mo127956a(String str) {
        this.f121562c.m128085a("APP_APPID", str);
        C31743c c31743c = f121560a.get(C31723a.m127910a().m127912b().getPackageName());
        if (c31743c == null) {
            c31743c = new C31743c();
        }
        c31743c.m127973a(str);
        f121560a.put(C31723a.m127910a().m127912b().getPackageName(), c31743c);
    }

    @Override // com.vivo.push.restructure.p490b.InterfaceC31741a
    /* renamed from: a */
    public final void mo127955a(PushConfig pushConfig) {
        if (pushConfig == null) {
            return;
        }
        this.f121563d = null;
        Context contextM127912b = C31723a.m127910a().m127912b();
        this.f121562c.m128083a("PUSH_CLIENT_CONFIG", (pushConfig.isAgreePrivacyStatement() ? 1 : 0) | (pushConfig.isOpenMultiUser() ? 1 : 0));
        C31788g.m128092a().execute(new RunnableC31745e(this, contextM127912b, pushConfig));
        this.f121563d = pushConfig;
    }
}
