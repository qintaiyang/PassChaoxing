package p743lh;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.facedetection.sensetime.bean.SenseLiveResult;
import com.chaoxing.facedetection.sensetime.bean.SenseSDKConfig;
import com.chaoxing.facedetection.sensetime.bean.SenseSession;
import com.chaoxing.library.data.DataModel;
import de.C32535s;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p1119yd.C41628a;
import p652ib.InterfaceC33951k;
import p678j9.C35095f;
import p678j9.C35109t;
import p711k9.InterfaceC35290d;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lh.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37463d implements InterfaceC33951k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lh.d$a */
    public class a implements InterfaceC35290d<DataModel<SenseSession>> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataModel<SenseSession> mo19124b(ResponseBody responseBody) throws IOException {
            return C37463d.this.m153933h(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lh.d$b */
    public class b implements InterfaceC35290d<DataModel<SenseLiveResult>> {
        public b() {
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataModel<SenseLiveResult> mo19124b(ResponseBody responseBody) throws IOException {
            return C37463d.this.m153932g(responseBody.string());
        }
    }

    @Override // p652ib.InterfaceC33951k
    /* renamed from: a */
    public LiveData<DataModel<SenseLiveResult>> mo137098a(String session_id) {
        final LiveData<C35109t<DataModel<SenseLiveResult>>> liveDataM153926a = ((InterfaceC37460a) C35095f.m139223e("https://mooc1-api.chaoxing.com/").m140461n(C32535s.a.f125887b).m140463p(new b()).m140462o(InterfaceC37460a.class)).m153926a(session_id);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM153926a, new Observer() { // from class: lh.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C37463d.m153928c(mediatorLiveData, liveDataM153926a, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    @Override // p652ib.InterfaceC33951k
    /* renamed from: b */
    public LiveData<DataModel<SenseSession>> mo137099b(SenseSDKConfig config) {
        HashMap map = new HashMap();
        if (config.getActionCount() != -1) {
            map.put("action_number", config.getActionCount() + "");
        }
        if (config.getColorLiveness() != -1) {
            map.put("disable_color_liveness", config.getColorLiveness() + "");
        }
        if (config.getDefake() != -1) {
            map.put("enable_defake", config.getDefake() + "");
        }
        if (!TextUtils.isEmpty(config.getCandidate_actions())) {
            map.put("candidate_actions", config.getCandidate_actions());
        }
        final LiveData<C35109t<DataModel<SenseSession>>> liveDataM153927b = ((InterfaceC37460a) C35095f.m139223e("https://mooc1-api.chaoxing.com/").m140461n(C32535s.a.f125888c).m140463p(new a()).m140462o(InterfaceC37460a.class)).m153927b(map);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM153927b, new Observer() { // from class: lh.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C37463d.m153929d(mediatorLiveData, liveDataM153927b, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: g */
    public final DataModel<SenseLiveResult> m153932g(String json) {
        DataModel<SenseLiveResult> dataModel = new DataModel<>();
        try {
            JSONObject jSONObject = new JSONObject(json);
            if (jSONObject.optInt("code") == 0) {
                SenseLiveResult senseLiveResult = (SenseLiveResult) C40262a.m163448a(jSONObject.optJSONObject("data").optString("session_result"), SenseLiveResult.class);
                dataModel.setResult(1);
                dataModel.setData(senseLiveResult);
                return dataModel;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            dataModel.setErrorMsg("code:" + jSONObjectOptJSONObject.optInt("code") + "," + jSONObjectOptJSONObject.optString("message"));
            return dataModel;
        } catch (Exception unused) {
            dataModel.setErrorMsg("data parse error");
            return dataModel;
        }
    }

    /* renamed from: h */
    public final DataModel<SenseSession> m153933h(String json) {
        DataModel<SenseSession> dataModel = new DataModel<>();
        try {
            JSONObject jSONObject = new JSONObject(json);
            if (jSONObject.optInt("code") == 0) {
                SenseSession senseSession = (SenseSession) C40262a.m163448a(jSONObject.optString("data"), SenseSession.class);
                dataModel.setResult(1);
                dataModel.setData(senseSession);
                return dataModel;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            dataModel.setErrorMsg("code:" + jSONObjectOptJSONObject.optInt("code") + "," + jSONObjectOptJSONObject.optString("message"));
            return dataModel;
        } catch (Exception unused) {
            dataModel.setErrorMsg("data parse error");
            return dataModel;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m153928c(MediatorLiveData mediatorLiveData, LiveData liveData, C35109t c35109t) {
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful()) {
            mediatorLiveData.postValue((DataModel) c35109t.m139286g());
            return;
        }
        DataModel dataModel = new DataModel();
        dataModel.setErrorMsg(C41628a.m168537a(c35109t.m139289q()));
        mediatorLiveData.postValue(dataModel);
    }

    /* renamed from: d */
    public static /* synthetic */ void m153929d(MediatorLiveData mediatorLiveData, LiveData liveData, C35109t c35109t) {
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful()) {
            mediatorLiveData.postValue((DataModel) c35109t.m139286g());
            return;
        }
        DataModel dataModel = new DataModel();
        dataModel.setErrorMsg(C41628a.m168537a(c35109t.m139289q()));
        mediatorLiveData.postValue(dataModel);
    }
}
