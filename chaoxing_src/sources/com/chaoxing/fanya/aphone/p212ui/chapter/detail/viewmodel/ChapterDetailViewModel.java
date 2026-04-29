package com.chaoxing.fanya.aphone.p212ui.chapter.detail.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.android.common.utils.DateUtils;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Clazz2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.KnowledgeCard;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.persistence.C6958b;
import com.chaoxing.fanya.common.model.KnowledgeShowStatus;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import de.C32518b;
import java.util.List;
import java.util.Objects;
import p879qb.C39267b;
import p879qb.C39272g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterDetailViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<StudentInClazzResult> f22110a;

    /* renamed from: b */
    public MediatorLiveData<Course2> f22111b;

    /* renamed from: c */
    public MediatorLiveData<Knowledge2> f22112c;

    /* renamed from: d */
    public MediatorLiveData<Boolean> f22113d;

    /* renamed from: e */
    public MediatorLiveData<Boolean> f22114e;

    /* renamed from: f */
    public MediatorLiveData<SimpleData> f22115f;

    /* renamed from: g */
    public MediatorLiveData<Boolean> f22116g;

    /* renamed from: h */
    public MutableLiveData<Boolean> f22117h;

    /* renamed from: i */
    public MutableLiveData<Integer> f22118i;

    /* renamed from: j */
    public MutableLiveData<String> f22119j;

    /* renamed from: k */
    public C6958b f22120k;

    /* renamed from: l */
    public C39267b f22121l;

    /* renamed from: m */
    public C39272g f22122m;

    /* renamed from: n */
    public boolean f22123n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$a */
    public class C6997a implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f22124a;

        public C6997a(final LifecycleOwner val$owner) {
            this.f22124a = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailViewModel.this.m25981R(this.f22124a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$b */
    public class C6998b implements Observer<C32518b<Boolean>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22126a;

        public C6998b(final LiveData val$liveData) {
            this.f22126a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Boolean> response) {
            if (!response.m132375f()) {
                ChapterDetailViewModel.this.f22113d.removeSource(this.f22126a);
                ChapterDetailViewModel.this.f22113d.setValue(response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$c */
    public class C6999c implements Observer<C32518b<SimpleData>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22128a;

        public C6999c(final LiveData val$liveData) {
            this.f22128a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SimpleData> response) {
            if (response.m132375f()) {
                return;
            }
            ChapterDetailViewModel.this.f22115f.removeSource(this.f22128a);
            ChapterDetailViewModel.this.m25977N(1);
            ChapterDetailViewModel.this.f22115f.setValue(response.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$d */
    public class C7000d implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f22130a;

        public C7000d(final LifecycleOwner val$owner) {
            this.f22130a = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailViewModel.this.m25984q(this.f22130a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$e */
    public class C7001e implements Observer<C32518b<Boolean>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22132a;

        public C7001e(final LiveData val$liveData) {
            this.f22132a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Boolean> response) {
            if (!response.m132375f()) {
                ChapterDetailViewModel.this.f22114e.removeSource(this.f22132a);
                ChapterDetailViewModel.this.f22114e.setValue(response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$f */
    public class C7002f implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f22134a;

        public C7002f(final LifecycleOwner val$owner) {
            this.f22134a = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailViewModel.this.m25985r(this.f22134a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$g */
    public class C7003g implements Observer<C32518b<StudentInClazzResult>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22136a;

        public C7003g(final LiveData val$liveData) {
            this.f22136a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<StudentInClazzResult> response) {
            if (response.m132375f()) {
                return;
            }
            ChapterDetailViewModel.this.f22110a.removeSource(this.f22136a);
            ChapterDetailViewModel.this.f22110a.setValue(response.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$h */
    public class C7004h implements Observer<C32518b<Course2>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22138a;

        /* renamed from: b */
        public final /* synthetic */ boolean f22139b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f22140c;

        public C7004h(final LiveData val$liveData, final boolean val$isStudent, final LifecycleOwner val$owner) {
            this.f22138a = val$liveData;
            this.f22139b = val$isStudent;
            this.f22140c = val$owner;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Course2> response) {
            if (!response.m132375f() && response.f125855c != null) {
                ChapterDetailViewModel.this.f22111b.removeSource(this.f22138a);
                Course2 course2 = response.f125855c;
                int i11 = course2.role;
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    ChapterDetailViewModel.this.f22121l.m159772F("teacher");
                    if (!StringUtils.isEmpty(course2.personid) && !Objects.equals(ChapterDetailViewModel.this.f22121l.m159804w(), course2.personid)) {
                        ChapterDetailViewModel.this.f22121l.m159780N(course2.personid);
                    }
                }
                Clazz2 clazz2 = course2.clazz;
                if (clazz2 != null && (clazz2.state == 1 || clazz2.isfiled == 1)) {
                    ChapterDetailViewModel.this.f22121l.m159772F(ChapterDetailActivity.f21982S);
                }
                ChapterDetailViewModel.this.f22121l.m159773G(course2);
                ChapterDetailViewModel.this.m25982S(course2, this.f22139b, this.f22140c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$i */
    public class C7005i implements Observer<CourseAuthority> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22142a;

        public C7005i(final LiveData val$liveData) {
            this.f22142a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            ChapterDetailViewModel.this.f22116g.removeSource(this.f22142a);
            ChapterDetailViewModel.this.f22121l.m159776J(courseAuthority.getEditchapter() != 1 ? 0 : 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$j */
    public class C7006j implements Observer<C32518b<Result<CourseAuthority>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22144a;

        public C7006j(final LiveData val$liveData) {
            this.f22144a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<CourseAuthority>> response) {
            if (response.m132375f()) {
                return;
            }
            ChapterDetailViewModel.this.f22116g.removeSource(this.f22144a);
            Result<CourseAuthority> result = response.f125855c;
            if (result != null) {
                Result<CourseAuthority> result2 = result;
                if (result2.getStatus() == 0) {
                    ChapterDetailViewModel.this.f22121l.m159775I(1);
                } else {
                    ChapterDetailViewModel.this.f22121l.m159775I(result2.getData().getPhoneDiscuss());
                }
            }
            ChapterDetailViewModel.this.f22116g.setValue(Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$k */
    public class C7007k implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ List f22146a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f22147b;

        public C7007k(final List val$chapterList, final LifecycleOwner val$owner) {
            this.f22146a = val$chapterList;
            this.f22147b = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailViewModel.this.m25991x(this.f22146a, this.f22147b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$l */
    public class C7008l implements Observer<C32518b<List<Knowledge2>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22149a;

        public C7008l(final LiveData val$liveData) {
            this.f22149a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<Knowledge2>> response) {
            if (!response.m132375f()) {
                ChapterDetailViewModel.this.f22111b.removeSource(this.f22149a);
                Course2 course2M159795n = ChapterDetailViewModel.this.f22121l.m159795n();
                List<Knowledge2> list = response.f125855c;
                if (list != null) {
                    course2M159795n.chapterList = list;
                    course2M159795n.calShowStatus();
                    ChapterDetailViewModel.this.f22111b.setValue(course2M159795n);
                    return;
                }
                ChapterDetailViewModel.this.f22111b.setValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$m */
    public class C7009m implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f22151a;

        public C7009m(final LifecycleOwner val$owner) {
            this.f22151a = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterDetailViewModel.this.m25988u(this.f22151a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.viewmodel.ChapterDetailViewModel$n */
    public class C7010n implements Observer<C32518b<Knowledge2>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f22153a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f22154b;

        public C7010n(final LiveData val$liveData, final LifecycleOwner val$owner) {
            this.f22153a = val$liveData;
            this.f22154b = val$owner;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Knowledge2> response) {
            if (!response.m132375f()) {
                ChapterDetailViewModel.this.f22123n = false;
                ChapterDetailViewModel.this.f22112c.removeSource(this.f22153a);
                if (response.f125855c != null) {
                    ChapterDetailViewModel.this.f22121l.m159768B(response.f125855c);
                    ChapterDetailViewModel.this.m25981R(this.f22154b);
                }
                ChapterDetailViewModel.this.f22112c.setValue(response.f125855c);
                ChapterDetailViewModel.this.m25977N(2);
            }
        }
    }

    /* renamed from: s */
    public void m25986s(String cardId) {
        m25977N(0);
        LiveData<C32518b<SimpleData>> liveDataM25772d = this.f22120k.m25772d(this.f22122m.m159836a(cardId));
        this.f22115f.addSource(liveDataM25772d, new C6999c(liveDataM25772d));
    }

    /* renamed from: A */
    public LiveData<Boolean> m25964A() {
        return this.f22117h;
    }

    /* renamed from: B */
    public LiveData<Boolean> m25965B() {
        return this.f22113d;
    }

    /* renamed from: D */
    public LiveData<Boolean> m25967D() {
        return this.f22116g;
    }

    /* renamed from: E */
    public void m25968E(final boolean isStudent, final LifecycleOwner owner) {
        LiveData<C32518b<Course2>> liveDataM25776h = isStudent ? this.f22120k.m25776h(this.f22122m.m159840e(isStudent), owner, new InterfaceC22118e() { // from class: rb.a
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f143292a.m25968E(isStudent, owner);
            }
        }) : this.f22120k.m25777i(this.f22121l.m159804w(), this.f22122m.m159840e(isStudent), owner, new InterfaceC22118e() { // from class: rb.b
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f143295a.m25968E(isStudent, owner);
            }
        });
        this.f22111b.addSource(liveDataM25776h, new C7004h(liveDataM25776h, isStudent, owner));
    }

    /* renamed from: F */
    public LiveData<Course2> m25969F() {
        return this.f22111b;
    }

    /* renamed from: G */
    public C39267b m25970G() {
        return this.f22121l;
    }

    /* renamed from: H */
    public KnowledgeCard m25971H(String knowledgeId, String cardId, int usetp) {
        List<KnowledgeCard> list;
        Knowledge2 knowledge2M159785d = this.f22121l.m159785d();
        if (knowledge2M159785d == null || !knowledge2M159785d.f21929id.equals(knowledgeId) || (list = knowledge2M159785d.cardList) == null) {
            return null;
        }
        for (KnowledgeCard knowledgeCard : list) {
            if (knowledgeCard.f21930id.equals(cardId)) {
                knowledgeCard.setUsetp(usetp);
                return knowledgeCard;
            }
        }
        return null;
    }

    /* renamed from: I */
    public C6958b m25972I() {
        return this.f22120k;
    }

    /* renamed from: J */
    public LiveData<StudentInClazzResult> m25973J() {
        return this.f22110a;
    }

    /* renamed from: K */
    public void m25974K(LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<C32518b<Result<CourseAuthority>>> liveDataM25778j = this.f22120k.m25778j(this.f22121l.m159796o(), this.f22121l.m159792k(), this.f22121l.m159804w(), owner, callback);
        this.f22116g.addSource(liveDataM25778j, new C7006j(liveDataM25778j));
    }

    /* renamed from: L */
    public boolean m25975L() {
        return this.f22123n;
    }

    /* renamed from: M */
    public void m25976M(int pagestate, LifecycleOwner owner) {
        String string;
        String string2;
        int iM159782a;
        try {
            if (!this.f22121l.m159805x()) {
                m25977N(1);
                return;
            }
            int iM159788g = this.f22121l.m159788g();
            if (iM159788g == -1 && (iM159782a = this.f22121l.m159782a()) != -1) {
                this.f22121l.m159769C(iM159782a);
                iM159788g = this.f22121l.m159788g();
            }
            if (pagestate == -1) {
                iM159788g = this.f22121l.m159789h(iM159788g);
            } else if (pagestate == 1) {
                iM159788g = this.f22121l.m159787f(iM159788g);
            }
            if (iM159788g == -1) {
                if (pagestate == 0) {
                    string2 = "加载失败";
                } else {
                    string2 = getApplication().getString(pagestate == 1 ? C8207R.string.isLastCard : C8207R.string.isFirstCard);
                }
                C6518a.m23606k(getApplication(), string2).m23623s();
                m25977N(1);
                return;
            }
            Knowledge2 knowledge2 = this.f22121l.m159795n().getChapterList().get(iM159788g);
            if ("teacher".equals(this.f22121l.m159793l())) {
                this.f22121l.m159769C(iM159788g);
                m25979P(knowledge2, pagestate, owner);
                return;
            }
            if (ChapterDetailActivity.f21981R.equals(this.f22121l.m159793l())) {
                if (knowledge2.getShowStatus() == KnowledgeShowStatus.CAN_NOT_LOOK) {
                    this.f22119j.setValue(getApplication().getString(C8207R.string.chapter_can_not_review_tips));
                    return;
                } else {
                    this.f22121l.m159769C(iM159788g);
                    m25979P(knowledge2, pagestate, owner);
                    return;
                }
            }
            KnowledgeShowStatus showStatus = knowledge2.getShowStatus();
            KnowledgeShowStatus knowledgeShowStatus = KnowledgeShowStatus.LOCK;
            if (showStatus != knowledgeShowStatus) {
                this.f22121l.m159769C(iM159788g);
                this.f22117h.setValue(Boolean.TRUE);
                return;
            }
            if (!"close".equals(knowledge2.status) && !"time".equals(knowledge2.status)) {
                if ("open".equals(knowledge2.status) && knowledge2.layer == 1) {
                    this.f22121l.m159769C(iM159788g);
                    m25979P(knowledge2, pagestate, owner);
                    return;
                } else if (Objects.equals(knowledgeShowStatus, knowledge2.getShowStatus())) {
                    m25984q(owner);
                    return;
                } else {
                    this.f22121l.m159769C(iM159788g);
                    return;
                }
            }
            if ("close".equals(knowledge2.status)) {
                string = getApplication().getResources().getString(C8207R.string.knowledge_is_close);
            } else {
                string = getApplication().getResources().getString(C8207R.string.knowledge_is_time) + "\n" + DateUtils.getDateTimeStr(knowledge2.begintime) + "至\n" + DateUtils.getDateTimeStr(knowledge2.endtime);
            }
            this.f22119j.setValue(string);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public void m25977N(int loadState) {
        this.f22118i.setValue(Integer.valueOf(loadState));
    }

    /* renamed from: O */
    public void m25978O() {
        this.f22117h.setValue(Boolean.TRUE);
    }

    /* renamed from: Q */
    public LiveData<C32518b<Boolean>> m25980Q(LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f22120k.m25779k(this.f22122m.m159841f(), owner, callback);
    }

    /* renamed from: R */
    public final void m25981R(LifecycleOwner owner) {
        if (!ChapterDetailActivity.f21979P.equals(this.f22121l.m159793l()) || this.f22121l.m159785d() == null || C26117w.m106865q(this.f22121l.m159802u())) {
            return;
        }
        LiveData<C32518b<Boolean>> liveDataM25780l = this.f22120k.m25780l(this.f22122m.m159839d(), owner, new C6997a(owner));
        this.f22113d.addSource(liveDataM25780l, new C6998b(liveDataM25780l));
    }

    /* renamed from: S */
    public final void m25982S(Course2 course, boolean isStudent, LifecycleOwner owner) {
        if (course != null) {
            if (!isStudent) {
                course.justSeeStatus();
                this.f22111b.setValue(course);
                return;
            }
            Clazz2 clazz2 = course.clazz;
            if (clazz2 != null) {
                if (!clazz2.isstart) {
                    course.closeStatus();
                    this.f22111b.setValue(course);
                    return;
                }
                List<Knowledge2> list = course.chapterList;
                if (list == null || list.isEmpty()) {
                    this.f22111b.setValue(course);
                    return;
                }
                Knowledge2 knowledge2 = course.chapterList.get(0);
                if (knowledge2 != null && knowledge2.newchapterrule == 0) {
                    m25991x(course.chapterList, owner);
                } else {
                    course.calShowStatusNew();
                    this.f22111b.setValue(course);
                }
            }
        }
    }

    /* renamed from: p */
    public boolean m25983p() {
        Course2 course2M159795n = this.f22121l.m159795n();
        Knowledge2 knowledge2M159785d = this.f22121l.m159785d();
        return knowledge2M159785d != null && ((course2M159795n != null && course2M159795n.role == 1) || this.f22121l.m159798q() == 1) && knowledge2M159785d.optype == 0;
    }

    /* renamed from: q */
    public final void m25984q(LifecycleOwner owner) {
        LiveData<C32518b<Boolean>> liveDataM25770b = this.f22120k.m25770b(this.f22122m.m159838c(), this.f22121l.m159802u(), owner, new C7000d(owner));
        this.f22114e.addSource(liveDataM25770b, new C7001e(liveDataM25770b));
    }

    /* renamed from: t */
    public LiveData<SimpleData> m25987t() {
        return this.f22115f;
    }

    /* renamed from: u */
    public void m25988u(LifecycleOwner owner) {
        this.f22121l.m159768B(null);
        this.f22123n = true;
        m25977N(0);
        LiveData<C32518b<Knowledge2>> liveDataM25774f = this.f22120k.m25774f(this.f22122m.m159837b(), owner, new C7009m(owner));
        this.f22112c.addSource(liveDataM25774f, new C7010n(liveDataM25774f, owner));
    }

    /* renamed from: v */
    public LiveData<Knowledge2> m25989v() {
        return this.f22112c;
    }

    /* renamed from: w */
    public LiveData<Boolean> m25990w() {
        return this.f22114e;
    }

    /* renamed from: x */
    public final void m25991x(List<Knowledge2> chapterList, LifecycleOwner owner) {
        if (chapterList == null || chapterList.isEmpty()) {
            return;
        }
        LiveData<C32518b<List<Knowledge2>>> liveDataM25775g = this.f22120k.m25775g(this.f22121l.m159796o(), this.f22121l.m159792k(), chapterList, this.f22121l.m159804w(), owner, new C7007k(chapterList, owner));
        this.f22111b.addSource(liveDataM25775g, new C7008l(liveDataM25775g));
    }

    /* renamed from: y */
    public LiveData<Integer> m25992y() {
        return this.f22118i;
    }

    /* renamed from: z */
    public LiveData<String> m25993z() {
        return this.f22119j;
    }

    public ChapterDetailViewModel(@NonNull Application application) {
        super(application);
        this.f22110a = new MediatorLiveData<>();
        this.f22111b = new MediatorLiveData<>();
        this.f22112c = new MediatorLiveData<>();
        this.f22113d = new MediatorLiveData<>();
        this.f22114e = new MediatorLiveData<>();
        this.f22115f = new MediatorLiveData<>();
        this.f22116g = new MediatorLiveData<>();
        this.f22117h = new MediatorLiveData();
        this.f22118i = new MutableLiveData<>();
        this.f22119j = new MutableLiveData<>();
        this.f22120k = new C6958b(application);
        C39267b c39267b = new C39267b();
        this.f22121l = c39267b;
        this.f22122m = new C39272g(c39267b);
    }

    /* renamed from: C */
    public void m25966C(LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<CourseAuthority> liveDataM47602v = C12315i.m47565A().m47602v(this.f22121l.m159796o(), owner, callback);
        this.f22116g.addSource(liveDataM47602v, new C7005i(liveDataM47602v));
    }

    /* renamed from: P */
    public final void m25979P(Knowledge2 knowledge2, int pagestate, LifecycleOwner owner) {
        if (knowledge2.getShowStatus() == KnowledgeShowStatus.LOCK && knowledge2.layer == 1) {
            if (pagestate != 0) {
                m25976M(pagestate, owner);
                return;
            }
            return;
        }
        this.f22117h.setValue(Boolean.TRUE);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: r */
    public void m25985r(LifecycleOwner owner) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            puid = "";
        }
        LiveData<C32518b<StudentInClazzResult>> liveDataM25771c = this.f22120k.m25771c(puid, this.f22121l.m159804w(), this.f22121l.m159796o(), this.f22121l.m159792k(), owner, new C7002f(owner));
        this.f22110a.addSource(liveDataM25771c, new C7003g(liveDataM25771c));
    }
}
