package com.chaoxing.mobile.main.p235ui;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.mobile.fanya.persistence.SimpleReponseObserver;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.main.Model.LastLive;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.ui.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17121i {

    /* renamed from: a */
    public static C17121i f61109a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.i$a */
    public class a implements InterfaceC39534f<LastLive> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f61110a;

        public a(final MutableLiveData val$liveData) {
            this.f61110a = val$liveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LastLive> call, C39533e0<LastLive> response) {
            if (response == null || !response.m160417g()) {
                return;
            }
            this.f61110a.postValue(response.m160413a());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LastLive> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.i$b */
    public class b extends AbstractC33340c<LastLive> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LastLive mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            LastLive lastLive = new LastLive();
            try {
                JSONObject jSONObject = new JSONObject(strString);
                int iOptInt = jSONObject.optInt("result");
                lastLive.setResult(iOptInt);
                if (iOptInt == 1) {
                    String strOptString = jSONObject.optString("data");
                    lastLive.setLiveParamsStr(strOptString);
                    if (C33960f.m137137m(strOptString)) {
                        lastLive.setLiveParams((LiveParams) C41243d.m166798a().m107935r(strOptString, LiveParams.class));
                        return lastLive;
                    }
                }
                return lastLive;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return lastLive;
            }
        }
    }

    /* renamed from: d */
    public static C17121i m66350d() {
        if (f61109a == null) {
            synchronized (C17121i.class) {
                try {
                    if (f61109a == null) {
                        f61109a = new C17121i();
                    }
                } finally {
                }
            }
        }
        return f61109a;
    }

    /* renamed from: a */
    public LiveData<LastLive> m66351a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37478d) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125886a, "https://zhibo.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154076H().mo160392i(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: b */
    public LiveData<C32518b<String>> m66352b() {
        return ((InterfaceC37478d) C32535s.m132431c("https://x.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154126a0();
    }

    /* renamed from: c */
    public final String m66353c(String puid, String type) {
        return C26104j.m106658d(type + puid + "qK`b3XjC");
    }

    /* renamed from: e */
    public void m66354e(LifecycleOwner Owner, String synClassroomId) {
        if (C26117w.m106867s(synClassroomId)) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132431c("https://x.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154070F(synClassroomId).observe(Owner, new SimpleReponseObserver());
    }

    /* renamed from: f */
    public void m66355f(LifecycleOwner Owner, String type) {
        if (!AccountManager.m97946E().m98012c0()) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            ((InterfaceC37478d) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC37478d.class)).m154115V(puid, type, m66353c(puid, type).toUpperCase()).observe(Owner, new SimpleReponseObserver());
        }
    }
}
