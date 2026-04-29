package com.chaoxing.aivoiceui.p176ui.learning.clazz;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5421R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p019b6.C2607d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MutableLiveData<List<LearningClazz>> f16873a;

    /* renamed from: b */
    public final MutableLiveData<AiDataModel<LearningClazz>> f16874b;

    /* renamed from: c */
    public final List<LearningClazz> f16875c;

    /* renamed from: d */
    public final List<LearningClazz> f16876d;

    /* renamed from: a */
    public final int m18501a() {
        Iterator<LearningClazz> it = this.f16876d.iterator();
        int studentCount = 0;
        while (it.hasNext()) {
            studentCount += it.next().getStudentCount();
        }
        return studentCount;
    }

    /* renamed from: c */
    public MutableLiveData<List<LearningClazz>> m18503c() {
        return this.f16873a;
    }

    /* renamed from: d */
    public List<LearningClazz> m18504d() {
        return this.f16875c;
    }

    /* renamed from: e */
    public List<LearningClazz> m18505e() {
        return this.f16876d;
    }

    /* renamed from: f */
    public MutableLiveData<AiDataModel<LearningClazz>> m18506f() {
        return this.f16874b;
    }

    /* renamed from: g */
    public boolean m18507g(LearningClazz learningClazz) {
        return this.f16876d.contains(learningClazz);
    }

    /* renamed from: h */
    public void m18508h(String str) {
        ArrayList arrayList = new ArrayList();
        for (LearningClazz learningClazz : this.f16875c) {
            if (learningClazz.getClazzName() != null && learningClazz.getClazzName().contains(str)) {
                arrayList.add(learningClazz);
            }
        }
        this.f16873a.postValue(arrayList);
    }

    /* renamed from: i */
    public void m18509i(LearningClazz learningClazz) {
        AiDataModel<LearningClazz> aiDataModel = new AiDataModel<>();
        aiDataModel.setData(learningClazz);
        if (m18501a() + learningClazz.getStudentCount() > 1000) {
            aiDataModel.setErrorMsg(getApplication().getString(C5421R.string.cxai_reach_maximum_number));
            this.f16874b.postValue(aiDataModel);
        } else {
            aiDataModel.setResult(1);
            this.f16876d.add(learningClazz);
            Collections.sort(this.f16876d);
            this.f16874b.postValue(aiDataModel);
        }
    }

    /* renamed from: j */
    public void m18510j(LearningClazz learningClazz) {
        AiDataModel<LearningClazz> aiDataModel = new AiDataModel<>();
        aiDataModel.setData(learningClazz);
        if (this.f16876d.size() <= 1) {
            aiDataModel.setErrorMsg(getApplication().getString(C5421R.string.cxai_choose_at_least_one));
        } else {
            aiDataModel.setResult(1);
            this.f16876d.remove(learningClazz);
        }
        this.f16874b.postValue(aiDataModel);
    }

    public LearningClazzViewModel(@NonNull Application application) {
        super(application);
        this.f16873a = new MediatorLiveData();
        this.f16874b = new MutableLiveData<>();
        this.f16875c = new ArrayList();
        this.f16876d = new ArrayList();
    }

    /* renamed from: b */
    public void m18502b(String str) {
        LearningRobot learningRobotM1962j = C2607d.m1954g().m1962j(str);
        this.f16876d.clear();
        this.f16876d.addAll(C2607d.m1954g().m1960h(learningRobotM1962j));
        this.f16875c.clear();
        if (learningRobotM1962j != null && learningRobotM1962j.getClazzList() != null) {
            this.f16875c.addAll(learningRobotM1962j.getClazzList());
        }
        this.f16873a.postValue(this.f16875c);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
