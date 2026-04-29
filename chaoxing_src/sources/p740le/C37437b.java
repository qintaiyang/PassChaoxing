package p740le;

import android.content.Context;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: le.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37437b extends MyAsyncTask<String, Void, Boolean> {

    /* renamed from: h */
    public Context f138160h;

    /* renamed from: i */
    public C37440e f138161i = new C37440e();

    /* renamed from: j */
    public a f138162j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: le.b$a */
    public interface a {
        /* renamed from: a */
        void mo65839a(Boolean result);
    }

    /* renamed from: w */
    public void m153774w(a onAppChangedListener) {
        this.f138162j = onAppChangedListener;
    }

    public C37437b(Context context) {
        this.f138160h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM153772u = m153772u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM153772u;
    }

    /* renamed from: u */
    public Boolean m153772u(String... params) {
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null && params.length > 0) {
            str = params[0];
        } else {
            str = "0";
        }
        this.f138161i.m153787d(this.f138160h, str);
        Boolean boolValueOf = Boolean.valueOf(this.f138161i.m153790g());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolValueOf;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        a aVar = this.f138162j;
        if (aVar != null) {
            aVar.mo65839a(result);
        }
    }
}
