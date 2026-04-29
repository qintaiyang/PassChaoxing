package com.chaoxing.aivoiceui.p209ui.learning;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.AiEmptyObserver;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.learning.LearningAnalysisData;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aicore.platform.learning.repository.C5850e;
import com.chaoxing.aivoiceui.p209ui.learning.LearningViewModel;
import java.util.Iterator;
import java.util.List;
import p042b6.C2884d;
import p942s5.C40005o;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<LearningDataModel<LearningRobot>> f18570a;

    /* renamed from: b */
    public final MutableLiveData<Boolean> f18571b;

    /* renamed from: c */
    public final MutableLiveData<LearningSource> f18572c;

    /* renamed from: d */
    public final MutableLiveData<Boolean> f18573d;

    /* renamed from: e */
    public LearningRobot f18574e;

    /* renamed from: o */
    public static boolean m21688o(List<LearningClazz> list, List<LearningClazz> list2) {
        if (list == null || list.size() != list2.size()) {
            return true;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!TextUtils.equals(list.get(i11).getClazzId(), list2.get(i11).getClazzId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ void m21687a(LearningViewModel learningViewModel, LiveData liveData, LearningDataModel learningDataModel) {
        learningViewModel.f18570a.removeSource(liveData);
        learningViewModel.f18570a.postValue(learningDataModel);
    }

    /* renamed from: b */
    public void m21689b(LearningSource learningSource) {
        this.f18572c.postValue(learningSource);
    }

    /* renamed from: c */
    public void m21690c() {
        List<LearningClazz> listM19546a = this.f18574e.getCurAnaData().m19546a();
        this.f18574e.resetAnalysisData();
        this.f18574e.getCurAnaData().m19552g(listM19546a);
        this.f18574e.getLastAnaData().m19552g(listM19546a);
        this.f18573d.postValue(Boolean.TRUE);
    }

    /* renamed from: d */
    public void m21691d(boolean z11) {
        this.f18571b.postValue(Boolean.valueOf(z11));
    }

    /* renamed from: e */
    public String m21692e(List<LearningClazz> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<LearningClazz> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getClazzName());
            sb2.append("，");
        }
        String string = sb2.toString();
        return string.endsWith("，") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: f */
    public MutableLiveData<Boolean> m21693f() {
        return this.f18573d;
    }

    /* renamed from: g */
    public MutableLiveData<Boolean> m21694g() {
        return this.f18571b;
    }

    /* renamed from: h */
    public MutableLiveData<LearningSource> m21695h() {
        return this.f18572c;
    }

    /* renamed from: i */
    public LearningRobot m21696i() {
        return this.f18574e;
    }

    /* renamed from: j */
    public MediatorLiveData<LearningDataModel<LearningRobot>> m21697j() {
        return this.f18570a;
    }

    /* renamed from: k */
    public boolean m21698k(List<LearningClazz> list) {
        LearningAnalysisData curAnaData = this.f18574e.getCurAnaData();
        boolean zM21688o = m21688o(curAnaData.m19546a(), list);
        if (zM21688o) {
            curAnaData.m19554i(null);
            curAnaData.m19555j(null);
            curAnaData.m19553h(null);
        }
        curAnaData.m19552g(list);
        return zM21688o;
    }

    /* renamed from: l */
    public void m21699l(LearningSource learningSource) {
        LearningAnalysisData curAnaData = this.f18574e.getCurAnaData();
        curAnaData.m19554i(null);
        curAnaData.m19555j(null);
        curAnaData.m19553h(learningSource);
    }

    /* renamed from: m */
    public void m21700m(LearningSource learningSource) {
        LearningAnalysisData curAnaData = this.f18574e.getCurAnaData();
        curAnaData.m19554i(learningSource);
        curAnaData.m19555j(null);
    }

    /* renamed from: n */
    public void m21701n(LearningSpecial learningSpecial) {
        LearningAnalysisData curAnaData = this.f18574e.getCurAnaData();
        curAnaData.m19554i(null);
        curAnaData.m19555j(learningSpecial);
    }

    /* renamed from: p */
    public void m21702p(LearningRobot learningRobot, CozeCourse cozeCourse) {
        this.f18574e = learningRobot;
        final LiveData<LearningDataModel<LearningRobot>> liveDataM3992m = C2884d.m3983g().m3992m(learningRobot, cozeCourse);
        this.f18570a.addSource(liveDataM3992m, new Observer() { // from class: h8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LearningViewModel.m21687a(this.f128391a, liveDataM3992m, (LearningDataModel) obj);
            }
        });
    }

    /* renamed from: q */
    public void m21703q(AbstractC40454m abstractC40454m, int i11, boolean z11) {
        String courseId = this.f18574e.getCozeCourse().getCourseId();
        String strM164440B = abstractC40454m.m164440B();
        if (z11) {
            C5850e.m19605w(courseId, strM164440B, i11).observeForever(new AiEmptyObserver());
        }
        MessageExtra messageExtra = abstractC40454m.m164476i() == null ? new MessageExtra() : abstractC40454m.m164476i();
        if (i11 == 1) {
            messageExtra.setPraiseCount(z11 ? 1 : 0);
            if (z11) {
                messageExtra.setDislikeCount(0);
            }
        } else {
            messageExtra.setDislikeCount(z11 ? 1 : 0);
            if (z11) {
                messageExtra.setPraiseCount(0);
            }
        }
        abstractC40454m.m164457X(messageExtra);
        C40005o.m162632P(getApplication(), abstractC40454m.m164478j(), messageExtra).observeForever(new AiEmptyObserver());
    }

    public LearningViewModel(@NonNull Application application) {
        super(application);
        this.f18570a = new MediatorLiveData<>();
        this.f18571b = new MediatorLiveData();
        this.f18572c = new MutableLiveData<>();
        this.f18573d = new MutableLiveData<>();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
