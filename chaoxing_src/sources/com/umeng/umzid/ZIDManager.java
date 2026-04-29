package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.fanzhou.scholarship.p293ui.C26024o;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import org.joda.time.DateTimeConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ZIDManager {

    /* renamed from: d */
    public static ZIDManager f120907d;

    /* renamed from: a */
    public boolean f120908a = false;

    /* renamed from: b */
    public boolean f120909b = false;

    /* renamed from: c */
    public boolean f120910c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.umeng.umzid.ZIDManager$a */
    public class RunnableC31489a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f120911a;

        /* renamed from: b */
        public final /* synthetic */ IZIDCompletionCallback f120912b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC31489a(Context context, IZIDCompletionCallback iZIDCompletionCallback) {
            this.f120911a = context;
            this.f120912b = iZIDCompletionCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM127208a = ZIDManager.m127208a(ZIDManager.this, this.f120911a);
            if (TextUtils.isEmpty(strM127208a)) {
                IZIDCompletionCallback iZIDCompletionCallback = this.f120912b;
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1002", "获取zid失败");
                }
            } else {
                IZIDCompletionCallback iZIDCompletionCallback2 = this.f120912b;
                if (iZIDCompletionCallback2 != null) {
                    iZIDCompletionCallback2.onSuccess(strM127208a);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.umeng.umzid.ZIDManager$b */
    public class RunnableC31490b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f120914a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC31490b(Context context) {
            this.f120914a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ZIDManager.this.m127211b(this.f120914a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.umeng.umzid.ZIDManager$c */
    public class RunnableC31491c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f120916a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC31491c(Context context) {
            this.f120916a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ZIDManager.m127208a(ZIDManager.this, this.f120916a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public final void m127210a(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("com.uyumao.sdk.UYMManager");
            Method declaredMethod2 = cls.getDeclaredMethod("getInstance", null);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(cls, null)) == null || (declaredMethod = cls.getDeclaredMethod("init", Context.class)) == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(objInvoke, context);
        } catch (Exception unused) {
        }
    }

    public synchronized String getZID(Context context) {
        if (context == null) {
            return "";
        }
        Context applicationContext = context.getApplicationContext();
        String strM127226d = C31495d.m127226d(applicationContext);
        if (!TextUtils.isEmpty(strM127226d)) {
            return strM127226d;
        }
        C31494c.m127216a(new RunnableC31491c(applicationContext));
        return "";
    }

    public synchronized void init(Context context, String str, IZIDCompletionCallback iZIDCompletionCallback) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        boolean zM127233h = C31495d.m127233h(context);
        this.f120910c = zM127233h;
        if (zM127233h) {
            if (context == null) {
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1001", "传入参数Context为null");
                }
                return;
            }
            if (TextUtils.isEmpty(str)) {
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1003", "传入参数appkey为空");
                }
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && str != null && !TextUtils.isEmpty(str) && (sharedPreferencesM127212a = C31492a.m127212a(applicationContext)) != null && (editorEdit = sharedPreferencesM127212a.edit()) != null) {
                editorEdit.putString("appkey", str).commit();
            }
            String strM127226d = C31495d.m127226d(applicationContext);
            if (strM127226d == null || TextUtils.isEmpty(strM127226d)) {
                C31494c.m127216a(new RunnableC31489a(applicationContext, iZIDCompletionCallback));
            } else {
                C31494c.m127216a(new RunnableC31490b(applicationContext));
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onSuccess(strM127226d);
                }
            }
            SharedPreferences sharedPreferencesM127212a2 = C31492a.m127212a(context);
            if (TextUtils.isEmpty(sharedPreferencesM127212a2 != null ? sharedPreferencesM127212a2.getString("uuid", "") : "")) {
                String string = "";
                SharedPreferences sharedPreferencesM127212a3 = C31492a.m127212a(context);
                try {
                    string = UUID.randomUUID().toString();
                } catch (Throwable unused) {
                }
                if (sharedPreferencesM127212a3 != null) {
                    sharedPreferencesM127212a3.edit().putString("uuid", string).commit();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[Catch: all -> 0x006b, TryCatch #2 {all -> 0x006b, blocks: (B:6:0x000f, B:10:0x001c, B:25:0x0064, B:28:0x006e, B:32:0x007f, B:34:0x009f, B:36:0x00ad, B:38:0x00c3, B:39:0x00c6, B:41:0x00d3, B:42:0x00d6, B:44:0x00e3, B:45:0x00e6, B:23:0x005f), top: B:57:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f A[Catch: all -> 0x006b, TryCatch #2 {all -> 0x006b, blocks: (B:6:0x000f, B:10:0x001c, B:25:0x0064, B:28:0x006e, B:32:0x007f, B:34:0x009f, B:36:0x00ad, B:38:0x00c3, B:39:0x00c6, B:41:0x00d3, B:42:0x00d6, B:44:0x00e3, B:45:0x00e6, B:23:0x005f), top: B:57:0x000f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ String m127208a(ZIDManager zIDManager, Context context) {
        String id2;
        Throwable th2;
        JSONObject jSONObject;
        String strM127220b;
        String strM127213a;
        String strOptString = null;
        if (zIDManager.f120908a) {
            return null;
        }
        zIDManager.f120908a = true;
        JSONObject jSONObject2 = new JSONObject();
        try {
            id2 = Spy.getID();
        } finally {
            try {
                return strOptString;
            } finally {
            }
        }
        if (TextUtils.isEmpty(id2)) {
            return null;
        }
        jSONObject2.put("z", id2);
        String strM127228e = C31495d.m127228e(context);
        jSONObject2.put(C30777bt.f117924A, strM127228e);
        String strM127230f = C31495d.m127230f(context);
        jSONObject2.put(C26024o.f99856g, strM127230f);
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("vpn_pxy", C31495d.m127234i(context));
                jSONObject.put("wifi_pxy", C31495d.m127235j(context));
                jSONObject.put("double", C31495d.m127232g(context));
            } catch (Throwable th3) {
                th2 = th3;
                th2.printStackTrace();
                if (jSONObject != null) {
                }
                zIDManager.m127209a(context, jSONObject2);
                strM127220b = C31495d.m127220b(context);
                if (strM127220b.length() <= 0) {
                }
                strM127213a = C31492a.m127213a(strM127220b + "/anti/postZdata", jSONObject2.toString());
                if (!TextUtils.isEmpty(strM127213a)) {
                }
                zIDManager.m127210a(context);
                return strOptString;
            }
        } catch (Throwable th4) {
            th2 = th4;
            jSONObject = null;
        }
        if (jSONObject != null) {
            jSONObject2.put("anti", jSONObject);
        }
        zIDManager.m127209a(context, jSONObject2);
        strM127220b = C31495d.m127220b(context);
        if (strM127220b.length() <= 0) {
            strM127220b = "https://utoken.umeng.com";
        }
        strM127213a = C31492a.m127213a(strM127220b + "/anti/postZdata", jSONObject2.toString());
        if (!TextUtils.isEmpty(strM127213a)) {
            JSONObject jSONObject3 = new JSONObject(strM127213a);
            if (jSONObject3.optBoolean("suc")) {
                C31495d.m127231f(context, id2);
                C31495d.m127219a(context, strM127228e);
                C31495d.m127222b(context, strM127230f);
                strOptString = jSONObject3.optString("aaid");
                if (!TextUtils.isEmpty(strOptString)) {
                    C31495d.m127229e(context, strOptString);
                }
                String strOptString2 = jSONObject3.optString("uabc");
                if (!TextUtils.isEmpty(strOptString2)) {
                    C31495d.m127227d(context, strOptString2);
                }
                String strOptString3 = jSONObject3.optString("resetToken");
                if (!TextUtils.isEmpty(strOptString3)) {
                    C31495d.m127224c(context, strOptString3);
                }
            }
        }
        zIDManager.m127210a(context);
        return strOptString;
    }

    public static synchronized ZIDManager getInstance() {
        try {
            if (f120907d == null) {
                f120907d = new ZIDManager();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f120907d;
    }

    public static String getSDKVersion() {
        return "1.8.7.2";
    }

    public static void configureDomain(Context context, String str) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        String strM127221b = C31495d.m127221b(str);
        if (context != null && strM127221b != null && !TextUtils.isEmpty(strM127221b) && (sharedPreferencesM127212a = C31492a.m127212a(context)) != null && (editorEdit = sharedPreferencesM127212a.edit()) != null) {
            editorEdit.putString("inputDomain", strM127221b).commit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject m127209a(Context context, JSONObject jSONObject) throws JSONException, NoSuchMethodException, SecurityException {
        Locale locale;
        int rawOffset;
        Object obj;
        String string;
        Object obj2;
        Object objValueOf;
        Object country;
        SharedPreferences sharedPreferencesM127212a;
        Class<?> cls;
        Method declaredMethod;
        Object obj3 = "";
        jSONObject.putOpt("z_v", Spy.getVersion());
        jSONObject.putOpt("a_id", C31495d.m127217a(context));
        jSONObject.putOpt("os_v", Build.VERSION.RELEASE);
        Object string2 = null;
        if (context == null) {
            rawOffset = 8;
        } else {
            try {
                Configuration configuration = new Configuration();
                configuration.setToDefaults();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                locale = configuration.locale;
            } catch (Throwable unused) {
                locale = null;
            }
            if (locale == null) {
                try {
                    locale = Locale.getDefault();
                } catch (Throwable unused2) {
                }
            }
            Calendar calendar = Calendar.getInstance(locale);
            if (calendar != null) {
                rawOffset = calendar.getTimeZone().getRawOffset() / DateTimeConstants.MILLIS_PER_HOUR;
            }
        }
        jSONObject.putOpt("tz", Integer.valueOf(rawOffset));
        jSONObject.putOpt(NBSSpanMetricUnit.Minute, Build.MODEL);
        try {
            cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            declaredMethod = cls.getDeclaredMethod("getImeiNew", Context.class);
        } catch (Throwable unused3) {
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, context);
            obj = (objInvoke == null || !(objInvoke instanceof String)) ? "" : (String) objInvoke;
        }
        jSONObject.putOpt("im", obj);
        try {
            Method declaredMethod2 = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod2.setAccessible(true);
            string = declaredMethod2.invoke(null, "net.hostname").toString();
            if (string != null) {
                try {
                    if (!string.equalsIgnoreCase("")) {
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            messageDigest.update(string.getBytes());
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuffer stringBuffer = new StringBuffer();
                            for (byte b11 : bArrDigest) {
                                stringBuffer.append(Integer.toHexString(b11 & 255));
                            }
                            string = stringBuffer.toString();
                        } catch (Throwable unused4) {
                            string = "";
                        }
                    }
                } catch (Exception unused5) {
                }
            }
        } catch (Exception unused6) {
            string = null;
        }
        jSONObject.putOpt(AdvanceSetting.HEAD_UP_NOTIFICATION, string);
        jSONObject.putOpt("s_v", "1.8.7.2");
        jSONObject.putOpt("pkg", context == null ? null : context.getPackageName());
        jSONObject.putOpt(CommonNetImpl.SHARETYPE, "Android");
        SharedPreferences sharedPreferencesM127212a2 = C31492a.m127212a(context);
        jSONObject.putOpt("uid", sharedPreferencesM127212a2 != null ? sharedPreferencesM127212a2.getString("uuid", "") : "");
        jSONObject.putOpt("s_id", "umeng");
        try {
            obj2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e11) {
            e11.printStackTrace();
            obj2 = null;
        }
        jSONObject.putOpt("a_v", obj2);
        try {
            objValueOf = String.valueOf(context.getPackageManager().getApplicationLabel(context.getApplicationInfo()));
        } catch (Exception e12) {
            e12.printStackTrace();
            objValueOf = null;
        }
        jSONObject.putOpt("a_n", objValueOf);
        try {
            country = context.getResources().getConfiguration().locale.getCountry();
        } catch (Exception e13) {
            e13.printStackTrace();
            country = null;
        }
        jSONObject.putOpt("c", country);
        if (context != null && (sharedPreferencesM127212a = C31492a.m127212a(context)) != null) {
            string2 = sharedPreferencesM127212a.getString("appkey", null);
        }
        jSONObject.putOpt(SocializeProtocolConstants.PROTOCOL_KEY_AK, string2);
        try {
            Class<?> cls2 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            Method declaredMethod3 = cls2.getDeclaredMethod("getIdfa", Context.class);
            if (declaredMethod3 != null) {
                declaredMethod3.setAccessible(true);
                Object objInvoke2 = declaredMethod3.invoke(cls2, context);
                if (objInvoke2 != null && (objInvoke2 instanceof String)) {
                    obj3 = (String) objInvoke2;
                }
            }
        } catch (Throwable unused7) {
        }
        jSONObject.putOpt("gd", obj3);
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010f A[Catch: all -> 0x0184, TryCatch #0 {all -> 0x0184, blocks: (B:14:0x0037, B:16:0x003d, B:18:0x0046, B:22:0x0053, B:24:0x0061, B:26:0x0067, B:28:0x0074, B:30:0x007a, B:32:0x008c, B:34:0x0092, B:36:0x009f, B:38:0x00a5, B:41:0x00cb, B:43:0x00d1, B:44:0x00d5, B:46:0x00db, B:61:0x010f, B:62:0x0115, B:66:0x0123, B:68:0x0143, B:70:0x0151, B:72:0x0164, B:73:0x0167, B:75:0x0171, B:76:0x0174, B:78:0x017e, B:79:0x0181, B:59:0x010a), top: B:83:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0143 A[Catch: all -> 0x0184, TryCatch #0 {all -> 0x0184, blocks: (B:14:0x0037, B:16:0x003d, B:18:0x0046, B:22:0x0053, B:24:0x0061, B:26:0x0067, B:28:0x0074, B:30:0x007a, B:32:0x008c, B:34:0x0092, B:36:0x009f, B:38:0x00a5, B:41:0x00cb, B:43:0x00d1, B:44:0x00d5, B:46:0x00db, B:61:0x010f, B:62:0x0115, B:66:0x0123, B:68:0x0143, B:70:0x0151, B:72:0x0164, B:73:0x0167, B:75:0x0171, B:76:0x0174, B:78:0x017e, B:79:0x0181, B:59:0x010a), top: B:83:0x0037 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m127211b(Context context) {
        Object string;
        String string2;
        String string3;
        Throwable th2;
        JSONObject jSONObject;
        String strM127220b;
        String strM127213a;
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences sharedPreferencesM127212a2;
        SharedPreferences sharedPreferencesM127212a3;
        String strOptString = null;
        try {
            if (new JSONObject(C31495d.m127223c(context)).optLong("ets") > System.currentTimeMillis()) {
                return null;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (this.f120909b) {
            return null;
        }
        this.f120909b = true;
        JSONObject jSONObject2 = new JSONObject();
        String string4 = "";
        if (context != null) {
            try {
                SharedPreferences sharedPreferencesM127212a4 = C31492a.m127212a(context);
                if (sharedPreferencesM127212a4 == null) {
                    string = "";
                } else {
                    string = sharedPreferencesM127212a4.getString("zdata", null);
                }
                String id2 = Spy.getID();
                if (TextUtils.isEmpty(id2)) {
                    this.f120909b = false;
                    return null;
                }
                jSONObject2.put("z", id2);
                jSONObject2.put("o_z", string);
                if (context == null || (sharedPreferencesM127212a3 = C31492a.m127212a(context)) == null) {
                    string2 = "";
                } else {
                    string2 = sharedPreferencesM127212a3.getString(C41468i.f150785a, "");
                    if (C31495d.m127225c(string2)) {
                        string2 = C31495d.m127218a(string2);
                    }
                }
                String strM127230f = C31495d.m127230f(context);
                jSONObject2.put("o_o", string2);
                jSONObject2.put(C26024o.f99856g, strM127230f);
                if (context == null || (sharedPreferencesM127212a2 = C31492a.m127212a(context)) == null) {
                    string3 = "";
                } else {
                    string3 = sharedPreferencesM127212a2.getString("mac", "");
                    if (C31495d.m127225c(string3)) {
                        string3 = C31495d.m127218a(string3);
                    }
                }
                String strM127228e = C31495d.m127228e(context);
                jSONObject2.put(C30777bt.f117924A, strM127228e);
                jSONObject2.put("o_mc", string3);
                m127209a(context, jSONObject2);
                jSONObject2.put("aaid", C31495d.m127226d(context));
                jSONObject2.put("uabc", C31495d.m127223c(context));
                if (context != null && (sharedPreferencesM127212a = C31492a.m127212a(context)) != null) {
                    string4 = sharedPreferencesM127212a.getString("resetToken", "");
                }
                if (!TextUtils.isEmpty(string4)) {
                    jSONObject2.put("rt", string4);
                }
                try {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("vpn_pxy", C31495d.m127234i(context));
                        jSONObject.put("wifi_pxy", C31495d.m127235j(context));
                        jSONObject.put("double", C31495d.m127232g(context));
                    } catch (Throwable th3) {
                        th2 = th3;
                        th2.printStackTrace();
                        if (jSONObject != null) {
                        }
                        strM127220b = C31495d.m127220b(context);
                        if (strM127220b.length() <= 0) {
                        }
                        strM127213a = C31492a.m127213a(strM127220b + "/anti/updateZdata", jSONObject2.toString());
                        if (!TextUtils.isEmpty(strM127213a)) {
                        }
                        m127210a(context);
                        this.f120909b = false;
                        return strOptString;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject2.put("anti", jSONObject);
                }
                strM127220b = C31495d.m127220b(context);
                if (strM127220b.length() <= 0) {
                    strM127220b = "https://utoken.umeng.com";
                }
                strM127213a = C31492a.m127213a(strM127220b + "/anti/updateZdata", jSONObject2.toString());
                if (!TextUtils.isEmpty(strM127213a)) {
                    JSONObject jSONObject3 = new JSONObject(strM127213a);
                    if (jSONObject3.optBoolean("suc")) {
                        C31495d.m127231f(context, id2);
                        C31495d.m127219a(context, strM127228e);
                        C31495d.m127222b(context, strM127230f);
                        strOptString = jSONObject3.optString("aaid");
                        if (!TextUtils.isEmpty(strOptString)) {
                            C31495d.m127229e(context, strOptString);
                        }
                        String strOptString2 = jSONObject3.optString("uabc");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            C31495d.m127227d(context, strOptString2);
                        }
                        String strOptString3 = jSONObject3.optString("resetToken");
                        if (!TextUtils.isEmpty(strOptString3)) {
                            C31495d.m127224c(context, strOptString3);
                        }
                    }
                }
                m127210a(context);
            } catch (Throwable unused) {
            }
        }
        this.f120909b = false;
        return strOptString;
    }
}
