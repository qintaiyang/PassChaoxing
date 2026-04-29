package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.course.persistence.C11590m0;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import de.C32518b;
import java.util.HashMap;
import okhttp3.MultipartBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseChapterListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<CourseAuthority> f41067a;

    /* renamed from: b */
    public MediatorLiveData<Result> f41068b;

    /* renamed from: c */
    public MediatorLiveData<Result> f41069c;

    /* renamed from: d */
    public MediatorLiveData<Result> f41070d;

    /* renamed from: e */
    public MediatorLiveData<Course> f41071e;

    /* renamed from: f */
    public MediatorLiveData<Knowledge> f41072f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$a */
    public class C11950a implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f41073a;

        /* renamed from: b */
        public final /* synthetic */ String f41074b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f41075c;

        public C11950a(final String val$courseId, final String val$chapterId, final LifecycleOwner val$owner) {
            this.f41073a = val$courseId;
            this.f41074b = val$chapterId;
            this.f41075c = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChapterListViewModel.this.m45947j(this.f41073a, this.f41074b, this.f41075c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$b */
    public class C11951b implements Observer<C32518b<Knowledge>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41077a;

        public C11951b(final LiveData val$liveData) {
            this.f41077a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Knowledge> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseChapterListViewModel.this.f41072f.removeSource(this.f41077a);
                    CourseChapterListViewModel.this.f41072f.postValue(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    CourseChapterListViewModel.this.f41072f.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$c */
    public class C11952c implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f41079a;

        /* renamed from: b */
        public final /* synthetic */ Course f41080b;

        public C11952c(final LifecycleOwner val$owner, final Course val$course) {
            this.f41079a = val$owner;
            this.f41080b = val$course;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChapterListViewModel.this.m45951n(this.f41079a, this.f41080b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$d */
    public class C11953d implements Observer<CourseAuthority> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41082a;

        public C11953d(final LiveData val$liveData) {
            this.f41082a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            CourseChapterListViewModel.this.f41067a.removeSource(this.f41082a);
            CourseChapterListViewModel.this.f41067a.postValue(courseAuthority);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$e */
    public class C11954e implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ HashMap f41084a;

        /* renamed from: b */
        public final /* synthetic */ String f41085b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f41086c;

        public C11954e(final HashMap val$map, final String val$apiUrl, final LifecycleOwner val$owner) {
            this.f41084a = val$map;
            this.f41085b = val$apiUrl;
            this.f41086c = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChapterListViewModel.this.m45955r(this.f41084a, this.f41085b, this.f41086c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$f */
    public class C11955f implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41088a;

        public C11955f(final LiveData val$liveData) {
            this.f41088a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseChapterListViewModel.this.f41068b.removeSource(this.f41088a);
                    CourseChapterListViewModel.this.f41068b.postValue(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    CourseChapterListViewModel.this.f41068b.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$g */
    public class C11956g implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f41090a;

        /* renamed from: b */
        public final /* synthetic */ String f41091b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f41092c;

        public C11956g(final String val$courseId, final String val$chapterId, final LifecycleOwner val$owner) {
            this.f41090a = val$courseId;
            this.f41091b = val$chapterId;
            this.f41092c = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChapterListViewModel.this.m45945h(this.f41090a, this.f41091b, this.f41092c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$h */
    public class C11957h implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41094a;

        public C11957h(final LiveData val$liveData) {
            this.f41094a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseChapterListViewModel.this.f41069c.removeSource(this.f41094a);
                    CourseChapterListViewModel.this.f41069c.postValue(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    CourseChapterListViewModel.this.f41069c.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$i */
    public class C11958i implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f41096a;

        /* renamed from: b */
        public final /* synthetic */ String f41097b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f41098c;

        /* renamed from: d */
        public final /* synthetic */ boolean f41099d;

        public C11958i(final String val$courseId, final String val$personId, final LifecycleOwner val$owner, final boolean val$verify) {
            this.f41096a = val$courseId;
            this.f41097b = val$personId;
            this.f41098c = val$owner;
            this.f41099d = val$verify;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChapterListViewModel.this.m45949l(this.f41096a, this.f41097b, this.f41098c, this.f41099d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$j */
    public class C11959j implements Observer<C32518b<Course>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41101a;

        public C11959j(final LiveData val$liveData) {
            this.f41101a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Course> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseChapterListViewModel.this.f41071e.removeSource(this.f41101a);
                    if (apiResponse.f125855c != null) {
                        CourseChapterListViewModel.this.f41071e.postValue(apiResponse.f125855c);
                        return;
                    } else {
                        CourseChapterListViewModel.this.f41071e.postValue(null);
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    CourseChapterListViewModel.this.f41071e.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.CourseChapterListViewModel$k */
    public class C11960k implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41103a;

        public C11960k(final LiveData val$liveData) {
            this.f41103a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseChapterListViewModel.this.f41070d.removeSource(this.f41103a);
                    CourseChapterListViewModel.this.f41070d.postValue(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    CourseChapterListViewModel.this.f41070d.postValue(null);
                }
            }
        }
    }

    /* renamed from: i */
    public MediatorLiveData<CourseAuthority> m45946i() {
        return this.f41067a;
    }

    /* renamed from: j */
    public void m45947j(String courseId, String chapterId, LifecycleOwner owner) {
        LiveData<C32518b<Knowledge>> liveDataM44593e = new C11590m0().m44593e(courseId, chapterId, owner, new C11950a(courseId, chapterId, owner));
        this.f41072f.addSource(liveDataM44593e, new C11951b(liveDataM44593e));
    }

    /* renamed from: k */
    public MediatorLiveData<Knowledge> m45948k() {
        return this.f41072f;
    }

    /* renamed from: l */
    public void m45949l(String courseId, String personId, LifecycleOwner owner, boolean verify) {
        LiveData<C32518b<Course>> liveDataM44595g = new C11590m0().m44595g(courseId, personId, owner, verify, new C11958i(courseId, personId, owner, verify));
        this.f41071e.addSource(liveDataM44595g, new C11959j(liveDataM44595g));
    }

    /* renamed from: m */
    public MediatorLiveData<Course> m45950m() {
        return this.f41071e;
    }

    /* renamed from: o */
    public MediatorLiveData<Result> m45952o() {
        return this.f41069c;
    }

    /* renamed from: p */
    public MediatorLiveData<Result> m45953p() {
        return this.f41068b;
    }

    /* renamed from: q */
    public MediatorLiveData<Result> m45954q() {
        return this.f41070d;
    }

    public CourseChapterListViewModel(@NonNull Application application) {
        super(application);
        this.f41067a = new MediatorLiveData<>();
        this.f41068b = new MediatorLiveData<>();
        this.f41069c = new MediatorLiveData<>();
        this.f41070d = new MediatorLiveData<>();
        this.f41071e = new MediatorLiveData<>();
        this.f41072f = new MediatorLiveData<>();
    }

    /* renamed from: h */
    public void m45945h(String courseId, String chapterId, LifecycleOwner owner) {
        LiveData<C32518b<Result>> liveDataM44592d = C11590m0.m44589i().m44592d(courseId, chapterId, owner, new C11956g(courseId, chapterId, owner));
        this.f41069c.addSource(liveDataM44592d, new C11957h(liveDataM44592d));
    }

    /* renamed from: n */
    public void m45951n(LifecycleOwner owner, Course course) {
        LiveData<CourseAuthority> liveDataM47602v = C12315i.m47565A().m47602v(course.f23564id, owner, new C11952c(owner, course));
        this.f41067a.addSource(liveDataM47602v, new C11953d(liveDataM47602v));
    }

    /* renamed from: r */
    public void m45955r(HashMap map, String apiUrl, LifecycleOwner owner) {
        LiveData<C32518b<Result>> liveDataM44599l = C11590m0.m44589i().m44599l(apiUrl, map, owner, new C11954e(map, apiUrl, owner));
        this.f41068b.addSource(liveDataM44599l, new C11955f(liveDataM44599l));
    }

    /* renamed from: s */
    public void m45956s(final MultipartBody body, final LifecycleOwner owner) {
        LiveData<C32518b<Result>> liveDataM44601n = C11590m0.m44589i().m44601n(body, owner, new InterfaceC22118e() { // from class: qg.a
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f142822a.m45956s(body, owner);
            }
        });
        this.f41070d.addSource(liveDataM44601n, new C11960k(liveDataM44601n));
    }
}
