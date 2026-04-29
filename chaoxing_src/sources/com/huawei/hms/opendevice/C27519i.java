package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.opendevice.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27519i extends PushPreferences {

    /* renamed from: c */
    private static final String f103461c = "i";

    /* renamed from: b */
    private Context f103462b;

    /* renamed from: a */
    public static C27519i m110653a(Context context) {
        return new C27519i(context);
    }

    /* renamed from: b */
    public String m110657b(String str) {
        try {
            return TextUtils.isEmpty(str) ? m110654a("token_info_v2") : m110654a(str);
        } catch (Exception e11) {
            HMSLog.m112534e(f103461c, "getSecureData" + e11.getMessage());
            return "";
        }
    }

    private C27519i(Context context) {
        super(context, "push_client_self_info");
        this.f103462b = context;
    }

    /* renamed from: a */
    public String m110654a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return PushEncrypter.decrypter(this.f103462b, getString(str));
        } catch (Exception e11) {
            HMSLog.m112534e(f103461c, "getSecureData" + e11.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public boolean m110659c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return removeKey("token_info_v2");
            }
            return removeKey(str);
        } catch (Exception e11) {
            HMSLog.m112534e(f103461c, "removeToken" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public boolean m110656a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return saveString(str, PushEncrypter.encrypter(this.f103462b, str2));
        } catch (Exception e11) {
            HMSLog.m112534e(f103461c, "saveSecureData" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public boolean m110658b(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return m110656a("token_info_v2", str2);
            }
            return m110656a(str, str2);
        } catch (Exception e11) {
            HMSLog.m112534e(f103461c, "saveSecureData" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public void m110655a() {
        Map<String, ?> all = getAll();
        if (all.isEmpty() || all.keySet().isEmpty()) {
            return;
        }
        for (String str : all.keySet()) {
            if (!"push_kit_auto_init_enabled".equals(str) && !"_proxy_init".equals(str)) {
                removeKey(str);
            }
        }
    }
}
