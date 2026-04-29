package com.chaoxing.mobile.push;

import ae.C0133a;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.FragmentContainerActivity;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.SplashActivity;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.fanya.C12273g;
import com.chaoxing.mobile.group.p230ui.GroupMessageActivity;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.messagecenter.C17163b;
import com.chaoxing.mobile.messagecenter.MessageProfile;
import com.chaoxing.mobile.notify.C19070j;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.widget.C19726b;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.AsyncTaskC26061e;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.hyphenate.util.EasyUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import de.C32535s;
import ga.C33328b;
import hk.C33668q;
import ie.C33960f;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import ke.C35304b;
import mm.C37784b;
import org.json.JSONObject;
import p010a9.C0112b;
import p047bk.C2986a;
import p1018vj.C40759a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20722n implements InterfaceC20716h {

    /* renamed from: f */
    public static final String f76093f = "PushMessageListener";

    /* renamed from: g */
    public static C20722n f76094g;

    /* renamed from: a */
    public Ringtone f76095a;

    /* renamed from: b */
    public Handler f76096b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public int f76097c = 0;

    /* renamed from: d */
    public ThreadPoolExecutor f76098d = (ThreadPoolExecutor) Executors.newFixedThreadPool(3);

    /* renamed from: e */
    public int f76099e = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f76100a;

        /* renamed from: b */
        public final /* synthetic */ MessageProfile f76101b;

        public a(final Activity val$activity, final MessageProfile val$tipMsg) {
            this.f76100a = val$activity;
            this.f76101b = val$tipMsg;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intentM81951r = C20722n.m81951r(this.f76100a, this.f76101b);
            if (intentM81951r != null) {
                this.f76100a.startActivity(intentM81951r);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$b */
    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            C20722n.m81946k(C20722n.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f76104a;

        /* renamed from: b */
        public final /* synthetic */ MessageProfile f76105b;

        public c(final Activity val$activity, final MessageProfile val$tipMsg) {
            this.f76104a = val$activity;
            this.f76105b = val$tipMsg;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intentM81951r = C20722n.m81951r(this.f76104a, this.f76105b);
            if (intentM81951r != null) {
                this.f76104a.startActivity(intentM81951r);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$d */
    public class d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f76107a;

        /* renamed from: b */
        public final /* synthetic */ MessageProfile f76108b;

        public d(final Activity val$activity, final MessageProfile val$tipMsg) {
            this.f76107a = val$activity;
            this.f76108b = val$tipMsg;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intentM81951r = C20722n.m81951r(this.f76107a, this.f76108b);
            if (intentM81951r != null) {
                this.f76107a.startActivity(intentM81951r);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.push.n$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.push.n$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$hddUid;

            public a(final String val$hddUid) {
                this.val$hddUid = val$hddUid;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TextUtils.equals(this.val$hddUid, C37784b.m155438d())) {
                    Intent intent = new Intent(e.this.val$context, (Class<?>) MainTabActivity.class);
                    intent.addFlags(32768);
                    AccountManager.m97946E().m97966D(new Intent[]{intent, C35304b.m140468a(e.this.val$context)});
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final String val$url, final Context val$context) {
            this.val$url = val$url;
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM106677j;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM106677j = C26107m.m106677j(this.val$url);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (TextUtils.isEmpty(strM106677j)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            JSONObject jSONObject = new JSONObject(strM106677j);
            if (jSONObject.optInt("result") == 1) {
                C20722n.this.f76096b.post(new a(new JSONObject(jSONObject.optJSONObject("msg").optString("body")).optString("hddUid")));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$f */
    public class f extends Thread {
        public f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                Thread.sleep(3000L);
                if (C20722n.this.f76095a.isPlaying()) {
                    C20722n.this.f76095a.stop();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$g */
    public class g implements InterfaceC40499d<TMsg<NoticeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ Context f76110a;

        /* renamed from: b */
        public final /* synthetic */ MessageProfile f76111b;

        public g(final Context val$context, final MessageProfile val$msg) {
            this.f76110a = val$context;
            this.f76111b = val$msg;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<NoticeInfo> tMsg) {
            if (tMsg == null) {
                C6518a.m23606k(this.f76110a, "获取数据失败").m23623s();
                return;
            }
            if (tMsg.getResult() != 1) {
                String errorMsg = tMsg.getErrorMsg();
                C6518a.m23606k(this.f76110a, TextUtils.isEmpty(errorMsg) ? "获取数据失败" : errorMsg).m23623s();
                return;
            }
            NoticeInfo msg = tMsg.getMsg();
            if (msg != null) {
                if (C26115u.m106829l(msg.getSourceUrl())) {
                    Intent intent = new Intent(this.f76110a, (Class<?>) NoticeBodyActivity.class);
                    intent.addFlags(268435456);
                    intent.putExtra(C33668q.f128738h, Integer.parseInt(this.f76111b.getSid()));
                    intent.putExtra("noticetitle", this.f76111b.getCataname());
                    this.f76110a.startActivity(intent);
                    return;
                }
                msg.setIsread(1);
                msg.setRedDot(1);
                Intent intent2 = new Intent(this.f76110a, (Class<?>) WebAppViewerActivity.class);
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setTitle("");
                webViewerParams.setUseClientTool(1);
                webViewerParams.setUrl(msg.getSourceUrl());
                intent2.putExtra("webViewerParams", webViewerParams);
                intent2.addFlags(268435456);
                this.f76110a.startActivity(intent2);
                C8814z2.m34267t(this.f76110a).m34276J(3);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(this.f76110a, "获取数据失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.push.n$h */
    public class h implements InterfaceC40498c<TMsg<NoticeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ Context f76112a;

        /* renamed from: b */
        public final /* synthetic */ int f76113b;

        /* renamed from: c */
        public final /* synthetic */ MessageProfile f76114c;

        public h(final Context val$context, final int val$sendTag, final MessageProfile val$msg) {
            this.f76112a = val$context;
            this.f76113b = val$sendTag;
            this.f76114c = val$msg;
        }

        /* renamed from: a */
        public TMsg<NoticeInfo> m81966a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int width = (int) (C6515e.m23597b(C6515e.m23600e(this.f76112a)).getWidth() - C6514d.m23592a(this.f76112a, 24.0f));
            try {
                C39533e0<TMsg<NoticeInfo>> c39533e0Execute = ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74812G(this.f76113b, AccountManager.m97946E().m97969F().getPuid(), this.f76114c.getSid() + "", this.f76114c.getIdCode(), this.f76114c.getNoticeUUID(), width + "").execute();
                if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                    TMsg<NoticeInfo> tMsgM160413a = c39533e0Execute.m160413a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tMsgM160413a;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<NoticeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<NoticeInfo> tMsgM81966a = m81966a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM81966a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$i */
    public class i extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ MessageProfile f76115a;

        /* renamed from: b */
        public final /* synthetic */ Context f76116b;

        public i(final MessageProfile val$msg, final Context val$context) {
            this.f76115a = val$msg;
            this.f76116b = val$context;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null) {
                return;
            }
            TMsg tMsg = (TMsg) obj;
            if (tMsg.getResult() == 1) {
                JSONObject jSONObject = (JSONObject) tMsg.getMsg();
                if (this.f76115a.getTypeid() == 33) {
                    C20722n.m81952t(jSONObject, this.f76116b);
                } else if (this.f76115a.getTypeid() == 36) {
                    C20722n.m81953u(jSONObject, this.f76116b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.push.n$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$message;
        final /* synthetic */ MessageProfile val$tipMsg;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.push.n$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6335d.m22919d().m23008u().mo22909i(C20722n.f76093f, "pushMessage..Splashing.");
                j jVar = j.this;
                C20722n.this.m81956B(jVar.val$context, jVar.val$message, jVar.val$tipMsg);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public j(final Activity val$activity, final Context val$context, final String val$message, final MessageProfile val$tipMsg) {
            this.val$activity = val$activity;
            this.val$context = val$context;
            this.val$message = val$message;
            this.val$tipMsg = val$tipMsg;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Activity activity = this.val$activity;
            if (activity != null && !activity.isFinishing()) {
                if (this.val$activity instanceof SplashActivity) {
                    C20722n.this.f76096b.postDelayed(new a(), 5000L);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (this.val$tipMsg.getTypeid() == 30 && C16961r.f60298c == 1) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (C20722n.this.f76099e == 0 && C20722n.this.f76097c >= 3) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else if (this.val$tipMsg.getTypeid() == 30) {
                    C20722n.this.m81958n(this.val$tipMsg, this.val$activity);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    C20722n.this.m81955A(this.val$tipMsg, this.val$activity);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$k */
    public class k implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MessageProfile f76117a;

        /* renamed from: b */
        public final /* synthetic */ Activity f76118b;

        public k(final MessageProfile val$tipMsg, final Activity val$activity) {
            this.f76117a = val$tipMsg;
            this.f76118b = val$activity;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C20722n.this.m81955A(this.f76117a, this.f76118b);
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (!aBoolean.booleanValue()) {
                C20722n.this.m81955A(this.f76117a, this.f76118b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.push.n$l */
    public class l implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Activity f76120a;

        /* renamed from: b */
        public final /* synthetic */ MessageProfile f76121b;

        public l(final Activity val$activity, final MessageProfile val$tipMsg) {
            this.f76120a = val$activity;
            this.f76121b = val$tipMsg;
        }

        /* renamed from: a */
        public Boolean m81968a() {
            NoticeInfo msg;
            NBSRunnableInstrumentation.preRunMethod(this);
            int width = (int) (C6515e.m23596a(this.f76120a).getWidth() - C6514d.m23592a(this.f76120a, 24.0f));
            try {
                C39533e0<TMsg<NoticeInfo>> c39533e0Execute = ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74812G(0, AccountManager.m97946E().m97969F().getPuid(), this.f76121b.getSid() + "", this.f76121b.getIdCode(), this.f76121b.getNoticeUUID(), width + "").execute();
                if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                    TMsg<NoticeInfo> tMsgM160413a = c39533e0Execute.m160413a();
                    boolean z11 = true;
                    if (tMsgM160413a.getResult() == 1 && (msg = tMsgM160413a.getMsg()) != null) {
                        if (msg.getIsread() != 1) {
                            z11 = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z11);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return boolValueOf;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM81968a = m81968a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM81968a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$m */
    public class m implements DialogInterface.OnDismissListener {
        public m() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            C20722n.m81946k(C20722n.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.n$n */
    public class n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f76124a;

        /* renamed from: b */
        public final /* synthetic */ MessageProfile f76125b;

        public n(final Activity val$activity, final MessageProfile val$tipMsg) {
            this.f76124a = val$activity;
            this.f76125b = val$tipMsg;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intentM81951r = C20722n.m81951r(this.f76124a, this.f76125b);
            if (intentM81951r != null) {
                this.f76124a.startActivity(intentM81951r);
            }
        }
    }

    /* renamed from: r */
    public static Intent m81951r(Context context, MessageProfile msg) {
        if (msg != null && msg.getTypeid() != 0 && msg.getTypeid() != 101) {
            if (msg.getTypeid() == 30) {
                if (TextUtils.isEmpty(msg.getSid())) {
                    return null;
                }
                m81954v(0, context, msg);
            } else if (msg.getTypeid() != 31) {
                if (msg.getTypeid() == 32) {
                    Intent intent = new Intent(context, (Class<?>) GroupMessageActivity.class);
                    Bundle bundle = new Bundle();
                    bundle.putInt("from", 1);
                    intent.putExtra("args", bundle);
                    intent.addFlags(268435456);
                    return intent;
                }
                if (msg.getTypeid() != 33 && msg.getTypeid() != 36) {
                    if (TextUtils.isEmpty(msg.getId())) {
                        return null;
                    }
                    Intent intent2 = new Intent(context, (Class<?>) LoadingMessageBodyDlg.class);
                    intent2.addFlags(268435456);
                    intent2.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, msg);
                    return intent2;
                }
                new AsyncTaskC26061e(context, C21883s.m87321x5(msg.getId()), JSONObject.class, new i(msg, context)).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
            }
        }
        return null;
    }

    /* renamed from: y */
    public final void m81963y(Context context, String message, MessageProfile tipMsg) {
        MessageProfile messageProfileM81979b = C20724p.m81979b(message, false);
        if (messageProfileM81979b != null) {
            C6335d.m22919d().m23008u().mo22909i(f76093f, "pushMessage...");
            C17163b c17163b = new C17163b(context);
            messageProfileM81979b.setUid(m81960s(context));
            c17163b.m66565m(messageProfileM81979b);
            messageProfileM81979b.setTitle(context.getString(C8207R.string.this_app_name));
            C20729q.m81990m().m82005u(context, tipMsg.getCataname(), tipMsg.getDescription(), message);
            m81962x(context, tipMsg.getSound());
        }
    }

    /* renamed from: k */
    public static /* synthetic */ int m81946k(C20722n c20722n) {
        int i11 = c20722n.f76097c;
        c20722n.f76097c = i11 - 1;
        return i11;
    }

    /* renamed from: q */
    public static C20722n m81950q() {
        if (f76094g == null) {
            f76094g = new C20722n();
        }
        return f76094g;
    }

    /* renamed from: t */
    public static void m81952t(JSONObject joMessage, Context context) {
        if (joMessage == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(joMessage.optString("body")).optJSONObject("content");
            String strOptString = jSONObjectOptJSONObject.optString("resTitle");
            String strOptString2 = jSONObjectOptJSONObject.optString("resUrl");
            new C12273g(context).m47379c(jSONObjectOptJSONObject.optString("activeId"), AccountManager.m97946E().m97969F().getPuid());
            if (C33960f.m137129e(strOptString2)) {
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle(strOptString);
            webViewerParams.setUseClientTool(1);
            webViewerParams.setUrl(strOptString2);
            Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            context.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u */
    public static void m81953u(JSONObject joMessage, Context context) {
        if (joMessage == null) {
            return;
        }
        try {
            Resource resource = (Resource) C0133a.m637b(joMessage.optString("body"), Resource.class);
            if (resource != null) {
                new C21234p().m83857i(context, null, resource);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: A */
    public final void m81955A(MessageProfile tipMsg, final Activity activity) {
        if (this.f76099e == 0 && this.f76097c >= 3) {
            this.f76098d.getQueue().clear();
            return;
        }
        if (C26119y.m106919e0(activity)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f76093f, "showMsgDialog. = " + tipMsg.getDescription());
        if (C26117w.m106867s(tipMsg.getDescription())) {
            return;
        }
        m81962x(activity, tipMsg.getSound());
        int typeid = tipMsg.getTypeid();
        String abname = C7649b.f24733I;
        if (typeid != 30) {
            C6335d.m22919d().m23008u().mo22909i(f76093f, "showMsgDialog. getTypeid else");
            this.f76097c++;
            CustomerDialog customerDialog = new CustomerDialog(activity);
            if (!C33960f.m137129e(tipMsg.getCataname())) {
                customerDialog.m24879v(tipMsg.getCataname());
            }
            customerDialog.setOnDismissListener(new b());
            if (tipMsg.getAtype() == 3) {
                customerDialog.setCancelable(false);
                customerDialog.m24858C(tipMsg.getDescription()).m24865J(C8207R.string.look_over, new c(activity, tipMsg)).show();
                return;
            } else if (tipMsg.getAtype() != 4) {
                C6335d.m22919d().m23008u().mo22909i(f76093f, "showMsgDialog.aType else");
                customerDialog.setCancelable(false);
                customerDialog.m24858C(tipMsg.getDescription()).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.look_over, new d(activity, tipMsg)).show();
                return;
            } else {
                if (!TextUtils.isEmpty(tipMsg.getAbname())) {
                    abname = tipMsg.getAbname();
                }
                customerDialog.setCancelable(false);
                customerDialog.m24858C(tipMsg.getDescription()).m24866K(abname, null).show();
                return;
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f76093f, "showMsgDialog. getTypeid 30");
        if (this.f76099e != 0) {
            if (C33328b.m135101a(activity)) {
                C19726b.m77693f(activity).m77698i(tipMsg);
                return;
            } else {
                new AlertDialog.Builder(activity).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.push.m
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        Activity activity2 = activity;
                        activity2.startActivityForResult(C33328b.m135102b(activity2), C40759a.f148427c);
                    }
                }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
                return;
            }
        }
        this.f76097c++;
        CustomerDialog customerDialog2 = new CustomerDialog(activity);
        if (!C33960f.m137129e(tipMsg.getCataname())) {
            customerDialog2.m24879v(tipMsg.getCataname());
        }
        customerDialog2.setOnDismissListener(new m());
        if (tipMsg.getAtype() == 3) {
            customerDialog2.setCancelable(false);
            customerDialog2.m24858C(tipMsg.getDescription()).m24865J(C8207R.string.look_over, new n(activity, tipMsg)).show();
        } else if (tipMsg.getAtype() != 4) {
            customerDialog2.setCancelable(false);
            customerDialog2.m24858C(tipMsg.getDescription()).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.look_over, new a(activity, tipMsg)).show();
        } else {
            if (!TextUtils.isEmpty(tipMsg.getAbname())) {
                abname = tipMsg.getAbname();
            }
            customerDialog2.setCancelable(false);
            customerDialog2.m24858C(tipMsg.getDescription()).m24866K(abname, null).show();
        }
    }

    /* renamed from: B */
    public final void m81956B(final Context context, final String message, final MessageProfile tipMsg) {
        if (tipMsg == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f76093f, "showNoticeMessage...= " + tipMsg.getTypeid());
        if (C19070j.m75056c().m75058b(tipMsg.getSid())) {
            C6335d.m22919d().m23008u().mo22909i(f76093f, "showNoticeMessage...=null getSid");
            return;
        }
        if (tipMsg.getTypeid() == 30) {
            C8814z2.m34267t(context).m34269B(true);
        }
        if (C16961r.f60296a == 1) {
            C6335d.m22919d().m23008u().mo22909i(f76093f, "showNoticeMessage...=null state_noDisturb == 1");
            return;
        }
        this.f76099e = C22775j0.m91364c(context, "notice_floationg_window" + AccountManager.m97946E().m97969F().getUid(), 0);
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (!EasyUtils.isAppRunningForeground(context) || activityM30980n == null || activityM30980n.isFinishing()) {
            m81963y(context, message, tipMsg);
        } else {
            activityM30980n.runOnUiThread(new j(activityM30980n, context, message, tipMsg));
        }
    }

    /* renamed from: C */
    public void m81957C(Context context, Intent[] intents) {
        if (intents != null) {
            for (Intent intent : intents) {
                if (!Activity.class.isInstance(context)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
            }
        }
    }

    /* renamed from: x */
    public void m81962x(Context context, String soundName) {
        if (context == null || TextUtils.isEmpty(soundName)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f76093f, "onPushPlayTone.. = " + soundName);
        try {
            if (((AudioManager) context.getSystemService("audio")).getRingerMode() == 0) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "in slient mode now");
                return;
            }
            int identifier = context.getResources().getIdentifier(soundName, "raw", context.getPackageName());
            if (identifier <= 0) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "no resForId");
                return;
            }
            Ringtone ringtone = RingtoneManager.getRingtone(context, Uri.parse("android.resource://" + context.getPackageName() + "/" + identifier));
            this.f76095a = ringtone;
            if (ringtone == null) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "in ringtone == null");
                return;
            }
            if (ringtone.isPlaying()) {
                this.f76095a.stop();
            }
            if (this.f76095a.isPlaying()) {
                return;
            }
            String str = Build.MANUFACTURER;
            this.f76095a.play();
            C6335d.m22919d().m23008u().mo22909i(f76093f, "onPushPlayTone.ringtone play." + identifier);
            if (str == null || !str.toLowerCase().contains(AndroidReferenceMatchers.SAMSUNG)) {
                return;
            }
            new f().run();
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e(f76093f, "onPushPlayTone e = ", e11);
        }
    }

    /* renamed from: p */
    public static Intent m81949p(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            intent.setClassName(component.getPackageName(), FragmentContainerActivity.class.getName());
            intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, component.getClassName());
            return intent;
        }
        throw new IllegalArgumentException("intent must has a ComponentName with class is instance of Fragment");
    }

    /* renamed from: v */
    public static void m81954v(int sendTag, Context context, MessageProfile msg) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            C40496a.m164887c().mo31222a(new h(context, sendTag, msg)).mo31205b(new g(context, msg));
        }
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20716h
    /* renamed from: a */
    public void mo81929a(final Context context, String message) {
        if (!C20719k.m81935c().m81936a(message)) {
            MessageProfile messageProfileM81979b = C20724p.m81979b(message, false);
            if (messageProfileM81979b == null) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "onMessageReceived. = null ");
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f76093f, "onMessageReceived...");
            String id2 = messageProfileM81979b.getId();
            if (TextUtils.isEmpty(id2)) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "onMessageReceived. = null messageId");
                return;
            }
            if (C20719k.m81935c().m81937b(id2)) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "onMessageReceived. = null containPushContentId");
                return;
            }
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (TextUtils.isEmpty(puid)) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "onMessageReceived. = null getPuid");
                return;
            }
            if (!TextUtils.isEmpty(messageProfileM81979b.getPid()) && !TextUtils.equals(puid, messageProfileM81979b.getPid())) {
                C6335d.m22919d().m23008u().mo22907e(f76093f, "onMessageReceived. = null tipMsg.getPuid");
                return;
            }
            if (messageProfileM81979b.getTypeid() != 30 && messageProfileM81979b.getTypeid() != 33 && messageProfileM81979b.getTypeid() != 7 && messageProfileM81979b.getTypeid() != 36 && messageProfileM81979b.getTypeid() != 101) {
                if (messageProfileM81979b.getTypeid() == 100) {
                    m81964z(context, messageProfileM81979b.getMessageID());
                    return;
                }
                C17163b c17163b = new C17163b(context);
                messageProfileM81979b.setUid(m81960s(context));
                c17163b.m66565m(messageProfileM81979b);
                if (!C20724p.m81978a()) {
                    C20729q.m81990m().m82005u(context, messageProfileM81979b.getCataname(), messageProfileM81979b.getDescription(), message);
                }
                if (messageProfileM81979b.getTypeid() == 31) {
                    C8814z2.m34267t(context).m34269B(true);
                    return;
                }
                return;
            }
            m81956B(context.getApplicationContext(), message, messageProfileM81979b);
        }
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20716h
    /* renamed from: b */
    public void mo81930b(final Context context, final String title, final String message, final String customMessage) {
        m81961w(context, title, message, customMessage);
    }

    /* renamed from: n */
    public final void m81958n(MessageProfile tipMsg, Activity activity) {
        C6335d.m22919d().m23008u().mo22909i(f76093f, "checkNoticeUnread.");
        C40496a.m164887c().m31224b(new l(activity, tipMsg), this.f76098d).mo31205b(new k(tipMsg, activity));
    }

    /* renamed from: o */
    public final void m81959o(Context context, String messageId) {
        new Thread(new e(C21883s.m87321x5(messageId), context)).start();
    }

    /* renamed from: s */
    public final String m81960s(Context context) {
        return AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: w */
    public void m81961w(Context context, String title, String message, String customMessage) {
        if (!TextUtils.isEmpty(customMessage)) {
            if (!C26119y.m106913b0(context, C0112b.m560a())) {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(C0112b.m560a());
                launchIntentForPackage.addFlags(268435456);
                context.startActivity(launchIntentForPackage);
                return;
            }
            MessageProfile messageProfileM81979b = C20724p.m81979b(customMessage, true);
            if (messageProfileM81979b != null) {
                messageProfileM81979b.setUid(m81960s(context));
                Intent intentM81951r = m81951r(context, messageProfileM81979b);
                if (intentM81951r != null) {
                    if (!Activity.class.isInstance(context)) {
                        intentM81951r.addFlags(268435456);
                    }
                    context.startActivity(intentM81951r);
                }
                ((NotificationManager) context.getSystemService("notification")).cancelAll();
            }
        }
    }

    /* renamed from: z */
    public final void m81964z(Context context, String messageId) {
        if (TextUtils.isEmpty(messageId)) {
            return;
        }
        m81959o(context, messageId);
    }
}
