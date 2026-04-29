package com.chaoxing.mobile.login.persistence;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.activity.C8251b;
import com.chaoxing.mobile.activity.PromotionData;
import com.chaoxing.mobile.login.model.InviteHistory;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import ie.C33967m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p540e9.SharedPreferencesC32779b;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.persistence.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16780e {

    /* renamed from: a */
    public static final String f59683a = "cx_invite_code_cache";

    /* renamed from: b */
    public static final String f59684b = "meeting_invite_code_";

    /* renamed from: c */
    public static final String f59685c = "recent_invite_code_";

    /* renamed from: d */
    public static final int f59686d = 8;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.persistence.e$a */
    public class a implements InterfaceC40731c<List<InviteHistory>> {

        /* renamed from: a */
        public final /* synthetic */ Context f59687a;

        /* renamed from: b */
        public final /* synthetic */ String f59688b;

        public a(final Context val$appContext, final String val$puid) {
            this.f59687a = val$appContext;
            this.f59688b = val$puid;
        }

        /* renamed from: a */
        public List<InviteHistory> m65035a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<InviteHistory> listM65030h = C16780e.m65030h(this.f59687a, this.f59688b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM65030h;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ List<InviteHistory> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<InviteHistory> listM65035a = m65035a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM65035a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.persistence.e$b */
    public class b extends C2815a<List<InviteHistory>> {
    }

    /* renamed from: h */
    public static List<InviteHistory> m65030h(Context appContext, String puid) {
        String string = SharedPreferencesC32779b.m133260k(appContext, f59683a).getString(m65033k(puid), "");
        if (C33960f.m137137m(string)) {
            try {
                return (List) C41243d.m166798a().m107936s(string, new b().m2969g());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return new ArrayList();
    }

    /* renamed from: i */
    public static LiveData<String> m65031i() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        final String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            mutableLiveData.postValue("");
            return mutableLiveData;
        }
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.login.persistence.d
            @Override // java.lang.Runnable
            public final void run() {
                mutableLiveData.postValue(C16780e.m65032j(puid, C16780e.m65029g()));
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: j */
    public static String m65032j(String puid, long expireInterval) {
        String strM137208o;
        JSONObject jSONObject;
        if (expireInterval == 0) {
            return "";
        }
        try {
            strM137208o = C33967m.m137208o(C8104e.m30969l().m30979m(), f59683a, f59684b + puid, "");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (C33960f.m137127c(strM137208o)) {
            return "";
        }
        JSONArray jSONArray = new JSONArray(strM137208o);
        if (jSONArray.length() > 0 && (jSONObject = jSONArray.getJSONObject(0)) != null) {
            String strOptString = jSONObject.optString("invite_code");
            long jOptLong = jSONObject.optLong("create_time");
            if (expireInterval > 0) {
                if (System.currentTimeMillis() - jOptLong >= expireInterval) {
                    return "";
                }
            }
            return strOptString;
        }
        return "";
    }

    /* renamed from: k */
    public static String m65033k(String puid) {
        return "recent_invite_code__" + puid;
    }

    /* renamed from: a */
    public static /* synthetic */ List m65023a(CallData callData) {
        if (callData.getData() == null) {
            return new ArrayList();
        }
        return (List) callData.getData();
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m65024b(Context context, String str, String str2) {
        List<InviteHistory> listM65030h = m65030h(context, str);
        InviteHistory inviteHistory = new InviteHistory(str2);
        listM65030h.remove(inviteHistory);
        listM65030h.add(0, inviteHistory);
        if (listM65030h.size() > 8) {
            listM65030h = listM65030h.subList(0, 8);
        }
        SharedPreferencesC32779b.m133260k(context, f59683a).edit().putString(m65033k(str), C41243d.m166798a().m107913D(listM65030h)).apply();
        return Boolean.TRUE;
    }

    /* renamed from: d */
    public static LiveData<List<InviteHistory>> m65026d() {
        return Transformations.map(C40729a.m165577c(new a(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid())).execute(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.login.persistence.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C16780e.m65023a((CallData) obj);
            }
        });
    }

    /* renamed from: e */
    public static LiveData<Boolean> m65027e(final String code) {
        if (!AccountManager.m97946E().m98012c0() && !C33960f.m137127c(code)) {
            final Application applicationM30979m = C8104e.m30969l().m30979m();
            final String puid = AccountManager.m97946E().m97969F().getPuid();
            return Transformations.map(C40729a.m165577c(new InterfaceC40731c() { // from class: com.chaoxing.mobile.login.persistence.a
                @Override // p1015vd.InterfaceC40731c
                public final Object doInBackground() {
                    return C16780e.m65024b(applicationM30979m, puid, code);
                }
            }).execute(), new C16777b());
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Boolean.FALSE);
        return mutableLiveData;
    }

    /* renamed from: f */
    public static void m65028f() {
        SharedPreferencesC32779b.m133260k(C8104e.m30969l().m30979m(), f59683a).edit().remove(m65033k(AccountManager.m97946E().m97969F().getPuid())).apply();
    }

    /* renamed from: g */
    public static long m65029g() {
        int inviteCodeDuration;
        PromotionData promotionDataM31637a = C8251b.m31637a(C8104e.m30969l().m30979m());
        if (promotionDataM31637a != null && (inviteCodeDuration = promotionDataM31637a.getInviteCodeDuration()) >= 0) {
            return inviteCodeDuration * 3600 * 1000;
        }
        return 28800000L;
    }

    /* renamed from: l */
    public static void m65034l(String code) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid) || C33960f.m137127c(code)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("invite_code", code);
            jSONObject.put("create_time", System.currentTimeMillis());
            jSONArray.put(jSONObject);
            String string = jSONArray.toString();
            C33967m.m137187A(C8104e.m30969l().m30979m(), f59683a, f59684b + puid, string);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
