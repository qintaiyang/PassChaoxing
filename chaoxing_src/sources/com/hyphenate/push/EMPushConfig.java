package com.hyphenate.push;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.hyphenate.util.EMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMPushConfig {

    /* renamed from: n */
    private static final String f105790n = "EMPushConfig";

    /* renamed from: a */
    private String f105791a;

    /* renamed from: b */
    private String f105792b;

    /* renamed from: c */
    private String f105793c;

    /* renamed from: d */
    private String f105794d;

    /* renamed from: e */
    private String f105795e;

    /* renamed from: f */
    private String f105796f;

    /* renamed from: g */
    private String f105797g;

    /* renamed from: h */
    private String f105798h;

    /* renamed from: i */
    private String f105799i;

    /* renamed from: j */
    private String f105800j;

    /* renamed from: k */
    private String f105801k;

    /* renamed from: l */
    private boolean f105802l;

    /* renamed from: m */
    private ArrayList<EMPushType> f105803m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private Context f105804a;

        /* renamed from: b */
        private String f105805b;

        /* renamed from: c */
        private String f105806c;

        /* renamed from: d */
        private String f105807d;

        /* renamed from: e */
        private String f105808e;

        /* renamed from: f */
        private String f105809f;

        /* renamed from: g */
        private String f105810g;

        /* renamed from: h */
        private String f105811h;

        /* renamed from: i */
        private String f105812i;

        /* renamed from: j */
        private String f105813j;

        /* renamed from: k */
        private String f105814k;

        /* renamed from: l */
        private String f105815l;

        /* renamed from: m */
        private boolean f105816m;

        /* renamed from: n */
        private ArrayList<EMPushType> f105817n;

        public Builder(Context context) {
            this.f105816m = false;
            this.f105817n = new ArrayList<>();
            this.f105804a = context.getApplicationContext();
        }

        public EMPushConfig build() {
            EMPushConfig eMPushConfig = new EMPushConfig();
            eMPushConfig.f105791a = this.f105805b;
            eMPushConfig.f105792b = this.f105806c;
            eMPushConfig.f105793c = this.f105807d;
            eMPushConfig.f105794d = this.f105808e;
            eMPushConfig.f105795e = this.f105809f;
            eMPushConfig.f105796f = this.f105810g;
            eMPushConfig.f105797g = this.f105811h;
            eMPushConfig.f105798h = this.f105812i;
            eMPushConfig.f105799i = this.f105813j;
            eMPushConfig.f105800j = this.f105814k;
            eMPushConfig.f105801k = this.f105815l;
            eMPushConfig.f105802l = this.f105816m;
            eMPushConfig.f105803m = this.f105817n;
            return eMPushConfig;
        }

        public Builder enableHWPush() throws PackageManager.NameNotFoundException {
            try {
                ApplicationInfo applicationInfo = this.f105804a.getPackageManager().getApplicationInfo(this.f105804a.getPackageName(), 128);
                String string = applicationInfo.metaData.getString(Constants.HUAWEI_HMS_CLIENT_APPID);
                this.f105806c = string;
                if (string == null || !string.contains("=")) {
                    this.f105806c = String.valueOf(applicationInfo.metaData.getInt(Constants.HUAWEI_HMS_CLIENT_APPID));
                } else {
                    this.f105806c = this.f105806c.split("=")[1];
                }
                this.f105817n.add(EMPushType.HMSPUSH);
                return this;
            } catch (PackageManager.NameNotFoundException e11) {
                e11.printStackTrace();
                return this;
            } catch (ArrayIndexOutOfBoundsException unused) {
                EMLog.m113211e(EMPushConfig.f105790n, "Huawei push meta-data: com.huawei.hms.client.appid value must be like this 'appid=xxxxxx'.");
                return this;
            } catch (NullPointerException unused2) {
                EMLog.m113211e(EMPushConfig.f105790n, "Huawei push must config meta-data: com.huawei.hms.client.appid in AndroidManifest.xml.");
                return this;
            }
        }

        public Builder enableHonorPush() {
            try {
                this.f105807d = String.valueOf(this.f105804a.getPackageManager().getApplicationInfo(this.f105804a.getPackageName(), 128).metaData.getInt("com.hihonor.push.app_id"));
                this.f105817n.add(EMPushType.HONORPUSH);
                return this;
            } catch (PackageManager.NameNotFoundException e11) {
                e11.printStackTrace();
                return this;
            } catch (NullPointerException unused) {
                EMLog.m113211e(EMPushConfig.f105790n, "Honor push must config meta-data: com.hihonor.push.app_id in AndroidManifest.xml.");
                return this;
            }
        }

        public Builder enableVivoPush(boolean z11) throws PackageManager.NameNotFoundException {
            try {
                ApplicationInfo applicationInfo = this.f105804a.getPackageManager().getApplicationInfo(this.f105804a.getPackageName(), 128);
                this.f105814k = applicationInfo.metaData.getInt("com.vivo.push.app_id") + "";
                this.f105815l = applicationInfo.metaData.getString("com.vivo.push.api_key");
                this.f105816m = z11;
                this.f105817n.add(EMPushType.VIVOPUSH);
                return this;
            } catch (PackageManager.NameNotFoundException e11) {
                EMLog.m113211e(EMPushConfig.f105790n, "NameNotFoundException: " + e11.getMessage());
                return this;
            }
        }

        public Builder enableFCM(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f105805b = str;
                this.f105817n.add(EMPushType.FCM);
                return this;
            }
            EMLog.m113211e(EMPushConfig.f105790n, "senderId can't be empty when enable FCM push !");
            return this;
        }

        public Builder enableMeiZuPush(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.f105810g = str;
                this.f105811h = str2;
                this.f105817n.add(EMPushType.MEIZUPUSH);
                return this;
            }
            EMLog.m113211e(EMPushConfig.f105790n, "appId or appKey can't be empty when enable MEIZU push !");
            return this;
        }

        public Builder enableMiPush(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.f105808e = str;
                this.f105809f = str2;
                this.f105817n.add(EMPushType.MIPUSH);
                return this;
            }
            EMLog.m113211e(EMPushConfig.f105790n, "appId or appKey can't be empty when enable MI push !");
            return this;
        }

        public Builder enableOppoPush(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.f105812i = str;
                this.f105813j = str2;
                this.f105817n.add(EMPushType.OPPOPUSH);
                return this;
            }
            EMLog.m113211e(EMPushConfig.f105790n, "appKey or appSecret can't be empty when enable OPPO push !");
            return this;
        }

        public Builder(Context context, EMPushConfig eMPushConfig) throws PackageManager.NameNotFoundException {
            this(context);
            if (eMPushConfig == null) {
                return;
            }
            if (eMPushConfig.f105803m.contains(EMPushType.MIPUSH)) {
                enableMiPush(eMPushConfig.f105794d, eMPushConfig.f105795e);
            }
            if (eMPushConfig.f105803m.contains(EMPushType.HMSPUSH)) {
                enableHWPush();
            }
            if (eMPushConfig.f105803m.contains(EMPushType.VIVOPUSH)) {
                enableVivoPush(eMPushConfig.f105802l);
            }
            if (eMPushConfig.f105803m.contains(EMPushType.OPPOPUSH)) {
                enableOppoPush(eMPushConfig.f105798h, eMPushConfig.f105799i);
            }
            if (eMPushConfig.f105803m.contains(EMPushType.MEIZUPUSH)) {
                enableMeiZuPush(eMPushConfig.f105796f, eMPushConfig.f105797g);
            }
            if (eMPushConfig.f105803m.contains(EMPushType.FCM)) {
                enableFCM(eMPushConfig.f105791a);
            }
            if (eMPushConfig.f105803m.contains(EMPushType.HONORPUSH)) {
                enableHonorPush();
            }
        }
    }

    private EMPushConfig() {
        this.f105802l = false;
    }

    public ArrayList<EMPushType> getEnabledPushTypes() {
        return this.f105803m;
    }

    public String getFcmSenderId() {
        return this.f105791a;
    }

    public String getHonorAppId() {
        return this.f105793c;
    }

    public String getHwAppId() {
        return this.f105792b;
    }

    public String getMiAppId() {
        return this.f105794d;
    }

    public String getMiAppKey() {
        return this.f105795e;
    }

    public String getMzAppId() {
        return this.f105796f;
    }

    public String getMzAppKey() {
        return this.f105797g;
    }

    public String getOppoAppKey() {
        return this.f105798h;
    }

    public String getOppoAppSecret() {
        return this.f105799i;
    }

    public String getVivoAppId() {
        return this.f105800j;
    }

    public String getVivoAppKey() {
        return this.f105801k;
    }

    public boolean isAgreePrivacyStatement() {
        return this.f105802l;
    }

    public String toString() {
        return "EMPushConfig{fcmSenderId='" + this.f105791a + "', hwAppId='" + this.f105792b + "', honorAppId='" + this.f105793c + "', miAppId='" + this.f105794d + "', miAppKey='" + this.f105795e + "', mzAppId='" + this.f105796f + "', mzAppKey='" + this.f105797g + "', oppoAppKey='" + this.f105798h + "', oppoAppSecret='" + this.f105799i + "', vivoAppId='" + this.f105800j + "', vivoAppKey='" + this.f105801k + "', enabledPushTypes=" + this.f105803m + '}';
    }
}
