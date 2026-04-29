package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.course.bean.ClassTopicStatusResponse;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.p229ui.ClassTopicDiscussionActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.note.p238ui.MyClassListFragment;
import com.fanzhou.util.C26117w;
import de.C32535s;
import p684jg.InterfaceC35144c;
import p990uj.InterfaceC40524g;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16367g implements InterfaceC40524g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.g$a */
    public class a implements InterfaceC39534f<ClassTopicStatusResponse> {

        /* renamed from: a */
        public final /* synthetic */ Context f58465a;

        /* renamed from: b */
        public final /* synthetic */ String f58466b;

        /* renamed from: c */
        public final /* synthetic */ String f58467c;

        public a(final Context val$context, final String val$courseId, final String val$classId) {
            this.f58465a = val$context;
            this.f58466b = val$courseId;
            this.f58467c = val$classId;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ClassTopicStatusResponse> call, C39533e0<ClassTopicStatusResponse> response) {
            ClassTopicStatusResponse classTopicStatusResponseM160413a;
            if (response.m160417g() && (classTopicStatusResponseM160413a = response.m160413a()) != null && classTopicStatusResponseM160413a.getResult() == 1) {
                C16367g.this.m63277d(this.f58465a, classTopicStatusResponseM160413a, this.f58466b, this.f58467c);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ClassTopicStatusResponse> call, Throwable t11) {
        }
    }

    @Override // p990uj.InterfaceC40524g
    /* renamed from: a */
    public void mo63275a(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        if (fragment != null) {
            C8107h.m31050e(fragment, MyClassListFragment.class, args, requestCode);
        } else {
            C8107h.m31048c(activity, MyClassListFragment.class, args, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40524g
    /* renamed from: b */
    public void mo63276b(Context context, Bundle args) {
        if (args != null) {
            String string = args.getString("courseId");
            String string2 = args.getString("classId");
            String string3 = args.getString("aid");
            args.getString("uuid");
            if (C26117w.m106867s(string2)) {
                m63279f(context, string3, string);
            } else {
                ((InterfaceC35144c) C32535s.m132431c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC35144c.class)).m139420g(string2, string3).mo160392i(new a(context, string, string2));
            }
        }
    }

    /* renamed from: f */
    public final void m63279f(Context context, String aid, String courseId) {
        Intent intent = new Intent(context, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        Course course = new Course();
        course.f23564id = courseId;
        ClassTask classTask = new ClassTask();
        classTask.setAid(aid);
        bundle.putParcelable("course", course);
        bundle.putInt("from", 13107);
        bundle.putParcelable("editClassTask", classTask);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: d */
    public final void m63277d(Context context, ClassTopicStatusResponse data, String courseId, String classId) {
        if (data.getData() != null) {
            if (data.getData().getStatus() == 0) {
                m63278e(context, data, courseId, classId);
            } else {
                m63280g(context, data, courseId, classId);
            }
        }
    }

    /* renamed from: e */
    public final void m63278e(Context context, ClassTopicStatusResponse data, String courseId, String classId) {
        if (data.getData() == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        Course course = new Course();
        course.f23564id = courseId;
        Clazz clazz = new Clazz();
        clazz.f23564id = classId;
        ClassTask classTask = new ClassTask();
        classTask.setAid(data.getData().getActiveId());
        bundle.putInt("from", 13107);
        bundle.putParcelable("course", course);
        bundle.putParcelable("curClazz", clazz);
        bundle.putParcelable("editClassTask", classTask);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: g */
    public final void m63280g(Context context, ClassTopicStatusResponse data, String courseId, String classId) {
        if (data.getData() == null) {
            return;
        }
        String topicId = data.getData().getTopicId();
        String groupId = data.getData().getGroupId();
        String uuid = data.getData().getUuid();
        if (C26117w.m106867s(topicId) && C26117w.m106867s(groupId)) {
            C6518a.m23606k(context, "小组id不能为空").m23623s();
            return;
        }
        long jIntValue = Integer.valueOf(topicId).intValue();
        String activeId = data.getData().getActiveId();
        if (C26117w.m106865q(uuid)) {
            uuid = "";
        }
        TopicBodyFragment.m59307Ad(context, groupId, "", "", jIntValue, activeId, uuid);
    }
}
