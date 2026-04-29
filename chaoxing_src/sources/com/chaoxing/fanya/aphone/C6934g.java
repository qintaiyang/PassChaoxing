package com.chaoxing.fanya.aphone;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7382u;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.fanya.flower.ViewMoocPetal;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6934g {

    /* renamed from: b */
    public static C6934g f21850b;

    /* renamed from: a */
    public InterfaceC6933f f21851a;

    /* renamed from: g */
    public static synchronized C6934g m25647g() {
        try {
            if (f21850b == null) {
                f21850b = new C6934g();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f21850b;
    }

    /* renamed from: A */
    public void m25648A(Activity activity, String title, int usetool, String url, int requestCode) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4469q(activity, title, usetool, url, requestCode);
        }
    }

    /* renamed from: B */
    public void m25649B(Activity activity, String value) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4442B(activity, value);
        }
    }

    /* renamed from: C */
    public void m25650C(Context context) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4459g(context);
        }
    }

    /* renamed from: D */
    public void m25651D(Context context, InterfaceC7382u callback) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4467o(context, callback);
        }
    }

    /* renamed from: E */
    public void m25652E(Activity activity, int requestCode) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4477y(activity, requestCode);
        }
    }

    /* renamed from: F */
    public void m25653F(Activity activity) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4466n(activity);
        }
    }

    /* renamed from: G */
    public void m25654G(Context context, InterfaceC7382u callback) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4444D(context, callback);
        }
    }

    /* renamed from: H */
    public void m25655H(Context context, String courseid, String coursename, int isMirror, ArrayList<Clazz> clazzList) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4458f(context, courseid, coursename, isMirror, clazzList);
        }
    }

    /* renamed from: I */
    public void m25656I(InterfaceC6933f moocActionCallback) {
        this.f21851a = moocActionCallback;
    }

    /* renamed from: J */
    public void m25657J(ViewMoocPetal flower, String courseid, String classid, Activity activity) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4455c(flower, courseid, classid, activity);
        }
    }

    /* renamed from: K */
    public void m25658K(Context context, List<String> imageList, int offset) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4472t(context, imageList, offset);
        }
    }

    /* renamed from: a */
    public void m25659a(Context context, String chatid) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4462j(context, chatid);
        }
    }

    /* renamed from: b */
    public void m25660b(Context context, Course2 course, Knowledge2 knowledge) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4465m(context, course, knowledge);
        }
    }

    /* renamed from: c */
    public void m25661c(Context context, Course course, Knowledge knowledge) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4475w(context, course, knowledge);
        }
    }

    /* renamed from: d */
    public String m25662d(Context context) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            return interfaceC6933f.mo4445E(context);
        }
        return null;
    }

    /* renamed from: e */
    public Fragment m25663e(String bbsid) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            return interfaceC6933f.mo4457e(bbsid);
        }
        return null;
    }

    /* renamed from: f */
    public int m25664f(Context context, String chatId) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            return interfaceC6933f.mo4441A(context, chatId);
        }
        return 0;
    }

    /* renamed from: h */
    public Fragment m25665h(String bbsid) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            return interfaceC6933f.mo4443C(bbsid);
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC6933f m25666i() {
        return this.f21851a;
    }

    /* renamed from: j */
    public Fragment m25667j() {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            return interfaceC6933f.mo4460h();
        }
        return null;
    }

    /* renamed from: k */
    public void m25668k(Context context, Clazz clazz, boolean openMission) {
        ArrayList<Clazz> arrayList;
        if (this.f21851a != null) {
            Course course = clazz.course;
            if (course != null && ((arrayList = course.clazzList) == null || !arrayList.isEmpty())) {
                clazz.course.clazzList = new ArrayList<>();
            }
            this.f21851a.mo4447G(context, clazz, openMission);
        }
    }

    /* renamed from: l */
    public void m25669l(Context context, Course course, int role, String courseId, String classId) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4461i(context, course, role, courseId, classId);
        }
    }

    /* renamed from: m */
    public void m25670m(Context context, String title, String url, String extras) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4468p(context, title, url, extras);
        }
    }

    /* renamed from: n */
    public void m25671n(Context context, String bbsid) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4476x(context, bbsid);
        }
    }

    /* renamed from: o */
    public void m25672o(Context context, String title, int usetool, String url, Course course) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4471s(context, title, usetool, url, course);
        }
    }

    /* renamed from: p */
    public void m25673p(Context context, String bbsId, String groupId, long topicId) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4446F(context, bbsId, groupId, topicId);
        }
    }

    /* renamed from: q */
    public void m25674q(Context context, String title, int usetool, String url) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4474v(context, title, usetool, url);
        }
    }

    /* renamed from: r */
    public void m25675r(Context context, String title, int usetool, String url, int closeable) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4463k(context, title, usetool, url, closeable);
        }
    }

    /* renamed from: s */
    public boolean m25676s(Context context) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f == null) {
            return false;
        }
        interfaceC6933f.mo4470r(context);
        return false;
    }

    /* renamed from: t */
    public void m25677t(Activity activity, String url, String title, int requestCode, String jsonParams, String conf) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4448H(activity, url, title, requestCode, jsonParams, conf);
        }
    }

    /* renamed from: u */
    public void m25678u(Context context, String json, int requestCode) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4478z(context, json, requestCode);
        }
    }

    /* renamed from: v */
    public void m25679v(Activity activity, String date, int status, String title) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4464l(activity, date, status, title);
        }
    }

    /* renamed from: w */
    public void m25680w(Activity activity, String json) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4473u(activity, json);
        }
    }

    /* renamed from: x */
    public void m25681x(Activity activity, String uId, String noteCid, boolean edit) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4456d(activity, uId, noteCid, edit);
        }
    }

    /* renamed from: y */
    public void m25682y(Context context, String json) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4453a(context, json);
        }
    }

    /* renamed from: z */
    public void m25683z(Activity activity, String json) {
        InterfaceC6933f interfaceC6933f = this.f21851a;
        if (interfaceC6933f != null) {
            interfaceC6933f.mo4454b(activity, json);
        }
    }
}
