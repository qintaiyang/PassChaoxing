package p820ol;

import android.content.Context;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TList;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ol.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C38255b extends MyAsyncTask<String, Void, TData<TList<Resource>>> {

    /* renamed from: h */
    public Context f141166h;

    /* renamed from: i */
    public InterfaceC26057a f141167i;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f141167i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f141167i = asyncTaskListener;
    }

    /* renamed from: w */
    public final TList<Resource> m157946w(String jsonStr) {
        TList<Resource> tList = new TList<>();
        ArrayList arrayList = new ArrayList();
        int iOptInt = 0;
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            iOptInt = jSONObject.optInt("totalPage");
            C21267t.m83998e(arrayList, jSONObject.optJSONArray("channelList"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        tList.setList(arrayList);
        tList.setPageCount(iOptInt);
        return tList;
    }

    public C38255b(Context context) {
        this.f141166h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ TData<TList<Resource>> mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        TData<TList<Resource>> tDataM157944u = m157944u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tDataM157944u;
    }

    /* renamed from: u */
    public TData<TList<Resource>> m157944u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM106675h = C26107m.m106675h(params[0]);
        TData<TList<Resource>> tData = new TData<>();
        if (C26117w.m106865q(strM106675h)) {
            if (!C33960f.m137136l(this.f141166h)) {
                tData.setResult(0);
                tData.setErrorMsg(this.f141166h.getString(C8207R.string.validate_error_tip));
            } else {
                tData.setResult(0);
                tData.setErrorMsg("网络出错了，请稍后重试吧");
            }
        } else {
            tData.setResult(1);
            tData.setData(m157946w(strM106675h));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tData;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(TData<TList<Resource>> result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f141167i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f141167i = null;
    }
}
