package p784nh;

import android.content.Context;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C21883s;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import es.C32898p;
import java.util.HashMap;
import org.json.JSONObject;
import p1100xv.C41488a;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: nh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37953a extends MyAsyncTask<String, Void, TMsg<String>> {

    /* renamed from: h */
    public InterfaceC26057a f140203h;

    /* renamed from: i */
    public Context f140204i;

    /* renamed from: v */
    public final TMsg<String> m156328v(Context context, Exception e11, String errorMsg) {
        TMsg<String> tMsg = new TMsg<>();
        tMsg.setResult(0);
        if (e11 != null) {
            tMsg.setMsg(C26119y.m106894K(context, e11));
            return tMsg;
        }
        tMsg.setMsg(errorMsg);
        return tMsg;
    }

    /* renamed from: w */
    public final TMsg<String> m156329w(String jsonStr) {
        TMsg<String> tMsg = new TMsg<>();
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            tMsg.setResult(jSONObject.optInt("result"));
            tMsg.setMsg(jSONObject.optString("msg"));
            return tMsg;
        } catch (Exception unused) {
            tMsg.setResult(0);
            tMsg.setMsg("数据解析出错");
            return tMsg;
        }
    }

    /* renamed from: y */
    public void m156331y(InterfaceC26057a listener) {
        this.f140203h = listener;
    }

    public C37953a(Context context) {
        this.f140204i = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ TMsg<String> mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        TMsg<String> tMsgM156327u = m156327u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tMsgM156327u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f140203h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public TMsg<String> m156327u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null && params.length > 0) {
            try {
                String strM86832Q1 = C21883s.m86832Q1();
                String str = params[0];
                String str2 = params[1];
                String str3 = params[2];
                String str4 = params[3];
                String str5 = params[4];
                HashMap map = new HashMap();
                map.put("naddScore", str2);
                map.put("type", str3);
                map.put("uid", str4);
                map.put("classId", str5);
                String strM139179k = C35095f.m139230l(strM86832Q1).m139280q(C41488a.m167904d(map)).m139269f(C32898p.m133724f()).m139277n().m139179k();
                if (C6782k.m24737l(strM139179k)) {
                    Context context = this.f140204i;
                    TMsg<String> tMsgM156328v = m156328v(context, null, context.getString(C25727R.string.exception_data_is_empty));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tMsgM156328v;
                }
                TMsg<String> tMsgM156329w = m156329w(strM139179k);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsgM156329w;
            } catch (Exception unused) {
                Context context2 = this.f140204i;
                TMsg<String> tMsgM156328v2 = m156328v(context2, null, context2.getString(C25727R.string.exception_data_is_empty));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsgM156328v2;
            }
        }
        TMsg<String> tMsg = new TMsg<>();
        tMsg.setResult(0);
        tMsg.setMsg("参数为空");
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tMsg;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo887o(TMsg<String> response) {
        super.mo887o(response);
        InterfaceC26057a interfaceC26057a = this.f140203h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(response);
        }
    }
}
