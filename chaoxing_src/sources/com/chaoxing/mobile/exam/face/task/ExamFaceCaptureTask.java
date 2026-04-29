package com.chaoxing.mobile.exam.face.task;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.exam.collect.C12183g;
import com.chaoxing.mobile.exam.face.C12189a;
import com.chaoxing.mobile.exam.face.C12190b;
import com.chaoxing.mobile.exam.face.task.ExamFaceCaptureTask;
import java.io.File;
import p627hh.C33636a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ExamFaceCaptureTask {

    /* renamed from: f */
    public static final int f41946f = 15;

    /* renamed from: g */
    public static ExamFaceCaptureTask f41947g;

    /* renamed from: h */
    public static int f41948h;

    /* renamed from: a */
    public ExamFaceCaptureTask f41949a;

    /* renamed from: b */
    public int f41950b;

    /* renamed from: c */
    public int f41951c;

    /* renamed from: d */
    public LifecycleCaptureHandler f41952d;

    /* renamed from: e */
    public C12189a f41953e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LifecycleCaptureHandler extends LifecycleOwner {
        /* renamed from: W7 */
        void mo47022W7(C12189a result, boolean isComplete);
    }

    /* renamed from: b */
    public boolean m47058b(boolean isFacing) {
        return (isFacing && this.f41950b == 0) || (!isFacing && this.f41950b == 1);
    }

    /* renamed from: c */
    public static void m47050c() {
        ExamFaceCaptureTask examFaceCaptureTask = f41947g;
        if (examFaceCaptureTask != null) {
            if (examFaceCaptureTask.f41950b < 2) {
                m47057l();
                return;
            }
            examFaceCaptureTask.f41949a = null;
            for (ExamFaceCaptureTask examFaceCaptureTask2 = examFaceCaptureTask.f41949a; examFaceCaptureTask2 != null; examFaceCaptureTask2 = examFaceCaptureTask2.f41949a) {
                examFaceCaptureTask2.f41952d = null;
            }
            f41948h = 1;
        }
    }

    /* renamed from: d */
    public static C12189a m47051d(String uuid) {
        C12189a c12189a = new C12189a(uuid);
        c12189a.m47044j(System.currentTimeMillis());
        c12189a.m47047m(2);
        c12189a.m47043i(2);
        c12189a.m47045k(System.currentTimeMillis());
        return c12189a;
    }

    /* renamed from: e */
    public static void m47052e() {
        ExamFaceCaptureTask examFaceCaptureTask = f41947g;
        if (examFaceCaptureTask != null) {
            f41947g = examFaceCaptureTask.f41949a;
            f41948h--;
        }
    }

    /* renamed from: f */
    public static void m47053f(String uuid, LifecycleCaptureHandler captureHandler) {
        ExamFaceCaptureTask examFaceCaptureTask = new ExamFaceCaptureTask(uuid, captureHandler);
        ExamFaceCaptureTask examFaceCaptureTask2 = f41947g;
        if (examFaceCaptureTask2 == null) {
            f41947g = examFaceCaptureTask;
            f41948h = 1;
        } else {
            examFaceCaptureTask2.f41949a = examFaceCaptureTask;
            f41948h = 2;
        }
    }

    /* renamed from: g */
    public static ExamFaceCaptureTask m47054g() {
        return f41947g;
    }

    /* renamed from: h */
    public static void m47055h() {
        for (ExamFaceCaptureTask examFaceCaptureTask = f41947g; examFaceCaptureTask != null; examFaceCaptureTask = examFaceCaptureTask.f41949a) {
            examFaceCaptureTask.m47060j();
        }
    }

    /* renamed from: k */
    public static boolean m47056k() {
        return f41948h > 0;
    }

    /* renamed from: l */
    public static void m47057l() {
        while (true) {
            ExamFaceCaptureTask examFaceCaptureTask = f41947g;
            if (examFaceCaptureTask == null) {
                f41948h = 0;
                return;
            } else {
                examFaceCaptureTask.f41952d = null;
                f41947g = examFaceCaptureTask.f41949a;
            }
        }
    }

    /* renamed from: i */
    public final void m47059i(boolean isComplete) {
        if (isComplete) {
            m47052e();
        }
        LifecycleCaptureHandler lifecycleCaptureHandler = this.f41952d;
        if (lifecycleCaptureHandler != null) {
            lifecycleCaptureHandler.mo47022W7(this.f41953e, isComplete);
        }
        if (isComplete) {
            this.f41952d = null;
        }
    }

    /* renamed from: j */
    public void m47060j() {
        int i11 = this.f41950b;
        if (i11 == 0) {
            this.f41950b = 2;
            this.f41953e.m47044j(System.currentTimeMillis());
            this.f41953e.m47047m(2);
            this.f41953e.m47043i(2);
            this.f41953e.m47045k(System.currentTimeMillis());
            m47059i(true);
            return;
        }
        if (i11 == 1) {
            this.f41950b = 2;
            this.f41953e.m47043i(2);
            this.f41953e.m47045k(System.currentTimeMillis());
            m47059i(true);
        }
    }

    /* renamed from: m */
    public void m47061m(C33636a data, String dir, String name) {
        StringBuilder sb2;
        String str;
        int i11 = this.f41951c;
        if (i11 < 15) {
            this.f41951c = i11 + 1;
            return;
        }
        this.f41950b++;
        this.f41951c = 0;
        final boolean z11 = data.f128512a;
        if (z11) {
            this.f41953e.m47044j(System.currentTimeMillis());
        }
        if (z11) {
            sb2 = new StringBuilder();
            str = "save face image:";
        } else {
            sb2 = new StringBuilder();
            str = "save back image:";
        }
        sb2.append(str);
        sb2.append(this.f41953e.m47041g());
        C12190b.m47048a(sb2.toString());
        final boolean z12 = this.f41950b == 2;
        C12183g.m46986a(data, dir, name).observe(this.f41952d, new Observer() { // from class: ih.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExamFaceCaptureTask.m47049a(this.f129452a, z11, z12, (File) obj);
            }
        });
    }

    public ExamFaceCaptureTask(String uuid, LifecycleCaptureHandler captureHandler) {
        this.f41953e = new C12189a(uuid);
        this.f41952d = captureHandler;
    }

    /* renamed from: a */
    public static /* synthetic */ void m47049a(ExamFaceCaptureTask examFaceCaptureTask, boolean z11, boolean z12, File file) {
        StringBuilder sb2;
        String str;
        examFaceCaptureTask.getClass();
        if (z11) {
            sb2 = new StringBuilder();
            str = "save face image complete:";
        } else {
            sb2 = new StringBuilder();
            str = "save back image complete:";
        }
        sb2.append(str);
        sb2.append(examFaceCaptureTask.f41953e.m47041g());
        C12190b.m47048a(sb2.toString());
        String absolutePath = null;
        int i11 = 0;
        if (z11) {
            C12189a c12189a = examFaceCaptureTask.f41953e;
            if (file != null) {
                i11 = 1;
            }
            c12189a.m47047m(i11);
            C12189a c12189a2 = examFaceCaptureTask.f41953e;
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            c12189a2.m47046l(absolutePath);
        } else {
            C12189a c12189a3 = examFaceCaptureTask.f41953e;
            if (file != null) {
                i11 = 1;
            }
            c12189a3.m47043i(i11);
            C12189a c12189a4 = examFaceCaptureTask.f41953e;
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            c12189a4.m47042h(absolutePath);
            examFaceCaptureTask.f41953e.m47045k(System.currentTimeMillis());
        }
        examFaceCaptureTask.m47059i(z12);
    }
}
