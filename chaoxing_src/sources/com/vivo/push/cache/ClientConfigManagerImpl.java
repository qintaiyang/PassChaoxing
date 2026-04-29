package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.model.C31716a;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.ContextDelegate;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ClientConfigManagerImpl implements InterfaceC31651d {
    private static final String TAG = "ClientConfigManager";
    private static volatile ClientConfigManagerImpl sClientConfigManagerImpl;
    private C31648a mAppConfigSettings;
    private Context mContext;
    private C31652e mPushConfigSettings;

    public Set<String> getBlackEventList() {
        return null;
    }

    public boolean isDebug() {
        this.mAppConfigSettings.m127747c();
        return C31648a.m127736a(this.mAppConfigSettings.m127739b());
    }

    public static synchronized ClientConfigManagerImpl getInstance(Context context) {
        try {
            if (sClientConfigManagerImpl == null) {
                sClientConfigManagerImpl = new ClientConfigManagerImpl(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sClientConfigManagerImpl;
    }

    private void prepareAppConfig() {
        C31648a c31648a = this.mAppConfigSettings;
        if (c31648a == null) {
            this.mAppConfigSettings = new C31648a(this.mContext);
        } else {
            c31648a.m127747c();
        }
    }

    private C31652e preparePushConfigSettings() {
        C31652e c31652e = this.mPushConfigSettings;
        if (c31652e == null) {
            this.mPushConfigSettings = new C31652e(this.mContext);
        } else {
            c31652e.m127747c();
        }
        return this.mPushConfigSettings;
    }

    public void clearPush() {
        this.mAppConfigSettings.m127748d();
    }

    public Set<Long> getWhiteLogList() {
        HashSet hashSet = new HashSet();
        String valueByKey = getValueByKey("WLL");
        if (!TextUtils.isEmpty(valueByKey)) {
            for (String str : valueByKey.split(",")) {
                try {
                    hashSet.add(Long.valueOf(Long.parseLong(str)));
                } catch (Exception unused) {
                }
            }
        }
        C31802u.m128151d(TAG, " initWhiteLogList ".concat(String.valueOf(hashSet)));
        return hashSet;
    }

    private ClientConfigManagerImpl(Context context) {
        this.mContext = ContextDelegate.getContext(context);
        this.mAppConfigSettings = new C31648a(this.mContext);
        this.mPushConfigSettings = new C31652e(this.mContext);
    }

    public String getSuitTag() {
        return preparePushConfigSettings().m127751c("CSPT");
    }

    public String getValueByKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.mPushConfigSettings.m127747c();
        return this.mPushConfigSettings.m127751c(str);
    }

    public boolean isCancleBroadcastReceiver() throws NumberFormatException {
        int i11;
        String strM127751c = preparePushConfigSettings().m127751c("PSM");
        if (!TextUtils.isEmpty(strM127751c)) {
            try {
                i11 = Integer.parseInt(strM127751c);
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
        } else {
            i11 = 0;
        }
        if ((i11 & 4) == 0) {
            return false;
        }
        return true;
    }

    public boolean isEnablePush() {
        prepareAppConfig();
        C31716a c31716aM127741c = this.mAppConfigSettings.m127741c(this.mContext.getPackageName());
        if (c31716aM127741c != null) {
            return "1".equals(c31716aM127741c.m127900b());
        }
        return true;
    }

    @Override // com.vivo.push.cache.InterfaceC31651d
    public boolean isInBlackList(long j11) {
        String strM127751c = preparePushConfigSettings().m127751c("BL");
        if (!TextUtils.isEmpty(strM127751c)) {
            for (String str : strM127751c.split(",")) {
                try {
                } catch (NumberFormatException e11) {
                    e11.printStackTrace();
                }
                if (!TextUtils.isEmpty(str) && Long.parseLong(str) == j11) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isDebug(int i11) {
        return C31648a.m127736a(i11);
    }
}
