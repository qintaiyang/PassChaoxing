package com.chaoxing.mobile.fanya.viewmodel;

import android.app.Application;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.bean.ZhiBoStatus;
import com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass;
import com.chaoxing.mobile.course.curriculum.bean.TecentMeeting;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType;
import com.chaoxing.mobile.fanya.model.TaskItem;
import com.chaoxing.mobile.fanya.persistence.C12310d;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.chaoxing.mobile.webapp.bean.CourseBottomPanel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p716kf.C35305a;
import p746lm.C37477c;
import p899qv.C39327a;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTaskViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C12310d f45561a;

    /* renamed from: b */
    public CourseAuthority f45562b;

    /* renamed from: c */
    public MediatorLiveData<Curriculum> f45563c;

    /* renamed from: d */
    public MediatorLiveData<ZhiBoStatus> f45564d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.viewmodel.ClassTaskViewModel$a */
    public class C13271a implements Observer<C32518b<TMsg<Curriculum>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f45565a;

        public C13271a(final LiveData val$curriculumSource) {
            this.f45565a = val$curriculumSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<Curriculum>> apiResponse) {
            TMsg<Curriculum> tMsg;
            Curriculum msg;
            if (!apiResponse.m132375f()) {
                ClassTaskViewModel.this.f45563c.removeSource(this.f45565a);
            }
            if (apiResponse.m132376g() && (tMsg = apiResponse.f125855c) != null && tMsg.getResult() == 1 && (msg = tMsg.getMsg()) != null) {
                ClassTaskViewModel.this.f45563c.postValue(msg);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.viewmodel.ClassTaskViewModel$b */
    public class C13272b implements Observer<C32518b<DataModel<ZhiBoStatus>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f45567a;

        public C13272b(final LiveData val$liveData) {
            this.f45567a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<ZhiBoStatus>> apiResponse) {
            ZhiBoStatus data;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    ClassTaskViewModel.this.f45564d.removeSource(this.f45567a);
                    DataModel<ZhiBoStatus> dataModel = apiResponse.f125855c;
                    if (dataModel != null && (data = dataModel.getData()) != null) {
                        ClassTaskViewModel.this.f45564d.postValue(data);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* renamed from: m */
    public TaskItem m51051m(String title, int type, int icon, String url) {
        return m51052n(title, type, icon, url, 2);
    }

    /* renamed from: f */
    private String m51039f(Course course, List<Knowledge> chapterList) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", course.f23564id);
            jSONObject.put("imageurl", course.imageurl);
            jSONObject.put("name", course.name);
            JSONArray jSONArray = new JSONArray();
            if (chapterList != null && !chapterList.isEmpty()) {
                for (Knowledge knowledge : chapterList) {
                    JSONObject jSONObject2 = new JSONObject();
                    String strM164724W0 = C40492a.m164724W0("", course.f23564id, knowledge.f23564id, 0, 1, "false", "");
                    jSONObject2.put("id", knowledge.f23564id);
                    jSONObject2.put("name", knowledge.name);
                    jSONObject2.put("label", knowledge.label);
                    jSONObject2.put("url", strM164724W0);
                    jSONObject2.put("layer", knowledge.layer);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("chapterList", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("selectInfo", jSONObject);
            return jSONObject3.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: A */
    public LiveData<C32518b<DataModel>> m51040A(HashMap<String, String> map) {
        return this.f45561a.m47540r(map);
    }

    /* renamed from: B */
    public LiveData<C32518b<String>> m51041B(String lessonId, String lessonConfigUuid, String teachPlanPPTObjectId, String teachPlanId, String teachPlanName, String curriculumId) {
        return this.f45561a.m47530h(AccountManager.m97946E().m97969F().getPuid(), lessonId, lessonConfigUuid, teachPlanPPTObjectId, teachPlanId, teachPlanName, curriculumId);
    }

    /* renamed from: d */
    public LiveData<C32518b<String>> m51043d(String lessonId, String lessonConfigUuid, String courseNoteCid, String curriculumId) {
        return this.f45561a.m47525c(AccountManager.m97946E().m97969F().getPuid(), lessonId, lessonConfigUuid, courseNoteCid, curriculumId);
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<String>>> m51044e(String puid, String fid) {
        return this.f45561a.m47526d(puid, fid);
    }

    /* renamed from: g */
    public LiveData<C32518b<DataModel<ChaoXingClass>>> m51045g(String courseId, String classId, String className, String puid) {
        return this.f45561a.m47527e(courseId, classId, className, puid);
    }

    /* renamed from: h */
    public LiveData<C32518b<DataModel<TecentMeeting>>> m51046h(String className, String puid) {
        return this.f45561a.m47528f(className, puid);
    }

    /* renamed from: i */
    public LiveData<C32518b<String>> m51047i(String lessonId, String lessonConfigUuid, String location, String onlineLocation, String meetCode, int updateLocationType, String curriculumId) {
        return this.f45561a.m47529g(AccountManager.m97946E().m97969F().getPuid(), lessonId, lessonConfigUuid, location, onlineLocation, meetCode, updateLocationType, curriculumId);
    }

    /* renamed from: j */
    public CourseAuthority m51048j() {
        return this.f45562b;
    }

    /* renamed from: k */
    public LiveData<Curriculum> m51049k() {
        return this.f45563c;
    }

    /* renamed from: l */
    public TaskItem m51050l(String toolType, String title, int type, int icon) {
        ToolInfo toolInfo = new ToolInfo();
        toolInfo.setTitle(title);
        TaskItem taskItem = new TaskItem(toolType, type, icon);
        taskItem.setInfo(toolInfo);
        return taskItem;
    }

    /* renamed from: n */
    public TaskItem m51052n(String title, int type, int icon, String url, int toolBarType) {
        ToolInfo toolInfo = new ToolInfo();
        toolInfo.setTitle(title);
        toolInfo.setToolbarType(toolBarType);
        toolInfo.setUrl(url);
        TaskItem taskItem = new TaskItem(ToolType.cx_web.name(), type, icon);
        taskItem.setInfo(toolInfo);
        return taskItem;
    }

    /* renamed from: o */
    public List<TaskItem> m51053o(Course course, Clazz clazz, CourseAuthority mCourseAuthority) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_active), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), 0));
        String str = String.format(C40492a.m164821q1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1, 0);
        String string = getApplication().getResources().getString(C8207R.string.attach_sign_in);
        TaskItem.ItemType itemType = TaskItem.ItemType.ITEM_COMMON_PANEL;
        arrayList.add(m51051m(string, itemType.ordinal(), C8207R.drawable.ic_course_task_sign, str));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote), itemType.ordinal(), C8207R.drawable.ic_course_task_vote, String.format(C40492a.m164836t1(), course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_sel_person), itemType.ordinal(), C8207R.drawable.ic_course_task_select_person, String.format(C40492a.m164685M1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_preemptive_answer), itemType.ordinal(), C8207R.drawable.ic_course_task_answer, String.format(C40492a.m164661G1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51050l(ToolType.cx_class_discuss.name(), getApplication().getResources().getString(C8207R.string.attach_discuss_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_topic_discuss));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_test_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_test, String.format(C40492a.m164714T2(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid())));
        arrayList.add(m51050l(ToolType.cx_camera.name(), getApplication().getResources().getString(C8207R.string.attach_take_pic), itemType.ordinal(), C8207R.drawable.ic_course_task_phote));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote_question), itemType.ordinal(), C8207R.drawable.ic_course_task_question, String.format(C40492a.m164816p1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0)));
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.forward_more), TaskItem.ItemType.ITEM_LABEL_MORE.ordinal(), 0));
        String string2 = getApplication().getResources().getString(C8207R.string.course_task_self_content);
        TaskItem.ItemType itemType2 = TaskItem.ItemType.ITEM_LABEL_2;
        arrayList.add(new TaskItem(string2, itemType2.ordinal(), 0));
        if (mCourseAuthority != null && mCourseAuthority.getAllowedUsePpt() == 1) {
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_teach_plan), itemType.ordinal(), C8207R.drawable.ic_course_task_teach_plan, C37477c.m154051q(course.f23564id)));
        }
        arrayList.add(m51050l(ToolType.cx_chapter.name(), getApplication().getResources().getString(C8207R.string.course_task_chapter), itemType.ordinal(), C8207R.drawable.ic_course_task_chapter));
        if (mCourseAuthority != null && mCourseAuthority.getInformation() == 1) {
            arrayList.add(m51050l(ToolType.cx_course_resource.name(), getApplication().getResources().getString(C8207R.string.attach_datum), itemType.ordinal(), C8207R.drawable.ic_course_task_resource));
        }
        if (mCourseAuthority != null && mCourseAuthority.getNotice() == 1) {
            arrayList.add(m51050l(ToolType.cx_clazz_notice.name(), getApplication().getResources().getString(C8207R.string.course_task_notice), itemType.ordinal(), C8207R.drawable.ic_course_task_notice));
        }
        if (mCourseAuthority != null && mCourseAuthority.getHomework() == 1) {
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_work), itemType.ordinal(), C8207R.drawable.ic_course_task_work, C37477c.m154042h(course.f23564id, clazz.f23564id, 1)));
        }
        arrayList.add(m51050l(ToolType.cx_discuss.name(), getApplication().getResources().getString(C8207R.string.course_task_discuss), itemType.ordinal(), C8207R.drawable.ic_course_task_discuss));
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_more_resource), itemType2.ordinal(), 0));
        arrayList.add(m51050l(ToolType.cx_image.name(), getApplication().getResources().getString(C8207R.string.attach_picture), itemType.ordinal(), C8207R.drawable.ic_course_choose_photo));
        arrayList.add(m51050l(ToolType.cx_video.name(), getApplication().getResources().getString(C8207R.string.attach_video), itemType.ordinal(), C8207R.drawable.ic_course_video));
        arrayList.add(m51050l(ToolType.cx_cloud.name(), getApplication().getResources().getString(C8207R.string.attach_yun_pan), itemType.ordinal(), C8207R.drawable.ic_course_task_cloud));
        arrayList.add(m51052n(getApplication().getResources().getString(C8207R.string.attach_local_pc_file), itemType.ordinal(), C8207R.drawable.ic_course_task_computer_file, C35305a.m140483n(null, 100), 0));
        if (C39327a.f143003I) {
            arrayList.add(m51050l(ToolType.cx_note.name(), getApplication().getResources().getString(C8207R.string.attach_note), itemType.ordinal(), C8207R.drawable.ic_course_task_note));
        }
        arrayList.add(m51050l(ToolType.cx_copy_link.name(), getApplication().getResources().getString(C8207R.string.attach_linker), itemType.ordinal(), C8207R.drawable.ic_course_task_link));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_search_resource), itemType.ordinal(), C8207R.drawable.ic_course_task_search_resource, C37477c.m154050p()));
        return arrayList;
    }

    /* renamed from: p */
    public List<TaskItem> m51054p(Course course, Clazz clazz, boolean hasAssociate) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_active), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), 0));
        String str = String.format(C40492a.m164821q1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1, 0);
        String string = getApplication().getResources().getString(C8207R.string.attach_sign_in);
        TaskItem.ItemType itemType = TaskItem.ItemType.ITEM_COMMON_PANEL;
        arrayList.add(m51051m(string, itemType.ordinal(), C8207R.drawable.ic_course_task_sign, str));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote), itemType.ordinal(), C8207R.drawable.ic_course_task_vote, String.format(C40492a.m164836t1(), course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_sel_person), itemType.ordinal(), C8207R.drawable.ic_course_task_select_person, String.format(C40492a.m164685M1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_preemptive_answer), itemType.ordinal(), C8207R.drawable.ic_course_task_answer, String.format(C40492a.m164661G1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51050l(ToolType.cx_class_discuss.name(), getApplication().getResources().getString(C8207R.string.attach_discuss_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_topic_discuss));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_test_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_test, String.format(C40492a.m164714T2(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid())));
        arrayList.add(m51050l(ToolType.cx_camera.name(), getApplication().getResources().getString(C8207R.string.attach_take_pic), itemType.ordinal(), C8207R.drawable.ic_course_task_phote));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote_question), itemType.ordinal(), C8207R.drawable.ic_course_task_question, String.format(C40492a.m164816p1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0)));
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.forward_more), TaskItem.ItemType.ITEM_LABEL_MORE.ordinal(), 0));
        String string2 = getApplication().getResources().getString(C8207R.string.course_task_self_content);
        TaskItem.ItemType itemType2 = TaskItem.ItemType.ITEM_LABEL_2;
        arrayList.add(new TaskItem(string2, itemType2.ordinal(), 0));
        if (hasAssociate) {
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_teach_plan), itemType.ordinal(), C8207R.drawable.ic_course_task_teach_plan, C37477c.m154051q(course.f23564id)));
            arrayList.add(m51050l(ToolType.cx_chapter.name(), getApplication().getResources().getString(C8207R.string.course_task_chapter), itemType.ordinal(), C8207R.drawable.ic_course_task_chapter));
            arrayList.add(m51050l(ToolType.cx_course_resource.name(), getApplication().getResources().getString(C8207R.string.attach_datum), itemType.ordinal(), C8207R.drawable.ic_course_task_resource));
            arrayList.add(m51050l(ToolType.cx_clazz_notice.name(), getApplication().getResources().getString(C8207R.string.course_task_notice), itemType.ordinal(), C8207R.drawable.ic_course_task_notice));
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_work), itemType.ordinal(), C8207R.drawable.ic_course_task_work, C37477c.m154042h(course.f23564id, clazz.f23564id, 1)));
            arrayList.add(m51050l(ToolType.cx_discuss.name(), getApplication().getResources().getString(C8207R.string.course_task_discuss), itemType.ordinal(), C8207R.drawable.ic_course_task_discuss));
        } else {
            arrayList.add(m51050l(ToolType.cx_clazz_notice.name(), getApplication().getResources().getString(C8207R.string.course_task_notice), itemType.ordinal(), C8207R.drawable.ic_course_task_notice));
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_work), itemType.ordinal(), C8207R.drawable.ic_course_task_work, C37477c.m154042h(course.f23564id, clazz.f23564id, 1)));
        }
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_more_resource), itemType2.ordinal(), 0));
        arrayList.add(m51050l(ToolType.cx_image.name(), getApplication().getResources().getString(C8207R.string.attach_picture), itemType.ordinal(), C8207R.drawable.ic_course_choose_photo));
        arrayList.add(m51050l(ToolType.cx_video.name(), getApplication().getResources().getString(C8207R.string.attach_video), itemType.ordinal(), C8207R.drawable.ic_course_video));
        if (!C39327a.f143039q) {
            arrayList.add(m51050l(ToolType.cx_cloud.name(), getApplication().getResources().getString(C8207R.string.attach_yun_pan), itemType.ordinal(), C8207R.drawable.ic_course_task_cloud));
            arrayList.add(m51052n(getApplication().getResources().getString(C8207R.string.attach_local_pc_file), itemType.ordinal(), C8207R.drawable.ic_course_task_computer_file, C35305a.m140483n(null, 100), 0));
        }
        if (C39327a.f143003I) {
            arrayList.add(m51050l(ToolType.cx_note.name(), getApplication().getResources().getString(C8207R.string.attach_note), itemType.ordinal(), C8207R.drawable.ic_course_task_note));
        }
        arrayList.add(m51050l(ToolType.cx_copy_link.name(), getApplication().getResources().getString(C8207R.string.attach_linker), itemType.ordinal(), C8207R.drawable.ic_course_task_link));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_search_resource), itemType.ordinal(), C8207R.drawable.ic_course_task_search_resource, C37477c.m154050p()));
        return arrayList;
    }

    /* renamed from: q */
    public List<TaskItem> m51055q(Course course, Clazz clazz, CourseAuthority mCourseAuthority) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_active), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), 0));
        String str = String.format(C40492a.m164821q1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1, 0);
        String string = getApplication().getResources().getString(C8207R.string.attach_sign_in);
        TaskItem.ItemType itemType = TaskItem.ItemType.ITEM_COMMON_PANEL;
        arrayList.add(m51051m(string, itemType.ordinal(), C8207R.drawable.ic_course_task_sign, str));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote), itemType.ordinal(), C8207R.drawable.ic_course_task_vote, String.format(C40492a.m164836t1(), course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_sel_person), itemType.ordinal(), C8207R.drawable.ic_course_task_select_person, String.format(C40492a.m164685M1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_preemptive_answer), itemType.ordinal(), C8207R.drawable.ic_course_task_answer, String.format(C40492a.m164661G1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51050l(ToolType.cx_class_discuss.name(), getApplication().getResources().getString(C8207R.string.attach_discuss_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_topic_discuss));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_test_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_test, String.format(C40492a.m164714T2(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid())));
        arrayList.add(m51050l(ToolType.cx_camera.name(), getApplication().getResources().getString(C8207R.string.attach_take_pic), itemType.ordinal(), C8207R.drawable.ic_course_task_phote));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote_question), itemType.ordinal(), C8207R.drawable.ic_course_task_question, String.format(C40492a.m164816p1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_grade), itemType.ordinal(), C8207R.drawable.ic_course_task_score, String.format(C40492a.m164672J0(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_missions), itemType.ordinal(), C8207R.drawable.ic_course_task_group_mission, C40492a.m164808n3(course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.att_class_task_timer), itemType.ordinal(), C8207R.drawable.ic_course_task_timer, C21883s.m86763L2(course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_live), itemType.ordinal(), C8207R.drawable.ic_course_task_live, C21883s.m87036e5(course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_student_feed_back), itemType.ordinal(), C8207R.drawable.ic_course_task_feed_back, C21883s.m86748K2(course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid())));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_white_board), itemType.ordinal(), C8207R.drawable.ic_course_task_white_board, C37477c.m154054t(course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_online_class), itemType.ordinal(), C8207R.drawable.ic_course_task_online_class, C37477c.m154049o(course.f23564id, clazz.f23564id)));
        String string2 = getApplication().getResources().getString(C8207R.string.course_task_self_content);
        TaskItem.ItemType itemType2 = TaskItem.ItemType.ITEM_LABEL_2;
        arrayList.add(new TaskItem(string2, itemType2.ordinal(), 0));
        if (mCourseAuthority != null && mCourseAuthority.getAllowedUsePpt() == 1) {
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_teach_plan), itemType.ordinal(), C8207R.drawable.ic_course_task_teach_plan, C37477c.m154051q(course.f23564id)));
        }
        arrayList.add(m51050l(ToolType.cx_chapter.name(), getApplication().getResources().getString(C8207R.string.course_task_chapter), itemType.ordinal(), C8207R.drawable.ic_course_task_chapter));
        if (mCourseAuthority != null && mCourseAuthority.getInformation() == 1) {
            arrayList.add(m51050l(ToolType.cx_course_resource.name(), getApplication().getResources().getString(C8207R.string.attach_datum), itemType.ordinal(), C8207R.drawable.ic_course_task_resource));
        }
        if (mCourseAuthority != null && mCourseAuthority.getNotice() == 1) {
            arrayList.add(m51050l(ToolType.cx_clazz_notice.name(), getApplication().getResources().getString(C8207R.string.course_task_notice), itemType.ordinal(), C8207R.drawable.ic_course_task_notice));
        }
        if (mCourseAuthority != null && mCourseAuthority.getHomework() == 1) {
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_work), itemType.ordinal(), C8207R.drawable.ic_course_task_work, C37477c.m154042h(course.f23564id, clazz.f23564id, 1)));
        }
        arrayList.add(m51050l(ToolType.cx_discuss.name(), getApplication().getResources().getString(C8207R.string.course_task_discuss), itemType.ordinal(), C8207R.drawable.ic_course_task_discuss));
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_more_resource), itemType2.ordinal(), 0));
        arrayList.add(m51050l(ToolType.cx_image.name(), getApplication().getResources().getString(C8207R.string.attach_picture), itemType.ordinal(), C8207R.drawable.ic_course_choose_photo));
        arrayList.add(m51050l(ToolType.cx_video.name(), getApplication().getResources().getString(C8207R.string.attach_video), itemType.ordinal(), C8207R.drawable.ic_course_video));
        arrayList.add(m51050l(ToolType.cx_cloud.name(), getApplication().getResources().getString(C8207R.string.attach_yun_pan), itemType.ordinal(), C8207R.drawable.ic_course_task_cloud));
        arrayList.add(m51052n(getApplication().getResources().getString(C8207R.string.attach_local_pc_file), itemType.ordinal(), C8207R.drawable.ic_course_task_computer_file, C35305a.m140483n(null, 100), 0));
        if (C39327a.f143003I) {
            arrayList.add(m51050l(ToolType.cx_note.name(), getApplication().getResources().getString(C8207R.string.attach_note), itemType.ordinal(), C8207R.drawable.ic_course_task_note));
        }
        arrayList.add(m51050l(ToolType.cx_copy_link.name(), getApplication().getResources().getString(C8207R.string.attach_linker), itemType.ordinal(), C8207R.drawable.ic_course_task_link));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_search_resource), itemType.ordinal(), C8207R.drawable.ic_course_task_search_resource, C37477c.m154050p()));
        return arrayList;
    }

    /* renamed from: r */
    public List<TaskItem> m51056r(Course course, Clazz clazz, boolean hasAssociate) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_active), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), 0));
        String str = String.format(C40492a.m164821q1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1, 0);
        String string = getApplication().getResources().getString(C8207R.string.attach_sign_in);
        TaskItem.ItemType itemType = TaskItem.ItemType.ITEM_COMMON_PANEL;
        arrayList.add(m51051m(string, itemType.ordinal(), C8207R.drawable.ic_course_task_sign, str));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote), itemType.ordinal(), C8207R.drawable.ic_course_task_vote, String.format(C40492a.m164836t1(), course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_sel_person), itemType.ordinal(), C8207R.drawable.ic_course_task_select_person, String.format(C40492a.m164685M1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_preemptive_answer), itemType.ordinal(), C8207R.drawable.ic_course_task_answer, String.format(C40492a.m164661G1(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51050l(ToolType.cx_class_discuss.name(), getApplication().getResources().getString(C8207R.string.attach_discuss_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_topic_discuss));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_test_mission), itemType.ordinal(), C8207R.drawable.ic_course_task_test, String.format(C40492a.m164714T2(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid())));
        arrayList.add(m51050l(ToolType.cx_camera.name(), getApplication().getResources().getString(C8207R.string.attach_take_pic), itemType.ordinal(), C8207R.drawable.ic_course_task_phote));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_vote_question), itemType.ordinal(), C8207R.drawable.ic_course_task_question, String.format(C40492a.m164816p1(), course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_grade), itemType.ordinal(), C8207R.drawable.ic_course_task_score, String.format(C40492a.m164672J0(), course.f23564id, clazz.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_missions), itemType.ordinal(), C8207R.drawable.ic_course_task_group_mission, C40492a.m164808n3(course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.att_class_task_timer), itemType.ordinal(), C8207R.drawable.ic_course_task_timer, C21883s.m86763L2(course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_live), itemType.ordinal(), C8207R.drawable.ic_course_task_live, C21883s.m87036e5(course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.attach_student_feed_back), itemType.ordinal(), C8207R.drawable.ic_course_task_feed_back, C21883s.m86748K2(course.f23564id, clazz.f23564id, AccountManager.m97946E().m97969F().getPuid())));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_white_board), itemType.ordinal(), C8207R.drawable.ic_course_task_white_board, C37477c.m154054t(course.f23564id, clazz.f23564id)));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_online_class), itemType.ordinal(), C8207R.drawable.ic_course_task_online_class, C37477c.m154049o(course.f23564id, clazz.f23564id)));
        String string2 = getApplication().getResources().getString(C8207R.string.course_task_self_content);
        TaskItem.ItemType itemType2 = TaskItem.ItemType.ITEM_LABEL_2;
        arrayList.add(new TaskItem(string2, itemType2.ordinal(), 0));
        if (hasAssociate) {
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_teach_plan), itemType.ordinal(), C8207R.drawable.ic_course_task_teach_plan, C37477c.m154051q(course.f23564id)));
            arrayList.add(m51050l(ToolType.cx_chapter.name(), getApplication().getResources().getString(C8207R.string.course_task_chapter), itemType.ordinal(), C8207R.drawable.ic_course_task_chapter));
            arrayList.add(m51050l(ToolType.cx_course_resource.name(), getApplication().getResources().getString(C8207R.string.attach_datum), itemType.ordinal(), C8207R.drawable.ic_course_task_resource));
            arrayList.add(m51050l(ToolType.cx_clazz_notice.name(), getApplication().getResources().getString(C8207R.string.course_task_notice), itemType.ordinal(), C8207R.drawable.ic_course_task_notice));
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_work), itemType.ordinal(), C8207R.drawable.ic_course_task_work, C37477c.m154042h(course.f23564id, clazz.f23564id, 1)));
            arrayList.add(m51050l(ToolType.cx_discuss.name(), getApplication().getResources().getString(C8207R.string.course_task_discuss), itemType.ordinal(), C8207R.drawable.ic_course_task_discuss));
        } else {
            arrayList.add(m51050l(ToolType.cx_clazz_notice.name(), getApplication().getResources().getString(C8207R.string.course_task_notice), itemType.ordinal(), C8207R.drawable.ic_course_task_notice));
            arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_work), itemType.ordinal(), C8207R.drawable.ic_course_task_work, C37477c.m154042h(course.f23564id, clazz.f23564id, 1)));
        }
        arrayList.add(new TaskItem(getApplication().getResources().getString(C8207R.string.course_task_more_resource), itemType2.ordinal(), 0));
        arrayList.add(m51050l(ToolType.cx_image.name(), getApplication().getResources().getString(C8207R.string.attach_picture), itemType.ordinal(), C8207R.drawable.ic_course_choose_photo));
        arrayList.add(m51050l(ToolType.cx_video.name(), getApplication().getResources().getString(C8207R.string.attach_video), itemType.ordinal(), C8207R.drawable.ic_course_video));
        arrayList.add(m51050l(ToolType.cx_cloud.name(), getApplication().getResources().getString(C8207R.string.attach_yun_pan), itemType.ordinal(), C8207R.drawable.ic_course_task_cloud));
        arrayList.add(m51052n(getApplication().getResources().getString(C8207R.string.attach_local_pc_file), itemType.ordinal(), C8207R.drawable.ic_course_task_computer_file, C35305a.m140483n(null, 100), 0));
        if (C39327a.f143003I) {
            arrayList.add(m51050l(ToolType.cx_note.name(), getApplication().getResources().getString(C8207R.string.attach_note), itemType.ordinal(), C8207R.drawable.ic_course_task_note));
        }
        arrayList.add(m51050l(ToolType.cx_copy_link.name(), getApplication().getResources().getString(C8207R.string.attach_linker), itemType.ordinal(), C8207R.drawable.ic_course_task_link));
        arrayList.add(m51051m(getApplication().getResources().getString(C8207R.string.course_task_search_resource), itemType.ordinal(), C8207R.drawable.ic_course_task_search_resource, C37477c.m154050p()));
        return arrayList;
    }

    /* renamed from: s */
    public LiveData<C32518b<DataModel<HasPermissionTeacherAndType>>> m51057s(String fid, String courseId) {
        return this.f45561a.m47533k(fid, courseId);
    }

    /* renamed from: t */
    public LiveData<C32518b<DataModel<CourseBottomPanel>>> m51058t(String courseId, String clazzId) {
        return this.f45561a.m47536n(courseId, clazzId);
    }

    /* renamed from: u */
    public final List<ClassTaskItem> m51059u(String searchKey, List<ClassTaskItem> unStartList) {
        ArrayList arrayList = new ArrayList();
        for (ClassTaskItem classTaskItem : unStartList) {
            StringBuilder sb2 = new StringBuilder();
            if (classTaskItem.getClassTask() != null) {
                sb2.append(classTaskItem.getClassTask().getTypeTitle());
                sb2.append(classTaskItem.getClassTask().getTjTitle());
            }
            if (sb2.toString().toString().toLowerCase().contains(searchKey.toLowerCase())) {
                arrayList.add(classTaskItem);
            }
        }
        return arrayList;
    }

    /* renamed from: v */
    public List<ClassTaskItem> m51060v(Map<Integer, List<ClassTaskItem>> map, String searchKey) {
        if (map == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(map.get(C12264c.f42138o));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(map.get(C12264c.f42139p));
        arrayList.addAll(map.get(C12264c.f42140q));
        List<ClassTaskItem> listM51059u = m51059u(searchKey, arrayList2);
        List<ClassTaskItem> listM51059u2 = m51059u(searchKey, arrayList3);
        List<ClassTaskItem> listM51059u3 = m51059u(searchKey, arrayList);
        ClassTaskItem classTaskItem = new ClassTaskItem();
        TaskGroup taskGroup = new TaskGroup();
        taskGroup.setId(30577L);
        taskGroup.setName("未开始");
        taskGroup.setType(-1);
        classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_GROUP);
        classTaskItem.setTaskGroup(taskGroup);
        if (!listM51059u.isEmpty()) {
            listM51059u.add(0, classTaskItem);
        }
        ClassTaskItem classTaskItem2 = new ClassTaskItem();
        TaskGroup taskGroup2 = new TaskGroup();
        taskGroup2.setId(30578L);
        classTaskItem2.setItemType(ClassTaskItem.ITEM_TYPE_GROUP);
        taskGroup2.setName("进行中");
        taskGroup2.setType(-1);
        classTaskItem2.setTaskGroup(taskGroup2);
        if (!listM51059u2.isEmpty()) {
            listM51059u2.add(0, classTaskItem2);
        }
        ClassTaskItem classTaskItem3 = new ClassTaskItem();
        classTaskItem3.setItemType(ClassTaskItem.ITEM_TYPE_GROUP);
        TaskGroup taskGroup3 = new TaskGroup();
        taskGroup3.setId(30579L);
        taskGroup3.setName("已结束");
        taskGroup3.setType(-1);
        classTaskItem3.setTaskGroup(taskGroup3);
        if (!listM51059u3.isEmpty()) {
            listM51059u3.add(0, classTaskItem3);
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(listM51059u);
        arrayList4.addAll(listM51059u2);
        arrayList4.addAll(listM51059u3);
        return arrayList4;
    }

    /* renamed from: w */
    public MediatorLiveData<ZhiBoStatus> m51061w() {
        return this.f45564d;
    }

    /* renamed from: x */
    public void m51062x(String lessonConfigUuid, String lessonId, String curriculumId) {
        LiveData<C32518b<TMsg<Curriculum>>> liveDataM47538p = this.f45561a.m47538p(AccountManager.m97946E().m97969F().getPuid(), lessonConfigUuid, lessonId, curriculumId);
        this.f45563c.addSource(liveDataM47538p, new C13271a(liveDataM47538p));
    }

    /* renamed from: y */
    public void m51063y(String lessonConfigUuid, String lessonId, String curriculumId) {
        LiveData<C32518b<DataModel<ZhiBoStatus>>> liveDataM47539q = this.f45561a.m47539q(lessonConfigUuid, lessonId, curriculumId);
        this.f45564d.addSource(liveDataM47539q, new C13272b(liveDataM47539q));
    }

    /* renamed from: z */
    public void m51064z(CourseAuthority courseAuthority) {
        this.f45562b = courseAuthority;
    }

    public ClassTaskViewModel(@NonNull Application application) {
        super(application);
        this.f45563c = new MediatorLiveData<>();
        this.f45564d = new MediatorLiveData<>();
        this.f45561a = new C12310d(application.getApplicationContext());
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m51042c(String currentCourseId, String clazzId, Course course, List<Knowledge> chapterList) {
        return this.f45561a.m47524b(currentCourseId, clazzId, m51039f(course, chapterList));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
