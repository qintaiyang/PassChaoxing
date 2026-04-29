package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ga */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32031ga implements XMPushService.InterfaceC32138n {

    /* renamed from: a */
    private static boolean f122866a;

    /* renamed from: a */
    private int f122867a;

    /* renamed from: a */
    private Context f122868a;

    /* renamed from: b */
    private boolean f122869b;

    @Override // com.xiaomi.push.service.XMPushService.InterfaceC32138n
    /* renamed from: a */
    public void mo129831a() {
        m129827a(this.f122868a);
        if (this.f122869b && m129829a()) {
            AbstractC31818b.m128227a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            InterfaceC32035ge interfaceC32035geM129843a = C32034gd.m129842a(this.f122868a).m129843a();
            if (m129830a(interfaceC32035geM129843a)) {
                f122866a = true;
                C32032gb.m129833a(this.f122868a, interfaceC32035geM129843a);
            } else {
                AbstractC31818b.m128227a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
            }
        }
    }

    public C32031ga(Context context) {
        this.f122868a = context;
    }

    /* renamed from: a */
    private void m129827a(Context context) {
        this.f122869b = C32154ah.m130805a(context).m130817a(EnumC32041gk.TinyDataUploadSwitch.m129895a(), true);
        int iM130809a = C32154ah.m130805a(context).m130809a(EnumC32041gk.TinyDataUploadFrequency.m129895a(), 7200);
        this.f122867a = iM130809a;
        this.f122867a = Math.max(60, iM130809a);
    }

    /* renamed from: a */
    private boolean m129829a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f122868a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f122867a);
    }

    /* renamed from: a */
    private boolean m129830a(InterfaceC32035ge interfaceC32035ge) {
        if (!C31889au.m128680a(this.f122868a) || interfaceC32035ge == null || TextUtils.isEmpty(m129826a(this.f122868a.getPackageName())) || !new File(this.f122868a.getFilesDir(), "tiny_data.data").exists() || f122866a) {
            return false;
        }
        return !C32154ah.m130805a(this.f122868a).m130817a(EnumC32041gk.ScreenOnOrChargingTinyDataUploadSwitch.m129895a(), false) || C32084i.m130519a(this.f122868a) || C32084i.m130525b(this.f122868a);
    }

    /* renamed from: a */
    private String m129826a(String str) {
        if ("com.xiaomi.xmsf".equals(str)) {
            return "1000271";
        }
        return this.f122868a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    /* renamed from: a */
    public static void m129828a(boolean z11) {
        f122866a = z11;
    }
}
