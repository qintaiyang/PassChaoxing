package com.chaoxing.aivoiceui.p209ui.learning.clazz;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5947R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p042b6.C2884d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MutableLiveData<List<LearningClazz>> f18600a;

    /* renamed from: b */
    public final MutableLiveData<AiDataModel<LearningClazz>> f18601b;

    /* renamed from: c */
    public final List<LearningClazz> f18602c;

    /* renamed from: d */
    public final List<LearningClazz> f18603d;

    /* renamed from: a */
    public final int m21749a() {
        Iterator<LearningClazz> it = this.f18603d.iterator();
        int studentCount = 0;
        while (it.hasNext()) {
            studentCount += it.next().getStudentCount();
        }
        return studentCount;
    }

    /* renamed from: c */
    public MutableLiveData<List<LearningClazz>> m21751c() {
        return this.f18600a;
    }

    /* renamed from: d */
    public List<LearningClazz> m21752d() {
        return this.f18602c;
    }

    /* renamed from: e */
    public List<LearningClazz> m21753e() {
        return this.f18603d;
    }

    /* renamed from: f */
    public MutableLiveData<AiDataModel<LearningClazz>> m21754f() {
        return this.f18601b;
    }

    /* renamed from: g */
    public boolean m21755g(LearningClazz learningClazz) {
        return this.f18603d.contains(learningClazz);
    }

    /* renamed from: h */
    public void m21756h(String str) {
        ArrayList arrayList = new ArrayList();
        for (LearningClazz learningClazz : this.f18602c) {
            if (learningClazz.getClazzName() != null && learningClazz.getClazzName().contains(str)) {
                arrayList.add(learningClazz);
            }
        }
        this.f18600a.postValue(arrayList);
    }

    /* renamed from: i */
    public void m21757i(LearningClazz learningClazz) {
        AiDataModel<LearningClazz> aiDataModel = new AiDataModel<>();
        aiDataModel.setData(learningClazz);
        if (m21749a() + learningClazz.getStudentCount() > 1000) {
            aiDataModel.setErrorMsg(getApplication().getString(C5947R.string.cxai_reach_maximum_number));
            this.f18601b.postValue(aiDataModel);
        } else {
            aiDataModel.setResult(1);
            this.f18603d.add(learningClazz);
            Collections.sort(this.f18603d);
            this.f18601b.postValue(aiDataModel);
        }
    }

    /* renamed from: j */
    public void m21758j(LearningClazz learningClazz) {
        AiDataModel<LearningClazz> aiDataModel = new AiDataModel<>();
        aiDataModel.setData(learningClazz);
        if (this.f18603d.size() <= 1) {
            aiDataModel.setErrorMsg(getApplication().getString(C5947R.string.cxai_choose_at_least_one));
        } else {
            aiDataModel.setResult(1);
            this.f18603d.remove(learningClazz);
        }
        this.f18601b.postValue(aiDataModel);
    }

    public LearningClazzViewModel(@NonNull Application application) {
        super(application);
        this.f18600a = new MediatorLiveData();
        this.f18601b = new MutableLiveData<>();
        this.f18602c = new ArrayList();
        this.f18603d = new ArrayList();
    }

    /* renamed from: b */
    public void m21750b(String str) {
        LearningRobot learningRobotM3991j = C2884d.m3983g().m3991j(str);
        this.f18603d.clear();
        this.f18603d.addAll(C2884d.m3983g().m3989h(learningRobotM3991j));
        this.f18602c.clear();
        if (learningRobotM3991j != null && learningRobotM3991j.getClazzList() != null) {
            this.f18602c.addAll(learningRobotM3991j.getClazzList());
        }
        this.f18600a.postValue(this.f18602c);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
