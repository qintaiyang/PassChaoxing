package com.chaoxing.mobile.intelligentclassroom;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroomfeitu.FeituConnectingDialogActivity;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import li.C37464a;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16129i0 {

    /* renamed from: a */
    public final Context f57709a;

    /* renamed from: b */
    public final AttShareTeacherScreenData f57710b;

    /* renamed from: c */
    public final int f57711c;

    /* renamed from: d */
    public final Executor f57712d;

    /* renamed from: e */
    public final Handler f57713e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.i0$a */
    public class a implements Runnable {
        private final String classId;
        private final String courseId;
        private final boolean isSameLAN;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final int port;
        private final String rtspUrl;
        private final int type;
        private final String validateIp;

        public a(boolean isSameLAN, String rtspUrl, String validateIp, int port, String classId, String courseId, int type) {
            this.isSameLAN = isSameLAN;
            this.rtspUrl = rtspUrl;
            this.validateIp = validateIp;
            this.port = port;
            this.classId = classId;
            this.courseId = courseId;
            this.type = type;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.isSameLAN) {
                C16129i0.this.m62466i();
            } else {
                int i11 = this.type;
                if (i11 == 0) {
                    C16129i0.this.m62467j(C16129i0.this.m62465h(this.rtspUrl, this.validateIp), this.validateIp);
                } else if (i11 == 1) {
                    C16129i0.this.m62468k(this.validateIp, this.port, this.classId, this.courseId, 1);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C16129i0(Context context, AttShareTeacherScreenData data) {
        this(context, data, -1);
    }

    public C16129i0(Context context, AttShareTeacherScreenData data, int command) {
        this.f57712d = Executors.newSingleThreadExecutor();
        this.f57713e = new Handler();
        this.f57709a = context;
        this.f57710b = data;
        this.f57711c = command;
    }

    /* renamed from: l */
    public static void m62462l(Context context, int screenShareType, String classId, String courseId) {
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
    public void m62463f() {
        String rtsppath;
        int screenShareType = this.f57710b.getScreenShareType();
        if (screenShareType == 1 && C16177y0.m62517m().m62520n()) {
            Context context = this.f57709a;
            C6518a.m23606k(context, context.getResources().getString(C8207R.string.ic_student_show_duplicate)).m23623s();
            return;
        }
        if (!C33960f.m137136l(this.f57709a)) {
            m62466i();
            return;
        }
        if (screenShareType == 0) {
            rtsppath = this.f57710b.getRtsppath();
            if (C26117w.m106865q(rtsppath)) {
                C6518a.m23605j(this.f57709a, C8207R.string.ic_get_rtsp_url_error).m23623s();
                return;
            }
        } else {
            rtsppath = "";
        }
        String str = rtsppath;
        ArrayList<String> teacherip = this.f57710b.getTeacherip();
        if (teacherip == null || teacherip.isEmpty()) {
            C6518a.m23605j(this.f57709a, C8207R.string.ic_get_ip_error).m23623s();
        } else {
            m62464g(new CopyOnWriteArrayList<>(teacherip), this.f57710b.getRtspport(), str, screenShareType, this.f57710b.getClassId(), this.f57710b.getCourseId());
        }
    }

    /* renamed from: g */
    public final void m62464g(final CopyOnWriteArrayList<String> teacherIps, final int port, final String rtspUrl, final int type, final String classId, final String courseId) {
        this.f57712d.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.h0
            @Override // java.lang.Runnable
            public final void run() {
                C16129i0.m62457a(this.f57700a, teacherIps, rtspUrl, port, classId, courseId, type);
            }
        });
    }

    /* renamed from: h */
    public final String m62465h(String url, String validateIp) {
        try {
            return url.replace(new URI(url).getHost(), validateIp);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: i */
    public final void m62466i() {
        this.f57709a.startActivity(new Intent(this.f57709a, (Class<?>) NetworkSettingActivity.class));
    }

    /* renamed from: j */
    public final void m62467j(String rtspUrl, String validateIp) {
        Intent intent = new Intent(this.f57709a, (Class<?>) ShareScreenActivity.class);
        intent.putExtra("share_screen_rtsp_url", rtspUrl);
        intent.putExtra("share_screen_rtsp_ip", validateIp);
        if (!(this.f57709a instanceof Activity)) {
            intent.addFlags(268435456);
        }
        this.f57709a.startActivity(intent);
    }

    /* renamed from: k */
    public final void m62468k(String validateIp, int port, String classId, String courseId, int audioType) {
        if (this.f57710b.getFtType() != 0) {
            C41515b.m167933g().m167955V(this.f57709a.getApplicationContext());
            Intent intent = new Intent(this.f57709a, (Class<?>) FeituConnectingDialogActivity.class);
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(validateIp);
            intent.putStringArrayListExtra("screen_ips", arrayList);
            this.f57709a.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(this.f57709a, (Class<?>) StudentShowActivity.class);
        PushParams pushParams = new PushParams();
        pushParams.setIp(validateIp);
        if (port <= 0) {
            port = 7003;
        }
        pushParams.setPort(port);
        pushParams.setClassId(classId);
        pushParams.setCourseId(courseId);
        int i11 = this.f57711c;
        if (i11 < 0) {
            i11 = 10;
        }
        pushParams.setCommand(i11);
        pushParams.setAudioType(audioType);
        intent2.putExtra("push_params", pushParams);
        if (!(this.f57709a instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        this.f57709a.startActivity(intent2);
    }

    /* renamed from: a */
    public static /* synthetic */ void m62457a(C16129i0 c16129i0, CopyOnWriteArrayList copyOnWriteArrayList, String str, int i11, String str2, String str3, int i12) {
        String str4;
        boolean z11;
        boolean z12;
        String str5;
        c16129i0.getClass();
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                String str6 = (String) it.next();
                if (C37464a.m153938c(str6)) {
                    str4 = str6;
                    z11 = true;
                    break;
                }
            } else {
                str4 = "";
                z11 = false;
                break;
            }
        }
        if (!z11) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                String str7 = (String) it2.next();
                try {
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (InetAddress.getByName(str7).isReachable(1000)) {
                    str5 = str7;
                    z12 = true;
                    break;
                }
            }
            z12 = z11;
            str5 = str4;
        } else {
            z12 = z11;
            str5 = str4;
        }
        c16129i0.f57713e.post(c16129i0.new a(z12, str, str5, i11, str2, str3, i12));
    }
}
