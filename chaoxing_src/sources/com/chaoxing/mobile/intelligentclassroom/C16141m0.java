package com.chaoxing.mobile.intelligentclassroom;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;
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
import li.C37464a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16141m0 {

    /* renamed from: a */
    public final Context f57737a;

    /* renamed from: b */
    public final String f57738b;

    /* renamed from: c */
    public final List<String> f57739c;

    /* renamed from: d */
    public final boolean f57740d;

    /* renamed from: e */
    public final Executor f57741e = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    public final Handler f57742f = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.m0$a */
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
                C16141m0.this.m62486i(this.validateIp, 0);
            } else {
                C16141m0.this.m62485h();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m62479c(C16141m0 c16141m0) {
        boolean z11 = true;
        boolean z12 = false;
        String str = "";
        if (c16141m0.f57740d) {
            Iterator<String> it = c16141m0.f57739c.iterator();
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
                for (String str2 : c16141m0.f57739c) {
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
            for (String str22 : c16141m0.f57739c) {
                if (C37464a.m153938c(str22)) {
                    str = str22;
                    break;
                }
            }
            z11 = false;
        }
        c16141m0.f57742f.post(c16141m0.new a(z11, str));
    }

    /* renamed from: j */
    public static void m62482j(Context context, int screenShareType, String classId, String courseId) {
        if (screenShareType == 0) {
            ShareScreenActivity shareScreenActivity = ShareScreenActivity.f57616m;
            if (shareScreenActivity != null) {
                shareScreenActivity.m62388u5();
                return;
            }
            return;
        }
        if (screenShareType == 1 && C16096a2.m62402c(context).m62403d() != null && classId.equals(C16096a2.m62402c(context).m62403d().getClassId()) && courseId.equals(C16096a2.m62402c(context).m62403d().getCourseId())) {
            C16096a2.m62402c(context).m62408i();
        }
    }

    /* renamed from: f */
    public void m62483f() {
        if (C33960f.m137136l(this.f57737a)) {
            m62484g();
        } else {
            m62485h();
        }
    }

    /* renamed from: g */
    public final void m62484g() {
        this.f57741e.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.j0
            @Override // java.lang.Runnable
            public final void run() {
                C16141m0.m62479c(this.f57716a);
            }
        });
    }

    /* renamed from: h */
    public final void m62485h() {
        CustomerDialog customerDialog = new CustomerDialog(this.f57737a);
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_network_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.pcenter_contents_cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.k0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        customerDialog.m24867L(C8207R.string.course_teacher_student_setting, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.l0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C16141m0.m62477a(this.f57734a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: i */
    public final void m62486i(String validateIp, int audioType) {
        Intent intent = new Intent(this.f57737a, (Class<?>) StudentShowActivity.class);
        PushParams pushParams = new PushParams();
        pushParams.setIp(validateIp);
        pushParams.setScreenName(this.f57738b);
        pushParams.setPort(7003);
        pushParams.setCommand(4);
        pushParams.setAudioType(audioType);
        intent.putExtra("push_params", pushParams);
        this.f57737a.startActivity(intent);
    }

    public C16141m0(Context context, String screenName, List<String> screenIps, boolean isInputIp) {
        this.f57737a = context;
        this.f57738b = screenName;
        this.f57739c = new CopyOnWriteArrayList(screenIps);
        this.f57740d = isInputIp;
    }

    /* renamed from: a */
    public static /* synthetic */ void m62477a(C16141m0 c16141m0, DialogInterface dialogInterface, int i11) {
        c16141m0.getClass();
        dialogInterface.dismiss();
        c16141m0.f57737a.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }
}
