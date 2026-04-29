package com.chaoxing.mobile.fanya.viewmodel;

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
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37768e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseChapterSelectViewModel extends AndroidViewModel {

    /* renamed from: a */
    public CourseChapterSelectorActivity.Params f45569a;

    /* renamed from: b */
    public List<Knowledge> f45570b;

    /* renamed from: c */
    public ArrayList<Knowledge> f45571c;

    /* renamed from: d */
    public MediatorLiveData<List<Knowledge>> f45572d;

    /* renamed from: e */
    public MediatorLiveData<Boolean> f45573e;

    /* renamed from: f */
    public MediatorLiveData<Boolean> f45574f;

    /* renamed from: g */
    public MediatorLiveData<Boolean> f45575g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.viewmodel.CourseChapterSelectViewModel$a */
    public class C13273a implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f45576a;

        public C13273a(final LifecycleOwner val$owner) {
            this.f45576a = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChapterSelectViewModel.this.m51085r(this.f45576a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.viewmodel.CourseChapterSelectViewModel$b */
    public class C13274b implements Observer<C32518b<Course>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f45578a;

        public C13274b(final LiveData val$liveData) {
            this.f45578a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Course> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChapterSelectViewModel.this.f45573e.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                MediatorLiveData mediatorLiveData = CourseChapterSelectViewModel.this.f45573e;
                Boolean bool = Boolean.FALSE;
                mediatorLiveData.postValue(bool);
                CourseChapterSelectViewModel.this.f45574f.postValue(bool);
                CourseChapterSelectViewModel.this.f45572d.removeSource(this.f45578a);
                Course course = apiResponse.f125855c;
                if (course != null) {
                    Course course2 = course;
                    course2.fid = CourseChapterSelectViewModel.this.f45569a.getCourse().fid;
                    course2.isMirror = CourseChapterSelectViewModel.this.f45569a.getCourse().isMirror;
                    CourseChapterSelectViewModel.this.f45569a.setCourse(course2);
                    CourseChapterSelectViewModel.this.f45570b.clear();
                    CourseChapterSelectViewModel.this.f45570b.addAll(CourseChapterSelectViewModel.this.f45569a.getCourse().chapterList);
                    CourseChapterSelectViewModel.this.f45572d.postValue(CourseChapterSelectViewModel.this.f45570b);
                    return;
                }
                CourseChapterSelectViewModel.this.f45574f.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132373d()) {
                CourseChapterSelectViewModel.this.f45573e.postValue(Boolean.FALSE);
                CourseChapterSelectViewModel.this.f45574f.postValue(Boolean.TRUE);
            }
        }
    }

    /* renamed from: s */
    public void m51086s(boolean selected, Knowledge chapter) {
        if (selected) {
            this.f45571c.add(chapter);
            if (chapter.layer == 1 && !this.f45571c.isEmpty()) {
                m51072g(chapter);
            }
        } else {
            if (chapter.layer == 1) {
                m51073t(chapter);
            }
            this.f45571c.remove(chapter);
        }
        this.f45575g.postValue(Boolean.TRUE);
    }

    /* renamed from: g */
    private void m51072g(Knowledge chapter) {
        Iterator<Knowledge> it = chapter.childList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            this.f45571c.remove(next);
            this.f45571c.add(next);
            if (!next.childList.isEmpty()) {
                m51072g(next);
            }
        }
    }

    /* renamed from: t */
    private void m51073t(Knowledge chapter) {
        Iterator<Knowledge> it = chapter.childList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            this.f45571c.remove(next);
            if (!next.childList.isEmpty()) {
                m51073t(next);
            }
        }
    }

    /* renamed from: a */
    public void m51074a() {
        this.f45571c.clear();
        this.f45571c.addAll(m51077j());
    }

    /* renamed from: h */
    public void m51075h() {
        this.f45571c.clear();
    }

    /* renamed from: i */
    public boolean m51076i(Knowledge chapter) {
        return this.f45571c.contains(chapter);
    }

    /* renamed from: j */
    public final ArrayList<Knowledge> m51077j() {
        ArrayList<Knowledge> arrayList = new ArrayList<>();
        arrayList.addAll(this.f45570b);
        return arrayList;
    }

    /* renamed from: k */
    public MediatorLiveData<List<Knowledge>> m51078k() {
        return this.f45572d;
    }

    /* renamed from: l */
    public MediatorLiveData<Boolean> m51079l() {
        return this.f45573e;
    }

    /* renamed from: m */
    public CourseChapterSelectorActivity.Params m51080m() {
        return this.f45569a;
    }

    /* renamed from: n */
    public MediatorLiveData<Boolean> m51081n() {
        return this.f45575g;
    }

    /* renamed from: o */
    public MediatorLiveData<Boolean> m51082o() {
        return this.f45574f;
    }

    /* renamed from: p */
    public ArrayList<Knowledge> m51083p() {
        return this.f45571c;
    }

    /* renamed from: r */
    public void m51085r(LifecycleOwner owner) {
        CourseChapterSelectorActivity.Params params = this.f45569a;
        if (params == null || params.getCourse() == null) {
            return;
        }
        LiveData<C32518b<Course>> liveDataM44595g = C11590m0.m44589i().m44595g(this.f45569a.getCourse().f23564id, C37768e.m155323q(getApplication()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f45569a.getCourse().f23564id), owner, false, new C13273a(owner));
        this.f45572d.addSource(liveDataM44595g, new C13274b(liveDataM44595g));
    }

    /* renamed from: u */
    public void m51087u(CourseChapterSelectorActivity.Params params) {
        this.f45569a = params;
    }

    public CourseChapterSelectViewModel(@NonNull Application application) {
        super(application);
        this.f45570b = new ArrayList();
        this.f45571c = new ArrayList<>();
        this.f45572d = new MediatorLiveData<>();
        this.f45573e = new MediatorLiveData<>();
        this.f45574f = new MediatorLiveData<>();
        this.f45575g = new MediatorLiveData<>();
    }

    /* renamed from: q */
    public boolean m51084q() {
        if (m51077j().size() <= 0 || this.f45571c.size() != m51077j().size()) {
            return false;
        }
        return true;
    }
}
