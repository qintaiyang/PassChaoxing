package p784nh;

import android.content.Context;
import android.content.SharedPreferences;
import bi.C2977b;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.fanya.flower.model.MoocFlowerConfig;
import com.chaoxing.mobile.resource.flower.PetalStandardValueItem;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import nl.C37968a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: nh.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37959g extends MyAsyncTask<String, Void, Object> {

    /* renamed from: l */
    public static String f140278l = "sf_petalstandardvalue";

    /* renamed from: m */
    public static String f140279m = "MoocPetalNewVersion";

    /* renamed from: h */
    public final int f140280h = 1;

    /* renamed from: i */
    public InterfaceC26057a f140281i;

    /* renamed from: j */
    public Context f140282j;

    /* renamed from: k */
    public SharedPreferences f140283k;

    /* renamed from: B */
    public final MoocFlowerConfig m156387B() {
        MoocFlowerConfig moocFlowerConfigM156388u = m156388u(C26107m.m106675h(C21883s.m86676F5(0)));
        if (moocFlowerConfigM156388u.getLoadResult() == 2) {
            m156393z(moocFlowerConfigM156388u.getScoreStatus());
            m156386A(moocFlowerConfigM156388u.getVersion());
        }
        return moocFlowerConfigM156388u;
    }

    /* renamed from: A */
    public final void m156386A(String version) {
        this.f140283k.edit().putString(f140279m, version).commit();
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f140281i = asyncTaskListener;
    }

    /* renamed from: u */
    public final MoocFlowerConfig m156388u(String rstJson) {
        MoocFlowerConfig moocFlowerConfig = new MoocFlowerConfig();
        if (C26117w.m106865q(rstJson)) {
            moocFlowerConfig.setLoadResult(0);
            return moocFlowerConfig;
        }
        try {
            JSONObject jSONObject = new JSONObject(rstJson);
            moocFlowerConfig.setScoreStatus(C2977b.m4395b(jSONObject.optString("scoreStatus"), PetalStandardValueItem.class));
            String strOptString = jSONObject.optJSONObject("flowerVersion").optString("fversion");
            moocFlowerConfig.setLoadResult(2);
            moocFlowerConfig.setVersion(strOptString);
            return moocFlowerConfig;
        } catch (JSONException e11) {
            e11.printStackTrace();
            moocFlowerConfig.setLoadResult(0);
            return moocFlowerConfig;
        }
    }

    /* renamed from: w */
    public final String m156390w() {
        return this.f140283k.getString(f140279m, "");
    }

    /* renamed from: z */
    public final void m156393z(List<PetalStandardValueItem> standardValueItems) {
        C37968a c37968aM156429j = C37968a.m156429j(this.f140282j);
        c37968aM156429j.m156432i("3");
        for (int i11 = 0; i11 < standardValueItems.size(); i11++) {
            standardValueItems.get(i11).setFlowerType(3);
            c37968aM156429j.m156435m(standardValueItems.get(i11));
        }
    }

    public C37959g(Context mContext) {
        this.f140282j = mContext;
        this.f140283k = mContext.getSharedPreferences(f140278l, 0);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Object mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Object objM156389v = m156389v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return objM156389v;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: o */
    public void mo887o(Object o11) {
        super.mo887o(o11);
        InterfaceC26057a interfaceC26057a = this.f140281i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(o11);
        }
        this.f140281i = null;
    }

    /* renamed from: v */
    public Object m156389v(String... params) {
        MoocFlowerConfig moocFlowerConfigM156387B;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (C26117w.m106865q(m156390w()) || m156391x(m156392y(C26107m.m106675h(C21883s.m86676F5(1))))) {
            moocFlowerConfigM156387B = m156387B();
        } else {
            MoocFlowerConfig moocFlowerConfig = new MoocFlowerConfig();
            moocFlowerConfig.setLoadResult(1);
            moocFlowerConfigM156387B = moocFlowerConfig;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return moocFlowerConfigM156387B;
    }

    /* renamed from: x */
    public final boolean m156391x(String newVersion) {
        if (C26117w.m106852d(m156390w(), newVersion)) {
            return false;
        }
        return true;
    }

    /* renamed from: y */
    public final String m156392y(String rstJson) {
        if (C26117w.m106865q(rstJson)) {
            return "error";
        }
        try {
            return new JSONObject(rstJson).optJSONObject("flowerVersion").optString("fversion");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "error";
        }
    }
}
