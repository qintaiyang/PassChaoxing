package com.chaoxing.mobile.notify;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.widget.C19726b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33659h;
import hk.C33668q;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19069i {

    /* renamed from: c */
    public static final String f69722c = "i";

    /* renamed from: d */
    public static C19069i f69723d;

    /* renamed from: a */
    public Context f69724a;

    /* renamed from: b */
    public C33659h f69725b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.i$a */
    public class a implements InterfaceC40499d<NoticeInfo> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoticeInfo noticeInfo) {
            if (noticeInfo == null) {
                C6518a.m23606k(C19069i.this.f69724a, "暂未找到最新的一条通知").m23623s();
                return;
            }
            String strM91367f = C22775j0.m91367f(C19069i.this.f69724a, "floatingWindowViewNoticeId_" + AccountManager.m97946E().m97969F().getPuid(), "");
            if (!C26117w.m106867s(strM91367f) && Integer.parseInt(strM91367f) == noticeInfo.getId()) {
                C19726b.m77693f(C19069i.this.f69724a).m77696g();
            }
            Intent intent = new Intent(C19069i.this.f69724a, (Class<?>) NoticeBodyActivity.class);
            if (!Activity.class.isInstance(C19069i.this.f69724a)) {
                intent.addFlags(268435456);
            }
            Bundle bundle = new Bundle();
            bundle.putInt("sendTag", noticeInfo.getSendTag());
            bundle.putInt(C33668q.f128738h, noticeInfo.getId());
            bundle.putInt("folderId", noticeInfo.getFolderId());
            bundle.putInt("sourceType", noticeInfo.getSourceType());
            bundle.putString("noticeUUID", noticeInfo.getUuid());
            bundle.putString("idCode", noticeInfo.getIdCode());
            intent.putExtras(bundle);
            C19069i.this.f69724a.startActivity(intent);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.i$b */
    public class b implements InterfaceC40498c<NoticeInfo> {
        public b() {
        }

        /* renamed from: a */
        public NoticeInfo m75055a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int iM136155z = C19069i.this.f69725b.m136155z();
            NoticeInfo noticeInfoM136094F = C19069i.this.f69725b.m136094F(iM136155z + "");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM136094F;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoticeInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeInfo noticeInfoM75055a = m75055a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM75055a;
        }
    }

    /* renamed from: c */
    public static C19069i m75050c(Context context) {
        if (f69723d == null) {
            f69723d = new C19069i(context.getApplicationContext());
        }
        return f69723d;
    }

    /* renamed from: d */
    public NoticeInfo m75051d() {
        int iM136155z = this.f69725b.m136155z();
        return this.f69725b.m136094F(iM136155z + "");
    }

    /* renamed from: f */
    public void m75053f(NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return;
        }
        String strM91367f = C22775j0.m91367f(this.f69724a, "floatingWindowViewNoticeId_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (!C26117w.m106867s(strM91367f) && Integer.parseInt(strM91367f) == noticeInfo.getId()) {
            C19726b.m77693f(this.f69724a).m77696g();
        }
        Intent intent = new Intent(this.f69724a, (Class<?>) NoticeBodyActivity.class);
        if (!Activity.class.isInstance(this.f69724a)) {
            intent.addFlags(268435456);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("sendTag", noticeInfo.getSendTag());
        bundle.putInt(C33668q.f128738h, noticeInfo.getId());
        bundle.putInt("folderId", noticeInfo.getFolderId());
        bundle.putInt("sourceType", noticeInfo.getSourceType());
        bundle.putString("noticeUUID", noticeInfo.getUuid());
        bundle.putString("idCode", noticeInfo.getIdCode());
        intent.putExtras(bundle);
        this.f69724a.startActivity(intent);
    }

    public C19069i(Context context) {
        this.f69724a = context;
        this.f69725b = C33659h.m136085t(context);
    }

    /* renamed from: e */
    public void m75052e() {
        C40496a.m164886b().mo31222a(new b()).mo31205b(new a());
    }
}
