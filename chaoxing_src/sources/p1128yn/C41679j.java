package p1128yn;

import android.content.Context;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21128g;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yn.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41679j {

    /* renamed from: a */
    public static final String f151270a = "https://xueya.chaoxing.com/micro-library/#/common/library/?recom=0&fidEnc=1e4d6ed64a58575d";

    /* renamed from: b */
    public static final String f151271b = "https://aqjy.chaoxing.com/mobile/safeSource/sourceMain?fidEnc=1e4d6ed64a58575d";

    /* renamed from: c */
    public static final String f151272c = "https://ketang-zhizhen.chaoxing.com/education/student/mobileStuActiveList";

    /* renamed from: d */
    public static final String f151273d = "https://vspace.chaoxing.com/mobile/classspace/myclassess";

    /* renamed from: e */
    public static final String f151274e = "https://v1.chaoxing.com/mobile/userRoleApp?fid=%s&roleid=%d";

    /* renamed from: b */
    public static List<C41678i> m168835b() {
        C41678i c41678i = new C41678i("家长课程", C8207R.drawable.ic_future_home_parents_course);
        C41678i c41678i2 = new C41678i("安全资源", C8207R.drawable.ic_future_home_safe_resource);
        c41678i2.m168833d(f151271b);
        C41678i c41678i3 = new C41678i("图书馆", C8207R.drawable.ic_future_home_library);
        c41678i3.m168833d(f151270a);
        C41678i c41678i4 = new C41678i("应用广场", C8207R.drawable.ic_future_home_app_market);
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(c41678i);
        arrayList.add(c41678i2);
        arrayList.add(c41678i3);
        arrayList.add(c41678i4);
        return arrayList;
    }

    /* renamed from: c */
    public static List<C41678i> m168836c() {
        C41678i c41678i = new C41678i("我的任务", C8207R.drawable.ic_future_home_my_task);
        c41678i.m168833d(f151272c);
        C41678i c41678i2 = new C41678i("我的课程", C8207R.drawable.ic_future_home_my_course);
        C41678i c41678i3 = new C41678i("图书馆", C8207R.drawable.ic_future_home_library);
        c41678i3.m168833d(f151270a);
        C41678i c41678i4 = new C41678i("应用广场", C8207R.drawable.ic_future_home_app_market);
        c41678i4.m168833d(String.format(f151274e, AccountManager.m97946E().m97969F().getFid(), 3));
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(c41678i);
        arrayList.add(c41678i2);
        arrayList.add(c41678i3);
        arrayList.add(c41678i4);
        return arrayList;
    }

    /* renamed from: d */
    public static List<C41678i> m168837d() {
        C41678i c41678i = new C41678i("作业管理", C8207R.drawable.ic_future_home_job_manager);
        C41678i c41678i2 = new C41678i("我的课程", C8207R.drawable.ic_future_home_my_course);
        C41678i c41678i3 = new C41678i("我的班级", C8207R.drawable.ic_future_home_my_clazz);
        c41678i3.m168833d(f151273d);
        C41678i c41678i4 = new C41678i("应用广场", C8207R.drawable.ic_future_home_app_market);
        c41678i4.m168833d(String.format(f151274e, AccountManager.m97946E().m97969F().getFid(), 1));
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(c41678i);
        arrayList.add(c41678i2);
        arrayList.add(c41678i3);
        arrayList.add(c41678i4);
        return arrayList;
    }

    /* renamed from: f */
    public static boolean m168839f(String inviteCode) {
        return "wltjz".equals(inviteCode);
    }

    /* renamed from: g */
    public static boolean m168840g(String inviteCode) {
        return "wltxs".equals(inviteCode);
    }

    /* renamed from: h */
    public static boolean m168841h(String inviteCode) {
        return "wltls".equals(inviteCode);
    }

    /* renamed from: a */
    public static List<C41678i> m168834a(String inviteCode) {
        if (m168841h(inviteCode)) {
            return m168837d();
        }
        if (m168839f(inviteCode)) {
            return m168835b();
        }
        return m168836c();
    }

    /* renamed from: e */
    public static boolean m168838e(String inviteCode) {
        if (!m168841h(inviteCode) && !m168840g(inviteCode) && !m168839f(inviteCode)) {
            return false;
        }
        return true;
    }

    /* renamed from: i */
    public static void m168842i(Context context, C41678i func) {
        if (C33960f.m137137m(func.m168832c())) {
            C22674c.m90872c(context, func.m168831b(), func.m168832c());
        } else {
            if (!"我的课程".equals(func.m168831b()) && !"家长课程".equals(func.m168831b())) {
                return;
            }
            C21128g.m83502a(context, 0);
        }
    }
}
