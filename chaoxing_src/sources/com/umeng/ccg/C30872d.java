package com.umeng.ccg;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.umeng.analytics.pro.C30732ab;
import com.umeng.analytics.pro.C30734ad;
import com.umeng.analytics.pro.C30735ae;
import com.umeng.analytics.pro.C30736af;
import com.umeng.analytics.pro.C30737ag;
import com.umeng.analytics.pro.C30738ah;
import com.umeng.analytics.pro.C30739ai;
import com.umeng.analytics.pro.C30741ak;
import com.umeng.analytics.pro.C30743am;
import com.umeng.analytics.pro.C30745ao;
import com.umeng.analytics.pro.C30749as;
import com.umeng.analytics.pro.C30751au;
import com.umeng.analytics.pro.C30752av;
import com.umeng.analytics.pro.C30753aw;
import com.umeng.analytics.pro.C30754ax;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.InterfaceC30733ac;
import com.umeng.analytics.pro.RunnableC30747aq;
import com.umeng.analytics.pro.RunnableC30748ar;
import com.umeng.ccg.C30871c;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ccg.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30872d implements C30871c.a {

    /* renamed from: a */
    private static final String f118806a = "iucc";

    /* renamed from: b */
    private static final String f118807b = C30761bd.m125244b().m125247b(C30761bd.f117859C);

    /* renamed from: c */
    private static JSONObject f118808c = null;

    /* renamed from: d */
    private static final String[] f118809d = {C30869a.f118755f, C30869a.f118756g, C30869a.f118757h};

    /* renamed from: e */
    private static final String[] f118810e = {C30869a.f118755f, C30869a.f118756g, C30869a.f118757h, C30869a.f118758i};

    /* renamed from: f */
    private static ArrayList<InterfaceC30733ac> f118811f = null;

    /* renamed from: g */
    private static ArrayList<InterfaceC30733ac> f118812g = null;

    /* renamed from: h */
    private static ArrayList<InterfaceC30733ac> f118813h = null;

    /* renamed from: i */
    private static ArrayList<InterfaceC30733ac> f118814i = null;

    /* renamed from: j */
    private static C30732ab f118815j = null;

    /* renamed from: m */
    private static e f118816m = new e();

    /* renamed from: k */
    private volatile String f118817k = "";

    /* renamed from: l */
    private Map<String, b> f118818l = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ccg.d$a */
    public static class a extends BroadcastReceiver {
        /* renamed from: b */
        public boolean m125889b(ArrayList<InterfaceC30733ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (arrayList.get(i11).mo125117b()) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        public long m125888a(ArrayList<InterfaceC30733ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return 0L;
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                InterfaceC30733ac interfaceC30733ac = arrayList.get(i11);
                if (interfaceC30733ac instanceof C30736af) {
                    return ((C30736af) interfaceC30733ac).mo125118c();
                }
            }
            return 0L;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action) && action.equals("android.intent.action.SCREEN_ON") && C30872d.f118815j != null && (C30872d.f118815j instanceof C30735ae)) {
                    if (m125889b(C30872d.f118814i)) {
                        C30871c.m125855a(UMGlobalContext.getAppContext(), 304, C30872d.m125860a(), null, m125888a(C30872d.f118814i) * 1000);
                    } else {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "don't send INVOKE_APPACT_WHEN_SCREEN_ON msg.");
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ccg.d$b */
    public class b {

        /* renamed from: b */
        private JSONArray f118824b;

        /* renamed from: c */
        private String f118825c;

        public b(JSONArray jSONArray, String str) {
            this.f118824b = jSONArray;
            this.f118825c = str;
        }

        /* renamed from: a */
        public JSONArray m125890a() {
            return this.f118824b;
        }

        /* renamed from: b */
        public String m125891b() {
            return this.f118825c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ccg.d$c */
    public class c {

        /* renamed from: a */
        public String f118826a;

        /* renamed from: b */
        public int f118827b;

        /* renamed from: c */
        public int f118828c;

        public c(String str, int i11, int i12) {
            this.f118826a = str;
            this.f118827b = i11;
            this.f118828c = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ccg.d$d */
    public static class d {

        /* renamed from: a */
        private static final C30872d f118830a = new C30872d();

        private d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ccg.d$e */
    public static class e extends BroadcastReceiver {
        /* renamed from: b */
        public boolean m125894b(ArrayList<InterfaceC30733ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (arrayList.get(i11).mo125117b()) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        public long m125893a(ArrayList<InterfaceC30733ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return 0L;
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                InterfaceC30733ac interfaceC30733ac = arrayList.get(i11);
                if (interfaceC30733ac instanceof C30736af) {
                    return ((C30736af) interfaceC30733ac).mo125118c();
                }
            }
            return 0L;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action)) {
                    if (action.equals("android.intent.action.SCREEN_ON")) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_ON");
                        if (m125894b(C30872d.f118811f)) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "report screen_on event.");
                            C30871c.m125855a(UMGlobalContext.getAppContext(), 301, C30872d.m125860a(), null, m125893a(C30872d.f118811f) * 1000);
                        } else {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "don't report screen_on event.");
                        }
                    }
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_OFF");
                        if (m125894b(C30872d.f118812g)) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "report screen_off event.");
                            C30871c.m125855a(UMGlobalContext.getAppContext(), 302, C30872d.m125860a(), null, m125893a(C30872d.f118812g) * 1000);
                        } else {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "don't report screen_off event.");
                        }
                    }
                    if (action.equals("android.intent.action.USER_PRESENT")) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_USER_PRESENT");
                        if (m125894b(C30872d.f118813h)) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "report screen_unlock event.");
                            C30871c.m125855a(UMGlobalContext.getAppContext(), 303, C30872d.m125860a(), null, m125893a(C30872d.f118813h) * 1000);
                            return;
                        }
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "don't report screen_unlock event.");
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m125863a(Context context, String str, BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        context.registerReceiver(broadcastReceiver, intentFilter);
    }

    /* renamed from: b */
    private long m125870b(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("ts")) {
            return 0L;
        }
        try {
            return jSONObject.optLong("ts");
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: c */
    private void m125874c(Context context) {
        ImprintHandler.getImprintService(context).registImprintCallback(f118806a, new UMImprintChangeCallback() { // from class: com.umeng.ccg.d.1
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                C30871c.m125854a(UMGlobalContext.getAppContext(), 107, C30872d.m125860a(), str2);
            }
        });
    }

    /* renamed from: d */
    private Long m125876d(Context context) {
        try {
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(context);
            if (sharedPreferencesM125189a != null) {
                return Long.valueOf(sharedPreferencesM125189a.getLong(C30751au.f117799d, 0L));
            }
        } catch (Throwable unused) {
        }
        return 0L;
    }

    /* renamed from: e */
    private String m125879e(Context context) {
        try {
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(context);
            if (sharedPreferencesM125189a != null) {
                return sharedPreferencesM125189a.getString(C30751au.f117800e, "");
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* renamed from: j */
    private JSONObject m125884j() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C30754ax.m125202b(UMUtils.genUmc(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            C30754ax.m125201a(byteArray, UMUtils.genSin());
            String str = new String(byteArray);
            byteArrayOutputStream.reset();
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private void m125875c(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(C30869a.f118750a)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C30869a.f118750a);
            C30732ab c30732abM125859a = null;
            C30732ab c30732abM125859a2 = jSONObjectOptJSONObject.has(C30869a.f118751b) ? m125859a(C30869a.f118751b, jSONObjectOptJSONObject.optJSONObject(C30869a.f118751b)) : null;
            C30732ab c30732abM125859a3 = jSONObjectOptJSONObject.has(C30869a.f118752c) ? m125859a(C30869a.f118752c, jSONObjectOptJSONObject.optJSONObject(C30869a.f118752c)) : null;
            C30732ab c30732abM125859a4 = jSONObjectOptJSONObject.has(C30869a.f118753d) ? m125859a(C30869a.f118753d, jSONObjectOptJSONObject.optJSONObject(C30869a.f118753d)) : null;
            C30732ab c30732abM125859a5 = jSONObjectOptJSONObject.has(C30869a.f118754e) ? m125859a(C30869a.f118754e, jSONObjectOptJSONObject.optJSONObject(C30869a.f118754e)) : null;
            C30732ab c30732abM125859a6 = jSONObjectOptJSONObject.has(C30869a.f118755f) ? m125859a(C30869a.f118755f, jSONObjectOptJSONObject.optJSONObject(C30869a.f118755f)) : null;
            C30732ab c30732abM125859a7 = jSONObjectOptJSONObject.has(C30869a.f118756g) ? m125859a(C30869a.f118756g, jSONObjectOptJSONObject.optJSONObject(C30869a.f118756g)) : null;
            C30732ab c30732abM125859a8 = jSONObjectOptJSONObject.has(C30869a.f118757h) ? m125859a(C30869a.f118757h, jSONObjectOptJSONObject.optJSONObject(C30869a.f118757h)) : null;
            if (jSONObjectOptJSONObject.has(C30869a.f118758i)) {
                c30732abM125859a = m125859a(C30869a.f118758i, jSONObjectOptJSONObject.optJSONObject(C30869a.f118758i));
                f118815j = c30732abM125859a;
            }
            ArrayList arrayList = new ArrayList();
            if (c30732abM125859a2 != null) {
                arrayList.add(c30732abM125859a2);
            }
            if (c30732abM125859a3 != null) {
                arrayList.add(c30732abM125859a3);
            }
            if (c30732abM125859a4 != null) {
                arrayList.add(c30732abM125859a4);
            }
            if (c30732abM125859a5 != null) {
                arrayList.add(c30732abM125859a5);
            }
            if (c30732abM125859a6 != null) {
                arrayList.add(c30732abM125859a6);
            }
            if (c30732abM125859a7 != null) {
                arrayList.add(c30732abM125859a7);
            }
            if (c30732abM125859a8 != null) {
                arrayList.add(c30732abM125859a8);
            }
            if (c30732abM125859a != null) {
                arrayList.add(c30732abM125859a);
            }
            C30871c.m125854a(UMGlobalContext.getAppContext(), 202, m125860a(), arrayList);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private boolean m125881g() {
        SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
        if (sharedPreferencesM125189a != null) {
            String string = sharedPreferencesM125189a.getString(C30751au.f117801f, "");
            if (TextUtils.isEmpty(string)) {
                m125882h();
                return false;
            }
            try {
                if (!C30749as.m125179a().keySet().equals(C30749as.m125180a(new JSONObject(string)).keySet())) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m125882h() {
        try {
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM125189a != null) {
                sharedPreferencesM125189a.edit().putString(C30751au.f117801f, new JSONObject((Map) C30749as.m125179a()).toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    private boolean m125883i() {
        try {
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM125189a != null) {
                if (!TextUtils.isEmpty(sharedPreferencesM125189a.getString(C30751au.f117802g, ""))) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static C30872d m125860a() {
        return d.f118830a;
    }

    /* renamed from: b */
    public synchronized JSONObject m125887b(Context context) {
        File filesDir;
        String str;
        FileInputStream fileInputStreamOpenFileInput;
        JSONObject jSONObject = null;
        try {
            filesDir = context.getFilesDir();
            str = f118807b;
        } catch (Throwable unused) {
        }
        if (!new File(filesDir, str).exists()) {
            return null;
        }
        try {
            fileInputStreamOpenFileInput = context.openFileInput(str);
        } catch (Throwable unused2) {
            fileInputStreamOpenFileInput = null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(new String(C30754ax.m125201a(HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput), UMConfigure.sAppkey.getBytes())));
            try {
                C30749as.m125182a(fileInputStreamOpenFileInput);
            } catch (Throwable unused3) {
            }
            jSONObject = jSONObject2;
        } catch (Throwable unused4) {
            C30749as.m125182a(fileInputStreamOpenFileInput);
            return jSONObject;
        }
        return jSONObject;
    }

    /* renamed from: a */
    public void m125886a(Context context) {
        C30871c.m125854a(context, 105, m125860a(), null);
    }

    /* renamed from: a */
    private boolean m125869a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("code")) {
            return false;
        }
        try {
            if (200 == jSONObject.optInt("code") && jSONObject.has(C30869a.f118750a)) {
                return jSONObject.has("ts");
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private synchronized void m125865a(Context context, JSONObject jSONObject, String str) {
        long jM125870b;
        byte[] bArrM125201a;
        try {
            jM125870b = m125870b(jSONObject);
            bArrM125201a = C30754ax.m125201a(jSONObject.toString().getBytes(), UMConfigure.sAppkey.getBytes());
        } catch (Throwable unused) {
        }
        if (bArrM125201a != null && bArrM125201a.length > 1) {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), f118807b));
            try {
                fileOutputStream.write(bArrM125201a);
                fileOutputStream.flush();
                C30749as.m125182a(fileOutputStream);
                m125862a(context, str, jM125870b);
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "saveConfigFile success.");
            } catch (Throwable th2) {
                C30749as.m125182a(fileOutputStream);
                throw th2;
            }
        }
    }

    /* renamed from: b */
    private void m125872b(String str) {
        String str2 = C30751au.f117797b + str;
        SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
        if (sharedPreferencesM125189a != null) {
            sharedPreferencesM125189a.edit().putLong(str2, System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: a */
    private void m125867a(String str, InterfaceC30733ac interfaceC30733ac) {
        if (C30869a.f118755f.equalsIgnoreCase(str)) {
            if (f118811f == null) {
                f118811f = new ArrayList<>();
            }
            f118811f.add(interfaceC30733ac);
        }
        if (C30869a.f118756g.equalsIgnoreCase(str)) {
            if (f118812g == null) {
                f118812g = new ArrayList<>();
            }
            f118812g.add(interfaceC30733ac);
        }
        if (C30869a.f118757h.equalsIgnoreCase(str)) {
            if (f118813h == null) {
                f118813h = new ArrayList<>();
            }
            f118813h.add(interfaceC30733ac);
        }
        if (C30869a.f118758i.equalsIgnoreCase(str)) {
            if (f118814i == null) {
                f118814i = new ArrayList<>();
            }
            f118814i.add(interfaceC30733ac);
        }
    }

    /* renamed from: a */
    private C30732ab m125859a(String str, JSONObject jSONObject) {
        C30732ab c30732ab;
        JSONArray jSONArrayOptJSONArray;
        String str2;
        C30732ab c30732ab2;
        JSONArray jSONArrayOptJSONArray2;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has(C30869a.f118761l) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(C30869a.f118761l)) == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
            boolean zHas = jSONObject2.has(C30869a.f118762m);
            boolean zHas2 = jSONObject2.has(C30869a.f118765p);
            boolean zHas3 = jSONObject2.has(C30869a.f118766q);
            if (!zHas || !zHas2 || !zHas3) {
                return null;
            }
            int iOptInt = jSONObject2.optInt(C30869a.f118762m);
            long jOptLong = jSONObject2.optLong(C30869a.f118765p);
            long jOptLong2 = jSONObject2.optLong(C30869a.f118766q);
            String strOptString = jSONObject2.optString(C30869a.f118767r);
            ArrayList arrayList = new ArrayList();
            c30732ab = null;
            if (!jSONObject2.has(C30869a.f118763n)) {
                str2 = C30869a.f118770u;
            } else {
                try {
                    JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray(C30869a.f118763n);
                    HashSet hashSet = new HashSet();
                    if (jSONArrayOptJSONArray3 == null) {
                        str2 = C30869a.f118770u;
                    } else {
                        str2 = C30869a.f118770u;
                        int i11 = 0;
                        for (int length = jSONArrayOptJSONArray3.length(); i11 < length; length = length) {
                            hashSet.add(Integer.valueOf(jSONArrayOptJSONArray3.getInt(i11)));
                            i11++;
                        }
                    }
                    if (hashSet.size() > 0) {
                        C30743am c30743am = new C30743am(hashSet);
                        if (Arrays.asList(f118809d).contains(str)) {
                            m125867a(str, c30743am);
                        } else {
                            arrayList.add(c30743am);
                            if (C30869a.f118758i.equalsIgnoreCase(str)) {
                                m125867a(str, c30743am);
                            }
                        }
                    }
                } catch (Throwable unused) {
                    return c30732ab;
                }
            }
            if (jSONObject2.has(C30869a.f118764o)) {
                String strOptString2 = jSONObject2.optString(C30869a.f118764o);
                if (!TextUtils.isEmpty(strOptString2)) {
                    C30741ak c30741ak = new C30741ak(strOptString2);
                    HashSet hashSet2 = new HashSet();
                    for (int i12 = 1; i12 <= 24; i12++) {
                        if (c30741ak.m125138a(i12)) {
                            hashSet2.add(Integer.valueOf(i12));
                        }
                    }
                    if (hashSet2.size() > 0) {
                        C30737ag c30737ag = new C30737ag(hashSet2);
                        if (Arrays.asList(f118809d).contains(str)) {
                            m125867a(str, c30737ag);
                        } else {
                            arrayList.add(c30737ag);
                        }
                        if (C30869a.f118758i.equalsIgnoreCase(str)) {
                            m125867a(str, c30737ag);
                        }
                    }
                }
            }
            arrayList.add(new C30739ai(iOptInt));
            C30738ah c30738ah = new C30738ah(str, jOptLong);
            String[] strArr = f118809d;
            if (Arrays.asList(strArr).contains(str)) {
                m125867a(str, c30738ah);
            } else {
                arrayList.add(c30738ah);
            }
            if (C30869a.f118758i.equalsIgnoreCase(str)) {
                m125867a(str, c30738ah);
            }
            C30736af c30736af = new C30736af(jOptLong2);
            if (Arrays.asList(strArr).contains(str)) {
                m125867a(str, c30736af);
                arrayList.add(c30736af);
            } else {
                arrayList.add(c30736af);
            }
            if (C30869a.f118758i.equalsIgnoreCase(str)) {
                m125867a(str, c30736af);
            }
            if (C30869a.f118754e.equals(str)) {
                c30732ab2 = new C30734ad(str, arrayList);
            } else if (C30869a.f118758i.equals(str)) {
                c30732ab2 = new C30735ae(str, arrayList);
            } else {
                c30732ab2 = new C30732ab(str, arrayList);
            }
            C30732ab c30732ab3 = c30732ab2;
            try {
                c30732ab3.mo125114b(str, jSONObject2);
                c30732ab3.mo125111a(strOptString);
                String str3 = "";
                String str4 = str2;
                if (jSONObject.has(str4) && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str4)) != null) {
                    Map<String, b> map = this.f118818l;
                    if (map != null && !map.containsKey(str)) {
                        this.f118818l.put(str, new b(new JSONArray(jSONArrayOptJSONArray2.toString()), strOptString));
                    }
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i13 = 0; i13 < jSONArrayOptJSONArray2.length(); i13++) {
                        str3 = str3 + jSONArrayOptJSONArray2.getString(i13);
                        if (i13 < length2 - 1) {
                            str3 = str3 + ",";
                        }
                    }
                }
                c30732ab3.mo125113b(str3);
                return c30732ab3;
            } catch (Throwable unused2) {
                return c30732ab3;
            }
        } catch (Throwable unused3) {
            c30732ab = null;
        }
    }

    /* renamed from: a */
    private void m125862a(Context context, String str, long j11) {
        SharedPreferences sharedPreferencesM125189a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4 || (sharedPreferencesM125189a = C30751au.m125189a(context)) == null) {
                return;
            }
            long j12 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            SharedPreferences.Editor editorEdit = sharedPreferencesM125189a.edit();
            editorEdit.putLong(C30751au.f117798c, j11);
            editorEdit.putLong(C30751au.f117799d, j12);
            editorEdit.putString(C30751au.f117800e, str2).commit();
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "updateTsS1S2 : ts = " + j11 + "; s1 = " + j12 + "; s2 = " + str2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m125866a(String str) {
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4) {
                return;
            }
            long j11 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            if (!TextUtils.isEmpty(this.f118817k)) {
                String[] strArrSplit2 = this.f118817k.split("@");
                if (strArrSplit2.length == 2) {
                    long j12 = Long.parseLong(strArrSplit2[0]);
                    String str3 = strArrSplit2[1];
                    if (j12 == j11 && str3.equalsIgnoreCase(str2)) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "重复的iucc S1 and S2, 忽略本次更新，不发起fetch。");
                        return;
                    }
                }
            }
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM125189a != null) {
                if (sharedPreferencesM125189a.getLong(C30751au.f117798c, 0L) != j11) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "local config ts != iuccS1, send FETCH_NEW_CONFIG msg.");
                    this.f118817k = String.valueOf(j11) + "@" + str2;
                    C30871c.m125854a(UMGlobalContext.getAppContext(), 101, m125860a(), str);
                    return;
                }
                m125876d(UMGlobalContext.getAppContext());
                if (m125879e(UMGlobalContext.getAppContext()).equalsIgnoreCase(str2)) {
                    return;
                }
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "local S2 != iuccS2, send FETCH_NEW_CONFIG msg.");
                this.f118817k = String.valueOf(j11) + "@" + str2;
                C30871c.m125854a(UMGlobalContext.getAppContext(), 101, m125860a(), str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m125868a(boolean z11) {
        try {
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM125189a != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM125189a.edit();
                if (z11) {
                    editorEdit.putString(C30751au.f117802g, "1").commit();
                } else {
                    editorEdit.putString(C30751au.f117802g, "").commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private JSONObject m125861a(String str, int i11, int i12) {
        b bVar;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev1");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, str);
            jSONObject.put(C30869a.f118748D, i11);
            jSONObject.put("result", i12);
            if (!this.f118818l.containsKey(C30869a.f118758i) || (bVar = this.f118818l.get(C30869a.f118758i)) == null) {
                return null;
            }
            JSONObject jSONObjectM125169a = C30745ao.m125169a(UMGlobalContext.getAppContext(), bVar.m125890a(), bVar.m125891b());
            JSONObject jSONObjectM125170a = C30745ao.m125170a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectM125169a == null || jSONObjectM125170a == null) {
                return null;
            }
            return C30745ao.m125171a(jSONObjectM125169a, jSONObjectM125170a);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public JSONObject m125885a(String str, String str2, String str3, long j11, boolean z11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", "$$_umc_ev2");
            jSONObject.put("ts", j11);
            jSONObject.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, str);
            jSONObject.put("flag", str2);
            jSONObject.put("ss", str3);
            if (z11) {
                jSONObject.put("cd", 1);
            } else {
                jSONObject.put("cd", 0);
            }
            JSONObject jSONObjectM125169a = C30745ao.m125169a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            JSONObject jSONObjectM125170a = C30745ao.m125170a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectM125169a == null || jSONObjectM125170a == null) {
                return null;
            }
            return C30745ao.m125171a(jSONObjectM125169a, jSONObjectM125170a);
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    private void m125864a(Context context, String str, JSONObject jSONObject) {
        JSONObject jSONObjectM125861a;
        Object objM125194a;
        try {
            m125872b(C30869a.f118758i);
            final String strOptString = "";
            if (jSONObject.has("target")) {
                strOptString = jSONObject.optString("target");
            }
            if (TextUtils.isEmpty(strOptString)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> target is empty, ignore umc_cfg process");
                return;
            }
            final int iOptInt = jSONObject.has(C30869a.f118748D) ? jSONObject.optInt(C30869a.f118748D) : 0;
            if (iOptInt == 0) {
                JSONObject jSONObjectM125884j = m125884j();
                if (jSONObjectM125884j == null || (objM125194a = C30753aw.m125194a(jSONObjectM125884j.optString("c"), jSONObjectM125884j.optString("s"), new Class[]{String.class}, context, new Object[]{jSONObjectM125884j.optString("a")})) == null || Build.VERSION.SDK_INT < 23) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("ss", Base64.encodeToString(C30754ax.m125201a(DeviceConfig.getPackageName(context).getBytes(), UMUtils.genSin()), 0).trim());
                C30753aw.m125194a(jSONObjectM125884j.optString(NBSSpanMetricUnit.Minute), jSONObjectM125884j.optString("x"), new Class[]{String.class, String.class, String[].class, Bundle.class, Activity.class, C30753aw.m125192a(jSONObjectM125884j.optString("z")), Handler.class}, objM125194a, new Object[]{strOptString, C30869a.f118760k, null, bundle, null, new AccountManagerCallback<Bundle>() { // from class: com.umeng.ccg.d.2
                    @Override // android.accounts.AccountManagerCallback
                    public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
                        int i11 = 1;
                        try {
                            accountManagerFuture.getResult();
                            i11 = 0;
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p s!");
                        } catch (Throwable unused) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p f!");
                        }
                        C30871c.m125854a(UMGlobalContext.getAppContext(), 305, C30872d.m125860a(), C30872d.this.new c(strOptString, iOptInt, i11));
                    }
                }, null});
                return;
            }
            if (Build.VERSION.SDK_INT < 23 || (jSONObjectM125861a = m125861a(strOptString, iOptInt, 0)) == null) {
                return;
            }
            C30752av.m125191a(new RunnableC30747aq(RunnableC30747aq.f117776b, jSONObjectM125861a), 0L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04e6 A[Catch: all -> 0x06b7, TryCatch #3 {all -> 0x06b7, blocks: (B:9:0x004b, B:11:0x0059, B:17:0x007b, B:19:0x0091, B:21:0x0099, B:24:0x00a6, B:26:0x00b1, B:28:0x00bb, B:31:0x00f7, B:33:0x0102, B:35:0x010c, B:38:0x0148, B:40:0x0153, B:42:0x015d, B:44:0x0195, B:46:0x0199, B:48:0x01ba, B:50:0x01d0, B:52:0x01d6, B:54:0x01e0, B:56:0x01e9, B:60:0x0204, B:62:0x020a, B:66:0x021a, B:68:0x0225, B:70:0x0229, B:72:0x0231, B:74:0x0237, B:75:0x023e, B:78:0x0250, B:80:0x0254, B:82:0x0275, B:84:0x028b, B:86:0x029b, B:88:0x02a1, B:89:0x02b3, B:91:0x02b9, B:92:0x02cb, B:94:0x02d1, B:95:0x02e3, B:97:0x02e9, B:100:0x0306, B:102:0x030c, B:104:0x0312, B:108:0x031d, B:110:0x032d, B:112:0x0336, B:116:0x0344, B:118:0x0351, B:120:0x0357, B:123:0x039e, B:121:0x0381, B:125:0x03a6, B:127:0x03ae, B:129:0x03b6, B:131:0x03ba, B:135:0x03c7, B:137:0x03d7, B:138:0x03e1, B:140:0x03e7, B:142:0x03f7, B:144:0x0401, B:146:0x040b, B:148:0x0411, B:149:0x0419, B:154:0x0450, B:156:0x0463, B:157:0x046b, B:159:0x0473, B:161:0x0477, B:174:0x04c2, B:176:0x04ca, B:178:0x04d4, B:180:0x04da, B:182:0x04e2, B:183:0x04e6, B:184:0x04e9, B:186:0x04ef, B:188:0x050f, B:215:0x05c8, B:217:0x05d7, B:219:0x05dd, B:220:0x05ea, B:226:0x0602, B:228:0x060e, B:230:0x061c, B:239:0x0662, B:240:0x068a, B:242:0x0690), top: B:253:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0592 A[Catch: all -> 0x0595, PHI: r0 r8
  0x0592: PHI (r0v18 ??) = (r0v98 ??), (r0v99 ??) binds: [B:207:0x05ae, B:201:0x0590] A[DONT_GENERATE, DONT_INLINE]
  0x0592: PHI (r8v2 org.json.JSONObject) = (r8v1 org.json.JSONObject), (r8v3 org.json.JSONObject) binds: [B:207:0x05ae, B:201:0x0590] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0595, blocks: (B:200:0x058d, B:202:0x0592, B:206:0x05ab), top: B:249:0x0572 }] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v18, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v21, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99 */
    @Override // com.umeng.ccg.C30871c.a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo125858a(Object obj, int i11) {
        JSONObject jSONObjectM125887b;
        ArrayList arrayList;
        int size;
        ArrayList arrayList2;
        JSONObject jSONObjectM125129d;
        b bVar;
        b bVar2;
        b bVar3;
        int i12 = 0;
        try {
            switch (i11) {
                case 101:
                    if (obj != null && (obj instanceof String)) {
                        String str = (String) obj;
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_NEW_CONFIG msg. source iucc is: " + str);
                        JSONObject jSONObjectM125168a = C30745ao.m125168a(UMGlobalContext.getAppContext(), str);
                        if (jSONObjectM125168a != null) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[imprint] send request. body: " + jSONObjectM125168a.toString());
                            C30752av.m125191a(new RunnableC30748ar(RunnableC30748ar.f117781a, jSONObjectM125168a, str), 0L, TimeUnit.SECONDS);
                        }
                        if (m125883i()) {
                            m125874c(UMGlobalContext.getAppContext());
                            String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f118806a, "");
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty);
                            m125866a(strImprintProperty);
                            break;
                        }
                    }
                    break;
                case 102:
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_RESPONSE msg.");
                    this.f118817k = "";
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (m125869a(jSONObject.optJSONObject("config"))) {
                            C30871c.m125854a(UMGlobalContext.getAppContext(), 103, m125860a(), jSONObject);
                            break;
                        } else {
                            C30871c.m125854a(UMGlobalContext.getAppContext(), 104, m125860a(), null);
                            break;
                        }
                    } else {
                        C30871c.m125854a(UMGlobalContext.getAppContext(), 104, m125860a(), null);
                        break;
                    }
                case 103:
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_SUCCESS msg.");
                    Context appContext = UMGlobalContext.getAppContext();
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("config");
                        String strOptString = jSONObject2.optString("sourceIucc");
                        if (jSONObjectOptJSONObject != null) {
                            if (m125883i()) {
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 成功拉取云配参数后，检测到should fetch标志，清除此标志。更新SDK类型集缓存值");
                                m125882h();
                                m125868a(false);
                            }
                            m125865a(appContext, jSONObjectOptJSONObject, strOptString);
                            CcgAgent.notifyConfigChanged(jSONObjectOptJSONObject);
                            break;
                        }
                    }
                    break;
                case 104:
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_FAILED msg.");
                    break;
                case 105:
                    for (String str2 : CcgAgent.getCollectItemList()) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[forbid_sdk] 采集项: " + str2 + "; 值: " + CcgAgent.getForbidSdkArray(str2).toString());
                    }
                    JSONObject jSONObject3 = "[workEvent]: recv LOAD_CONFIG msg.";
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[workEvent]: recv LOAD_CONFIG msg.");
                    try {
                        try {
                            jSONObjectM125887b = m125887b(UMGlobalContext.getAppContext());
                            if (jSONObjectM125887b != null) {
                                try {
                                    if (m125869a(jSONObjectM125887b)) {
                                        i12 = 1;
                                    }
                                } catch (Throwable unused) {
                                    jSONObject3 = new JSONObject();
                                    jSONObject3.put("result", (Object) i12);
                                    jSONObject3 = jSONObject3;
                                    if (jSONObjectM125887b != null) {
                                    }
                                    C30871c.m125854a(UMGlobalContext.getAppContext(), 106, m125860a(), jSONObject3);
                                    return;
                                }
                            }
                            jSONObject3 = new JSONObject();
                            jSONObject3.put("result", i12);
                            jSONObject3 = jSONObject3;
                        } catch (Throwable unused2) {
                            jSONObjectM125887b = null;
                        }
                        if (jSONObjectM125887b != null) {
                            jSONObject3.put("config", jSONObjectM125887b);
                        }
                    } catch (Throwable unused3) {
                    }
                    C30871c.m125854a(UMGlobalContext.getAppContext(), 106, m125860a(), jSONObject3);
                case 106:
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject4 = (JSONObject) obj;
                        if (jSONObject4.has("result")) {
                            if ((jSONObject4.optInt("result") & 1) != 0 && jSONObject4.has("config")) {
                                JSONObject jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("config");
                                f118808c = jSONObjectOptJSONObject2;
                                if (jSONObjectOptJSONObject2 != null) {
                                    CcgAgent.notifyConfigReady(jSONObjectOptJSONObject2);
                                }
                            } else {
                                CcgAgent.notifyConfigReady(null);
                            }
                        }
                        if (m125881g()) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 检测到集成的SDK类型集合发生变化，发起云配参数拉取请求(设置本地should fetch标志).");
                            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f118806a, "");
                            m125868a(true);
                            C30871c.m125854a(UMGlobalContext.getAppContext(), 101, m125860a(), strImprintProperty2);
                            break;
                        } else {
                            m125874c(UMGlobalContext.getAppContext());
                            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f118806a, "");
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty3);
                            m125866a(strImprintProperty3);
                            break;
                        }
                    }
                    break;
                case 107:
                    if (obj != null) {
                        try {
                            if (obj instanceof String) {
                                String str3 = (String) obj;
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[IMPRINT_IUCC_CHANGED] iucc : " + str3);
                                m125866a(str3);
                                break;
                            }
                        } catch (Throwable th2) {
                            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "[imprint] process error " + th2.getMessage());
                            return;
                        }
                    }
                    break;
                default:
                    switch (i11) {
                        case 201:
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv PARSE_CONFIG msg.");
                            if (obj != null && (obj instanceof JSONObject)) {
                                m125875c((JSONObject) obj);
                                break;
                            }
                            break;
                        case 202:
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv COLLECTION_JUDGMENT msg.");
                            if (obj != null && (obj instanceof ArrayList) && (size = (arrayList = (ArrayList) obj).size()) > 0) {
                                JSONObject jSONObject5 = null;
                                int i13 = 0;
                                while (i13 < size) {
                                    C30732ab c30732ab = (C30732ab) arrayList.get(i13);
                                    String strMo125109a = c30732ab.mo125109a();
                                    if (C30869a.f118758i.equalsIgnoreCase(strMo125109a)) {
                                        jSONObject5 = new JSONObject();
                                        jSONObject5.put("scene", 202);
                                    }
                                    JSONObject jSONObjectMo125110a = c30732ab.mo125110a(strMo125109a, jSONObject5);
                                    if (jSONObjectMo125110a != null) {
                                        long jOptLong = !Arrays.asList(f118809d).contains(c30732ab.mo125109a()) ? jSONObjectMo125110a.optLong("delay") * 1000 : j;
                                        if (C30869a.f118758i.equalsIgnoreCase(c30732ab.mo125109a()) && jSONObjectMo125110a.optInt(C30869a.f118775z) == 0) {
                                            jOptLong = 1000 * jSONObjectMo125110a.optLong("delay");
                                        }
                                        int iOptInt = jSONObjectMo125110a.optInt(C30869a.f118774y);
                                        jSONObjectMo125110a.remove("delay");
                                        StringBuilder sb2 = new StringBuilder();
                                        arrayList2 = arrayList;
                                        sb2.append("send START_COLLECT msg, delayTs = ");
                                        sb2.append(jOptLong);
                                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, sb2.toString());
                                        C30871c.m125855a(UMGlobalContext.getAppContext(), (C30869a.f118758i.equalsIgnoreCase(c30732ab.mo125109a()) && iOptInt == 2) ? 204 : 203, m125860a(), jSONObjectMo125110a, jOptLong);
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    i13++;
                                    arrayList = arrayList2;
                                    j = 0;
                                }
                                break;
                            }
                            break;
                        case 203:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject6 = (JSONObject) obj;
                                String strOptString2 = jSONObject6.optString("actionName");
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv START_COLLECT msg. name is : " + strOptString2);
                                if (!C30870b.m125847a(strOptString2)) {
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString2 + "] is off, ignore this command.");
                                    break;
                                } else {
                                    String string = jSONObject6.toString();
                                    if (Arrays.asList(f118810e).contains(strOptString2)) {
                                        if (C30869a.f118755f.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_ON");
                                            m125863a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", f118816m);
                                        }
                                        if (C30869a.f118756g.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_OFF");
                                            m125863a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_OFF", f118816m);
                                        }
                                        if (C30869a.f118757h.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_USER_PRESENT");
                                            m125863a(UMGlobalContext.getAppContext(), "android.intent.action.USER_PRESENT", f118816m);
                                        }
                                        if (C30869a.f118758i.equalsIgnoreCase(strOptString2)) {
                                            int actUpFlag = CcgAgent.getActUpFlag();
                                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "act up flag: " + actUpFlag);
                                            if (actUpFlag <= 0 && jSONObject6.has(C30869a.f118775z)) {
                                                int iOptInt2 = jSONObject6.optInt(C30869a.f118775z);
                                                if (iOptInt2 == 0) {
                                                    m125864a(UMGlobalContext.getAppContext(), strOptString2, jSONObject6);
                                                    break;
                                                } else if (iOptInt2 == 1) {
                                                    m125863a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", new a());
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        m125872b(strOptString2);
                                        if (CcgAgent.hasRegistedActionInfo()) {
                                            boolean z11 = CcgAgent.getActionInfo("anti") != null;
                                            String strOptString3 = jSONObject6.optString(C30869a.f118768s);
                                            if (TextUtils.isEmpty(strOptString3)) {
                                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "忽略 本次采集项[" + strOptString2 + "]采集请求.");
                                            } else {
                                                ActionInfo actionInfo = CcgAgent.getActionInfo(strOptString3);
                                                if (actionInfo != null) {
                                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "调用[" + strOptString3 + "] onCommand接口方法, 参数: " + jSONObject6.toString());
                                                    actionInfo.onCommand(UMGlobalContext.getAppContext(), strOptString2, jSONObject6);
                                                }
                                            }
                                            if (!z11) {
                                                C30749as.m125181a(UMGlobalContext.getAppContext(), string);
                                                break;
                                            }
                                        } else {
                                            C30749as.m125181a(UMGlobalContext.getAppContext(), string);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 204:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject7 = (JSONObject) obj;
                                String strOptString4 = jSONObject7.optString("actionName");
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv ACTUP_EVENT msg. name is : " + strOptString4);
                                if (!C30870b.m125847a(strOptString4)) {
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString4 + "] is off, ignore this command.");
                                    break;
                                } else if (C30869a.f118758i.equalsIgnoreCase(strOptString4)) {
                                    int actUpFlag2 = CcgAgent.getActUpFlag();
                                    int iOptInt3 = jSONObject7.has("index") ? jSONObject7.optInt("index") : 0;
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "act up flag: " + actUpFlag2);
                                    if ((actUpFlag2 <= 0 || iOptInt3 != 0) && jSONObject7.has(C30869a.f118775z)) {
                                        int iOptInt4 = jSONObject7.optInt(C30869a.f118775z);
                                        int iOptInt5 = jSONObject7.optInt(C30869a.f118774y);
                                        if (iOptInt4 == 0 && iOptInt5 == 2) {
                                            m125864a(UMGlobalContext.getAppContext(), strOptString4, jSONObject7);
                                            C30732ab c30732ab2 = f118815j;
                                            if (c30732ab2 != null && (c30732ab2 instanceof C30735ae) && (jSONObjectM125129d = ((C30735ae) c30732ab2).m125129d(C30869a.f118758i)) != null) {
                                                C30871c.m125855a(UMGlobalContext.getAppContext(), 204, m125860a(), jSONObjectM125129d, jSONObjectM125129d.has("delay") ? jSONObjectM125129d.optInt("delay") * 1000 : 0L);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            switch (i11) {
                                case 301:
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_ON msg.");
                                    m125872b(C30869a.f118755f);
                                    if (this.f118818l.containsKey(C30869a.f118755f) && (bVar = this.f118818l.get(C30869a.f118755f)) != null) {
                                        JSONObject jSONObjectM125167a = C30745ao.m125167a(UMGlobalContext.getAppContext(), 1, bVar.m125890a(), bVar.m125891b());
                                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "screen_on event param: " + jSONObjectM125167a.toString());
                                        C30752av.m125191a(new RunnableC30747aq(RunnableC30747aq.f117775a, jSONObjectM125167a), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case 302:
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_OFF msg.");
                                    m125872b(C30869a.f118756g);
                                    if (this.f118818l.containsKey(C30869a.f118756g) && (bVar2 = this.f118818l.get(C30869a.f118756g)) != null) {
                                        JSONObject jSONObjectM125167a2 = C30745ao.m125167a(UMGlobalContext.getAppContext(), 3, bVar2.m125890a(), bVar2.m125891b());
                                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "screen_off event param: " + jSONObjectM125167a2.toString());
                                        C30752av.m125191a(new RunnableC30747aq(RunnableC30747aq.f117775a, jSONObjectM125167a2), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case 303:
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_UNLOCK msg.");
                                    m125872b(C30869a.f118757h);
                                    if (this.f118818l.containsKey(C30869a.f118757h) && (bVar3 = this.f118818l.get(C30869a.f118757h)) != null) {
                                        JSONObject jSONObjectM125167a3 = C30745ao.m125167a(UMGlobalContext.getAppContext(), 2, bVar3.m125890a(), bVar3.m125891b());
                                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "screen_unlock event param: " + jSONObjectM125167a3.toString());
                                        C30752av.m125191a(new RunnableC30747aq(RunnableC30747aq.f117775a, jSONObjectM125167a3), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case 304:
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv INVOKE_APPACT_WHEN_SC_ON msg.");
                                    if (!C30870b.m125847a(C30869a.f118758i)) {
                                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Local switch of [umc_cfg] is off, ignore this command.");
                                        break;
                                    } else {
                                        JSONObject jSONObject8 = new JSONObject();
                                        jSONObject8.put("scene", 304);
                                        C30732ab c30732ab3 = f118815j;
                                        JSONObject jSONObjectMo125110a2 = c30732ab3.mo125110a(c30732ab3.mo125109a(), jSONObject8);
                                        if (jSONObjectMo125110a2 != null) {
                                            m125864a(UMGlobalContext.getAppContext(), C30869a.f118758i, jSONObjectMo125110a2);
                                            break;
                                        } else {
                                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "appActAction.process return null !");
                                            break;
                                        }
                                    }
                                case 305:
                                    c cVar = (c) obj;
                                    JSONObject jSONObjectM125861a = m125861a(cVar.f118826a, cVar.f118827b, cVar.f118828c);
                                    if (jSONObjectM125861a != null) {
                                        C30752av.m125191a(new RunnableC30747aq(RunnableC30747aq.f117776b, jSONObjectM125861a), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                            }
                    }
            }
        } catch (Throwable unused4) {
        }
    }
}
