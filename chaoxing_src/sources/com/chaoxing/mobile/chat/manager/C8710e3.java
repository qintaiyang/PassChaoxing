package com.chaoxing.mobile.chat.manager;

import ae.C0133a;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.e3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8710e3 extends C10880b {

    /* renamed from: d */
    public static C8710e3 f28656d = null;

    /* renamed from: e */
    public static final String f28657e = "MsgRemindAuthManager";

    /* renamed from: f */
    public static Executor f28658f = C10881c.m41487g();

    /* renamed from: b */
    public NoticeSendAuthInfo f28659b;

    /* renamed from: c */
    public MutableLiveData<NoticeSendAuthInfo> f28660c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.e3$a */
    public class a implements InterfaceC40499d<TData<NoticeSendAuthInfo>> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<NoticeSendAuthInfo> tData) {
            if (tData == null || tData.getResult() != 1) {
                return;
            }
            C8710e3.this.f28659b = tData.getData();
            C8710e3.this.f28660c.postValue(C8710e3.this.f28659b);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.e3$b */
    public class b implements InterfaceC40498c<TData<NoticeSendAuthInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f28662a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.e3$b$a */
        public class a extends C2815a<TData<NoticeSendAuthInfo>> {
            public a() {
            }
        }

        public b(final String val$url) {
            this.f28662a = val$url;
        }

        /* renamed from: a */
        public TData<NoticeSendAuthInfo> m33120a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<NoticeSendAuthInfo> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f28662a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<NoticeSendAuthInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<NoticeSendAuthInfo> tDataM33120a = m33120a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM33120a;
        }
    }

    /* renamed from: d */
    public static C8710e3 m33117d(Context mContext) {
        if (f28656d == null) {
            f28656d = new C8710e3(mContext.getApplicationContext());
        }
        return f28656d;
    }

    public C8710e3(Context mContext) {
        super(mContext);
        this.f28660c = new MutableLiveData<>();
    }

    /* renamed from: e */
    public LiveData<NoticeSendAuthInfo> m33118e() {
        C6335d.m22919d().m23008u().mo22909i(f28657e, "getMsgRemidAuthBean");
        C40496a.m164887c().m31224b(new b(C21883s.m87143l7(this.f36805a, 1)), f28658f).mo31205b(new a());
        return this.f28660c;
    }
}
