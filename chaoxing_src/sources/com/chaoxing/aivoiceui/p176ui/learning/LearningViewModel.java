package com.chaoxing.aivoiceui.p176ui.learning;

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
import com.chaoxing.aicore.platform.learning.repository.C5324e;
import com.chaoxing.aivoiceui.p176ui.learning.LearningViewModel;
import java.util.Iterator;
import java.util.List;
import p019b6.C2607d;
import p343s5.C7202o;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<LearningDataModel<LearningRobot>> f16843a;

    /* renamed from: b */
    public final MutableLiveData<Boolean> f16844b;

    /* renamed from: c */
    public final MutableLiveData<LearningSource> f16845c;

    /* renamed from: d */
    public final MutableLiveData<Boolean> f16846d;

    /* renamed from: e */
    public LearningRobot f16847e;

    /* renamed from: o */
    public static boolean m18439o(List<LearningClazz> list, List<LearningClazz> list2) {
        if (list == null || list.size() != list2.size()) {
            return true;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!TextUtils.equals(list.get(i9).getClazzId(), list2.get(i9).getClazzId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ void m18438a(LearningViewModel learningViewModel, LiveData liveData, LearningDataModel learningDataModel) {
        learningViewModel.f16843a.removeSource(liveData);
        learningViewModel.f16843a.postValue(learningDataModel);
    }

    /* renamed from: b */
    public void m18440b(LearningSource learningSource) {
        this.f16845c.postValue(learningSource);
    }

    /* renamed from: c */
    public void m18441c() {
        List<LearningClazz> listM16286a = this.f16847e.getCurAnaData().m16286a();
        this.f16847e.resetAnalysisData();
        this.f16847e.getCurAnaData().m16292g(listM16286a);
        this.f16847e.getLastAnaData().m16292g(listM16286a);
        this.f16846d.postValue(Boolean.TRUE);
    }

    /* renamed from: d */
    public void m18442d(boolean z9) {
        this.f16844b.postValue(Boolean.valueOf(z9));
    }

    /* renamed from: e */
    public String m18443e(List<LearningClazz> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<LearningClazz> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getClazzName());
            sb.append("，");
        }
        String string = sb.toString();
        return string.endsWith("，") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: f */
    public MutableLiveData<Boolean> m18444f() {
        return this.f16846d;
    }

    /* renamed from: g */
    public MutableLiveData<Boolean> m18445g() {
        return this.f16844b;
    }

    /* renamed from: h */
    public MutableLiveData<LearningSource> m18446h() {
        return this.f16845c;
    }

    /* renamed from: i */
    public LearningRobot m18447i() {
        return this.f16847e;
    }

    /* renamed from: j */
    public MediatorLiveData<LearningDataModel<LearningRobot>> m18448j() {
        return this.f16843a;
    }

    /* renamed from: k */
    public boolean m18449k(List<LearningClazz> list) {
        LearningAnalysisData curAnaData = this.f16847e.getCurAnaData();
        boolean zM18439o = m18439o(curAnaData.m16286a(), list);
        if (zM18439o) {
            curAnaData.m16294i(null);
            curAnaData.m16295j(null);
            curAnaData.m16293h(null);
        }
        curAnaData.m16292g(list);
        return zM18439o;
    }

    /* renamed from: l */
    public void m18450l(LearningSource learningSource) {
        LearningAnalysisData curAnaData = this.f16847e.getCurAnaData();
        curAnaData.m16294i(null);
        curAnaData.m16295j(null);
        curAnaData.m16293h(learningSource);
    }

    /* renamed from: m */
    public void m18451m(LearningSource learningSource) {
        LearningAnalysisData curAnaData = this.f16847e.getCurAnaData();
        curAnaData.m16294i(learningSource);
        curAnaData.m16295j(null);
    }

    /* renamed from: n */
    public void m18452n(LearningSpecial learningSpecial) {
        LearningAnalysisData curAnaData = this.f16847e.getCurAnaData();
        curAnaData.m16294i(null);
        curAnaData.m16295j(learningSpecial);
    }

    /* renamed from: p */
    public void m18453p(LearningRobot learningRobot, CozeCourse cozeCourse) {
        this.f16847e = learningRobot;
        final LiveData<LearningDataModel<LearningRobot>> liveDataM1963m = C2607d.m1954g().m1963m(learningRobot, cozeCourse);
        this.f16843a.addSource(liveDataM1963m, new Observer() { // from class: h8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LearningViewModel.m18438a(this.f18692a, liveDataM1963m, (LearningDataModel) obj);
            }
        });
    }

    /* renamed from: q */
    public void m18454q(AbstractC7384m abstractC7384m, int i9, boolean z9) {
        String courseId = this.f16847e.getCozeCourse().getCourseId();
        String strM24662B = abstractC7384m.m24662B();
        if (z9) {
            C5324e.m16345w(courseId, strM24662B, i9).observeForever(new AiEmptyObserver());
        }
        MessageExtra messageExtra = abstractC7384m.m24698i() == null ? new MessageExtra() : abstractC7384m.m24698i();
        if (i9 == 1) {
            messageExtra.setPraiseCount(z9 ? 1 : 0);
            if (z9) {
                messageExtra.setDislikeCount(0);
            }
        } else {
            messageExtra.setDislikeCount(z9 ? 1 : 0);
            if (z9) {
                messageExtra.setPraiseCount(0);
            }
        }
        abstractC7384m.m24679X(messageExtra);
        C7202o.m24117P(getApplication(), abstractC7384m.m24700j(), messageExtra).observeForever(new AiEmptyObserver());
    }

    public LearningViewModel(@NonNull Application application) {
        super(application);
        this.f16843a = new MediatorLiveData<>();
        this.f16844b = new MediatorLiveData();
        this.f16845c = new MutableLiveData<>();
        this.f16846d = new MutableLiveData<>();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
