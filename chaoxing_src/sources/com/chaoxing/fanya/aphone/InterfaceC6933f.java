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
/* renamed from: com.chaoxing.fanya.aphone.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6933f {
    /* renamed from: A */
    int mo4441A(Context context, String chatId);

    /* renamed from: B */
    void mo4442B(Activity activity, String value);

    /* renamed from: C */
    Fragment mo4443C(String bbsid);

    /* renamed from: D */
    void mo4444D(Context context, InterfaceC7382u callback);

    /* renamed from: E */
    String mo4445E(Context context);

    /* renamed from: F */
    void mo4446F(Context context, String bbsId, String groupId, long topicId);

    /* renamed from: G */
    void mo4447G(Context context, Clazz clazz, boolean openMission);

    /* renamed from: H */
    void mo4448H(Activity activity, String url, String title, int requestCode, String jsonParams, String conf);

    /* renamed from: a */
    void mo4453a(Context context, String json);

    /* renamed from: b */
    void mo4454b(Activity activity, String json);

    /* renamed from: c */
    void mo4455c(ViewMoocPetal flower, String courseid, String classid, Activity activity);

    /* renamed from: d */
    void mo4456d(Activity activity, String uId, String noteCid, boolean edit);

    /* renamed from: e */
    Fragment mo4457e(String bbsid);

    /* renamed from: f */
    void mo4458f(Context context, String courseid, String coursename, int isMirror, ArrayList<Clazz> clazzList);

    /* renamed from: g */
    void mo4459g(Context context);

    /* renamed from: h */
    Fragment mo4460h();

    /* renamed from: i */
    void mo4461i(Context context, Course course, int role, String courseId, String classId);

    /* renamed from: j */
    void mo4462j(Context context, String chatid);

    /* renamed from: k */
    void mo4463k(Context context, String title, int usetool, String url, int closeable);

    /* renamed from: l */
    void mo4464l(Activity activity, String date, int status, String title);

    /* renamed from: m */
    void mo4465m(Context context, Course2 course, Knowledge2 knowledge);

    /* renamed from: n */
    void mo4466n(Activity activity);

    /* renamed from: o */
    void mo4467o(Context context, InterfaceC7382u callback);

    /* renamed from: p */
    void mo4468p(Context context, String title, String url, String extras);

    /* renamed from: q */
    void mo4469q(Activity activity, String title, int usetool, String url, int requestCode);

    /* renamed from: r */
    boolean mo4470r(Context context);

    /* renamed from: s */
    void mo4471s(Context context, String title, int usetool, String url, Course course);

    /* renamed from: t */
    void mo4472t(Context context, List<String> imageUrlList, int offset);

    /* renamed from: u */
    void mo4473u(Activity activity, String json);

    /* renamed from: v */
    void mo4474v(Context context, String title, int usetool, String url);

    /* renamed from: w */
    void mo4475w(Context context, Course course, Knowledge knowledge);

    /* renamed from: x */
    void mo4476x(Context context, String bbsid);

    /* renamed from: y */
    void mo4477y(Activity activity, int requestCode);

    /* renamed from: z */
    void mo4478z(Context context, String json, int requestCode);
}
