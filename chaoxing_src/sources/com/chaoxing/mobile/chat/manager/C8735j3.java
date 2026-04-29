package com.chaoxing.mobile.chat.manager;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.ClassTopicDiscussionActivity;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.Iterator;
import p746lm.C37477c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8735j3 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.j3$a */
    public class a implements Observer<Course> {

        /* renamed from: a */
        public final /* synthetic */ String f28908a;

        /* renamed from: b */
        public final /* synthetic */ Activity f28909b;

        public a(final String val$classid, final Activity val$activity) {
            this.f28908a = val$classid;
            this.f28909b = val$activity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course == null || course.clazzList.isEmpty()) {
                return;
            }
            Iterator<Clazz> it = course.clazzList.iterator();
            while (it.hasNext()) {
                Clazz next = it.next();
                if (C26117w.m106852d(this.f28908a, next.f23564id)) {
                    C8735j3.m33486b(this.f28909b, course, next);
                    return;
                }
            }
        }
    }

    /* renamed from: c */
    public static boolean m33487c(Activity activity, int operation, String courseid, String classid) {
        if (operation == C8207R.string.attach_discuss_mission) {
            m33488d(activity, courseid, classid);
            return true;
        }
        String strM154042h = operation == C8207R.string.attach_sign_in ? String.format(C40492a.m164821q1(), courseid, classid, AccountManager.m97946E().m97969F().getPuid(), 1, 0) : operation == C8207R.string.attach_vote ? String.format(C40492a.m164836t1(), courseid, classid) : operation == C8207R.string.course_task_work ? C37477c.m154042h(courseid, classid, 1) : operation == C8207R.string.attach_sel_person ? String.format(C40492a.m164685M1(), courseid, classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0) : operation == C8207R.string.attach_preemptive_answer ? String.format(C40492a.m164661G1(), courseid, classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0) : operation == C8207R.string.attach_vote_question ? String.format(C40492a.m164816p1(), courseid, classid, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0) : operation == C8207R.string.attach_grade ? String.format(C40492a.m164672J0(), courseid, classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0) : operation == C8207R.string.attach_missions ? C40492a.m164808n3(courseid, classid) : null;
        if (strM154042h == null) {
            return false;
        }
        C22674c.m90871b(activity, "", strM154042h);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m33488d(Activity activity, String courseid, String classid) {
        C6932e.m25629k(activity, courseid, (LifecycleOwner) activity, new a(classid, activity));
    }

    /* renamed from: b */
    public static void m33486b(Activity activity, Course course, Clazz clazz) {
        Intent intent = new Intent(activity, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", course);
        bundle.putParcelable("curClazz", clazz);
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }
}
