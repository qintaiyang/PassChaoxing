package com.chaoxing.mobile.course.viewmodel;

import am.C0164d;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataActivity;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseKnowledgeActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.TDataList;
import com.chaoxing.mobile.course.bean.UnitCourseItem;
import com.chaoxing.mobile.course.p225ui.AddUnitActivity;
import com.chaoxing.mobile.course.p225ui.ClazzSortActivity;
import com.chaoxing.mobile.course.p225ui.CourseManageActivity;
import com.chaoxing.mobile.course.p225ui.EditUnitActivity;
import com.chaoxing.mobile.course.p225ui.TeacherUnitSearchActivity;
import com.chaoxing.mobile.course.persistence.C11594o0;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import com.chaoxing.mobile.fanya.p229ui.ClassPPTActivity;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskActivity;
import com.chaoxing.mobile.fanya.p229ui.CreateClassActivity;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.notify.p239ui.NoticeListFragment;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.simple.ExtendPlayerActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33967m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p684jg.C35143b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p963tb.C40268c;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherUnitCourseViewModel extends AndroidViewModel {

    /* renamed from: r */
    public static final String f41261r = "_course_class_list";

    /* renamed from: a */
    public C11594o0 f41262a;

    /* renamed from: b */
    public Course f41263b;

    /* renamed from: c */
    public List<UnitCourseItem> f41264c;

    /* renamed from: d */
    public List<UnitCourseItem> f41265d;

    /* renamed from: e */
    public List<UnitCourseItem> f41266e;

    /* renamed from: f */
    public MediatorLiveData<List<UnitCourseItem>> f41267f;

    /* renamed from: g */
    public MediatorLiveData<Course> f41268g;

    /* renamed from: h */
    public MediatorLiveData<C32518b<DataModel<CourseQrCode>>> f41269h;

    /* renamed from: i */
    public MediatorLiveData<C32518b<CourseBaseResponse>> f41270i;

    /* renamed from: j */
    public MediatorLiveData<CourseAuthority> f41271j;

    /* renamed from: k */
    public MediatorLiveData<CloudMediaResponse> f41272k;

    /* renamed from: l */
    public MediatorLiveData<Boolean> f41273l;

    /* renamed from: m */
    public MediatorLiveData<Data> f41274m;

    /* renamed from: n */
    public Clazz f41275n;

    /* renamed from: o */
    public CourseAuthority f41276o;

    /* renamed from: p */
    public int f41277p;

    /* renamed from: q */
    public String f41278q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$a */
    public class C11998a extends AbstractC33340c<CloudMediaResponse> {
        public C11998a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$b */
    public class C11999b implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41280a;

        public C11999b(final LiveData val$createGroupLiveData) {
            this.f41280a = val$createGroupLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null && result.getStatus() == 1) {
                        TeacherUnitCourseViewModel.this.f41273l.removeSource(this.f41280a);
                        TeacherUnitCourseViewModel.this.f41273l.postValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$c */
    public class C12000c implements Observer<C32518b<TDataList<CourseUnit>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41282a;

        public C12000c(final LiveData val$unitLiveData) {
            this.f41282a = val$unitLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<CourseUnit>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TDataList<CourseUnit> tDataList = apiResponse.f125855c;
                    if (tDataList != null && tDataList.getResult() == 1) {
                        if (apiResponse.f125855c.getData() != null && apiResponse.f125855c.getData().getList() != null) {
                            TeacherUnitCourseViewModel.this.m46209D0(apiResponse.f125855c.getData().getList());
                            TeacherUnitCourseViewModel.this.f41267f.removeSource(this.f41282a);
                            TeacherUnitCourseViewModel.this.f41267f.postValue(TeacherUnitCourseViewModel.this.f41265d);
                            return;
                        }
                        return;
                    }
                    TeacherUnitCourseViewModel.this.f41267f.postValue(TeacherUnitCourseViewModel.this.m46226T());
                    return;
                }
                if (apiResponse.m132373d()) {
                    TeacherUnitCourseViewModel.this.f41267f.postValue(TeacherUnitCourseViewModel.this.m46226T());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$d */
    public class C12001d implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f41284a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC22118e f41285b;

        public C12001d(final LifecycleOwner val$owner, final InterfaceC22118e val$callback) {
            this.f41284a = val$owner;
            this.f41285b = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            TeacherUnitCourseViewModel.this.m46233a0(apiResponse, this.f41284a, this.f41285b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$e */
    public class C12002e implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f41287a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC22118e f41288b;

        public C12002e(final LifecycleOwner val$owner, final InterfaceC22118e val$callback) {
            this.f41287a = val$owner;
            this.f41288b = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            TeacherUnitCourseViewModel.this.m46233a0(apiResponse, this.f41287a, this.f41288b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$f */
    public class C12003f implements Observer<C32518b<Data<Course>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41290a;

        public C12003f(final LiveData val$clazzListLiveData) {
            this.f41290a = val$clazzListLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<Course>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Data<Course> data = apiResponse.f125855c;
                    if (data == null || data.getResult() != 1) {
                        TeacherUnitCourseViewModel.this.m46222P();
                        return;
                    }
                    Course course = (Course) apiResponse.f125855c.getData();
                    course.isMirror = TeacherUnitCourseViewModel.this.f41263b.isMirror;
                    course.fid = TeacherUnitCourseViewModel.this.f41263b.fid;
                    TeacherUnitCourseViewModel.this.f41263b = course;
                    C33967m.m137192F(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + TeacherUnitCourseViewModel.f41261r, course.f23564id);
                    C33967m.m137187A(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + TeacherUnitCourseViewModel.f41261r, course.f23564id, C41243d.m166798a().m107913D(course));
                    TeacherUnitCourseViewModel.this.f41268g.removeSource(this.f41290a);
                    TeacherUnitCourseViewModel.this.f41268g.postValue(TeacherUnitCourseViewModel.this.f41263b);
                    return;
                }
                if (apiResponse.m132373d()) {
                    TeacherUnitCourseViewModel.this.m46222P();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$g */
    public class C12004g implements Observer<C32518b<Data<Course>>> {
        public C12004g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<Course>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Data<Course> data = apiResponse.f125855c;
                    if (data != null && data.getResult() == 1) {
                        Course course = (Course) apiResponse.f125855c.getData();
                        if (TeacherUnitCourseViewModel.this.f41263b.clazzList != null) {
                            TeacherUnitCourseViewModel.this.f41263b.clazzList.clear();
                            TeacherUnitCourseViewModel.this.f41263b.clazzList.addAll(course.clazzList);
                        }
                        TeacherUnitCourseViewModel.this.m46206B0();
                        TeacherUnitCourseViewModel.this.f41267f.postValue(TeacherUnitCourseViewModel.this.f41265d);
                        return;
                    }
                    TeacherUnitCourseViewModel.this.f41267f.postValue(null);
                    return;
                }
                if (apiResponse.m132373d()) {
                    TeacherUnitCourseViewModel.this.f41267f.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$h */
    public class C12005h implements Observer<C32518b<TDataList<CourseUnit>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41293a;

        public C12005h(final LiveData val$unitLiveData) {
            this.f41293a = val$unitLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<CourseUnit>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TDataList<CourseUnit> tDataList = apiResponse.f125855c;
                    if (tDataList != null && tDataList.getResult() == 1) {
                        if (apiResponse.f125855c.getData() != null && apiResponse.f125855c.getData().getList() != null) {
                            TeacherUnitCourseViewModel.this.m46227U(apiResponse.f125855c.getData().getList());
                            TeacherUnitCourseViewModel.this.f41267f.removeSource(this.f41293a);
                            TeacherUnitCourseViewModel.this.f41267f.postValue(TeacherUnitCourseViewModel.this.f41265d);
                            return;
                        }
                        return;
                    }
                    TeacherUnitCourseViewModel.this.f41267f.postValue(TeacherUnitCourseViewModel.this.m46226T());
                    return;
                }
                if (apiResponse.m132373d()) {
                    TeacherUnitCourseViewModel.this.f41267f.postValue(TeacherUnitCourseViewModel.this.m46226T());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$i */
    public class C12006i implements Observer<C32518b<DataModel<CourseQrCode>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41295a;

        public C12006i(final LiveData val$qrCodeLiveData) {
            this.f41295a = val$qrCodeLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TeacherUnitCourseViewModel.this.f41269h.removeSource(this.f41295a);
                    TeacherUnitCourseViewModel.this.f41269h.postValue(apiResponse);
                } else if (apiResponse.m132373d()) {
                    TeacherUnitCourseViewModel.this.f41269h.removeSource(this.f41295a);
                    TeacherUnitCourseViewModel.this.f41269h.postValue(apiResponse);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$j */
    public class C12007j implements Observer<C32518b<CourseBaseResponse>> {
        public C12007j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TeacherUnitCourseViewModel.this.f41270i.removeSource(TeacherUnitCourseViewModel.this.f41270i);
                    TeacherUnitCourseViewModel.this.f41270i.postValue(apiResponse);
                } else if (apiResponse.m132373d()) {
                    TeacherUnitCourseViewModel.this.f41270i.removeSource(TeacherUnitCourseViewModel.this.f41270i);
                    TeacherUnitCourseViewModel.this.f41270i.postValue(apiResponse);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$k */
    public class C12008k implements Observer<CourseAuthority> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41298a;

        public C12008k(final LiveData val$authorityLiveData) {
            this.f41298a = val$authorityLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            TeacherUnitCourseViewModel.this.f41276o = courseAuthority;
            TeacherUnitCourseViewModel.this.f41271j.removeSource(this.f41298a);
            TeacherUnitCourseViewModel.this.f41271j.postValue(TeacherUnitCourseViewModel.this.f41276o);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherUnitCourseViewModel$l */
    public class C12009l implements InterfaceC39534f<CloudMediaResponse> {
        public C12009l() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudMediaResponse> call, C39533e0<CloudMediaResponse> response) {
            if (response.m160417g()) {
                TeacherUnitCourseViewModel.this.f41272k.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudMediaResponse> call, Throwable t11) {
        }
    }

    /* renamed from: C */
    private String m46183C() {
        ArrayList<Clazz> arrayList = this.f41263b.clazzList;
        String str = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Clazz clazz = arrayList.get(i11);
                str = i11 == arrayList.size() - 1 ? str + clazz.f23564id : str + clazz.f23564id + ",";
            }
        }
        return str;
    }

    /* renamed from: O */
    private List<HeaderItem> m46184O() {
        ArrayList arrayList = new ArrayList();
        HeaderItem headerItem = new HeaderItem(getApplication().getResources().getString(C8207R.string.course_ppt), C8207R.drawable.course_teacher_ppt);
        HeaderItem headerItem2 = new HeaderItem(getApplication().getResources().getString(C8207R.string.course_chapter), C8207R.drawable.course_chapter_teacher);
        HeaderItem headerItem3 = new HeaderItem(getApplication().getResources().getString(C8207R.string.course_teacher_resource), C8207R.drawable.course_resources_teacher);
        HeaderItem headerItem4 = new HeaderItem(getApplication().getResources().getString(C8207R.string.course_homework), C8207R.drawable.course_homework_teacher);
        arrayList.add(headerItem);
        arrayList.add(headerItem2);
        CourseAuthority courseAuthority = this.f41276o;
        if (courseAuthority != null) {
            if (courseAuthority.getInformation() == 1) {
                arrayList.add(headerItem3);
            }
            if (this.f41276o.getHomework() == 1) {
                arrayList.add(headerItem4);
            }
        }
        return arrayList;
    }

    /* renamed from: c0 */
    private boolean m46188c0() {
        return this.f41277p == 1;
    }

    /* renamed from: A */
    public final List<UnitCourseItem> m46203A(List<CourseUnit> listUnit, int foldIndex) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listUnit.size(); i11++) {
            CourseUnit courseUnit = listUnit.get(i11);
            UnitCourseItem unitCourseItem = new UnitCourseItem();
            unitCourseItem.setType(153);
            if (i11 == foldIndex) {
                courseUnit.setFold(false);
            } else {
                courseUnit.setFold(true);
            }
            courseUnit.setChildList(m46184O());
            unitCourseItem.setUnit(courseUnit);
            arrayList.add(unitCourseItem);
        }
        return arrayList;
    }

    /* renamed from: A0 */
    public void m46204A0(CourseUnit unit) {
        int iIndexOf;
        Iterator<UnitCourseItem> it = this.f41265d.iterator();
        while (true) {
            if (!it.hasNext()) {
                iIndexOf = 0;
                break;
            }
            UnitCourseItem next = it.next();
            if (next.getType() == 153) {
                next.getUnit().setFold(true);
            } else if (next.getType() == 257) {
                iIndexOf = this.f41265d.indexOf(next);
                break;
            }
        }
        UnitCourseItem unitCourseItem = new UnitCourseItem();
        unit.setFold(false);
        unit.setChildList(m46184O());
        unitCourseItem.setType(153);
        unitCourseItem.setUnit(unit);
        this.f41265d.add(iIndexOf, unitCourseItem);
        this.f41267f.postValue(this.f41265d);
    }

    /* renamed from: B */
    public MediatorLiveData<CourseAuthority> m46205B() {
        return this.f41271j;
    }

    /* renamed from: B0 */
    public final void m46206B0() {
        Iterator<UnitCourseItem> it = this.f41265d.iterator();
        while (it.hasNext()) {
            if (it.next().getType() == 256) {
                it.remove();
            }
        }
        Iterator<Clazz> it2 = this.f41263b.clazzList.iterator();
        while (it2.hasNext()) {
            Clazz next = it2.next();
            UnitCourseItem unitCourseItem = new UnitCourseItem();
            unitCourseItem.setClazz(next);
            unitCourseItem.setType(256);
            this.f41265d.add(unitCourseItem);
        }
        if (m46188c0()) {
            Iterator<UnitCourseItem> it3 = this.f41264c.iterator();
            while (it3.hasNext()) {
                if (it3.next().getType() == 256) {
                    it3.remove();
                }
            }
            Iterator<Clazz> it4 = this.f41263b.clazzList.iterator();
            while (it4.hasNext()) {
                Clazz next2 = it4.next();
                UnitCourseItem unitCourseItem2 = new UnitCourseItem();
                unitCourseItem2.setClazz(next2);
                unitCourseItem2.setType(256);
                this.f41264c.add(unitCourseItem2);
            }
            m46211E0(this.f41278q);
        }
    }

    /* renamed from: C0 */
    public void m46207C0() {
        Clazz clazz;
        Clazz clazz2;
        Iterator<UnitCourseItem> it = this.f41265d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UnitCourseItem next = it.next();
            if (next.getType() == 256 && (clazz2 = this.f41275n) != null && Objects.equals(clazz2.f23564id, next.getClazz().f23564id)) {
                it.remove();
                break;
            }
        }
        if (m46188c0()) {
            Iterator<UnitCourseItem> it2 = this.f41264c.iterator();
            while (it.hasNext()) {
                UnitCourseItem next2 = it2.next();
                if (next2.getType() == 256 && (clazz = this.f41275n) != null && Objects.equals(clazz.f23564id, next2.getClazz().f23564id)) {
                    it2.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: D0 */
    public final void m46209D0(List<CourseUnit> listUnit) {
        Iterator<UnitCourseItem> it = this.f41265d.iterator();
        while (it.hasNext()) {
            if (it.next().getType() == 153) {
                it.remove();
            }
        }
        Iterator<UnitCourseItem> it2 = this.f41265d.iterator();
        while (it2.hasNext()) {
            if (it2.next().getType() == 153) {
                it2.remove();
            }
        }
        List<UnitCourseItem> listM46203A = m46203A(listUnit, listUnit.size() - 1);
        if (!m46188c0()) {
            this.f41265d.addAll(0, listM46203A);
        } else {
            this.f41264c.addAll(0, listM46203A);
            m46211E0(this.f41278q);
        }
    }

    /* renamed from: E */
    public Course m46210E() {
        return this.f41263b;
    }

    /* renamed from: F */
    public CourseAuthority m46212F() {
        return this.f41276o;
    }

    /* renamed from: F0 */
    public void m46213F0(List<UnitCourseItem> list) {
        this.f41265d.clear();
        this.f41264c.clear();
        this.f41264c.addAll(list);
        this.f41264c.add(m46263z());
        Iterator<Clazz> it = this.f41263b.clazzList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            UnitCourseItem unitCourseItem = new UnitCourseItem();
            unitCourseItem.setClazz(next);
            unitCourseItem.setType(256);
            this.f41264c.add(unitCourseItem);
        }
        this.f41265d.addAll(this.f41264c);
        if (m46188c0()) {
            m46211E0(this.f41278q);
        }
    }

    /* renamed from: G */
    public void m46214G(LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<CourseAuthority> liveDataM44637h = this.f41262a.m44637h(C8104e.m30969l().m30979m(), this.f41263b.f23564id, owner, callback);
        this.f41271j.addSource(liveDataM44637h, new C12008k(liveDataM44637h));
    }

    /* renamed from: H */
    public final void m46215H(LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<C32518b<Data<Course>>> liveDataM44635f = this.f41262a.m44635f(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid(), this.f41263b.f23564id, owner, callback);
        this.f41268g.addSource(liveDataM44635f, new C12003f(liveDataM44635f));
    }

    /* renamed from: I */
    public MediatorLiveData<Course> m46216I() {
        return this.f41268g;
    }

    /* renamed from: J */
    public void m46217J(LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<C32518b<TDataList<CourseUnit>>> liveDataM44638j = this.f41262a.m44638j(this.f41263b.f23564id, owner, callback);
        this.f41267f.addSource(liveDataM44638j, new C12005h(liveDataM44638j));
    }

    /* renamed from: K */
    public MediatorLiveData<Boolean> m46218K() {
        return this.f41273l;
    }

    /* renamed from: L */
    public Clazz m46219L() {
        return this.f41275n;
    }

    /* renamed from: M */
    public MediatorLiveData<C32518b<CourseBaseResponse>> m46220M() {
        return this.f41270i;
    }

    /* renamed from: N */
    public MediatorLiveData<Data> m46221N() {
        return this.f41274m;
    }

    /* renamed from: Q */
    public MediatorLiveData<C32518b<DataModel<CourseQrCode>>> m46223Q() {
        return this.f41269h;
    }

    /* renamed from: R */
    public List<UnitCourseItem> m46224R() {
        return this.f41266e;
    }

    /* renamed from: S */
    public List<UnitCourseItem> m46225S() {
        return this.f41265d;
    }

    /* renamed from: T */
    public final List<UnitCourseItem> m46226T() {
        this.f41265d.clear();
        this.f41264c.clear();
        Iterator<Clazz> it = this.f41263b.clazzList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            UnitCourseItem unitCourseItem = new UnitCourseItem();
            unitCourseItem.setClazz(next);
            unitCourseItem.setType(256);
            this.f41264c.add(unitCourseItem);
        }
        this.f41265d.addAll(this.f41264c);
        if (m46188c0()) {
            m46211E0(this.f41278q);
        }
        return this.f41265d;
    }

    /* renamed from: U */
    public void m46227U(List<CourseUnit> listUnit) {
        this.f41265d.clear();
        this.f41264c.clear();
        List<UnitCourseItem> listM46203A = m46203A(listUnit, 0);
        UnitCourseItem unitCourseItemM46263z = m46263z();
        this.f41264c.addAll(listM46203A);
        this.f41264c.add(unitCourseItemM46263z);
        Iterator<Clazz> it = this.f41263b.clazzList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            UnitCourseItem unitCourseItem = new UnitCourseItem();
            unitCourseItem.setClazz(next);
            unitCourseItem.setType(256);
            this.f41264c.add(unitCourseItem);
        }
        this.f41265d.addAll(this.f41264c);
        if (m46188c0()) {
            m46211E0(this.f41278q);
        }
    }

    /* renamed from: V */
    public final List<UnitCourseItem> m46228V() {
        ArrayList arrayList = new ArrayList();
        for (UnitCourseItem unitCourseItem : this.f41265d) {
            if (unitCourseItem.getType() == 153) {
                arrayList.add(unitCourseItem);
            }
        }
        return arrayList;
    }

    /* renamed from: W */
    public MediatorLiveData<List<UnitCourseItem>> m46229W() {
        return this.f41267f;
    }

    /* renamed from: X */
    public boolean m46230X() {
        Iterator<UnitCourseItem> it = this.f41265d.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getType() == 153) {
                i11++;
            }
        }
        return i11 > 1;
    }

    /* renamed from: Y */
    public MediatorLiveData<CloudMediaResponse> m46231Y() {
        return this.f41272k;
    }

    /* renamed from: b0 */
    public void m46234b0(Fragment fragment, int requestCode) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35143b.m139387l(this.f41263b.f23564id));
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(fragment.getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: d0 */
    public void m46235d0() {
        C11594o0 c11594o0 = this.f41262a;
        Course course = this.f41263b;
        c11594o0.m44639k(course.f23564id, course.isMirror, course.fid, m46183C());
    }

    /* renamed from: f0 */
    public void m46236f0(Activity activity, CourseUnit unit) {
        Intent intent = new Intent(activity, (Class<?>) TeacherCourseKnowledgeActivity.class);
        C12265d.m47318b().m47322e("course", this.f41263b);
        intent.putExtra("authority", this.f41276o);
        intent.putExtra("role", this.f41263b.role);
        intent.putExtra("unitId", unit.getUnitId());
        intent.putExtra("personId", this.f41263b.personid);
        activity.startActivity(intent);
    }

    /* renamed from: g0 */
    public void m46237g0(Activity activity, Clazz clazz) {
        Intent intent = new Intent(activity, (Class<?>) ClassTaskActivity.class);
        C12265d.m47318b().m47322e("course", this.f41263b);
        C12265d.m47318b().m47322e("clazz", clazz);
        intent.putExtra("courseAuthority", this.f41276o);
        activity.startActivity(intent);
    }

    /* renamed from: h0 */
    public void m46238h0(Fragment fragment, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) ClazzSortActivity.class);
        intent.putExtra("courseid", this.f41263b.f23564id);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: j0 */
    public void m46240j0(Fragment fragment, int requestCode) {
        if (this.f41263b.isMirror == 1) {
            C22674c.m90873d(fragment, "", String.format(C40492a.m164765f0(), this.f41263b.f23564id));
            return;
        }
        Intent intent = new Intent(fragment.getContext(), (Class<?>) CourseManageActivity.class);
        intent.putExtra("authority", this.f41276o);
        intent.putExtra("course", (Parcelable) this.f41263b);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: k0 */
    public void m46241k0(Clazz clazz, String courseId) {
        LiveData<C32518b<DataModel<CourseQrCode>>> liveDataM44636g = this.f41262a.m44636g(clazz, courseId);
        this.f41269h.addSource(liveDataM44636g, new C12006i(liveDataM44636g));
    }

    /* renamed from: m0 */
    public void m46242m0(Activity activity, CourseUnit unit) {
        String str;
        ArrayList<Clazz> arrayList = this.f41263b.clazzList;
        String str2 = (arrayList == null || arrayList.isEmpty()) ? "" : this.f41263b.clazzList.get(0).f23564id;
        if (this.f41263b.isMirror == 1) {
            str = String.format(C40492a.m164791k1(), this.f41263b.f23564id, str2);
        } else {
            String strM164721V1 = C40492a.m164721V1();
            Course course = this.f41263b;
            str = String.format(strM164721V1, course.f23564id, str2, course.personid);
        }
        C22674c.m90871b(activity, activity.getResources().getString(C8207R.string.course_statistics), str);
    }

    /* renamed from: n0 */
    public void m46243n0(Activity activity, CourseUnit unit) {
        Course course = this.f41263b;
        activity.startActivity(C14125v.m54290e(activity, null, course.bbsid, null, course, 1, -1, course.clazzList));
    }

    /* renamed from: p0 */
    public void m46245p0(Activity activity) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86631C5(this.f41263b.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        activity.startActivity(intent);
    }

    /* renamed from: q0 */
    public void m46246q0(Activity activity, CourseUnit unit) {
        ArrayList<Clazz> arrayList = this.f41263b.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6518a.m23606k(activity, "请先新建班级").m23623s();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("kw", "");
        C12265d.m47318b().m47322e("course", this.f41263b);
        bundle.putSerializable("isMirror", Integer.valueOf(this.f41263b.isMirror));
        bundle.putParcelableArrayList("clazzList", C6932e.m25622d(this.f41263b));
        C8107h.m31046a(activity, NoticeListFragment.class, bundle);
    }

    /* renamed from: r */
    public void m46247r(Activity activity, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f41263b.f23564id);
        bundle.putString("title", activity.getString(C8207R.string.create_class_title));
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: r0 */
    public void m46248r0(Activity activity, CourseUnit unit) {
        Intent intent = new Intent(activity, (Class<?>) ClassPPTActivity.class);
        C12265d.m47318b().m47322e("course", this.f41263b);
        intent.putExtra("unitId", unit.getUnitId());
        activity.startActivity(intent);
    }

    /* renamed from: s */
    public void m46249s(Fragment fragment, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) AddUnitActivity.class);
        intent.putExtra("course", (Parcelable) this.f41263b);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: s0 */
    public void m46250s0(Activity activity, CourseUnit unit) {
        Course course = this.f41263b;
        if (course.isMirror == 1) {
            C22674c.m90871b(activity, "", C35143b.m139392q(course.f23564id, "", "t"));
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) TeacherCourseDataActivity.class);
        intent.putExtra("courseId", this.f41263b.f23564id);
        intent.putExtra(TeacherCourseDataActivity.f23045c, this.f41263b.mappingcourseid);
        intent.putExtra("courseName", this.f41263b.name);
        intent.putExtra(TeacherCourseDataActivity.f23046d, this.f41263b.personid);
        intent.putExtra("unitId", unit.getUnitId());
        activity.startActivity(intent);
    }

    /* renamed from: t */
    public void m46251t(CourseUnit unit, boolean isFold) {
        for (UnitCourseItem unitCourseItem : this.f41265d) {
            if (unitCourseItem.getType() == 153) {
                CourseUnit unit2 = unitCourseItem.getUnit();
                if (isFold) {
                    unit2.setFold(isFold);
                } else if (Objects.equals(unit.getUnitId(), unit2.getUnitId())) {
                    unit2.setFold(isFold);
                } else {
                    unit2.setFold(true);
                }
            }
        }
    }

    /* renamed from: t0 */
    public void m46252t0(Activity activity, CloudMediaResponse cloudMediaResponse) {
        String hd2;
        if (cloudMediaResponse != null) {
            CloudVideoObject data = cloudMediaResponse.getData();
            Intent intent = new Intent(activity, (Class<?>) ExtendPlayerActivity.class);
            if (data != null) {
                hd2 = data.getHd();
                if (C26117w.m106867s(hd2)) {
                    hd2 = data.getSd();
                }
            } else {
                hd2 = "";
            }
            if (C26117w.m106867s(hd2)) {
                C6518a.m23606k(activity, "获取视频播放地址出错！").m23623s();
                return;
            }
            VideoItem videoItemM46253u = m46253u(hd2);
            Bundle bundle = new Bundle();
            bundle.putParcelable("videoItem", videoItemM46253u);
            bundle.putBoolean("videoCompleteExist", true);
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }
    }

    /* renamed from: u */
    public final VideoItem m46253u(String hdUrl) {
        VideoItem videoItem = new VideoItem((String) null);
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(hdUrl);
        clarityItem.setClarityString(C8104e.m30969l().m30979m().getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName("");
        return videoItem;
    }

    /* renamed from: u0 */
    public void m46254u0(LifecycleOwner owner, InterfaceC22118e callback) {
        this.f41267f.addSource(this.f41262a.m44640l(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid(), this.f41263b.f23564id, owner, callback), new C12004g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public void m46255v(Activity activity, InterfaceC22118e callback) {
        LiveData<C32518b<Result>> liveDataM44633d = this.f41262a.m44633d(this.f41263b.f23564id, (LifecycleOwner) activity, callback);
        this.f41273l.addSource(liveDataM44633d, new C11999b(liveDataM44633d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v0 */
    public void m46256v0(Activity owner, InterfaceC22118e callback) {
        LiveData<C32518b<TDataList<CourseUnit>>> liveDataM44638j = this.f41262a.m44638j(this.f41263b.f23564id, (LifecycleOwner) owner, callback);
        this.f41267f.addSource(liveDataM44638j, new C12000c(liveDataM44638j));
    }

    /* renamed from: w */
    public void m46257w(String clazzId, LifecycleOwner owner, InterfaceC22118e callback) {
        this.f41270i.addSource(this.f41262a.m44634e(this.f41263b.f23564id, clazzId, owner, callback), new C12007j());
    }

    /* renamed from: w0 */
    public void m46258w0(Activity activity, Clazz clazz) {
        Intent intent = new Intent(activity, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f41263b.f23564id);
        bundle.putString("clazzid", clazz.f23564id);
        bundle.putString("clazzname", clazz.name);
        bundle.putString("title", activity.getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    /* renamed from: x */
    public void m46259x(Activity activity, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) TeacherUnitSearchActivity.class);
        intent.putExtra("course", (Parcelable) this.f41263b);
        intent.putExtra(C0164d.f693a, 31);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: x0 */
    public void m46260x0(Course course) {
        this.f41263b = course;
    }

    /* renamed from: y */
    public void m46261y(Fragment fragment, CourseUnit item, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) EditUnitActivity.class);
        intent.putExtra("course", (Parcelable) this.f41263b);
        intent.putExtra("unit", item);
        intent.putParcelableArrayListExtra("list", (ArrayList) m46228V());
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: y0 */
    public void m46262y0(Clazz clazz) {
        this.f41275n = clazz;
    }

    /* renamed from: z */
    public final UnitCourseItem m46263z() {
        UnitCourseItem unitCourseItem = new UnitCourseItem();
        unitCourseItem.setType(257);
        unitCourseItem.setUnit(new CourseUnit("-1", getApplication().getString(C8207R.string.teache_unit_clazz_label)));
        return unitCourseItem;
    }

    /* renamed from: z0 */
    public void m46264z0(int from) {
        this.f41277p = from;
    }

    public TeacherUnitCourseViewModel(@NonNull Application application) {
        super(application);
        this.f41264c = new ArrayList();
        this.f41265d = new ArrayList();
        this.f41266e = new ArrayList();
        this.f41267f = new MediatorLiveData<>();
        this.f41268g = new MediatorLiveData<>();
        this.f41269h = new MediatorLiveData<>();
        this.f41270i = new MediatorLiveData<>();
        this.f41271j = new MediatorLiveData<>();
        this.f41272k = new MediatorLiveData<>();
        this.f41273l = new MediatorLiveData<>();
        this.f41274m = new MediatorLiveData<>();
        this.f41262a = C11594o0.m44630i();
    }

    /* renamed from: D */
    public void m46208D(LifecycleOwner owner, InterfaceC22118e callback) {
        if (System.currentTimeMillis() - C33967m.m137206m(C8104e.m30969l().m30979m(), "course", "last_update_cookie", 0L) > 1800000) {
            C40268c.f146638e = false;
        }
        if (!C40268c.f146638e) {
            Course course = this.f41263b;
            if (course.isMirror == 1) {
                this.f41262a.m44632c(course).observe(owner, new C12001d(owner, callback));
                return;
            } else {
                this.f41262a.m44631b().observe(owner, new C12002e(owner, callback));
                return;
            }
        }
        m46215H(owner, callback);
    }

    /* renamed from: E0 */
    public void m46211E0(String keyWord) {
        if (C26117w.m106867s(keyWord)) {
            return;
        }
        this.f41278q = keyWord;
        this.f41266e.clear();
        int i11 = -1;
        for (UnitCourseItem unitCourseItem : this.f41264c) {
            if (unitCourseItem.getType() == 153) {
                if (unitCourseItem.getUnit().getUnitName().contains(keyWord)) {
                    this.f41266e.add(unitCourseItem);
                }
            } else if (unitCourseItem.getType() == 256 && unitCourseItem.getClazz().name.contains(keyWord)) {
                i11++;
                if (i11 == 0) {
                    if (this.f41266e.isEmpty()) {
                        this.f41266e.add(m46263z());
                    } else {
                        List<UnitCourseItem> list = this.f41266e;
                        list.add(list.size(), m46263z());
                    }
                }
                this.f41266e.add(unitCourseItem);
            }
        }
        for (int i12 = 0; i12 < this.f41266e.size(); i12++) {
            if (this.f41266e.get(i12).getType() == 153) {
                if (i12 == 0) {
                    this.f41266e.get(i12).getUnit().setFold(false);
                } else {
                    this.f41266e.get(i12).getUnit().setFold(true);
                }
            }
        }
        this.f41265d.clear();
        this.f41265d.addAll(this.f41266e);
        this.f41267f.postValue(this.f41265d);
    }

    /* renamed from: P */
    public final void m46222P() {
        try {
            Course course = (Course) C41243d.m166798a().m107935r(C33967m.m137208o(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + f41261r, this.f41263b.f23564id, ""), Course.class);
            if (course != null) {
                this.f41263b = course;
                this.f41268g.postValue(course);
            } else {
                this.f41268g.postValue(this.f41263b);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f41268g.postValue(null);
        }
    }

    /* renamed from: Z */
    public void m46232Z() {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new C11998a()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140551b0(AccountManager.m97946E().m97969F().getPuid(), "", this.f41263b.objectid).mo160392i(new C12009l());
    }

    /* renamed from: a0 */
    public final void m46233a0(C32518b<String> apiResponse, LifecycleOwner owner, InterfaceC22118e callback) {
        if (!apiResponse.m132375f()) {
            if (apiResponse.m132376g()) {
                if (!C26117w.m106867s(apiResponse.f125855c)) {
                    try {
                        if (new JSONObject(apiResponse.f125855c).optBoolean("result")) {
                            if (!C40268c.f146638e) {
                                C40268c.f146638e = true;
                                C33967m.m137218y(C8104e.m30969l().m30979m(), "course", "last_update_cookie", System.currentTimeMillis());
                            }
                            m46215H(owner, callback);
                            return;
                        }
                        m46222P();
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        m46222P();
                        return;
                    }
                }
                m46222P();
                return;
            }
            if (apiResponse.m132373d()) {
                m46222P();
            }
        }
    }

    /* renamed from: i0 */
    public void m46239i0(Activity activity, CourseUnit unit) {
        C22674c.m90871b(activity, "已发放", String.format(C40492a.m164674J2(), this.f41263b.f23564id));
    }

    /* renamed from: o0 */
    public void m46244o0(Activity activity, CourseUnit unit) {
        C22674c.m90871b(activity, "", String.format(C40492a.m164682L2(), this.f41263b.f23564id));
    }
}
