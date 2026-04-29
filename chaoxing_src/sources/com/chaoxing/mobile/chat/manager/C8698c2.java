package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26115u;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBus;
import p514df.C32561l0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8698c2 extends C10880b {

    /* renamed from: j */
    public static C8698c2 f28508j;

    /* renamed from: b */
    public List<Clazz> f28509b;

    /* renamed from: c */
    public List<Course> f28510c;

    /* renamed from: d */
    public List<Clazz> f28511d;

    /* renamed from: e */
    public Map<String, ChatCourseInfo> f28512e;

    /* renamed from: f */
    public boolean f28513f;

    /* renamed from: g */
    public Set<String> f28514g;

    /* renamed from: h */
    public int f28515h;

    /* renamed from: i */
    public a f28516i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.c2$a */
    public class a implements C21097f.g0 {

        /* renamed from: a */
        public String f28517a;

        public a(String chatid) {
            this.f28517a = chatid;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            C8698c2.this.f28513f = false;
            C8698c2.this.m33006p(this.f28517a);
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
            C8698c2.this.f28513f = true;
        }
    }

    /* renamed from: b */
    public final void m32993b(List<Clazz> listClazz, Clazz clazz) {
        clazz.setJsonData((String) null);
        Iterator<Clazz> it = listClazz.iterator();
        while (it.hasNext()) {
            if (it.next().f23564id.equals(clazz.f23564id)) {
                return;
            }
        }
        listClazz.add(clazz);
    }

    /* renamed from: f */
    public void m32997f() {
        this.f28509b = null;
        this.f28510c = null;
        this.f28511d = null;
        this.f28513f = false;
        this.f28514g.clear();
        this.f28515h = 0;
        C21097f.m83252H().m83276P(this.f28516i);
    }

    /* renamed from: q */
    public void m33007q() {
        m33008r(null);
    }

    /* renamed from: l */
    public static C8698c2 m32992l(Context mContext) {
        if (mContext == null) {
            mContext = C8104e.m30969l().m30979m();
        }
        if (f28508j == null) {
            f28508j = new C8698c2(mContext.getApplicationContext());
        }
        return f28508j;
    }

    /* renamed from: c */
    public final void m32994c(List<Course> list, Clazz clazz) {
        if (clazz == null || clazz.course == null) {
            return;
        }
        for (Course course : list) {
            if (TextUtils.equals(clazz.course.f23564id, course.f23564id)) {
                if (course.clazzList == null) {
                    course.clazzList = new ArrayList<>();
                }
                Iterator<Clazz> it = course.clazzList.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(clazz.f23564id, it.next().f23564id)) {
                        return;
                    }
                }
                course.clazzList.add(clazz);
                return;
            }
        }
        clazz.course.clazzList = new ArrayList<>();
        clazz.course.clazzList.add(clazz);
        list.add(clazz.course);
    }

    /* renamed from: d */
    public final void m32995d(List<Course> list, Course course) {
        if (course == null) {
            return;
        }
        Iterator<Course> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(course.f23564id, it.next().f23564id)) {
                return;
            }
        }
        list.add(course);
    }

    /* renamed from: e */
    public void m32996e() {
        Map<String, ChatCourseInfo> map = this.f28512e;
        if (map != null) {
            map.clear();
        }
    }

    /* renamed from: j */
    public Course m33001j(String courseId) {
        List<Course> list = this.f28510c;
        if (list == null) {
            return null;
        }
        for (Course course : list) {
            if (TextUtils.equals(courseId, course.f23564id)) {
                return course;
            }
        }
        return null;
    }

    /* renamed from: k */
    public Course m33002k(String courseId) {
        Course course = null;
        if (this.f28509b == null) {
            if (!this.f28513f) {
                m33007q();
            }
            return null;
        }
        List<Course> list = this.f28510c;
        if (list != null) {
            for (Course course2 : list) {
                if (TextUtils.equals(course2.f23564id, courseId)) {
                    return course2;
                }
            }
        }
        List<Clazz> list2 = this.f28509b;
        if (list2 != null) {
            for (Clazz clazz : list2) {
                Course course3 = clazz.course;
                if (course3 != null && TextUtils.equals(courseId, course3.f23564id)) {
                    if (course == null) {
                        ArrayList<Clazz> arrayList = course3.clazzList;
                        if (arrayList == null) {
                            ArrayList<Clazz> arrayList2 = new ArrayList<>();
                            course3.clazzList = arrayList2;
                            arrayList2.add(clazz);
                        } else {
                            arrayList.add(clazz);
                        }
                        course = course3;
                    } else {
                        course.clazzList.add(clazz);
                    }
                }
            }
        }
        return course;
    }

    /* renamed from: m */
    public List<Clazz> m33003m() {
        List<Clazz> list = this.f28509b;
        if (list != null) {
            return list;
        }
        if (!this.f28513f) {
            m33007q();
        }
        return new ArrayList();
    }

    /* renamed from: n */
    public List<Clazz> m33004n() {
        if (this.f28511d == null) {
            return null;
        }
        return new ArrayList(this.f28511d);
    }

    /* renamed from: o */
    public List<Course> m33005o() {
        if (this.f28510c == null) {
            return null;
        }
        return new ArrayList(this.f28510c);
    }

    /* renamed from: r */
    public final void m33008r(final String chatid) {
        if (!C33960f.m137136l(this.f36805a) || this.f28515h > 0 || this.f28513f || AccountManager.m97946E().m98012c0() || TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
            return;
        }
        C21097f.m83252H().m83269I(this.f36805a.getApplicationContext());
        this.f28516i = new a(chatid);
        C21097f.m83252H().m83283W(this.f28516i);
    }

    /* renamed from: t */
    public void m33010t() {
        this.f28514g.clear();
        this.f28515h = 0;
    }

    /* renamed from: u */
    public void m33011u(ChatCourseInfo chatCourseInfo) {
        if (chatCourseInfo != null) {
            synchronized (this.f28512e) {
                try {
                    Map<String, ChatCourseInfo> map = this.f28512e;
                    if (map != null) {
                        map.put(chatCourseInfo.getChatid(), chatCourseInfo);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C8698c2(Context mContext) {
        super(mContext);
        this.f28512e = new ConcurrentHashMap();
        this.f28513f = false;
        this.f28514g = new HashSet();
        this.f28515h = 0;
        m33007q();
    }

    /* renamed from: g */
    public final void m32998g(ArrayList<Clazz> tempList, ArrayList<Course> tempCourseList, List<Resource> list) {
        int iIndexOf;
        int iIndexOf2;
        for (Resource resource : list) {
            if (resource.getContents() instanceof Course) {
                Course course = (Course) resource.getContents();
                if (!C26115u.m106829l(course.f23564id) && (iIndexOf2 = course.f23564id.indexOf("_fy_")) > -1) {
                    course.f23564id = course.f23564id.substring(iIndexOf2 + 4);
                }
                Iterator<Clazz> it = course.clazzList.iterator();
                while (it.hasNext()) {
                    Clazz next = it.next();
                    if (!C26115u.m106829l(next.f23564id) && (iIndexOf = next.f23564id.indexOf("_fy_")) > -1) {
                        next.f23564id = next.f23564id.substring(iIndexOf + 4);
                    }
                    next.course = course;
                    next.state = 1;
                    m32993b(tempList, next);
                }
                m32995d(tempCourseList, course);
            } else if (resource.getContents() instanceof Clazz) {
                Clazz clazz = (Clazz) resource.getContents();
                clazz.state = 0;
                m32993b(tempList, clazz);
            }
        }
    }

    /* renamed from: h */
    public ChatCourseInfo m32999h(String chatId) {
        if (!TextUtils.isEmpty(chatId)) {
            synchronized (this.f28512e) {
                try {
                    Map<String, ChatCourseInfo> map = this.f28512e;
                    if (map != null) {
                        return map.get(chatId);
                    }
                    return null;
                } finally {
                }
            }
        }
        return null;
    }

    /* renamed from: i */
    public Clazz m33000i(String chatid) {
        if (TextUtils.isEmpty(chatid)) {
            return null;
        }
        List<Clazz> list = this.f28509b;
        if (list == null) {
            if (!this.f28513f) {
                m33007q();
            }
            return null;
        }
        for (Clazz clazz : list) {
            if (chatid.equals(clazz.chatid)) {
                return clazz;
            }
        }
        if (this.f28514g.contains(chatid)) {
            return null;
        }
        this.f28514g.add(chatid);
        if (!this.f28513f) {
            m33008r(chatid);
        }
        return null;
    }

    /* renamed from: p */
    public void m33006p(String chatid) {
        EventBus.getDefault().post(new C32561l0());
        ArrayList<Clazz> arrayList = new ArrayList<>();
        ArrayList<Course> arrayList2 = new ArrayList<>();
        m32998g(arrayList, arrayList2, C21097f.m83252H().m83264C());
        this.f28511d = arrayList;
        this.f28510c = arrayList2;
        this.f28509b = arrayList;
        if (!TextUtils.isEmpty(chatid)) {
            Iterator<Clazz> it = arrayList.iterator();
            while (it.hasNext()) {
                if (chatid.equals(it.next().chatid)) {
                    this.f28514g.remove(chatid);
                    return;
                }
            }
        }
    }

    /* renamed from: s */
    public void m33009s(String courseid) {
        if (!TextUtils.isEmpty(courseid)) {
            synchronized (this.f28512e) {
                try {
                    Map<String, ChatCourseInfo> map = this.f28512e;
                    if (map != null) {
                        for (Map.Entry<String, ChatCourseInfo> entry : map.entrySet()) {
                            ChatCourseInfo value = entry.getValue();
                            if (value != null && courseid.equals(value.courseid)) {
                                this.f28512e.remove(entry.getKey());
                                C6335d.m22919d().mo22952m("remove courseid = " + courseid);
                                return;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
