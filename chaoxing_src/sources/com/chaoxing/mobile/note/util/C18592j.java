package com.chaoxing.mobile.note.util;

import android.content.Context;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18592j {

    /* renamed from: a */
    public static C18592j f67400a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.j$a */
    public class a implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f67401a;

        public a(final Context val$context) {
            this.f67401a = val$context;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            if (integer == null) {
                return;
            }
            int iIntValue = integer.intValue();
            if (iIntValue <= 0) {
                if (iIntValue <= 0) {
                    C18592j.this.m73089a(this.f67401a.getApplicationContext());
                }
            } else if (iIntValue <= 20 && iIntValue <= 20) {
                C17373o.m67576n(this.f67401a).m67591w();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.j$b */
    public class b implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f67403a;

        public b(final Context val$context) {
            this.f67403a = val$context;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            if (AccountManager.m97946E().m98013d0()) {
                if (integer != null && integer.intValue() > 0) {
                    return;
                }
                C17373o.m67576n(this.f67403a).m67592x();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.util.j$c */
    public class c implements InterfaceC40498c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f67405a;

        public c(final Context val$context) {
            this.f67405a = val$context;
        }

        /* renamed from: a */
        public Integer m73093a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(C17334f.m67173u(this.f67405a).m67213l());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM73093a = m73093a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM73093a;
        }
    }

    /* renamed from: c */
    public static C18592j m73088c() {
        if (f67400a == null) {
            f67400a = new C18592j();
        }
        return f67400a;
    }

    /* renamed from: a */
    public void m73089a(Context context) {
        C40496a.m164886b().mo31222a(new c(context)).mo31205b(new b(context));
    }

    /* renamed from: b */
    public void m73090b(Context context) {
        if (AccountManager.m97946E().m98012c0()) {
            C7690g.m29186T(context).m29215E();
        } else {
            C17373o.m67576n(context).m67583o(new a(context));
        }
    }
}
