package p784nh;

import android.content.Context;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.fanya.flower.model.MoocMemberItem;
import com.chaoxing.mobile.fanya.flower.model.MoocParam;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticData;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticDataItem;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import es.C32898p;
import ht.C33688c;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1100xv.C41488a;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: nh.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37954b extends MyAsyncTask<String, Void, TDataListNew<MoocStaticData>> {

    /* renamed from: h */
    public InterfaceC26057a f140205h;

    /* renamed from: i */
    public Context f140206i;

    /* renamed from: j */
    public List<MoocMemberItem> f140207j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.b$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f140208a;

        /* renamed from: b */
        public final /* synthetic */ Class f140209b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f140208a = val$args;
            this.f140209b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f140208a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f140209b;
        }
    }

    /* renamed from: B */
    public static ParameterizedType m156332B(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    /* renamed from: A */
    public void m156333A(List<MoocMemberItem> memberItems) {
        this.f140207j = memberItems;
    }

    /* renamed from: v */
    public final TDataListNew<MoocStaticData> m156335v(Context context, Exception e11, String errorMsg) {
        TDataListNew<MoocStaticData> tDataListNew = new TDataListNew<>();
        tDataListNew.setResult(0);
        if (e11 != null) {
            tDataListNew.setMsg(C26119y.m106894K(context, e11));
            return tDataListNew;
        }
        tDataListNew.setMsg(errorMsg);
        return tDataListNew;
    }

    /* renamed from: w */
    public final TDataListNew<MoocStaticData> m156336w(String jsonStr) {
        TDataListNew<MoocStaticData> tDataListNew = new TDataListNew<>();
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            int iOptInt = jSONObject.optInt("result");
            tDataListNew.setResult(iOptInt);
            if (iOptInt != 1) {
                tDataListNew.setMsg(jSONObject.optString("msg"));
                return tDataListNew;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            Iterator itKeys = jSONObjectOptJSONObject.keys();
            ArrayList arrayList = new ArrayList();
            while (itKeys.hasNext()) {
                MoocStaticData moocStaticData = new MoocStaticData();
                String str = (String) itKeys.next();
                JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray(str);
                ArrayList arrayList2 = new ArrayList();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    MoocStaticDataItem moocStaticDataItem = new MoocStaticDataItem();
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    moocStaticDataItem.setId(jSONObject2.optInt("id"));
                    moocStaticDataItem.setAddScore(jSONObject2.optInt("addScore"));
                    moocStaticDataItem.setScore(jSONObject2.optInt(C33688c.d.f128924q));
                    moocStaticDataItem.setType(jSONObject2.optInt("type"));
                    moocStaticDataItem.setUid(jSONObject2.optString("uid"));
                    moocStaticDataItem.setClassId(jSONObject2.optString("classId"));
                    arrayList2.add(moocStaticDataItem);
                }
                moocStaticData.setDataItems(arrayList2);
                moocStaticData.setUid(str);
                arrayList.add(moocStaticData);
            }
            tDataListNew.setData(arrayList);
            return tDataListNew;
        } catch (Exception unused) {
            tDataListNew.setResult(0);
            tDataListNew.setMsg("数据解析出错");
            return tDataListNew;
        }
    }

    /* renamed from: x */
    public final String m156337x() {
        MoocParam moocParam = new MoocParam();
        moocParam.setData(this.f140207j);
        return C41243d.m166798a().m107913D(moocParam);
    }

    /* renamed from: z */
    public void m156339z(InterfaceC26057a listener) {
        this.f140205h = listener;
    }

    public C37954b(Context context) {
        this.f140206i = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ TDataListNew<MoocStaticData> mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        TDataListNew<MoocStaticData> tDataListNewM156334u = m156334u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tDataListNewM156334u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f140205h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public TDataListNew<MoocStaticData> m156334u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null && params.length > 0) {
            try {
                String str = params[0];
                String strM156337x = m156337x();
                HashMap map = new HashMap();
                map.put("data", strM156337x);
                String strM139179k = C35095f.m139230l(str).m139280q(C41488a.m167904d(map)).m139269f(C32898p.m133724f()).m139277n().m139179k();
                if (C6782k.m24737l(strM139179k)) {
                    Context context = this.f140206i;
                    TDataListNew<MoocStaticData> tDataListNewM156335v = m156335v(context, null, context.getString(C25727R.string.exception_data_is_empty));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tDataListNewM156335v;
                }
                TDataListNew<MoocStaticData> tDataListNewM156336w = m156336w(strM139179k);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListNewM156336w;
            } catch (Exception unused) {
                Context context2 = this.f140206i;
                TDataListNew<MoocStaticData> tDataListNewM156335v2 = m156335v(context2, null, context2.getString(C25727R.string.exception_data_is_empty));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListNewM156335v2;
            }
        }
        TDataListNew<MoocStaticData> tDataListNew = new TDataListNew<>();
        tDataListNew.setResult(0);
        tDataListNew.setMsg("参数为空");
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tDataListNew;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(TDataListNew<MoocStaticData> response) {
        super.mo887o(response);
        InterfaceC26057a interfaceC26057a = this.f140205h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(response);
        }
    }
}
