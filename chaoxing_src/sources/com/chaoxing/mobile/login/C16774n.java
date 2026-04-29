package com.chaoxing.mobile.login;

import android.content.Context;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.login.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16774n extends MyAsyncTask<C16765m, Void, TData<C16775o>> {

    /* renamed from: j */
    public static final String f59671j = "n";

    /* renamed from: h */
    public Context f59672h;

    /* renamed from: i */
    public InterfaceC26057a f59673i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.n$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f59674a;

        /* renamed from: b */
        public final /* synthetic */ Class f59675b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f59674a = val$args;
            this.f59675b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f59674a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f59675b;
        }
    }

    /* renamed from: y */
    public static ParameterizedType m65014y(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f59673i;
    }

    /* renamed from: v */
    public final List<NameValuePair> m65016v(C16765m validataParams) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("username", validataParams.m64989h()));
        arrayList.add(new BasicNameValuePair("password", validataParams.m64985d()));
        arrayList.add(new BasicNameValuePair("schoolid", validataParams.m64987f() + ""));
        arrayList.add(new BasicNameValuePair("accounttypeid", validataParams.m64982a() + ""));
        if (!C26115u.m106829l(validataParams.m64986e())) {
            arrayList.add(new BasicNameValuePair("phone", validataParams.m64986e()));
        }
        if (!C26115u.m106829l(validataParams.m64984c())) {
            arrayList.add(new BasicNameValuePair("email", validataParams.m64984c()));
        }
        if (!C26115u.m106829l(validataParams.m64988g())) {
            arrayList.add(new BasicNameValuePair("upwd", validataParams.m64988g()));
        }
        if (validataParams.m64983b() != 0) {
            arrayList.add(new BasicNameValuePair("areaid", validataParams.m64983b() + ""));
        }
        return arrayList;
    }

    /* renamed from: x */
    public void m65018x(C26058b asyncTaskListenerImpl) {
        this.f59673i = asyncTaskListenerImpl;
    }

    public C16774n(Context mContext) {
        this.f59672h = mContext;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ TData<C16775o> mo886e(C16765m[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        TData<C16775o> tDataM65015u = m65015u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tDataM65015u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f59673i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public TData<C16775o> m65015u(C16765m... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM106675h = C26107m.m106675h(C21883s.m87205p9(m65016v(params[0])));
        TData<C16775o> tData = new TData<>();
        if (C26115u.m106829l(strM106675h)) {
            if (!C33960f.m137136l(this.f59672h)) {
                tData.setResult(-2);
                tData.setErrorMsg(this.f59672h.getString(C8207R.string.validate_error_tip));
            } else {
                tData.setResult(0);
                tData.setErrorMsg("网络出错了，请稍后重试吧");
            }
        } else {
            try {
                tData = (TData) C41243d.m166798a().m107936s(strM106675h, m65014y(TData.class, C16775o.class));
            } catch (Exception unused) {
                tData.setResult(0);
                tData.setErrorMsg("数据出错");
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return tData;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(TData<C16775o> result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f59673i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f59673i = null;
    }
}
