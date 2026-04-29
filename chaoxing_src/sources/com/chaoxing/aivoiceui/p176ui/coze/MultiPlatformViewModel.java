package com.chaoxing.aivoiceui.p176ui.coze;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.C5180h;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel2;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aivoiceui.p176ui.coze.MultiPlatformViewModel;
import java.util.Iterator;
import java.util.List;
import p352t4.C7271r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MultiPlatformViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<CozeDataModel2<List<MultiPlatformAgent>>> f16803a;

    /* renamed from: b */
    public final MutableLiveData<MultiPlatformAgent> f16804b;

    /* renamed from: c */
    public final MutableLiveData<Boolean> f16805c;

    /* renamed from: d */
    public final MutableLiveData<Integer> f16806d;

    /* renamed from: a */
    public static /* synthetic */ void m18392a(MultiPlatformViewModel multiPlatformViewModel, LiveData liveData, C7271r c7271r) {
        multiPlatformViewModel.f16803a.removeSource(liveData);
        CozeDataModel2<List<MultiPlatformAgent>> cozeDataModel2 = new CozeDataModel2<>();
        if (c7271r.m24407e() && c7271r.m24405a() != null) {
            CozeDataModel2 cozeDataModel22 = (CozeDataModel2) c7271r.m24405a();
            if (cozeDataModel22.isStatus() && cozeDataModel22.getData() != null) {
                cozeDataModel2.setStatus(true);
                cozeDataModel2.setData((List) cozeDataModel22.getData());
                multiPlatformViewModel.f16803a.postValue(cozeDataModel2);
                return;
            }
        }
        multiPlatformViewModel.f16803a.postValue(cozeDataModel2);
    }

    /* renamed from: b */
    public void m18393b(int i9) {
        this.f16806d.setValue(Integer.valueOf(i9));
    }

    /* renamed from: e */
    public MediatorLiveData<CozeDataModel2<List<MultiPlatformAgent>>> m18396e() {
        return this.f16803a;
    }

    /* renamed from: f */
    public MutableLiveData<Boolean> m18397f() {
        return this.f16805c;
    }

    /* renamed from: g */
    public LiveData<Integer> m18398g() {
        return this.f16806d;
    }

    /* renamed from: h */
    public MultiPlatformAgent m18399h() {
        return this.f16804b.getValue();
    }

    /* renamed from: i */
    public MutableLiveData<MultiPlatformAgent> m18400i() {
        return this.f16804b;
    }

    /* renamed from: j */
    public String m18401j() {
        LearningRobot learningRobot;
        MultiPlatformAgent value = this.f16804b.getValue();
        if (value == null) {
            return null;
        }
        if (value.getPlatform() == AiPlatform.coze) {
            AiCozeConfig aiCozeConfig = (AiCozeConfig) value.getNativeAgnet(AiCozeConfig.class);
            if (aiCozeConfig != null) {
                return aiCozeConfig.getRobotId();
            }
            return null;
        }
        if (value.getPlatform() == AiPlatform.robot) {
            AiRobotConfig aiRobotConfig = (AiRobotConfig) value.getNativeAgnet(AiRobotConfig.class);
            if (aiRobotConfig != null) {
                return aiRobotConfig.getRobotId();
            }
            return null;
        }
        if (value.getPlatform() != AiPlatform.learning || (learningRobot = (LearningRobot) value.getNativeAgnet(LearningRobot.class)) == null) {
            return null;
        }
        return learningRobot.getRobotId();
    }

    /* renamed from: k */
    public void m18402k(MultiPlatformAgent multiPlatformAgent) {
        CozeDataModel2<List<MultiPlatformAgent>> value = this.f16803a.getValue();
        if (value == null || value.getData() == null) {
            return;
        }
        Iterator<MultiPlatformAgent> it = value.getData().iterator();
        while (it.hasNext()) {
            MultiPlatformAgent next = it.next();
            next.setSelected(next == multiPlatformAgent);
        }
        this.f16804b.postValue(multiPlatformAgent);
    }

    public MultiPlatformViewModel(@NonNull Application application) {
        super(application);
        this.f16803a = new MediatorLiveData<>();
        this.f16804b = new MutableLiveData<>();
        this.f16805c = new MutableLiveData<>();
        this.f16806d = new MutableLiveData<>(0);
    }

    /* renamed from: c */
    public void m18394c(List<MultiPlatformAgent> list) {
        MultiPlatformAgent next;
        Iterator<MultiPlatformAgent> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isRobot()) {
                    next.setSelected(true);
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.f16804b.postValue(next);
    }

    /* renamed from: d */
    public void m18395d(CozeCourse cozeCourse) {
        final LiveData<C7271r<CozeDataModel2<List<MultiPlatformAgent>>>> liveDataM15872h = C5180h.m15872h(cozeCourse);
        this.f16803a.addSource(liveDataM15872h, new Observer() { // from class: e8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MultiPlatformViewModel.m18392a(this.f18225a, liveDataM15872h, (C7271r) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
