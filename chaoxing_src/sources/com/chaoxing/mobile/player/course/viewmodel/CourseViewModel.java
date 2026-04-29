package com.chaoxing.mobile.player.course.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.player.course.PlayerNoteMarkData;
import com.chaoxing.mobile.player.course.danmu.C20553d;
import com.chaoxing.mobile.player.course.danmu.DanmuData;
import com.chaoxing.mobile.player.course.model.C20570b;
import com.chaoxing.mobile.player.course.model.C20572d;
import com.chaoxing.mobile.player.course.model.CourseDotRes;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.mobile.player.course.model.InterfaceC20569a;
import com.chaoxing.mobile.player.course.model.NextPlayerVideo;
import com.chaoxing.mobile.player.course.model.TestItem;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.share.QzonePublish;
import com.xiaomi.mipush.sdk.Constants;
import de.C32518b;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import mt.C37812b;
import mt.C37816f;
import o40.C38092b;
import org.json.JSONObject;
import p540e9.SharedPreferencesC32779b;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C17334f f75715a;

    /* renamed from: b */
    public C20570b f75716b;

    /* renamed from: c */
    public CourseVideo f75717c;

    /* renamed from: d */
    public List<TestItem> f75718d;

    /* renamed from: e */
    public List<TestItem> f75719e;

    /* renamed from: f */
    public MutableLiveData<Result> f75720f;

    /* renamed from: g */
    public MediatorLiveData<NextPlayerVideo> f75721g;

    /* renamed from: h */
    public MediatorLiveData<NextPlayerVideo> f75722h;

    /* renamed from: i */
    public MediatorLiveData<NoteBook> f75723i;

    /* renamed from: j */
    public MediatorLiveData<List<DanmuData>> f75724j;

    /* renamed from: k */
    public double f75725k;

    /* renamed from: l */
    public AtomicBoolean f75726l;

    /* renamed from: m */
    public AtomicBoolean f75727m;

    /* renamed from: n */
    public TestItem f75728n;

    /* renamed from: o */
    public int f75729o;

    /* renamed from: p */
    public int f75730p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$a */
    public class C20585a implements Observer<C32518b<Result<NextPlayerVideo>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f75731a;

        public C20585a(final LiveData val$liveData) {
            this.f75731a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<Result<NextPlayerVideo>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseViewModel.this.f75722h.removeSource(this.f75731a);
                    Result<NextPlayerVideo> result = apiResponse.f125855c;
                    if (result != null && result.getResult() == 1) {
                        CourseViewModel.this.m81511V(false);
                        if (apiResponse.f125855c.getData() != null) {
                            if (apiResponse.f125855c.getData().getCourseVideo() != null) {
                                CourseViewModel.this.f75717c = apiResponse.f125855c.getData().getCourseVideo();
                            }
                            NextPlayerVideo data = apiResponse.f125855c.getData();
                            data.setMsg(apiResponse.f125855c.getMessage());
                            CourseViewModel.this.f75722h.postValue(data);
                            return;
                        }
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$b */
    public class C20586b implements Observer<Result> {
        public C20586b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            List list;
            CourseViewModel.this.f75720f.setValue(result);
            if (result == null || result.getStatus() != 1 || (list = (List) result.getData()) == null) {
                return;
            }
            CourseViewModel.this.f75718d.clear();
            CourseViewModel.this.f75718d.addAll(list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$c */
    public class C20587c implements InterfaceC34352g0<Map<String, Object>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f75734a;

        public C20587c(final MutableLiveData val$data) {
            this.f75734a = val$data;
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Map<String, Object> map) {
            this.f75734a.setValue(map);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$d */
    public class C20588d implements InterfaceC34336c0<Map<String, Object>> {

        /* renamed from: a */
        public final /* synthetic */ String f75736a;

        public C20588d(final String val$path) {
            this.f75736a = val$path;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Map<String, Object>> emitter) throws Exception {
            boolean zM155554h = C37812b.m155547g().m155554h(this.f75736a);
            String strM155550c = this.f75736a;
            if (zM155554h) {
                strM155550c = C37812b.m155547g().m155550c(CourseViewModel.this.getApplication(), this.f75736a);
            }
            HashMap map = new HashMap();
            map.put("isEncrypt", Boolean.valueOf(zM155554h));
            map.put(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH, strM155550c);
            emitter.onNext(map);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$e */
    public class C20589e implements InterfaceC34352g0<CourseVideo> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f75738a;

        public C20589e(final MutableLiveData val$liveData) {
            this.f75738a = val$liveData;
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(CourseVideo video) {
            CourseViewModel.this.f75717c = video;
            CourseViewModel.this.m81521o(video);
            this.f75738a.setValue(video);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$f */
    public class C20590f implements InterfaceC34336c0<CourseVideo> {

        /* renamed from: a */
        public final /* synthetic */ String f75740a;

        /* renamed from: b */
        public final /* synthetic */ String f75741b;

        public C20590f(final String val$videoJson, final String val$title) {
            this.f75740a = val$videoJson;
            this.f75741b = val$title;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<CourseVideo> emitter) throws Exception {
            emitter.onNext(C20572d.m81456c(this.f75740a, this.f75741b));
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$g */
    public class C20591g extends Thread {
        final /* synthetic */ boolean val$isEncrypt;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$g$a */
        public class a implements InterfaceC33958d {
            public a() {
            }

            @Override // ie.InterfaceC33958d
            public void run() throws Throwable {
                File file = new File(C39258a.m159705g(CourseViewModel.this.getApplication(), C39258a.f142641e, new String[0]).getDirectory(), C37816f.f139619l);
                if (file.exists() && C20591g.this.val$isEncrypt) {
                    C37812b.m155547g().m155551d(file.getAbsolutePath());
                }
            }
        }

        public C20591g(final boolean val$isEncrypt) {
            this.val$isEncrypt = val$isEncrypt;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C33968n.m137221b(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$h */
    public class C20592h implements Observer<C32518b<Result<NextPlayerVideo>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f75744a;

        public C20592h(final LiveData val$liveData) {
            this.f75744a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<NextPlayerVideo>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseViewModel.this.f75721g.removeSource(this.f75744a);
                    Result<NextPlayerVideo> result = apiResponse.f125855c;
                    if (result != null && result.getResult() == 1) {
                        CourseViewModel.this.m81511V(false);
                        if (apiResponse.f125855c.getData() != null) {
                            if (apiResponse.f125855c.getData().getCourseVideo() != null) {
                                CourseViewModel.this.f75717c = apiResponse.f125855c.getData().getCourseVideo();
                            }
                            NextPlayerVideo data = apiResponse.f125855c.getData();
                            data.setMsg(apiResponse.f125855c.getMessage());
                            CourseViewModel.this.f75721g.postValue(data);
                            return;
                        }
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$i */
    public class C20593i implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f75746a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$i$a */
        public class a implements InterfaceC40499d<Object> {

            /* renamed from: a */
            public final /* synthetic */ NoteBook f75748a;

            public a(final NoteBook val$finalNoteBook) {
                this.f75748a = val$finalNoteBook;
            }

            @Override // p985ud.InterfaceC40499d
            public void onComplete(Object object) {
                CourseViewModel.this.f75723i.removeSource(C20593i.this.f75746a);
                CourseViewModel.this.f75723i.postValue(this.f75748a);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable tr2) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$i$b */
        public class b implements InterfaceC40498c<Object> {

            /* renamed from: a */
            public final /* synthetic */ NoteBook f75750a;

            public b(final NoteBook val$finalNoteBook) {
                this.f75750a = val$finalNoteBook;
            }

            @Override // p985ud.InterfaceC40498c
            public Object doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CourseViewModel.this.f75715a.m67190S(this.f75750a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        public C20593i(final LiveData val$liveData) {
            this.f75746a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<NoteBook>> apiResponse) {
            NoteBook data;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TData<NoteBook> tData = apiResponse.f125855c;
                    if (tData != null) {
                        TData<NoteBook> tData2 = tData;
                        if (tData2.getResult() == 1 && (data = tData2.getData()) != null) {
                            C40496a.m164886b().mo31222a(new b(data)).mo31205b(new a(data));
                            return;
                        }
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.viewmodel.CourseViewModel$j */
    public class C20594j implements Observer<C32518b<DataModel<List<DanmuData>>>> {
        public C20594j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<DataModel<List<DanmuData>>> apiResponse) {
            if (!apiResponse.m132375f() && apiResponse.m132376g()) {
                CourseViewModel.this.f75724j.removeSource(CourseViewModel.this.f75724j);
                if (apiResponse.f125855c != null) {
                    CourseViewModel.this.f75724j.postValue(apiResponse.f125855c.getData());
                }
            }
        }
    }

    /* renamed from: A */
    public void m81490A(PlayerNoteMarkData data) {
        if (data == null || data.getAttachment() == null || data.getAttachment().getAtt_course_video() == null) {
            return;
        }
        LiveData<C32518b<Result<NextPlayerVideo>>> liveDataM81434k = this.f75716b.m81434k(data.getAttachment());
        this.f75722h.addSource(liveDataM81434k, new C20585a(liveDataM81434k));
    }

    /* renamed from: B */
    public MediatorLiveData<NextPlayerVideo> m81491B() {
        return this.f75722h;
    }

    /* renamed from: C */
    public void m81492C() {
        LiveData<C32518b<TData<NoteBook>>> liveDataM81435l = this.f75716b.m81435l();
        this.f75723i.addSource(liveDataM81435l, new C20593i(liveDataM81435l));
    }

    /* renamed from: I */
    public List<TestItem> m81498I() {
        return this.f75718d;
    }

    /* renamed from: J */
    public List<TestItem> m81499J() {
        return this.f75719e;
    }

    /* renamed from: K */
    public List<TestItem> m81500K(int currentTime, int ignoreFlag, TestItem testItem) {
        if (C33960f.m137131g(this.f75719e) || ((testItem != null && Objects.equals(TestItem.STYLE.PPT.name(), testItem.getStyle())) || (testItem != null && Objects.equals(TestItem.STYLE.ANNOTATION.name(), testItem.getStyle())))) {
            List<TestItem> listM81498I = m81498I();
            if (listM81498I == null || listM81498I.isEmpty()) {
                return null;
            }
            double dFloor = Math.floor(currentTime / 1000);
            if (this.f75725k == dFloor) {
                return null;
            }
            this.f75725k = dFloor;
            for (TestItem testItem2 : listM81498I) {
                if (testItem2.startTime == 0) {
                    testItem2.startTime = 1;
                }
                int i11 = testItem2.startTime;
                int i12 = i11 + 1;
                if (dFloor >= i11 && dFloor < i12) {
                    if (Objects.equals(testItem2.getStyle(), TestItem.STYLE.FACE.name())) {
                        if (ignoreFlag != 1 && !this.f75719e.contains(testItem2)) {
                            this.f75719e.add(0, testItem2);
                        }
                    } else if (!Objects.equals(testItem2.getStyle(), TestItem.STYLE.PPT.name())) {
                        m81515Z();
                        this.f75719e.clear();
                        this.f75719e.add(testItem2);
                    } else if (testItem2.getFp() != 0) {
                        this.f75719e.add(0, testItem2);
                    } else {
                        m81515Z();
                        this.f75719e.clear();
                        this.f75719e.add(testItem2);
                    }
                }
            }
        }
        return this.f75719e;
    }

    /* renamed from: L */
    public LiveData<Result> m81501L() {
        return this.f75720f;
    }

    /* renamed from: M */
    public MediatorLiveData<NextPlayerVideo> m81502M() {
        return this.f75721g;
    }

    /* renamed from: N */
    public void m81503N(int currentPositionWhenPlaying) {
        C20553d c20553d = new C20553d();
        String courseId = this.f75717c.getCourseId();
        String clazzId = this.f75717c.getClazzId();
        String mid = this.f75717c.getMid();
        String knowledgeId = this.f75717c.getKnowledgeId();
        String objectid = this.f75717c.getObjectid();
        StringBuilder sb2 = new StringBuilder();
        int i11 = currentPositionWhenPlaying / 1000;
        sb2.append(i11);
        sb2.append("");
        this.f75724j.addSource(c20553d.m81377b(courseId, clazzId, mid, knowledgeId, objectid, sb2.toString(), (i11 + 60) + ""), new C20594j());
    }

    /* renamed from: O */
    public void m81504O(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
        String initDataUrl = this.f75717c.getInitDataUrl();
        if (!C26117w.m106865q(initDataUrl)) {
            this.f75716b.m81441r(context, initDataUrl, owner, callback).observe(owner, new C20586b());
            return;
        }
        Result result = new Result();
        result.setStatus(1);
        this.f75720f.setValue(result);
    }

    /* renamed from: P */
    public LiveData<CourseVideo> m81505P(String videoJson, String title) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        AbstractC34882z.create(new C20590f(videoJson, title)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C20589e(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: Q */
    public void m81506Q(TestItem item) {
        if (item != null) {
            if (this.f75719e.contains(item)) {
                this.f75719e.remove(item);
            }
            if (this.f75718d.contains(item)) {
                this.f75718d.remove(item);
            }
        }
    }

    /* renamed from: R */
    public void m81507R(Context context, TestItem testItem, List<String> answers, String classId, LifecycleOwner owner, InterfaceC22118e callback) {
        if (testItem == null || testItem.memberinfo == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if (answers != null && !answers.isEmpty()) {
            Iterator<String> it = answers.iterator();
            while (it.hasNext()) {
                sb2.append(it.next() + ",");
            }
            sb2.deleteCharAt(sb2.length() - 1);
        }
        this.f75716b.m81444u(context.getApplicationContext(), testItem.errorReportUrl + "?memberinfo=" + testItem.memberinfo + "&eventid=" + testItem.resourceId + "&answerContent=" + sb2.toString() + "&classid=" + classId + "&view=json", owner, callback);
    }

    /* renamed from: S */
    public LiveData<CourseDotRes> m81508S(Context context, int progress, int type, int startDragTime, String comeFrom, LifecycleOwner owner, InterfaceC22118e callback) throws NoSuchAlgorithmException {
        String str;
        CourseVideo courseVideoM81527u = m81527u();
        if (courseVideoM81527u == null) {
            return new MutableLiveData();
        }
        String reportUrl = courseVideoM81527u.getReportUrl();
        int i11 = progress < 0 ? 0 : progress;
        if (!m81516j(courseVideoM81527u, comeFrom)) {
            return new MutableLiveData();
        }
        int i12 = i11 / 1000;
        if (i12 == this.f75729o && type == this.f75730p) {
            return new MutableLiveData();
        }
        this.f75729o = i12;
        this.f75730p = type;
        String str2 = i12 + "";
        if (type == 1) {
            str2 = ((startDragTime < 0 ? 0 : startDragTime) / 1000) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2;
        }
        int duration = courseVideoM81527u.getDuration();
        if (courseVideoM81527u.getVbegin() < 0 || courseVideoM81527u.getVend() <= 0) {
            str = "0_" + duration;
        } else {
            str = courseVideoM81527u.getVbegin() + "_" + courseVideoM81527u.getVend();
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String jobid = courseVideoM81527u.getJobid();
        return this.f75716b.m81430g(context, reportUrl + String.format(InterfaceC20569a.f75642a, courseVideoM81527u.getOtherInfo(), str2, Integer.valueOf(duration), courseVideoM81527u.getJobid(), str, courseVideoM81527u.getClazzId(), courseVideoM81527u.getObjectid(), puid, Integer.valueOf(type), C26104j.m106658d("[" + courseVideoM81527u.getClazzId() + "][" + puid + "][" + (jobid != null ? jobid : "") + "][" + courseVideoM81527u.getObjectid() + "][" + (i12 * 1000) + "][d_yHJ!$pdA~5][" + (duration * 1000) + "][" + str + "]"), Double.valueOf(courseVideoM81527u.getRt())), owner, callback);
    }

    /* renamed from: T */
    public LiveData<CourseDotRes> m81509T(Context context, String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f75716b.m81430g(context, url, owner, callback);
    }

    /* renamed from: U */
    public void m81510U(boolean auto) {
        this.f75726l.set(auto);
    }

    /* renamed from: V */
    public void m81511V(boolean auto) {
        this.f75727m.set(auto);
    }

    /* renamed from: W */
    public void m81512W(TestItem item) {
        this.f75728n = item;
    }

    /* renamed from: X */
    public final void m81513X() {
        TestItem testItem = this.f75728n;
        if (testItem != null) {
            testItem.setFinished(true);
            for (TestItem testItem2 : this.f75718d) {
                if (Objects.equals(testItem2.getUrl(), this.f75728n.getUrl())) {
                    testItem2.setFinished(this.f75728n.isFinished());
                    return;
                }
            }
        }
    }

    /* renamed from: Y */
    public void m81514Y(Context context, int curPlayTime, int maxTime) {
        if (curPlayTime >= 0 && m81527u() != null) {
            this.f75716b.m81440q(context, m81522p(m81527u(), curPlayTime, maxTime)).subscribeOn(C34864b.m138669d()).subscribe();
        }
    }

    /* renamed from: Z */
    public void m81515Z() {
        TestItem testItem = this.f75728n;
        if (testItem != null) {
            testItem.setFinished(true);
            Iterator<TestItem> it = this.f75719e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TestItem next = it.next();
                if (Objects.equals(next.getUrl(), this.f75728n.getUrl())) {
                    next.setFinished(this.f75728n.isFinished());
                    break;
                }
            }
            m81513X();
        }
    }

    /* renamed from: k */
    public boolean m81517k() {
        CourseVideo courseVideo = this.f75717c;
        return (courseVideo == null || C26117w.m106852d("0", courseVideo.getDoubleSpeed())) ? false : true;
    }

    /* renamed from: m */
    public void m81519m() {
        this.f75719e.clear();
        for (TestItem testItem : m81498I()) {
            if (!Objects.equals(testItem.getStyle(), TestItem.STYLE.FACE.name())) {
                testItem.setFinished(false);
            }
        }
        this.f75728n = null;
    }

    /* renamed from: n */
    public LiveData<Map<String, Object>> m81520n(String path) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        AbstractC34882z.create(new C20588d(path)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C20587c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: q */
    public String m81523q() {
        if (this.f75717c == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectId", this.f75717c.getObjectid());
            jSONObject.put("courseId", this.f75717c.getCourseId());
            jSONObject.put("classId", this.f75717c.getClazzId());
            jSONObject.put("chapterId", this.f75717c.getKnowledgeId());
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: r */
    public void m81524r(boolean isEncrypt) {
        new C20591g(isEncrypt).start();
    }

    /* renamed from: s */
    public boolean m81525s() {
        return this.f75726l.get();
    }

    /* renamed from: t */
    public boolean m81526t() {
        return this.f75727m.get();
    }

    /* renamed from: u */
    public CourseVideo m81527u() {
        return this.f75717c;
    }

    /* renamed from: v */
    public MediatorLiveData<List<DanmuData>> m81528v() {
        return this.f75724j;
    }

    /* renamed from: w */
    public final long m81529w(CoursePlayRecordNew record) {
        if (record == null) {
            return 0L;
        }
        return record.getMaxPlayedTime();
    }

    /* renamed from: x */
    public final long m81530x(CoursePlayRecordNew record) {
        if (record == null) {
            return 0L;
        }
        return record.getPlayingTime();
    }

    /* renamed from: y */
    public int m81531y(Context context, CoursePlayRecordNew record) {
        int headOffset = this.f75717c.getHeadOffset() <= 0 ? 0 : this.f75717c.getHeadOffset() * 1000;
        long jM81529w = m81529w(record);
        if (headOffset < jM81529w) {
            headOffset = (int) jM81529w;
        }
        int i11 = headOffset >= 0 ? headOffset : 0;
        return i11 > this.f75717c.getDuration() * 1000 ? this.f75717c.getDuration() * 1000 : i11;
    }

    /* renamed from: z */
    public MediatorLiveData<NoteBook> m81532z() {
        return this.f75723i;
    }

    public CourseViewModel(@NonNull Application application) {
        super(application);
        this.f75718d = new CopyOnWriteArrayList();
        this.f75719e = new CopyOnWriteArrayList();
        this.f75720f = new MutableLiveData<>();
        this.f75721g = new MediatorLiveData<>();
        this.f75722h = new MediatorLiveData<>();
        this.f75723i = new MediatorLiveData<>();
        this.f75724j = new MediatorLiveData<>();
        this.f75726l = new AtomicBoolean();
        this.f75727m = new AtomicBoolean();
        this.f75728n = null;
        this.f75716b = new C20570b();
        this.f75715a = C17334f.m67173u(application);
    }

    /* renamed from: D */
    public CoursePlayRecordNew m81493D(Context context) {
        return this.f75716b.m81436m(context, this.f75717c.getCourseId(), this.f75717c.getClazzId(), this.f75717c.getObjectid(), this.f75717c.getKnowledgeId(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: E */
    public int m81494E() {
        if (m81527u() == null) {
            return 60000;
        }
        return m81527u().getReportTimeInterval() * 1000;
    }

    /* renamed from: F */
    public long m81495F(Context context, CoursePlayRecordNew record, long videoDuration) {
        long jM81530x = m81530x(record);
        if (jM81530x <= 0) {
            jM81530x = this.f75717c.getPlayTime() * 1000;
        }
        if (videoDuration <= 0) {
            videoDuration = this.f75717c.getDuration() * 1000;
        }
        if (videoDuration - jM81530x <= 1000) {
            jM81530x = 0;
        }
        if (jM81530x < 0) {
            return 0L;
        }
        return jM81530x;
    }

    /* renamed from: G */
    public LiveData<Result> m81496G(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
        return this.f75716b.m81439p(context, m81527u().getMid(), owner, callback);
    }

    /* renamed from: H */
    public TestItem m81497H(int currentTime) {
        List<TestItem> listM81498I = m81498I();
        if (listM81498I != null && !listM81498I.isEmpty()) {
            double dFloor = Math.floor(currentTime / 1000);
            if (this.f75725k == dFloor) {
                return null;
            }
            this.f75725k = dFloor;
            for (TestItem testItem : listM81498I) {
                if (testItem.startTime == 0) {
                    testItem.startTime = 1;
                }
                int i11 = testItem.startTime;
                int i12 = i11 + 1;
                if (dFloor >= i11 && dFloor < i12) {
                    return testItem;
                }
            }
        }
        return null;
    }

    /* renamed from: j */
    public boolean m81516j(CourseVideo video, String comeFrom) {
        if (!C26117w.m106865q(video.getReportUrl()) && C26117w.m106852d(ChapterDetailActivity.f21979P, comeFrom)) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public void m81518l() {
        if (m81526t()) {
            return;
        }
        m81511V(true);
        LiveData<C32518b<Result<NextPlayerVideo>>> liveDataM81429f = this.f75716b.m81429f(this.f75717c.getClazzId(), this.f75717c.getCourseId(), this.f75717c.getKnowledgeId(), this.f75717c.getCardId(), this.f75717c.getCpi(), this.f75717c.getAid(), 1);
        this.f75721g.addSource(liveDataM81429f, new C20592h(liveDataM81429f));
    }

    /* renamed from: o */
    public final void m81521o(CourseVideo video) {
        int headOffset;
        int playTime = 0;
        int i11 = SharedPreferencesC32779b.m133260k(getApplication(), CourseVideo.SP_NAME_COURSE_VIDEO).getInt(CourseVideo.SP_KEY_OFFSET_VERSION + "_" + video.getKnowledgeId() + "_" + video.getObjectid(), 0);
        SharedPreferencesC32779b.m133260k(C8104e.m30969l().m30979m(), CourseVideo.SP_NAME_COURSE_VIDEO).edit().putInt(CourseVideo.SP_KEY_OFFSET_VERSION + "_" + video.getKnowledgeId() + "_" + video.getObjectid(), video.getHeadOffsetVersion()).apply();
        if (i11 >= 0 && video.getHeadOffsetVersion() > i11) {
            if (video.getHeadOffset() <= 0) {
                headOffset = 0;
            } else {
                headOffset = video.getHeadOffset() * 1000;
            }
            if (video.getPlayTime() > 0) {
                playTime = video.getPlayTime() * 1000;
            }
            m81514Y(getApplication().getApplicationContext(), playTime, headOffset);
        }
    }

    /* renamed from: p */
    public CoursePlayRecordNew m81522p(CourseVideo video, long curplayTime, int maxTime) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        CoursePlayRecordNew coursePlayRecordNew = new CoursePlayRecordNew();
        coursePlayRecordNew.setCourseId(video.getCourseId());
        coursePlayRecordNew.setClassId(video.getClazzId());
        coursePlayRecordNew.setVideoId(video.getObjectid());
        coursePlayRecordNew.setChapterId(video.getKnowledgeId());
        coursePlayRecordNew.setPuid(puid);
        coursePlayRecordNew.setPlayingTime(curplayTime);
        coursePlayRecordNew.setMaxPlayedTime(maxTime);
        coursePlayRecordNew.setDuration(video.getDuration() * 1000);
        coursePlayRecordNew.setInsertTime(jCurrentTimeMillis);
        coursePlayRecordNew.setVideoName(video.getTitle());
        return coursePlayRecordNew;
    }
}
