package com.umeng.message.proguard;

import android.app.Application;
import android.content.ContentResolver;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import com.fanzhou.document.SpeechInfo;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.umzid.Spy;
import com.umeng.umzid.ZIDManager;
import io.agora.rtc2.internal.CommonUtility;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p1096xr.C41468i;
import p502d2.C32377b;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.g7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31106g7 extends AbstractC31103g4 {

    /* renamed from: c */
    public static final AtomicInteger f119922c = new AtomicInteger(0);

    /* renamed from: a */
    public final EnumC31232s1 f119923a;

    /* renamed from: b */
    public volatile boolean f119924b = false;

    @Override // com.umeng.message.proguard.AbstractC31103g4
    /* renamed from: a */
    public final C31119h9 mo126732a(C31093f5 c31093f5) {
        try {
            try {
                JSONObject jSONObjectM126735b = m126735b(c31093f5);
                if (jSONObjectM126735b == null) {
                    return new C31119h9(this.f119923a, "request ad failure.");
                }
                int iOptInt = jSONObjectM126735b.optInt("code", -1);
                if (iOptInt != 0) {
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("sid:", jSONObjectM126735b.optString("sid", ""), " code:", Integer.valueOf(iOptInt), " msg:", jSONObjectM126735b.optString("msg", "")));
                    return new C31119h9(this.f119923a, "no ad, code:" + iOptInt);
                }
                int iOptInt2 = jSONObjectM126735b.optInt("after_clk");
                if (iOptInt2 >= 1 && iOptInt2 <= 6 && iOptInt2 != 5) {
                    C31119h9 c31119h9 = new C31119h9(jSONObjectM126735b);
                    C31132j0.m126755a().getClass();
                    if (!C31132j0.m126756a(c31119h9)) {
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("pre check false"));
                        C31132j0.m126755a().getClass();
                        AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, PushConstants.DOWN_LOAD_LARGE_ICON_ERROR));
                        return null;
                    }
                    EnumC31232s1 enumC31232s1 = c31119h9.f119944a;
                    if (enumC31232s1 == null) {
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("ad type = null. error"));
                        return null;
                    }
                    if (this.f119923a == enumC31232s1) {
                        c31119h9.f119952i = System.currentTimeMillis();
                        return c31119h9;
                    }
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("ad type not match req:" + this.f119923a + " resp:" + enumC31232s1));
                    return null;
                }
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("after_clk error:", Integer.valueOf(iOptInt2)));
                return null;
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("load fail:", th2.getMessage()));
                return null;
            }
        } catch (Throwable th3) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("load ad ", th3.getMessage()));
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(37:24|(4:26|134|27|28)|29|(1:31)|32|(1:34)|35|(6:132|36|37|128|38|39)|(3:137|40|41)|45|46|(1:48)|49|122|50|53|(4:55|120|56|(2:60|(5:62|124|63|(1:67)|68)(1:69))(0))(0)|70|(1:72)|73|(1:75)|76|130|77|78|(1:80)(1:81)|82|(1:84)|85|126|86|87|(2:89|(2:91|(1:93))(1:94))|(4:96|(2:98|(1:100)(1:101))|102|(2:104|(1:106)(1:107)))|108|109|110) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ef, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cc A[Catch: all -> 0x004b, TryCatch #8 {all -> 0x004b, blocks: (B:7:0x002e, B:9:0x0034, B:14:0x004e, B:16:0x0058, B:19:0x006f, B:21:0x007d, B:24:0x0094, B:26:0x009e, B:28:0x00bb, B:29:0x00c1, B:31:0x00ec, B:32:0x00f1, B:34:0x0104, B:35:0x0108, B:46:0x017e, B:48:0x01cc, B:49:0x01d6, B:50:0x01ea, B:55:0x01fa, B:56:0x020a, B:60:0x0213, B:62:0x021d, B:68:0x0247, B:70:0x0275, B:72:0x0285, B:73:0x0288, B:76:0x0292, B:78:0x02a9, B:82:0x02bc, B:85:0x02d6, B:86:0x02f6, B:87:0x02fd, B:89:0x0307, B:91:0x0313, B:93:0x0319, B:94:0x0323, B:96:0x032e, B:98:0x0339, B:101:0x033f, B:102:0x034f, B:104:0x0358, B:107:0x035e, B:108:0x036e, B:81:0x02b8), top: B:136:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fa A[Catch: all -> 0x004b, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x004b, blocks: (B:7:0x002e, B:9:0x0034, B:14:0x004e, B:16:0x0058, B:19:0x006f, B:21:0x007d, B:24:0x0094, B:26:0x009e, B:28:0x00bb, B:29:0x00c1, B:31:0x00ec, B:32:0x00f1, B:34:0x0104, B:35:0x0108, B:46:0x017e, B:48:0x01cc, B:49:0x01d6, B:50:0x01ea, B:55:0x01fa, B:56:0x020a, B:60:0x0213, B:62:0x021d, B:68:0x0247, B:70:0x0275, B:72:0x0285, B:73:0x0288, B:76:0x0292, B:78:0x02a9, B:82:0x02bc, B:85:0x02d6, B:86:0x02f6, B:87:0x02fd, B:89:0x0307, B:91:0x0313, B:93:0x0319, B:94:0x0323, B:96:0x032e, B:98:0x0339, B:101:0x033f, B:102:0x034f, B:104:0x0358, B:107:0x035e, B:108:0x036e, B:81:0x02b8), top: B:136:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0285 A[Catch: all -> 0x004b, TryCatch #8 {all -> 0x004b, blocks: (B:7:0x002e, B:9:0x0034, B:14:0x004e, B:16:0x0058, B:19:0x006f, B:21:0x007d, B:24:0x0094, B:26:0x009e, B:28:0x00bb, B:29:0x00c1, B:31:0x00ec, B:32:0x00f1, B:34:0x0104, B:35:0x0108, B:46:0x017e, B:48:0x01cc, B:49:0x01d6, B:50:0x01ea, B:55:0x01fa, B:56:0x020a, B:60:0x0213, B:62:0x021d, B:68:0x0247, B:70:0x0275, B:72:0x0285, B:73:0x0288, B:76:0x0292, B:78:0x02a9, B:82:0x02bc, B:85:0x02d6, B:86:0x02f6, B:87:0x02fd, B:89:0x0307, B:91:0x0313, B:93:0x0319, B:94:0x0323, B:96:0x032e, B:98:0x0339, B:101:0x033f, B:102:0x034f, B:104:0x0358, B:107:0x035e, B:108:0x036e, B:81:0x02b8), top: B:136:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02b8 A[Catch: all -> 0x004b, TryCatch #8 {all -> 0x004b, blocks: (B:7:0x002e, B:9:0x0034, B:14:0x004e, B:16:0x0058, B:19:0x006f, B:21:0x007d, B:24:0x0094, B:26:0x009e, B:28:0x00bb, B:29:0x00c1, B:31:0x00ec, B:32:0x00f1, B:34:0x0104, B:35:0x0108, B:46:0x017e, B:48:0x01cc, B:49:0x01d6, B:50:0x01ea, B:55:0x01fa, B:56:0x020a, B:60:0x0213, B:62:0x021d, B:68:0x0247, B:70:0x0275, B:72:0x0285, B:73:0x0288, B:76:0x0292, B:78:0x02a9, B:82:0x02bc, B:85:0x02d6, B:86:0x02f6, B:87:0x02fd, B:89:0x0307, B:91:0x0313, B:93:0x0319, B:94:0x0323, B:96:0x032e, B:98:0x0339, B:101:0x033f, B:102:0x034f, B:104:0x0358, B:107:0x035e, B:108:0x036e, B:81:0x02b8), top: B:136:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0307 A[Catch: all -> 0x004b, TryCatch #8 {all -> 0x004b, blocks: (B:7:0x002e, B:9:0x0034, B:14:0x004e, B:16:0x0058, B:19:0x006f, B:21:0x007d, B:24:0x0094, B:26:0x009e, B:28:0x00bb, B:29:0x00c1, B:31:0x00ec, B:32:0x00f1, B:34:0x0104, B:35:0x0108, B:46:0x017e, B:48:0x01cc, B:49:0x01d6, B:50:0x01ea, B:55:0x01fa, B:56:0x020a, B:60:0x0213, B:62:0x021d, B:68:0x0247, B:70:0x0275, B:72:0x0285, B:73:0x0288, B:76:0x0292, B:78:0x02a9, B:82:0x02bc, B:85:0x02d6, B:86:0x02f6, B:87:0x02fd, B:89:0x0307, B:91:0x0313, B:93:0x0319, B:94:0x0323, B:96:0x032e, B:98:0x0339, B:101:0x033f, B:102:0x034f, B:104:0x0358, B:107:0x035e, B:108:0x036e, B:81:0x02b8), top: B:136:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x032e A[Catch: all -> 0x004b, TryCatch #8 {all -> 0x004b, blocks: (B:7:0x002e, B:9:0x0034, B:14:0x004e, B:16:0x0058, B:19:0x006f, B:21:0x007d, B:24:0x0094, B:26:0x009e, B:28:0x00bb, B:29:0x00c1, B:31:0x00ec, B:32:0x00f1, B:34:0x0104, B:35:0x0108, B:46:0x017e, B:48:0x01cc, B:49:0x01d6, B:50:0x01ea, B:55:0x01fa, B:56:0x020a, B:60:0x0213, B:62:0x021d, B:68:0x0247, B:70:0x0275, B:72:0x0285, B:73:0x0288, B:76:0x0292, B:78:0x02a9, B:82:0x02bc, B:85:0x02d6, B:86:0x02f6, B:87:0x02fd, B:89:0x0307, B:91:0x0313, B:93:0x0319, B:94:0x0323, B:96:0x032e, B:98:0x0339, B:101:0x033f, B:102:0x034f, B:104:0x0358, B:107:0x035e, B:108:0x036e, B:81:0x02b8), top: B:136:0x002e }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject m126735b(C31093f5 c31093f5) {
        Application application;
        String str;
        float fRound;
        int i11;
        boolean z11;
        String strM126818a;
        String uMId;
        JSONObject jSONObjectM126799a;
        int i12;
        String tag;
        double dPow;
        float f11;
        if (this.f119924b) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("ad load too frequency"));
            return null;
        }
        this.f119924b = true;
        try {
            if (AbstractC31137j5.m126764c()) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("silent mode skipped!"));
                this.f119924b = false;
                return null;
            }
            if (TextUtils.isEmpty(c31093f5.f119898a.f119897a)) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("config error! please setSlotId"));
                this.f119924b = false;
                return null;
            }
            Application applicationM126817a = AbstractC31236s5.m126817a();
            String appkey = UMUtils.getAppkey(applicationM126817a);
            if (TextUtils.isEmpty(appkey)) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("appkey empty! please call UMConfigure.init(...)"));
                this.f119924b = false;
                return null;
            }
            String zid = UMUtils.getZid(applicationM126817a);
            if (TextUtils.isEmpty(zid)) {
                AtomicReference atomicReference = new AtomicReference();
                try {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    ZIDManager.getInstance().init(applicationM126817a, appkey, new C31105g6(atomicReference, countDownLatch));
                    countDownLatch.await(5L, TimeUnit.SECONDS);
                } catch (Throwable unused) {
                }
                zid = (String) atomicReference.get();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slot_id", c31093f5.f119898a.f119897a);
            jSONObject.put("v", "6.0");
            jSONObject.put("ts", System.currentTimeMillis());
            String[] networkAccessMode = UMUtils.getNetworkAccessMode(applicationM126817a);
            if (TextUtils.isEmpty(networkAccessMode[0])) {
                networkAccessMode[0] = "Unknown";
            }
            jSONObject.put(C30777bt.f117940Q, networkAccessMode[0]);
            if (TextUtils.isEmpty(AbstractC31160l6.f120066b)) {
                AbstractC31160l6.f120066b = Build.MODEL;
            }
            jSONObject.put(Constants.KEY_MODEL, AbstractC31160l6.f120066b);
            jSONObject.put("brand", AbstractC31160l6.m126771a());
            jSONObject.put("osv", Build.VERSION.RELEASE);
            jSONObject.put("os", "android");
            Point pointM126814a = AbstractC31231s0.m126814a(applicationM126817a);
            jSONObject.put(SpeechInfo.WORD, pointM126814a.x);
            jSONObject.put("h", pointM126814a.y);
            try {
                DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
                str = appkey;
                try {
                    dPow = Math.pow(pointM126814a.x / displayMetrics.xdpi, 2.0d);
                    f11 = pointM126814a.y / displayMetrics.ydpi;
                    application = applicationM126817a;
                } catch (Throwable unused2) {
                    application = applicationM126817a;
                }
            } catch (Throwable unused3) {
                application = applicationM126817a;
                str = appkey;
            }
            try {
                fRound = Math.round(Math.sqrt(dPow + Math.pow(f11, 2.0d)) * 100.0d) / 100.0f;
            } catch (Throwable unused4) {
                fRound = 0.0f;
                jSONObject.put("s", fRound);
                jSONObject.put(com.tencent.connect.common.Constants.PARAM_APP_VER, UMUtils.getAppVersionName(application));
                jSONObject.put(com.tencent.connect.common.Constants.PARAM_PKG_NAME, application.getPackageName());
                jSONObject.put("app_name", UMUtils.getAppName(application));
                String str2 = str;
                jSONObject.put(C32377b.f125354h, str2);
                jSONObject.put("sdk_ver", AbstractC31235s4.f120230a);
                jSONObject.put(C30761bd.f117865d, m126734a(application));
                boolean z12 = c31093f5.f119900c;
                jSONObject.put("render", 0);
                if (!TextUtils.isEmpty(AbstractC31160l6.m126773b())) {
                }
                C31118h8 c31118h8M126746b = C31118h8.m126746b();
                i11 = Integer.parseInt(C31240s9.m126818a(c31118h8M126746b.f119942a.m126820a("as"), String.valueOf(0)));
                if (i11 != 1) {
                }
                strM126818a = C31240s9.m126818a(c31118h8M126746b.f119942a.m126820a("et"), "");
                if (!TextUtils.isEmpty(strM126818a)) {
                }
                uMId = UMUtils.getUMId(application);
                if (uMId == null) {
                }
                jSONObject.put("umid", uMId);
                jSONObject.put(C41468i.f150785a, DeviceConfig.getOaid(application));
                jSONObject.put("idfa", DeviceConfig.getIdfa(application));
                String imeiNew = DeviceConfig.getImeiNew(application);
                jSONObject.put("u2", !TextUtils.isEmpty(imeiNew) ? null : UMUtils.MD5(imeiNew));
                jSONObject.put("imei", DeviceConfig.getImeiNew(application));
                jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(application));
                if (zid == null) {
                }
                jSONObject.put(C30777bt.f117988al, zid);
                Pair pairM126759a = AbstractC31137j5.m126759a();
                jSONObject.put("b_mark", pairM126759a.first);
                jSONObject.put("u_mark", pairM126759a.second);
                jSONObjectM126799a = AbstractC31216q7.m126799a(jSONObject, AbstractC31235s4.f120231b, str2);
                jSONObjectM126799a.put("slot_id", c31093f5.f119898a.f119897a);
                if (jSONObjectM126799a.optInt("code", -1) == 0) {
                }
                if (z11) {
                }
                int iOptInt = jSONObjectM126799a.optInt("as");
                int iOptInt2 = jSONObjectM126799a.optInt(C37307a.f137773r);
                C31240s9.m126819b(c31118h8M126746b.f119942a.m126820a("as"), String.valueOf(iOptInt));
                C31240s9.m126819b(c31118h8M126746b.f119942a.m126820a(C37307a.f137773r), String.valueOf(iOptInt2));
                return jSONObjectM126799a;
            }
            jSONObject.put("s", fRound);
            jSONObject.put(com.tencent.connect.common.Constants.PARAM_APP_VER, UMUtils.getAppVersionName(application));
            jSONObject.put(com.tencent.connect.common.Constants.PARAM_PKG_NAME, application.getPackageName());
            jSONObject.put("app_name", UMUtils.getAppName(application));
            String str22 = str;
            jSONObject.put(C32377b.f125354h, str22);
            jSONObject.put("sdk_ver", AbstractC31235s4.f120230a);
            jSONObject.put(C30761bd.f117865d, m126734a(application));
            boolean z122 = c31093f5.f119900c;
            jSONObject.put("render", 0);
            if (!TextUtils.isEmpty(AbstractC31160l6.m126773b())) {
                jSONObject.put("ui_ver", AbstractC31160l6.m126773b());
            }
            C31118h8 c31118h8M126746b2 = C31118h8.m126746b();
            i11 = Integer.parseInt(C31240s9.m126818a(c31118h8M126746b2.f119942a.m126820a("as"), String.valueOf(0)));
            if (i11 != 1) {
                try {
                    i12 = Integer.parseInt(C31240s9.m126818a(c31118h8M126746b2.f119942a.m126820a(C37307a.f137773r), String.valueOf(0)));
                } catch (Exception unused5) {
                    i12 = 0;
                }
                if (i12 > 0) {
                    AtomicInteger atomicInteger = f119922c;
                    if (atomicInteger.getAndIncrement() % i12 == 0) {
                        atomicInteger.set(1);
                        z11 = z122;
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("get tag start"));
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        try {
                            tag = Spy.getTag(application);
                        } catch (Throwable unused6) {
                            tag = null;
                        }
                        if (tag == null) {
                            tag = "";
                        }
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("get tag consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
                        jSONObject.put("at", tag);
                    } else {
                        z11 = z122;
                    }
                }
            }
            strM126818a = C31240s9.m126818a(c31118h8M126746b2.f119942a.m126820a("et"), "");
            if (!TextUtils.isEmpty(strM126818a)) {
                jSONObject.put("et", strM126818a);
            }
            uMId = UMUtils.getUMId(application);
            if (uMId == null) {
                uMId = "";
            }
            jSONObject.put("umid", uMId);
            jSONObject.put(C41468i.f150785a, DeviceConfig.getOaid(application));
            jSONObject.put("idfa", DeviceConfig.getIdfa(application));
            String imeiNew2 = DeviceConfig.getImeiNew(application);
            jSONObject.put("u2", !TextUtils.isEmpty(imeiNew2) ? null : UMUtils.MD5(imeiNew2));
            jSONObject.put("imei", DeviceConfig.getImeiNew(application));
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(application));
            if (zid == null) {
                zid = "";
            }
            jSONObject.put(C30777bt.f117988al, zid);
            Pair pairM126759a2 = AbstractC31137j5.m126759a();
            jSONObject.put("b_mark", pairM126759a2.first);
            jSONObject.put("u_mark", pairM126759a2.second);
            jSONObjectM126799a = AbstractC31216q7.m126799a(jSONObject, AbstractC31235s4.f120231b, str22);
            jSONObjectM126799a.put("slot_id", c31093f5.f119898a.f119897a);
            if (jSONObjectM126799a.optInt("code", -1) == 0) {
                String strOptString = jSONObjectM126799a.optString("et");
                if (strOptString.length() > 2048) {
                    C31240s9.m126819b(c31118h8M126746b2.f119942a.m126820a("et"), "");
                } else if (!TextUtils.equals(strOptString, strM126818a)) {
                    C31240s9.m126819b(c31118h8M126746b2.f119942a.m126820a("et"), strOptString);
                }
            }
            if (z11) {
                int iOptInt3 = jSONObjectM126799a.optInt("cfg_interval", -1);
                if (iOptInt3 != -1) {
                    long j11 = iOptInt3;
                    if (j11 > 0) {
                        C31240s9.m126819b(c31118h8M126746b2.f119942a.m126820a("interval"), String.valueOf(j11));
                    }
                }
                int iOptInt4 = jSONObjectM126799a.optInt("cfg_start", -1);
                if (iOptInt4 != -1) {
                    long j12 = iOptInt4;
                    if (j12 > 0) {
                        C31240s9.m126819b(c31118h8M126746b2.f119942a.m126820a("delay"), String.valueOf(j12));
                    }
                }
            }
            int iOptInt5 = jSONObjectM126799a.optInt("as");
            int iOptInt22 = jSONObjectM126799a.optInt(C37307a.f137773r);
            C31240s9.m126819b(c31118h8M126746b2.f119942a.m126820a("as"), String.valueOf(iOptInt5));
            C31240s9.m126819b(c31118h8M126746b2.f119942a.m126820a(C37307a.f137773r), String.valueOf(iOptInt22));
            return jSONObjectM126799a;
        } finally {
        }
    }

    public C31106g7(EnumC31232s1 enumC31232s1) {
        this.f119923a = enumC31232s1;
    }

    /* renamed from: a */
    public static String m126734a(Application application) {
        if (AbstractC31137j5.m126762a(application)) {
            return AbstractC31137j5.m126763b();
        }
        String string = null;
        try {
            ContentResolver contentResolver = application.getContentResolver();
            int i11 = AbstractC31243t1.f120242a;
            StringBuilder sb2 = new StringBuilder(CommonUtility.PREFIX_URI);
            sb2.append(application.getPackageName() + ".umeng.union");
            sb2.append("/ua");
            Cursor cursorQuery = contentResolver.query(Uri.parse(sb2.toString()), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(cursorQuery.getColumnIndex(C30761bd.f117865d));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable unused) {
        }
        return string == null ? "" : string;
    }
}
