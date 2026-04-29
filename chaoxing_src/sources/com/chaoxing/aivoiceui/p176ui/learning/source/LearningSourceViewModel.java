package com.chaoxing.aivoiceui.p176ui.learning.source;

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
import com.chaoxing.aicore.platform.learning.repository.C5324e;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceViewModel;
import java.util.ArrayList;
import java.util.List;
import p019b6.C2607d;
import p352t4.C7271r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourceViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MutableLiveData<List<LearningSource>> f16923a;

    /* renamed from: b */
    public final MutableLiveData<List<LearningSource>> f16924b;

    /* renamed from: c */
    public final MediatorLiveData<List<LearningSpecial>> f16925c;

    /* renamed from: d */
    public final MutableLiveData<Object> f16926d;

    /* renamed from: e */
    public final List<LearningSource> f16927e;

    /* renamed from: f */
    public final List<LearningSource> f16928f;

    /* renamed from: g */
    public final List<LearningSpecial> f16929g;

    /* renamed from: d */
    public static LearningSource m18572d(List<LearningSource> list, LearningSpecial learningSpecial) {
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
    public static /* synthetic */ void m18569a(LearningSourceViewModel learningSourceViewModel, LiveData liveData, LearningRobot learningRobot, C7271r c7271r) {
        learningSourceViewModel.f16925c.removeSource(liveData);
        if (!c7271r.m24407e() || c7271r.m24405a() == null || ((LearningDataModel) c7271r.m24405a()).getData() == null) {
            learningSourceViewModel.f16925c.postValue(null);
            return;
        }
        List<LearningSpecial> list = (List) ((LearningDataModel) c7271r.m24405a()).getData();
        learningSourceViewModel.m18585q(learningRobot, list);
        learningSourceViewModel.f16925c.postValue(list);
    }

    /* renamed from: c */
    public static List<LearningSpecial> m18571c(List<LearningSpecialTopic> list, String str, int i9) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            LearningSpecialTopic learningSpecialTopic = list.get(i10);
            learningSpecialTopic.setLevel(i9);
            boolean z9 = true;
            if (i9 <= 1 || i10 != list.size() - 1 || !learningSpecialTopic.isHasChild()) {
                z9 = false;
            }
            learningSpecialTopic.setEnd(z9);
            LearningSpecial learningSpecial = new LearningSpecial(learningSpecialTopic);
            learningSpecial.setDataSourceType(str);
            arrayList.add(learningSpecial);
        }
        return arrayList;
    }

    /* renamed from: f */
    public void m18574f(String str) {
        List<LearningSource> arrayList;
        this.f16927e.clear();
        LearningRobot learningRobotM1962j = C2607d.m1954g().m1962j(str);
        if (learningRobotM1962j != null) {
            arrayList = learningRobotM1962j.getLearningDataSource();
            LearningAnalysisData curAnaData = learningRobotM1962j.getCurAnaData();
            if (curAnaData.m16289d() != null) {
                this.f16927e.add(curAnaData.m16289d());
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f16923a.postValue(arrayList);
    }

    /* renamed from: g */
    public List<LearningSource> m18575g() {
        return this.f16927e;
    }

    /* renamed from: h */
    public LiveData<List<LearningSource>> m18576h() {
        return this.f16923a;
    }

    /* renamed from: i */
    public MutableLiveData<Object> m18577i() {
        return this.f16926d;
    }

    /* renamed from: k */
    public LiveData<List<LearningSpecial>> m18579k() {
        return this.f16925c;
    }

    /* renamed from: l */
    public List<LearningSpecial> m18580l() {
        return this.f16929g;
    }

    /* renamed from: m */
    public void m18581m(String str) {
        List<LearningSource> arrayList;
        this.f16928f.clear();
        LearningRobot learningRobotM1962j = C2607d.m1954g().m1962j(str);
        if (learningRobotM1962j != null) {
            arrayList = learningRobotM1962j.getSpecialDataDataSource();
            LearningSource learningSourceM18572d = m18572d(arrayList, learningRobotM1962j.getCurAnaData().m16290e());
            if (learningSourceM18572d != null) {
                this.f16928f.add(learningSourceM18572d);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f16924b.postValue(arrayList);
    }

    /* renamed from: n */
    public List<LearningSource> m18582n() {
        return this.f16928f;
    }

    /* renamed from: o */
    public LiveData<List<LearningSource>> m18583o() {
        return this.f16924b;
    }

    /* renamed from: q */
    public final void m18585q(LearningRobot learningRobot, List<LearningSpecial> list) {
        int iIndexOf;
        this.f16929g.clear();
        LearningSpecial learningSpecialM16290e = learningRobot.getCurAnaData().m16290e();
        if (learningSpecialM16290e == null || list == null || (iIndexOf = list.indexOf(learningSpecialM16290e)) == -1) {
            return;
        }
        this.f16929g.add(list.get(iIndexOf));
    }

    /* renamed from: r */
    public boolean m18586r(LearningSource learningSource) {
        return this.f16927e.contains(learningSource);
    }

    /* renamed from: s */
    public boolean m18587s(LearningSpecial learningSpecial) {
        return this.f16929g.contains(learningSpecial);
    }

    /* renamed from: t */
    public boolean m18588t(LearningSource learningSource) {
        return this.f16928f.contains(learningSource);
    }

    /* renamed from: u */
    public void m18589u(LearningSource learningSource) {
        this.f16928f.clear();
        this.f16929g.clear();
        this.f16927e.clear();
        this.f16927e.add(learningSource);
        this.f16926d.postValue(learningSource);
    }

    /* renamed from: v */
    public void m18590v(LearningSource learningSource) {
        this.f16927e.clear();
        this.f16928f.clear();
        this.f16928f.add(learningSource);
        this.f16926d.postValue(learningSource);
    }

    /* renamed from: w */
    public void m18591w(LearningSpecial learningSpecial) {
        this.f16927e.clear();
        this.f16929g.clear();
        this.f16929g.add(learningSpecial);
        this.f16926d.postValue(learningSpecial);
    }

    /* renamed from: x */
    public void m18592x(LearningSource learningSource) {
        this.f16927e.remove(learningSource);
        this.f16926d.postValue(learningSource);
    }

    /* renamed from: y */
    public void m18593y(LearningSource learningSource) {
        this.f16928f.remove(learningSource);
        this.f16926d.postValue(learningSource);
    }

    /* renamed from: z */
    public void m18594z(LearningSpecial learningSpecial) {
        this.f16929g.remove(learningSpecial);
        this.f16926d.postValue(learningSpecial);
    }

    public LearningSourceViewModel(@NonNull Application application) {
        super(application);
        this.f16923a = new MutableLiveData<>();
        this.f16924b = new MutableLiveData<>();
        this.f16925c = new MediatorLiveData<>();
        this.f16926d = new MutableLiveData<>();
        this.f16927e = new ArrayList();
        this.f16928f = new ArrayList();
        this.f16929g = new ArrayList();
    }

    /* renamed from: b */
    public static void m18570b(LearningSpecialTopic learningSpecialTopic, List<LearningSpecial> list) {
        if (learningSpecialTopic.getChildrenList() != null && !learningSpecialTopic.getChildrenList().isEmpty()) {
            for (LearningSpecialTopic learningSpecialTopic2 : learningSpecialTopic.getChildrenList()) {
                if (learningSpecialTopic2.isExpand()) {
                    learningSpecialTopic2.setExpand(false);
                    m18570b(learningSpecialTopic2, list);
                }
                list.remove(new LearningSpecial(learningSpecialTopic2));
            }
        }
    }

    /* renamed from: e */
    public List<LearningSourceCategory> m18573e(String str) {
        String string;
        String string2;
        LearningRobot learningRobotM1962j = C2607d.m1954g().m1962j(str);
        LearningSourceCategory learningSourceCategory = new LearningSourceCategory();
        learningSourceCategory.setRobotId(str);
        learningSourceCategory.setCategoryId(LearningSourceCategory.ID_LEARN);
        learningSourceCategory.setTitle(getApplication().getString(C5421R.string.cxai_all_study_data));
        if (learningRobotM1962j != null && !TextUtils.isEmpty(learningRobotM1962j.getLearningDesc())) {
            string = learningRobotM1962j.getLearningDesc();
        } else {
            string = getApplication().getString(C5421R.string.cxai_all_study_data_desc);
        }
        learningSourceCategory.setPrompt(string);
        LearningSourceCategory learningSourceCategory2 = new LearningSourceCategory();
        learningSourceCategory2.setRobotId(str);
        learningSourceCategory2.setCategoryId(LearningSourceCategory.ID_SPECIAL);
        learningSourceCategory2.setTitle(getApplication().getString(C5421R.string.cxai_special_data));
        if (learningRobotM1962j != null && !TextUtils.isEmpty(learningRobotM1962j.getSpecialDesc())) {
            string2 = learningRobotM1962j.getSpecialDesc();
        } else {
            string2 = getApplication().getString(C5421R.string.cxai_please_select_special_data);
        }
        learningSourceCategory2.setPrompt(string2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(learningSourceCategory);
        arrayList.add(learningSourceCategory2);
        return arrayList;
    }

    /* renamed from: j */
    public void m18578j(String str, LearningSource learningSource) {
        final LearningRobot learningRobotM1962j = C2607d.m1954g().m1962j(str);
        if (learningRobotM1962j != null && learningRobotM1962j.getCozeCourse() != null) {
            CozeCourse cozeCourse = learningRobotM1962j.getCozeCourse();
            final LiveData<C7271r<LearningDataModel<List<LearningSpecial>>>> liveDataM16336n = C5324e.m16336n(cozeCourse.getCourseId(), C2607d.m1954g().m1960h(learningRobotM1962j), cozeCourse.getPersonId(), learningSource.getDataSourceType());
            this.f16925c.addSource(liveDataM16336n, new Observer() { // from class: n8.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LearningSourceViewModel.m18569a(this.f19423a, liveDataM16336n, learningRobotM1962j, (C7271r) obj);
                }
            });
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: p */
    public void m18584p(@NonNull LearningSpecial learningSpecial, int i9, List<LearningSpecial> list) {
        String dataSourceType = learningSpecial.getDataSourceType();
        LearningSpecialTopic specialTopic = learningSpecial.getSpecialTopic();
        if (specialTopic.getChildrenList() != null && !specialTopic.getChildrenList().isEmpty()) {
            if (specialTopic.isExpand()) {
                specialTopic.setExpand(false);
                m18570b(specialTopic, list);
            } else {
                specialTopic.setExpand(true);
                list.addAll(i9 + 1, m18571c(specialTopic.getChildrenList(), dataSourceType, specialTopic.getLevel() + 1));
            }
        }
        this.f16927e.clear();
        this.f16929g.clear();
        this.f16929g.add(learningSpecial);
        this.f16926d.postValue(learningSpecial);
    }
}
