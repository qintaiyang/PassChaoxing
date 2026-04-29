package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.C16312o1;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16332b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ga.C33328b;
import ie.C33960f;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import si.C40056b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16339w0 {

    /* renamed from: a */
    public final Activity f58366a;

    /* renamed from: b */
    public final String f58367b;

    /* renamed from: c */
    public final List<String> f58368c;

    /* renamed from: d */
    public final String f58369d;

    /* renamed from: e */
    public final boolean f58370e;

    /* renamed from: f */
    public final Executor f58371f = Executors.newSingleThreadExecutor();

    /* renamed from: g */
    public final Handler f58372g = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.w0$a */
    public class a implements C16312o1.c {

        /* renamed from: a */
        public final /* synthetic */ String f58373a;

        /* renamed from: b */
        public final /* synthetic */ Activity f58374b;

        public a(final String val$validateIp, final Activity val$activity) {
            this.f58373a = val$validateIp;
            this.f58374b = val$activity;
        }

        @Override // com.chaoxing.mobile.intelligentclassroomfeitu.C16312o1.c
        /* renamed from: a */
        public void mo62895a() {
            C6518a.m23605j(this.f58374b, C8207R.string.ic_content_screen_error).m23623s();
        }

        @Override // com.chaoxing.mobile.intelligentclassroomfeitu.C16312o1.c
        public void onSuccess() {
            EventBus.getDefault().post(new C40056b(this.f58373a, C16339w0.this.f58369d));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.w0$b */
    public final class b implements Runnable {
        private final boolean isSameLAN;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final String validateIp;

        public b(boolean isSameLAN, String validateIp) {
            this.isSameLAN = isSameLAN;
            this.validateIp = validateIp;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.isSameLAN) {
                C16339w0.this.m63124i();
            } else {
                C16339w0 c16339w0 = C16339w0.this;
                c16339w0.m63125j(c16339w0.f58366a, this.validateIp);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m63117b(C16339w0 c16339w0) {
        boolean z11 = true;
        boolean z12 = false;
        String str = "";
        if (c16339w0.f58370e) {
            Iterator<String> it = c16339w0.f58368c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (C16332b.m63095c(next)) {
                    str = next;
                    z12 = true;
                    break;
                }
            }
            if (!z12) {
                for (String str2 : c16339w0.f58368c) {
                    try {
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (InetAddress.getByName(str2).isReachable(1000)) {
                        str = str2;
                        break;
                    }
                }
            }
            z11 = z12;
        } else {
            for (String str22 : c16339w0.f58368c) {
                if (C16332b.m63095c(str22)) {
                    str = str22;
                    break;
                }
            }
            z11 = false;
        }
        c16339w0.f58372g.post(c16339w0.new b(z11, str));
    }

    /* renamed from: g */
    public void m63122g() {
        if (C33960f.m137136l(this.f58366a)) {
            m63123h();
        } else {
            m63124i();
        }
    }

    /* renamed from: h */
    public final void m63123h() {
        this.f58371f.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.v0
            @Override // java.lang.Runnable
            public final void run() {
                C16339w0.m63117b(this.f58360a);
            }
        });
    }

    /* renamed from: i */
    public final void m63124i() {
        this.f58366a.startActivity(new Intent(this.f58366a, (Class<?>) NetworkSettingActivity.class));
    }

    public C16339w0(Activity activity, String screenName, List<String> screenIps, boolean isInputIp, String connectCode) {
        this.f58366a = activity;
        this.f58367b = screenName;
        this.f58368c = new CopyOnWriteArrayList(screenIps);
        this.f58369d = connectCode;
        this.f58370e = isInputIp;
    }

    /* renamed from: j */
    public final void m63125j(final Activity activity, String validateIp) {
        if (C33328b.m135101a(activity)) {
            C16312o1.m63064m().m63073t(new a(validateIp, activity));
            C16312o1.m63064m().m63070q(activity, 13, validateIp, 7003, this.f58369d);
        } else {
            new AlertDialog.Builder(activity).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.u0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    Activity activity2 = activity;
                    activity2.startActivity(C33328b.m135102b(activity2));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
        }
    }
}
