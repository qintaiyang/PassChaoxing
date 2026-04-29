package com.chaoxing.mobile.intelligentclassroom;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.C16177y0;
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
import li.C37464a;
import org.greenrobot.eventbus.EventBus;
import p656ii.C33975b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16123g0 {

    /* renamed from: a */
    public final Activity f57687a;

    /* renamed from: b */
    public final String f57688b;

    /* renamed from: c */
    public final List<String> f57689c;

    /* renamed from: d */
    public final String f57690d;

    /* renamed from: e */
    public final boolean f57691e;

    /* renamed from: f */
    public final Executor f57692f = Executors.newSingleThreadExecutor();

    /* renamed from: g */
    public final Handler f57693g = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.g0$a */
    public class a implements C16177y0.c {

        /* renamed from: a */
        public final /* synthetic */ String f57694a;

        /* renamed from: b */
        public final /* synthetic */ Activity f57695b;

        public a(final String val$validateIp, final Activity val$activity) {
            this.f57694a = val$validateIp;
            this.f57695b = val$activity;
        }

        @Override // com.chaoxing.mobile.intelligentclassroom.C16177y0.c
        /* renamed from: a */
        public void mo62446a() {
            C6518a.m23605j(this.f57695b, C8207R.string.ic_content_screen_error).m23623s();
        }

        @Override // com.chaoxing.mobile.intelligentclassroom.C16177y0.c
        public void onSuccess() {
            EventBus.getDefault().post(new C33975b(this.f57694a, C16123g0.this.f57690d));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.g0$b */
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
                C16123g0.this.m62455i();
            } else {
                C16123g0 c16123g0 = C16123g0.this;
                c16123g0.m62456j(c16123g0.f57687a, this.validateIp);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m62447a(C16123g0 c16123g0) {
        boolean z11 = true;
        boolean z12 = false;
        String str = "";
        if (c16123g0.f57691e) {
            Iterator<String> it = c16123g0.f57689c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (C37464a.m153938c(next)) {
                    str = next;
                    z12 = true;
                    break;
                }
            }
            if (!z12) {
                for (String str2 : c16123g0.f57689c) {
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
            for (String str22 : c16123g0.f57689c) {
                if (C37464a.m153938c(str22)) {
                    str = str22;
                    break;
                }
            }
            z11 = false;
        }
        c16123g0.f57693g.post(c16123g0.new b(z11, str));
    }

    /* renamed from: g */
    public void m62453g() {
        if (C33960f.m137136l(this.f57687a)) {
            m62454h();
        } else {
            m62455i();
        }
    }

    /* renamed from: h */
    public final void m62454h() {
        this.f57692f.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.e0
            @Override // java.lang.Runnable
            public final void run() {
                C16123g0.m62447a(this.f57681a);
            }
        });
    }

    /* renamed from: i */
    public final void m62455i() {
        this.f57687a.startActivity(new Intent(this.f57687a, (Class<?>) NetworkSettingActivity.class));
    }

    public C16123g0(Activity activity, String screenName, List<String> screenIps, boolean isInputIp, String connectCode) {
        this.f57687a = activity;
        this.f57688b = screenName;
        this.f57689c = new CopyOnWriteArrayList(screenIps);
        this.f57690d = connectCode;
        this.f57691e = isInputIp;
    }

    /* renamed from: j */
    public final void m62456j(final Activity activity, String validateIp) {
        if (C33328b.m135101a(activity)) {
            C16177y0.m62517m().m62526t(new a(validateIp, activity));
            C16177y0.m62517m().m62523q(activity, 13, validateIp, 7003, this.f57690d);
        } else {
            new AlertDialog.Builder(activity).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.f0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    Activity activity2 = activity;
                    activity2.startActivity(C33328b.m135102b(activity2));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
        }
    }
}
