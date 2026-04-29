package com.chaoxing.mobile.login.util;

import android.content.Context;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8725h3;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.note.manager.C17369k;
import com.chaoxing.mobile.note.p238ui.ShareDynamicListFragmentNew;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24192k;
import com.chaoxing.study.contacts.manager.C24197p;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import jo.C35171a;
import p693js.C35187a;
import p693js.C35188b;
import p693js.C35189c;
import p693js.C35190d;
import p693js.C35191e;
import p693js.C35192f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16861a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.util.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;

        public a(final Context val$appContext) {
            this.val$appContext = val$appContext;
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16861a.m65273b(this.val$appContext);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static void m65272a(Context context) {
        Context applicationContext = context.getApplicationContext();
        C20714f.m81886n().m81905R();
        C8717g0.m33312u0(applicationContext).m33367t1("clearInfoWhenLogout");
        new Thread(new a(applicationContext)).start();
        C35171a.m139765e(context).m139772k();
    }

    /* renamed from: b */
    public static void m65273b(Context context) throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        C35190d.m139932j(context).m139934h();
        C35191e.m139942m(context).m139946j();
        C8750m3.m33574y(context).m33590r();
        ConversationFolderManager.m32733a0();
        C8698c2.m32992l(context).m32997f();
        C8814z2.m34258E();
        C24207u.m98767w0();
        C24183b.m98425j(context).m98428f();
        C17369k.m67541c().m67542a();
        C8725h3.m33459d().m33461b();
        C22775j0.m91372k(context, ShareDynamicListFragmentNew.f65356b2);
        C24197p.m98585s();
        C8768q1.m33749f2();
        C24192k.m98528t();
        m65274c();
    }

    /* renamed from: c */
    public static void m65274c() {
        C24169d.m98323n0();
        C35189c.m139843h();
        C35188b.m139831g();
        C35187a.m139802g();
        C35192f.m139959g();
    }
}
