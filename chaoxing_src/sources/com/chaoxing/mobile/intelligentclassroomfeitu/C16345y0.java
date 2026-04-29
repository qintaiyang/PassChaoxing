package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16332b;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16345y0 {

    /* renamed from: a */
    public final Context f58386a;

    /* renamed from: b */
    public final AttShareTeacherScreenData f58387b;

    /* renamed from: c */
    public final int f58388c;

    /* renamed from: d */
    public final Executor f58389d;

    /* renamed from: e */
    public final Handler f58390e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.y0$a */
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
                C16345y0.this.m63135i();
            } else {
                int i11 = this.type;
                if (i11 == 0) {
                    C16345y0.this.m63136j(C16345y0.this.m63134h(this.rtspUrl, this.validateIp), this.validateIp);
                } else if (i11 == 1) {
                    C16345y0.this.m63137k(this.validateIp, this.port, this.classId, this.courseId, 1);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C16345y0(Context context, AttShareTeacherScreenData data) {
        this(context, data, -1);
    }

    public C16345y0(Context context, AttShareTeacherScreenData data, int command) {
        this.f58389d = Executors.newSingleThreadExecutor();
        this.f58390e = new Handler();
        this.f58386a = context;
        this.f58387b = data;
        this.f58388c = command;
    }

    /* renamed from: l */
    public static void m63131l(Context context, int screenShareType, String classId, String courseId) {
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
    public void m63132f() {
        String rtsppath;
        int screenShareType = this.f58387b.getScreenShareType();
        if (screenShareType == 1 && C16312o1.m63064m().m63067n()) {
            Context context = this.f58386a;
            C6518a.m23606k(context, context.getResources().getString(C8207R.string.ic_student_show_duplicate)).m23623s();
            return;
        }
        if (!C33960f.m137136l(this.f58386a)) {
            m63135i();
            return;
        }
        if (screenShareType == 0) {
            rtsppath = this.f58387b.getRtsppath();
            if (C26117w.m106865q(rtsppath)) {
                C6518a.m23605j(this.f58386a, C8207R.string.ic_get_rtsp_url_error).m23623s();
                return;
            }
        } else {
            rtsppath = "";
        }
        String str = rtsppath;
        ArrayList<String> teacherip = this.f58387b.getTeacherip();
        if (teacherip == null || teacherip.isEmpty()) {
            C6518a.m23605j(this.f58386a, C8207R.string.ic_get_ip_error).m23623s();
        } else {
            m63133g(new CopyOnWriteArrayList<>(teacherip), this.f58387b.getRtspport(), str, screenShareType, this.f58387b.getClassId(), this.f58387b.getCourseId());
        }
    }

    /* renamed from: g */
    public final void m63133g(final CopyOnWriteArrayList<String> teacherIps, final int port, final String rtspUrl, final int type, final String classId, final String courseId) {
        this.f58389d.execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.x0
            @Override // java.lang.Runnable
            public final void run() {
                C16345y0.m63126a(this.f58378a, teacherIps, rtspUrl, port, classId, courseId, type);
            }
        });
    }

    /* renamed from: h */
    public final String m63134h(String url, String validateIp) {
        try {
            return url.replace(new URI(url).getHost(), validateIp);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: i */
    public final void m63135i() {
        this.f58386a.startActivity(new Intent(this.f58386a, (Class<?>) NetworkSettingActivity.class));
    }

    /* renamed from: j */
    public final void m63136j(String rtspUrl, String validateIp) {
        Intent intent = new Intent(this.f58386a, (Class<?>) ShareScreenActivity.class);
        intent.putExtra("share_screen_rtsp_url", rtspUrl);
        intent.putExtra("share_screen_rtsp_ip", validateIp);
        if (!(this.f58386a instanceof Activity)) {
            intent.addFlags(268435456);
        }
        this.f58386a.startActivity(intent);
    }

    /* renamed from: k */
    public final void m63137k(String validateIp, int port, String classId, String courseId, int audioType) {
        Intent intent = new Intent(this.f58386a, (Class<?>) StudentShowActivity.class);
        PushParams pushParams = new PushParams();
        pushParams.setIp(validateIp);
        if (port <= 0) {
            port = 7003;
        }
        pushParams.setPort(port);
        pushParams.setClassId(classId);
        pushParams.setCourseId(courseId);
        int i11 = this.f58388c;
        if (i11 < 0) {
            i11 = 10;
        }
        pushParams.setCommand(i11);
        pushParams.setAudioType(audioType);
        intent.putExtra("push_params", pushParams);
        if (!(this.f58386a instanceof Activity)) {
            intent.addFlags(268435456);
        }
        this.f58386a.startActivity(intent);
    }

    /* renamed from: a */
    public static /* synthetic */ void m63126a(C16345y0 c16345y0, CopyOnWriteArrayList copyOnWriteArrayList, String str, int i11, String str2, String str3, int i12) {
        String str4;
        boolean z11;
        boolean z12;
        String str5;
        c16345y0.getClass();
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                String str6 = (String) it.next();
                if (C16332b.m63095c(str6)) {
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
        c16345y0.f58390e.post(c16345y0.new a(z12, str, str5, i11, str2, str3, i12));
    }
}
