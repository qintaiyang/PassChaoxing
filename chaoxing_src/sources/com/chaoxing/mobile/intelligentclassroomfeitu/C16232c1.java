package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16332b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16232c1 {

    /* renamed from: a */
    public final Context f58077a;

    /* renamed from: b */
    public final String f58078b;

    /* renamed from: c */
    public final List<String> f58079c;

    /* renamed from: d */
    public final boolean f58080d;

    /* renamed from: e */
    public final Executor f58081e = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    public final Handler f58082f = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.c1$a */
    public class a implements Runnable {
        private final boolean isSameLAN;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final String validateIp;

        public a(boolean isSameLAN, String validateIp) {
            this.isSameLAN = isSameLAN;
            this.validateIp = validateIp;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.isSameLAN) {
                C16232c1.this.m62793i(this.validateIp, 0);
            } else {
                C16232c1.this.m62792h();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m62785b(C16232c1 c16232c1) {
        boolean z11 = true;
        boolean z12 = false;
        String str = "";
        if (c16232c1.f58080d) {
            Iterator<String> it = c16232c1.f58079c.iterator();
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
                for (String str2 : c16232c1.f58079c) {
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
            for (String str22 : c16232c1.f58079c) {
                if (C16332b.m63095c(str22)) {
                    str = str22;
                    break;
                }
            }
            z11 = false;
        }
        c16232c1.f58082f.post(c16232c1.new a(z11, str));
    }

    /* renamed from: j */
    public static void m62789j(Context context, int screenShareType, String classId, String courseId) {
        if (screenShareType == 0) {
            ShareScreenActivity shareScreenActivity = ShareScreenActivity.f57913n;
            if (shareScreenActivity != null) {
                shareScreenActivity.m62660z5();
                return;
            }
            return;
        }
        if (screenShareType == 1 && C16233c2.m62796c(context).m62797d() != null && classId.equals(C16233c2.m62796c(context).m62797d().getClassId()) && courseId.equals(C16233c2.m62796c(context).m62797d().getCourseId())) {
            C16233c2.m62796c(context).m62802i();
        }
    }

    /* renamed from: f */
    public void m62790f() {
        if (C33960f.m137136l(this.f58077a)) {
            m62791g();
        } else {
            m62792h();
        }
    }

    /* renamed from: g */
    public final void m62791g() {
        this.f58081e.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.z0
            @Override // java.lang.Runnable
            public final void run() {
                C16232c1.m62785b(this.f58394a);
            }
        });
    }

    /* renamed from: h */
    public final void m62792h() {
        CustomerDialog customerDialog = new CustomerDialog(this.f58077a);
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_network_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.pcenter_contents_cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.a1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        customerDialog.m24867L(C8207R.string.course_teacher_student_setting, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.b1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C16232c1.m62786c(this.f58066a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: i */
    public final void m62793i(String validateIp, int audioType) {
        Intent intent = new Intent(this.f58077a, (Class<?>) StudentShowActivity.class);
        PushParams pushParams = new PushParams();
        pushParams.setIp(validateIp);
        pushParams.setScreenName(this.f58078b);
        pushParams.setPort(7003);
        pushParams.setCommand(4);
        pushParams.setAudioType(audioType);
        intent.putExtra("push_params", pushParams);
        this.f58077a.startActivity(intent);
    }

    public C16232c1(Context context, String screenName, List<String> screenIps, boolean isInputIp) {
        this.f58077a = context;
        this.f58078b = screenName;
        this.f58079c = new CopyOnWriteArrayList(screenIps);
        this.f58080d = isInputIp;
    }

    /* renamed from: c */
    public static /* synthetic */ void m62786c(C16232c1 c16232c1, DialogInterface dialogInterface, int i11) {
        c16232c1.getClass();
        dialogInterface.dismiss();
        c16232c1.f58077a.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }
}
