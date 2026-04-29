package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.UnitCourseItem;
import com.chaoxing.mobile.course.p225ui.EditUnitActivity;
import com.chaoxing.mobile.course.persistence.C11558a0;
import com.chaoxing.mobile.study.model.Data;
import de.C32518b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditUnitViewModel extends AndroidViewModel {

    /* renamed from: a */
    public Course f41164a;

    /* renamed from: b */
    public CourseUnit f41165b;

    /* renamed from: c */
    public List<UnitCourseItem> f41166c;

    /* renamed from: d */
    public C11558a0 f41167d;

    /* renamed from: e */
    public MediatorLiveData<Data> f41168e;

    /* renamed from: f */
    public MediatorLiveData<Data> f41169f;

    /* renamed from: g */
    public List<CourseUnit> f41170g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.EditUnitViewModel$a */
    public class C11976a implements Observer<C32518b<Data>> {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f41171a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f41172b;

        public C11976a(final CourseUnit val$item, final LiveData val$deleteLiveData) {
            this.f41171a = val$item;
            this.f41172b = val$deleteLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (apiResponse.f125855c.getResult() == 1) {
                        EditUnitViewModel.this.m46060q(this.f41171a);
                    }
                    EditUnitViewModel.this.f41168e.removeSource(this.f41172b);
                    EditUnitViewModel.this.f41168e.postValue(apiResponse.f125855c);
                    return;
                }
                if (apiResponse.m132373d()) {
                    EditUnitViewModel.this.f41168e.removeSource(this.f41172b);
                    EditUnitViewModel.this.f41168e.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.EditUnitViewModel$b */
    public class C11977b implements Observer<C32518b<Data>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41174a;

        public C11977b(final LiveData val$addUnitLiveData) {
            this.f41174a = val$addUnitLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    EditUnitViewModel.this.m46061r();
                    EditUnitViewModel.this.f41169f.removeSource(this.f41174a);
                    EditUnitViewModel.this.f41169f.postValue(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    EditUnitViewModel.this.f41169f.removeSource(this.f41174a);
                    EditUnitViewModel.this.f41169f.postValue(null);
                }
            }
        }
    }

    /* renamed from: e */
    public void m46048e(EditUnitActivity activity, CourseUnit item) {
        LiveData<C32518b<Data>> liveDataM44294a = this.f41167d.m44294a(this.f41164a.f23564id, item.getUnitId());
        this.f41168e.addSource(liveDataM44294a, new C11976a(item, liveDataM44294a));
    }

    /* renamed from: f */
    public void m46049f(EditUnitActivity addUnitActivity) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("courseid", this.f41164a.f23564id);
        map.put("unitids", m46052i());
        LiveData<C32518b<Data>> liveDataM44295b = this.f41167d.m44295b(map);
        this.f41169f.addSource(liveDataM44295b, new C11977b(liveDataM44295b));
    }

    /* renamed from: g */
    public Course m46050g() {
        return this.f41164a;
    }

    /* renamed from: h */
    public MediatorLiveData<Data> m46051h() {
        return this.f41168e;
    }

    /* renamed from: i */
    public final String m46052i() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (CourseUnit courseUnit : this.f41170g) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("unitName", courseUnit.getUnitName());
                jSONObject.put("unitId", courseUnit.getUnitId());
                jSONArray.put(jSONObject);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: j */
    public MediatorLiveData<Data> m46053j() {
        return this.f41169f;
    }

    /* renamed from: k */
    public List<UnitCourseItem> m46054k() {
        return this.f41166c;
    }

    /* renamed from: l */
    public CourseUnit m46055l() {
        return this.f41165b;
    }

    /* renamed from: m */
    public void m46056m(List<CourseUnit> changeList) {
        this.f41170g.clear();
        this.f41170g.addAll(changeList);
    }

    /* renamed from: n */
    public void m46057n(Course course) {
        this.f41164a = course;
    }

    /* renamed from: o */
    public void m46058o(CourseUnit unit) {
        this.f41165b = unit;
    }

    /* renamed from: p */
    public void m46059p(List<UnitCourseItem> list) {
        this.f41166c = list;
    }

    /* renamed from: q */
    public final void m46060q(CourseUnit unit) {
        Iterator<UnitCourseItem> it = this.f41166c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UnitCourseItem next = it.next();
            if (Objects.equals(unit.getUnitId(), next.getUnit().getUnitId())) {
                if (!next.getUnit().isFold()) {
                    this.f41166c.get(0).getUnit().setFold(false);
                }
                it.remove();
            }
        }
        for (CourseUnit courseUnit : this.f41170g) {
            if (Objects.equals(unit.getUnitId(), courseUnit.getUnitId())) {
                this.f41170g.remove(courseUnit);
            }
        }
    }

    /* renamed from: r */
    public final void m46061r() {
        for (CourseUnit courseUnit : this.f41170g) {
            for (UnitCourseItem unitCourseItem : this.f41166c) {
                if (Objects.equals(courseUnit.getUnitId(), unitCourseItem.getUnit().getUnitId())) {
                    unitCourseItem.getUnit().setUnitName(courseUnit.getUnitName());
                }
            }
        }
    }

    public EditUnitViewModel(@NonNull Application application) {
        super(application);
        this.f41168e = new MediatorLiveData<>();
        this.f41169f = new MediatorLiveData<>();
        this.f41170g = new ArrayList();
        this.f41167d = C11558a0.m44293c();
    }
}
