package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.AIAssistantImage;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.bean.ResponseStatus;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.course.bean.TimeTipGreeting;
import com.chaoxing.mobile.course.bean.ZhiBoStatus;
import com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass;
import com.chaoxing.mobile.course.curriculum.bean.TecentMeeting;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.courseschedule.InterfaceC12011b;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12310d;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import ie.C33964j;
import ie.C33967m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ml.C37768e;
import p678j9.C35109t;
import p963tb.C40268c;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentCourseViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C12310d f41197a;

    /* renamed from: b */
    public C37768e f41198b;

    /* renamed from: c */
    public String f41199c;

    /* renamed from: d */
    public Clazz f41200d;

    /* renamed from: e */
    public Course f41201e;

    /* renamed from: f */
    public MediatorLiveData<Curriculum> f41202f;

    /* renamed from: g */
    public MediatorLiveData<ZhiBoStatus> f41203g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$a */
    public class C11981a implements Observer<C32518b<DataModel<ZhiBoStatus>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41204a;

        public C11981a(final LiveData val$liveData) {
            this.f41204a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<ZhiBoStatus>> apiResponse) {
            ZhiBoStatus data;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    StudentCourseViewModel.this.f41203g.removeSource(this.f41204a);
                    DataModel<ZhiBoStatus> dataModel = apiResponse.f125855c;
                    if (dataModel != null && (data = dataModel.getData()) != null) {
                        StudentCourseViewModel.this.f41203g.postValue(data);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$b */
    public class C11982b implements InterfaceC39210l<C32518b<Result>, C32518b<Boolean>> {
        public C11982b() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Boolean> invoke(C32518b<Result> response) {
            if (response.m132375f()) {
                return C32518b.m132370i(null);
            }
            if (response.m132376g()) {
                Result result = response.f125855c;
                if (result != null) {
                    if (result.getStatus() == 1) {
                        if (!C40268c.f146638e) {
                            C40268c.f146638e = true;
                            C33967m.m137218y(C8104e.m30969l().m30979m(), "course", "last_update_cookie", System.currentTimeMillis());
                        }
                        return C32518b.m132372k(Boolean.TRUE);
                    }
                    C6518a.m23606k(StudentCourseViewModel.this.getApplication(), response.f125855c.getMessage()).m23623s();
                } else {
                    C6518a.m23606k(StudentCourseViewModel.this.getApplication(), "连接服务器失败，请稍后重试!").m23623s();
                }
                return C32518b.m132372k(Boolean.FALSE);
            }
            C6518a.m23606k(StudentCourseViewModel.this.getApplication(), "连接服务器失败，请稍后重试!").m23623s();
            return C32518b.m132367b(response.f125856d, Boolean.FALSE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$c */
    public class C11983c implements Observer<C32518b<Course>> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f41207a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f41208b;

        public C11983c(final Clazz val$clazz, final MediatorLiveData val$clazzLiveData) {
            this.f41207a = val$clazz;
            this.f41208b = val$clazzLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Course> response) {
            if (response.m132375f()) {
                return;
            }
            Course course = response.f125855c;
            if (course != null) {
                Course course2 = course;
                Clazz clazz = this.f41207a;
                course2.isMirror = clazz.course.isMirror;
                course2.canStudy = false;
                clazz.course = course2;
                course2.justSeeStatus();
                this.f41208b.setValue(this.f41207a);
                return;
            }
            this.f41208b.setValue(null);
            C6518a.m23606k(StudentCourseViewModel.this.getApplication(), "连接服务器失败，请稍后重试!").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$d */
    public class C11984d implements Observer<C32518b<Result<CourseAuthority>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f41210a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f41211b;

        public C11984d(final MediatorLiveData val$courseAuthorityLiveData, final LiveData val$liveData) {
            this.f41210a = val$courseAuthorityLiveData;
            this.f41211b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<CourseAuthority>> response) {
            if (response.m132375f()) {
                return;
            }
            this.f41210a.removeSource(this.f41211b);
            CourseAuthority courseAuthority = new CourseAuthority();
            Result<CourseAuthority> result = response.f125855c;
            if (result != null) {
                Result<CourseAuthority> result2 = result;
                if (result2.getStatus() == 0) {
                    courseAuthority.setPhoneCourseData(1);
                    courseAuthority.setPhoneChapter(1);
                    courseAuthority.setPhoneExam(1);
                    courseAuthority.setPhoneDiscuss(1);
                    courseAuthority.setPhoneLearningRecord(1);
                    courseAuthority.setPhoneMore(1);
                    courseAuthority.setPhoneTask(1);
                    courseAuthority.setPhoneWork(1);
                    courseAuthority.setPhoneWrongQuestion(1);
                    this.f41210a.postValue(courseAuthority);
                    return;
                }
                this.f41210a.postValue(result2.getData());
                return;
            }
            courseAuthority.setPhoneCourseData(1);
            courseAuthority.setPhoneChapter(1);
            courseAuthority.setPhoneExam(1);
            courseAuthority.setPhoneDiscuss(1);
            courseAuthority.setPhoneLearningRecord(1);
            courseAuthority.setPhoneMore(1);
            courseAuthority.setPhoneTask(1);
            courseAuthority.setPhoneWork(1);
            courseAuthority.setPhoneWrongQuestion(1);
            this.f41210a.postValue(courseAuthority);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$e */
    public class C11985e implements Observer<C32518b<Clazz>> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f41213a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f41214b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f41215c;

        /* renamed from: d */
        public final /* synthetic */ String f41216d;

        public C11985e(final Clazz val$clazz, final MediatorLiveData val$clazzLiveData, final LifecycleOwner val$owner, final String val$personId) {
            this.f41213a = val$clazz;
            this.f41214b = val$clazzLiveData;
            this.f41215c = val$owner;
            this.f41216d = val$personId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Clazz> response) {
            ArrayList<Knowledge> arrayList;
            Course course;
            if (response.m132375f()) {
                return;
            }
            Clazz clazz = response.f125855c;
            if (clazz != null) {
                Clazz clazz2 = clazz;
                Course course2 = clazz2.course;
                if (course2 != null && (course = this.f41213a.course) != null) {
                    course2.isMirror = course.isMirror;
                    course2.canStudy = true;
                }
                if (!clazz2.isstart) {
                    if (course2 != null) {
                        course2.closeStatus();
                    }
                    this.f41214b.setValue(clazz2);
                    return;
                } else {
                    if (course2 != null && (arrayList = course2.chapterList) != null && !arrayList.isEmpty()) {
                        Knowledge knowledge = clazz2.course.chapterList.get(0);
                        if (knowledge != null && knowledge.newchapterrule == 0) {
                            StudentCourseViewModel.this.m46117s(this.f41214b, clazz2, this.f41215c, this.f41216d);
                            return;
                        } else {
                            clazz2.course.calShowStatusNew(clazz2);
                            this.f41214b.setValue(clazz2);
                            return;
                        }
                    }
                    this.f41214b.setValue(clazz2);
                    return;
                }
            }
            this.f41214b.setValue(null);
            C6518a.m23606k(StudentCourseViewModel.this.getApplication(), "连接服务器失败，请稍后重试!").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$f */
    public class C11986f implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f41218a;

        /* renamed from: b */
        public final /* synthetic */ Clazz f41219b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f41220c;

        /* renamed from: d */
        public final /* synthetic */ String f41221d;

        public C11986f(final MediatorLiveData val$clazzLiveData, final Clazz val$clazz, final LifecycleOwner val$owner, final String val$personId) {
            this.f41218a = val$clazzLiveData;
            this.f41219b = val$clazz;
            this.f41220c = val$owner;
            this.f41221d = val$personId;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCourseViewModel.this.m46117s(this.f41218a, this.f41219b, this.f41220c, this.f41221d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$g */
    public class C11987g implements Observer<C32518b<List<Knowledge>>> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f41223a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f41224b;

        public C11987g(final Clazz val$clazz, final MediatorLiveData val$clazzLiveData) {
            this.f41223a = val$clazz;
            this.f41224b = val$clazzLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<Knowledge>> response) {
            if (response.m132375f()) {
                return;
            }
            List<Knowledge> list = response.f125855c;
            if (list == null) {
                this.f41223a.course.justSeeStatus();
            } else {
                Clazz clazz = this.f41223a;
                Course course = clazz.course;
                course.chapterList = (ArrayList) list;
                course.calShowStatus(clazz);
            }
            this.f41224b.setValue(this.f41223a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$h */
    public class C11988h implements InterfaceC39534f<String> {
        public C11988h() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$i */
    public class C11989i implements InterfaceC39534f<String> {
        public C11989i() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel$j */
    public class C11990j implements Observer<C32518b<TMsg<Curriculum>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41228a;

        public C11990j(final LiveData val$curriculumSource) {
            this.f41228a = val$curriculumSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<Curriculum>> apiResponse) {
            TMsg<Curriculum> tMsg;
            Curriculum msg;
            if (!apiResponse.m132375f()) {
                StudentCourseViewModel.this.f41202f.removeSource(this.f41228a);
            }
            if (apiResponse.m132376g() && (tMsg = apiResponse.f125855c) != null && tMsg.getResult() == 1 && (msg = tMsg.getMsg()) != null) {
                StudentCourseViewModel.this.f41202f.postValue(msg);
            }
        }
    }

    /* renamed from: n */
    public LiveData<C32518b<ResponseStatus<AIAssistantImage>>> m46112n(String belongschoolid, String courseId) {
        return this.f41197a.m47532j(belongschoolid, courseId, C33964j.m137169c(String.format("%s-%s-%s", belongschoolid, courseId, "door_chat_enc_key")));
    }

    /* renamed from: q */
    public LiveData<C32518b<ResponseStatus<AIAssistantImage>>> m46115q(String belongschoolid, String mirrorCourseId) {
        return this.f41197a.m47534l(belongschoolid, mirrorCourseId, C33964j.m137169c(String.format("%s-%s-%s", belongschoolid, mirrorCourseId, "door_chat_enc_key")));
    }

    /* renamed from: w */
    public LiveData<Clazz> m46121w(int whetherStudentInClazz, Clazz clazz, LifecycleOwner owner, InterfaceC22118e callback) {
        if (whetherStudentInClazz == 2 || whetherStudentInClazz == 0) {
            return m46113o(this.f41199c, clazz, owner, callback);
        }
        if (whetherStudentInClazz == 3) {
            C6518a.m23606k(getApplication(), "连接服务器失败，请稍后重试!").m23623s();
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.setValue(null);
            return mediatorLiveData;
        }
        if (clazz == null) {
            MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
            mediatorLiveData2.setValue(null);
            return mediatorLiveData2;
        }
        if (whetherStudentInClazz == 1) {
            clazz.hasSign = false;
        } else {
            clazz.hasSign = true;
        }
        return m46114p(clazz, this.f41199c, owner, callback);
    }

    /* renamed from: A */
    public void m46098A(Clazz clazz) {
        this.f41200d = clazz;
        Course course = clazz.course;
        String str = course == null ? "" : course.f23564id;
        String str2 = clazz.f23564id;
        if (!C33960f.m137127c(str2)) {
            this.f41199c = this.f41198b.m155332o(AccountManager.m97946E().m97969F().getUid(), str2);
        } else if (C33960f.m137127c(str)) {
            this.f41199c = "";
        } else {
            this.f41199c = this.f41198b.m155333p(AccountManager.m97946E().m97969F().getUid(), str);
        }
    }

    /* renamed from: B */
    public void m46099B(Course course) {
        this.f41201e = course;
    }

    /* renamed from: C */
    public void m46100C(LifecycleOwner owner, Clazz clazz, String personId) {
        try {
            if (clazz.course == null) {
                return;
            }
            C11582i0.m44510l().m44530v(clazz.course.f23564id, clazz.f23564id, null, personId, new C11988h(), owner);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: D */
    public LiveData<C32518b<DataModel>> m46101D(HashMap<String, String> map) {
        return this.f41197a.m47540r(map);
    }

    /* renamed from: d */
    public LiveData<C32518b<String>> m46102d(String lessonId, String lessonConfigUuid, String courseNoteCid, String curriculumId) {
        return this.f41197a.m47525c(AccountManager.m97946E().m97969F().getPuid(), lessonId, lessonConfigUuid, courseNoteCid, curriculumId);
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<String>>> m46103e(String puid, String fid) {
        return ((InterfaceC12011b) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC12011b.class)).m46284h(puid, fid);
    }

    /* renamed from: h */
    public LiveData<C32518b<DataModel<ChaoXingClass>>> m46106h(String courseId, String classId, String className, String puid) {
        return this.f41197a.m47527e(courseId, classId, className, puid);
    }

    /* renamed from: i */
    public LiveData<C32518b<DataModel<TecentMeeting>>> m46107i(String className, String puid) {
        return this.f41197a.m47528f(className, puid);
    }

    /* renamed from: k */
    public Clazz m46109k() {
        return this.f41200d;
    }

    /* renamed from: l */
    public Course m46110l() {
        return this.f41201e;
    }

    /* renamed from: m */
    public LiveData<Curriculum> m46111m() {
        return this.f41202f;
    }

    /* renamed from: o */
    public final LiveData<Clazz> m46113o(String personid, Clazz clazz, LifecycleOwner owner, InterfaceC22118e callback) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C11582i0.m44510l().m44518i(personid, clazz.course.f23564id, owner, callback), new C11983c(clazz, mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: p */
    public final LiveData<Clazz> m46114p(Clazz clazz, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C11582i0.m44510l().m44519j(clazz.f23564id, personId, owner, callback), new C11985e(clazz, mediatorLiveData, owner, personId));
        return mediatorLiveData;
    }

    /* renamed from: r */
    public LiveData<C32518b<ResponseStatus<TimeTipGreeting>>> m46116r() {
        return this.f41197a.m47535m();
    }

    /* renamed from: s */
    public final void m46117s(MediatorLiveData<Clazz> clazzLiveData, Clazz clazz, LifecycleOwner owner, String personId) {
        if (clazz.course == null) {
            clazzLiveData.postValue(clazz);
            return;
        }
        C11582i0 c11582i0M44510l = C11582i0.m44510l();
        Course course = clazz.course;
        clazzLiveData.addSource(c11582i0M44510l.m44521m(course.f23564id, clazz.f23564id, personId, course.chapterList, owner, new C11986f(clazzLiveData, clazz, owner, personId)), new C11987g(clazz, clazzLiveData));
    }

    /* renamed from: t */
    public LiveData<C32518b<ResponseStatus<TimeTipGreeting>>> m46118t() {
        return this.f41197a.m47537o();
    }

    /* renamed from: u */
    public MediatorLiveData<ZhiBoStatus> m46119u() {
        return this.f41203g;
    }

    /* renamed from: v */
    public LiveData<CourseAuthority> m46120v(String courseId, String clazzId, LifecycleOwner owner, InterfaceC22118e callback) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<Result<CourseAuthority>>> liveDataM44517h = C11582i0.m44510l().m44517h(this.f41199c, courseId, clazzId, owner, callback);
        mediatorLiveData.addSource(liveDataM44517h, new C11984d(mediatorLiveData, liveDataM44517h));
        return mediatorLiveData;
    }

    /* renamed from: x */
    public void m46122x(String lessonConfigUuid, String lessonId, String curriculumId) {
        LiveData<C32518b<TMsg<Curriculum>>> liveDataM47538p = this.f41197a.m47538p(AccountManager.m97946E().m97969F().getPuid(), lessonConfigUuid, lessonId, curriculumId);
        this.f41202f.addSource(liveDataM47538p, new C11990j(liveDataM47538p));
    }

    /* renamed from: z */
    public void m46124z(String lessonConfigUuid, String lessonId, String curriculumId) {
        LiveData<C32518b<DataModel<ZhiBoStatus>>> liveDataM47539q = this.f41197a.m47539q(lessonConfigUuid, lessonId, curriculumId);
        this.f41203g.addSource(liveDataM47539q, new C11981a(liveDataM47539q));
    }

    public StudentCourseViewModel(@NonNull Application application) {
        super(application);
        this.f41202f = new MediatorLiveData<>();
        this.f41203g = new MediatorLiveData<>();
        this.f41197a = new C12310d(application.getApplicationContext());
        this.f41198b = C37768e.m155323q(application);
    }

    /* renamed from: f */
    public LiveData<C32518b<Boolean>> m46104f(int isMirror, String fid) {
        return Transformations.map(C11582i0.m44510l().m44511b(isMirror, fid), new C11982b());
    }

    /* renamed from: g */
    public LiveData<C32518b<StudentInClazzResult>> m46105g(String courseId, String clazzId, LifecycleOwner owner, InterfaceC22118e callback) {
        return C11582i0.m44510l().m44512c(courseId, clazzId, this.f41199c, owner, callback);
    }

    /* renamed from: j */
    public LiveData<C35109t<CourseBaseResponse<CozeAuth>>> m46108j(String courseId, String clazzId, boolean isStudent, LifecycleOwner lifecycleOwner, InterfaceC22118e callback) {
        return C11582i0.m44510l().m44514e(courseId, clazzId, "s", isStudent, lifecycleOwner, callback);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: y */
    public void m46123y(Clazz clazz) {
        C11582i0 c11582i0M44510l = C11582i0.m44510l();
        Course course = clazz.course;
        c11582i0M44510l.m44527s(course.f23564id, clazz.f23564id, course.fid, course.isMirror, new C11989i());
    }
}
