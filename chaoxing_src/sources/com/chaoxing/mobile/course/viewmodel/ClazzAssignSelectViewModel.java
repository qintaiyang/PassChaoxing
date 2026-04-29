package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.course.persistence.C11590m0;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.mobile.fanya.persistence.C12312f;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzAssignSelectViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<CourseManageItem>> f41054a;

    /* renamed from: b */
    public List<CourseManageItem> f41055b;

    /* renamed from: c */
    public List<CourseManageItem> f41056c;

    /* renamed from: d */
    public int f41057d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.ClazzAssignSelectViewModel$a */
    public class C11947a implements Observer<List<CourseManageItem>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41058a;

        public C11947a(final LiveData val$liveData) {
            this.f41058a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CourseManageItem> courseManageItems) {
            ClazzAssignSelectViewModel.this.f41054a.removeSource(this.f41058a);
            if (courseManageItems == null) {
                ClazzAssignSelectViewModel.this.f41054a.setValue(null);
                return;
            }
            ClazzAssignSelectViewModel.this.f41055b.clear();
            ClazzAssignSelectViewModel.this.f41055b.addAll(courseManageItems);
            ClazzAssignSelectViewModel clazzAssignSelectViewModel = ClazzAssignSelectViewModel.this;
            clazzAssignSelectViewModel.f41057d = clazzAssignSelectViewModel.m45919e();
            ClazzAssignSelectViewModel.this.f41054a.setValue(ClazzAssignSelectViewModel.this.f41055b);
        }
    }

    /* renamed from: e */
    public final int m45919e() {
        Iterator<CourseManageItem> it = this.f41055b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int type = it.next().getType();
            if (type != 17922 && type != 17923) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: h */
    public final String m45922h() {
        if (!this.f41056c.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (CourseManageItem courseManageItem : this.f41055b) {
                if (this.f41056c.contains(courseManageItem)) {
                    arrayList.add(courseManageItem);
                }
            }
            this.f41056c = arrayList;
            StringBuilder sb2 = new StringBuilder();
            Iterator<CourseManageItem> it = this.f41056c.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getCourseTeacher().getPersonId());
                sb2.append(",");
            }
            int iLastIndexOf = sb2.lastIndexOf(",");
            if (iLastIndexOf > 0) {
                return sb2.substring(0, iLastIndexOf);
            }
            try {
                return URLEncoder.encode(sb2.toString(), "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        return "";
    }

    /* renamed from: i */
    public List<CourseManageItem> m45923i() {
        return this.f41056c;
    }

    /* renamed from: j */
    public List<CourseManageItem> m45924j() {
        return this.f41055b;
    }

    /* renamed from: k */
    public LiveData<List<CourseManageItem>> m45925k() {
        return this.f41054a;
    }

    /* renamed from: l */
    public void m45926l(List<String> selectIds) {
        if (selectIds == null || selectIds.isEmpty()) {
            return;
        }
        this.f41056c.clear();
        for (CourseManageItem courseManageItem : this.f41055b) {
            if (courseManageItem.getCourseTeacher() != null) {
                String userId = courseManageItem.getCourseTeacher().getUserId();
                if (!C26117w.m106867s(userId) && selectIds.contains(userId)) {
                    this.f41056c.add(courseManageItem);
                }
            }
        }
    }

    /* renamed from: n */
    public boolean m45928n() {
        return this.f41056c.size() == this.f41057d;
    }

    public ClazzAssignSelectViewModel(@NonNull Application application) {
        super(application);
        this.f41054a = new MediatorLiveData<>();
        this.f41055b = new ArrayList();
        this.f41056c = new ArrayList();
    }

    /* renamed from: f */
    public LiveData<C32518b<Result>> m45920f(String str) {
        String strM45922h = m45922h();
        return C11590m0.m44589i().m44590b(0, str, !C26117w.m106867s(strM45922h) ? 1 : 0, strM45922h);
    }

    /* renamed from: g */
    public void m45921g(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<List<CourseManageItem>> liveDataM47556d = C12312f.m47554c(C8104e.m30969l().m30979m()).m47556d(courseId, owner, callback);
        this.f41054a.addSource(liveDataM47556d, new C11947a(liveDataM47556d));
    }

    /* renamed from: m */
    public void m45927m() {
        if (m45928n()) {
            this.f41056c.clear();
            return;
        }
        this.f41056c.clear();
        for (CourseManageItem courseManageItem : this.f41055b) {
            int type = courseManageItem.getType();
            if (type != 17922 && type != 17923) {
                this.f41056c.add(courseManageItem);
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
