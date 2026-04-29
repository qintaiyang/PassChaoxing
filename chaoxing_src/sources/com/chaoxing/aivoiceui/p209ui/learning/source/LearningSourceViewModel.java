package com.chaoxing.aivoiceui.p209ui.learning.source;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.platform.learning.LearningAnalysisData;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aicore.platform.learning.model.LearningSpecialTopic;
import com.chaoxing.aicore.platform.learning.repository.C5850e;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceViewModel;
import java.util.ArrayList;
import java.util.List;
import p042b6.C2884d;
import p956t4.C40175r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourceViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MutableLiveData<List<LearningSource>> f18650a;

    /* renamed from: b */
    public final MutableLiveData<List<LearningSource>> f18651b;

    /* renamed from: c */
    public final MediatorLiveData<List<LearningSpecial>> f18652c;

    /* renamed from: d */
    public final MutableLiveData<Object> f18653d;

    /* renamed from: e */
    public final List<LearningSource> f18654e;

    /* renamed from: f */
    public final List<LearningSource> f18655f;

    /* renamed from: g */
    public final List<LearningSpecial> f18656g;

    /* renamed from: d */
    public static LearningSource m21818d(List<LearningSource> list, LearningSpecial learningSpecial) {
        if (list != null && learningSpecial != null) {
            for (LearningSource learningSource : list) {
                if (TextUtils.equals(learningSource.getDataSourceType(), learningSpecial.getDataSourceType())) {
                    return learningSource;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m21815a(LearningSourceViewModel learningSourceViewModel, LiveData liveData, LearningRobot learningRobot, C40175r c40175r) {
        learningSourceViewModel.f18652c.removeSource(liveData);
        if (!c40175r.m163307e() || c40175r.m163305a() == null || ((LearningDataModel) c40175r.m163305a()).getData() == null) {
            learningSourceViewModel.f18652c.postValue(null);
            return;
        }
        List<LearningSpecial> list = (List) ((LearningDataModel) c40175r.m163305a()).getData();
        learningSourceViewModel.m21831q(learningRobot, list);
        learningSourceViewModel.f18652c.postValue(list);
    }

    /* renamed from: c */
    public static List<LearningSpecial> m21817c(List<LearningSpecialTopic> list, String str, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            LearningSpecialTopic learningSpecialTopic = list.get(i12);
            learningSpecialTopic.setLevel(i11);
            boolean z11 = true;
            if (i11 <= 1 || i12 != list.size() - 1 || !learningSpecialTopic.isHasChild()) {
                z11 = false;
            }
            learningSpecialTopic.setEnd(z11);
            LearningSpecial learningSpecial = new LearningSpecial(learningSpecialTopic);
            learningSpecial.setDataSourceType(str);
            arrayList.add(learningSpecial);
        }
        return arrayList;
    }

    /* renamed from: f */
    public void m21820f(String str) {
        List<LearningSource> arrayList;
        this.f18654e.clear();
        LearningRobot learningRobotM3991j = C2884d.m3983g().m3991j(str);
        if (learningRobotM3991j != null) {
            arrayList = learningRobotM3991j.getLearningDataSource();
            LearningAnalysisData curAnaData = learningRobotM3991j.getCurAnaData();
            if (curAnaData.m19549d() != null) {
                this.f18654e.add(curAnaData.m19549d());
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f18650a.postValue(arrayList);
    }

    /* renamed from: g */
    public List<LearningSource> m21821g() {
        return this.f18654e;
    }

    /* renamed from: h */
    public LiveData<List<LearningSource>> m21822h() {
        return this.f18650a;
    }

    /* renamed from: i */
    public MutableLiveData<Object> m21823i() {
        return this.f18653d;
    }

    /* renamed from: k */
    public LiveData<List<LearningSpecial>> m21825k() {
        return this.f18652c;
    }

    /* renamed from: l */
    public List<LearningSpecial> m21826l() {
        return this.f18656g;
    }

    /* renamed from: m */
    public void m21827m(String str) {
        List<LearningSource> arrayList;
        this.f18655f.clear();
        LearningRobot learningRobotM3991j = C2884d.m3983g().m3991j(str);
        if (learningRobotM3991j != null) {
            arrayList = learningRobotM3991j.getSpecialDataDataSource();
            LearningSource learningSourceM21818d = m21818d(arrayList, learningRobotM3991j.getCurAnaData().m19550e());
            if (learningSourceM21818d != null) {
                this.f18655f.add(learningSourceM21818d);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f18651b.postValue(arrayList);
    }

    /* renamed from: n */
    public List<LearningSource> m21828n() {
        return this.f18655f;
    }

    /* renamed from: o */
    public LiveData<List<LearningSource>> m21829o() {
        return this.f18651b;
    }

    /* renamed from: q */
    public final void m21831q(LearningRobot learningRobot, List<LearningSpecial> list) {
        int iIndexOf;
        this.f18656g.clear();
        LearningSpecial learningSpecialM19550e = learningRobot.getCurAnaData().m19550e();
        if (learningSpecialM19550e == null || list == null || (iIndexOf = list.indexOf(learningSpecialM19550e)) == -1) {
            return;
        }
        this.f18656g.add(list.get(iIndexOf));
    }

    /* renamed from: r */
    public boolean m21832r(LearningSource learningSource) {
        return this.f18654e.contains(learningSource);
    }

    /* renamed from: s */
    public boolean m21833s(LearningSpecial learningSpecial) {
        return this.f18656g.contains(learningSpecial);
    }

    /* renamed from: t */
    public boolean m21834t(LearningSource learningSource) {
        return this.f18655f.contains(learningSource);
    }

    /* renamed from: u */
    public void m21835u(LearningSource learningSource) {
        this.f18655f.clear();
        this.f18656g.clear();
        this.f18654e.clear();
        this.f18654e.add(learningSource);
        this.f18653d.postValue(learningSource);
    }

    /* renamed from: v */
    public void m21836v(LearningSource learningSource) {
        this.f18654e.clear();
        this.f18655f.clear();
        this.f18655f.add(learningSource);
        this.f18653d.postValue(learningSource);
    }

    /* renamed from: w */
    public void m21837w(LearningSpecial learningSpecial) {
        this.f18654e.clear();
        this.f18656g.clear();
        this.f18656g.add(learningSpecial);
        this.f18653d.postValue(learningSpecial);
    }

    /* renamed from: x */
    public void m21838x(LearningSource learningSource) {
        this.f18654e.remove(learningSource);
        this.f18653d.postValue(learningSource);
    }

    /* renamed from: y */
    public void m21839y(LearningSource learningSource) {
        this.f18655f.remove(learningSource);
        this.f18653d.postValue(learningSource);
    }

    /* renamed from: z */
    public void m21840z(LearningSpecial learningSpecial) {
        this.f18656g.remove(learningSpecial);
        this.f18653d.postValue(learningSpecial);
    }

    public LearningSourceViewModel(@NonNull Application application) {
        super(application);
        this.f18650a = new MutableLiveData<>();
        this.f18651b = new MutableLiveData<>();
        this.f18652c = new MediatorLiveData<>();
        this.f18653d = new MutableLiveData<>();
        this.f18654e = new ArrayList();
        this.f18655f = new ArrayList();
        this.f18656g = new ArrayList();
    }

    /* renamed from: b */
    public static void m21816b(LearningSpecialTopic learningSpecialTopic, List<LearningSpecial> list) {
        if (learningSpecialTopic.getChildrenList() != null && !learningSpecialTopic.getChildrenList().isEmpty()) {
            for (LearningSpecialTopic learningSpecialTopic2 : learningSpecialTopic.getChildrenList()) {
                if (learningSpecialTopic2.isExpand()) {
                    learningSpecialTopic2.setExpand(false);
                    m21816b(learningSpecialTopic2, list);
                }
                list.remove(new LearningSpecial(learningSpecialTopic2));
            }
        }
    }

    /* renamed from: e */
    public List<LearningSourceCategory> m21819e(String str) {
        String string;
        String string2;
        LearningRobot learningRobotM3991j = C2884d.m3983g().m3991j(str);
        LearningSourceCategory learningSourceCategory = new LearningSourceCategory();
        learningSourceCategory.setRobotId(str);
        learningSourceCategory.setCategoryId(LearningSourceCategory.ID_LEARN);
        learningSourceCategory.setTitle(getApplication().getString(C5947R.string.cxai_all_study_data));
        if (learningRobotM3991j != null && !TextUtils.isEmpty(learningRobotM3991j.getLearningDesc())) {
            string = learningRobotM3991j.getLearningDesc();
        } else {
            string = getApplication().getString(C5947R.string.cxai_all_study_data_desc);
        }
        learningSourceCategory.setPrompt(string);
        LearningSourceCategory learningSourceCategory2 = new LearningSourceCategory();
        learningSourceCategory2.setRobotId(str);
        learningSourceCategory2.setCategoryId(LearningSourceCategory.ID_SPECIAL);
        learningSourceCategory2.setTitle(getApplication().getString(C5947R.string.cxai_special_data));
        if (learningRobotM3991j != null && !TextUtils.isEmpty(learningRobotM3991j.getSpecialDesc())) {
            string2 = learningRobotM3991j.getSpecialDesc();
        } else {
            string2 = getApplication().getString(C5947R.string.cxai_please_select_special_data);
        }
        learningSourceCategory2.setPrompt(string2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(learningSourceCategory);
        arrayList.add(learningSourceCategory2);
        return arrayList;
    }

    /* renamed from: j */
    public void m21824j(String str, LearningSource learningSource) {
        final LearningRobot learningRobotM3991j = C2884d.m3983g().m3991j(str);
        if (learningRobotM3991j != null && learningRobotM3991j.getCozeCourse() != null) {
            CozeCourse cozeCourse = learningRobotM3991j.getCozeCourse();
            final LiveData<C40175r<LearningDataModel<List<LearningSpecial>>>> liveDataM19596n = C5850e.m19596n(cozeCourse.getCourseId(), C2884d.m3983g().m3989h(learningRobotM3991j), cozeCourse.getPersonId(), learningSource.getDataSourceType());
            this.f18652c.addSource(liveDataM19596n, new Observer() { // from class: n8.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LearningSourceViewModel.m21815a(this.f139921a, liveDataM19596n, learningRobotM3991j, (C40175r) obj);
                }
            });
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: p */
    public void m21830p(@NonNull LearningSpecial learningSpecial, int i11, List<LearningSpecial> list) {
        String dataSourceType = learningSpecial.getDataSourceType();
        LearningSpecialTopic specialTopic = learningSpecial.getSpecialTopic();
        if (specialTopic.getChildrenList() != null && !specialTopic.getChildrenList().isEmpty()) {
            if (specialTopic.isExpand()) {
                specialTopic.setExpand(false);
                m21816b(specialTopic, list);
            } else {
                specialTopic.setExpand(true);
                list.addAll(i11 + 1, m21817c(specialTopic.getChildrenList(), dataSourceType, specialTopic.getLevel() + 1));
            }
        }
        this.f18654e.clear();
        this.f18656g.clear();
        this.f18656g.add(learningSpecial);
        this.f18653d.postValue(learningSpecial);
    }
}
