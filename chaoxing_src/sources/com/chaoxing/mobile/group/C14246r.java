package com.chaoxing.mobile.group;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14246r {

    /* renamed from: a */
    public Context f49143a;

    /* renamed from: b */
    public InterfaceC40497b<TDataList<Group>> f49144b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.r$a */
    public class a implements InterfaceC40498c<TDataList<Group>> {

        /* renamed from: a */
        public final /* synthetic */ String f49145a;

        public a(final String val$url) {
            this.f49145a = val$url;
        }

        /* renamed from: a */
        public TDataList<Group> m55020a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.f49145a;
            if (str != null && str.length() > 0) {
                TDataList<Group> tDataListM55021a = C14247s.m55021a(this.f49145a, C14246r.this.f49143a);
                if (tDataListM55021a == null) {
                    tDataListM55021a = new TDataList<>();
                    tDataListM55021a.setResult(0);
                    if (C33960f.m137136l(C14246r.this.f49143a)) {
                        tDataListM55021a.setErrorMsg(C14246r.this.f49143a.getString(C25727R.string.exception_data_get_error));
                    } else {
                        tDataListM55021a.setErrorMsg(C14246r.this.f49143a.getString(C25727R.string.message_no_network));
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListM55021a;
            }
            NullPointerException nullPointerException = new NullPointerException("Task's url should not be null");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw nullPointerException;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<Group> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<Group> tDataListM55020a = m55020a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM55020a;
        }
    }

    public C14246r(Context context) {
        this.f49143a = context;
    }

    /* renamed from: b */
    public void m55019b(LifecycleOwner owner, String url, InterfaceC40499d callback) {
        InterfaceC40497b<TDataList<Group>> interfaceC40497bMo31222a = C40496a.m164887c().mo31222a(new a(url));
        this.f49144b = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(owner, callback);
    }
}
