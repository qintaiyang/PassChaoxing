package com.chaoxing.mobile.resource.flower;

import android.content.Context;
import android.content.SharedPreferences;
import bi.C2977b;
import com.chaoxing.mobile.C21883s;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import nl.C37968a;
import org.json.JSONException;
import org.json.JSONObject;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21123f {

    /* renamed from: a */
    public final int f77598a = 7;

    /* renamed from: b */
    public Context f77599b;

    /* renamed from: c */
    public SharedPreferences f77600c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.f$a */
    public class a implements InterfaceC40498c<PetalsStandardValue> {
        public a() {
        }

        /* renamed from: a */
        public PetalsStandardValue m83464a() {
            PetalsStandardValue petalsStandardValueM83463p;
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zM83427b = C21120c.m83426a().m83427b(C21123f.this.f77599b);
            if (C21123f.this.m83455h() == -1 || !C21123f.this.m83457j() || !zM83427b) {
                petalsStandardValueM83463p = C21123f.this.m83463p();
            } else {
                if (C21123f.this.m83456i(C21123f.this.m83459l(C26107m.m106675h(C21883s.m87245s4(0, 1, 7))))) {
                    petalsStandardValueM83463p = C21123f.this.m83463p();
                } else {
                    petalsStandardValueM83463p = new PetalsStandardValue();
                    petalsStandardValueM83463p.setLoadResult(1);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return petalsStandardValueM83463p;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ PetalsStandardValue doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            PetalsStandardValue petalsStandardValueM83464a = m83464a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return petalsStandardValueM83464a;
        }
    }

    /* renamed from: p */
    public final PetalsStandardValue m83463p() {
        PetalsStandardValue petalsStandardValueM83454g = m83454g(C26107m.m106675h(C21883s.m87245s4(0, 0, 7)));
        if (petalsStandardValueM83454g.getLoadResult() == 2) {
            m83460m(petalsStandardValueM83454g.getFlower());
            m83461n(petalsStandardValueM83454g.getVersion());
            m83462o();
        }
        return petalsStandardValueM83454g;
    }

    /* renamed from: g */
    public final PetalsStandardValue m83454g(String rstJson) {
        PetalsStandardValue petalsStandardValue = new PetalsStandardValue();
        if (C26117w.m106865q(rstJson)) {
            petalsStandardValue.setLoadResult(0);
            return petalsStandardValue;
        }
        try {
            JSONObject jSONObject = new JSONObject(rstJson);
            if (jSONObject.optInt("result") != 1) {
                petalsStandardValue.setLoadResult(0);
                return petalsStandardValue;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
            int iOptInt = jSONObjectOptJSONObject.optInt("version");
            petalsStandardValue.setFlower(C2977b.m4395b(jSONObjectOptJSONObject.optString("flower"), PetalStandardValueItem.class));
            petalsStandardValue.setLoadResult(2);
            petalsStandardValue.setVersion(iOptInt);
            return petalsStandardValue;
        } catch (JSONException e11) {
            e11.printStackTrace();
            petalsStandardValue.setLoadResult(0);
            return petalsStandardValue;
        }
    }

    /* renamed from: h */
    public final int m83455h() {
        return this.f77600c.getInt("petalVersion", -1);
    }

    /* renamed from: j */
    public final boolean m83457j() {
        return this.f77600c.getInt("flowerVersion", 0) == 7;
    }

    /* renamed from: m */
    public final void m83460m(List<PetalStandardValueItem> standardValueItems) {
        C37968a c37968aM156429j = C37968a.m156429j(this.f77599b);
        c37968aM156429j.m156432i("2");
        c37968aM156429j.m156432i("1");
        for (int i11 = 0; i11 < standardValueItems.size(); i11++) {
            c37968aM156429j.m156435m(standardValueItems.get(i11));
        }
    }

    /* renamed from: n */
    public final void m83461n(int version) {
        this.f77600c.edit().putInt("petalVersion", version).commit();
    }

    /* renamed from: o */
    public final void m83462o() {
        this.f77600c.edit().putInt("flowerVersion", 7).commit();
    }

    public C21123f(Context mContext) {
        this.f77599b = mContext;
        this.f77600c = mContext.getSharedPreferences("sf_petalstandardvalue", 0);
    }

    /* renamed from: i */
    public final boolean m83456i(int newVersion) {
        if (m83455h() < newVersion) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public void m83458k(InterfaceC40499d callback) {
        C40496a.m164886b().mo31222a(new a()).mo31205b(callback);
    }

    /* renamed from: l */
    public final int m83459l(String rstJson) {
        if (C26117w.m106865q(rstJson)) {
            return -50;
        }
        try {
            JSONObject jSONObject = new JSONObject(rstJson);
            if (jSONObject.optInt("result") != 1) {
                return -50;
            }
            return jSONObject.optJSONObject("msg").optInt("version");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return -50;
        }
    }
}
