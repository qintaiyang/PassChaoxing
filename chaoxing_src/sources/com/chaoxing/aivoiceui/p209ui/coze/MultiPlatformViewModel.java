package com.chaoxing.aivoiceui.p209ui.coze;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.C5706h;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel2;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aivoiceui.p209ui.coze.MultiPlatformViewModel;
import java.util.Iterator;
import java.util.List;
import p956t4.C40175r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MultiPlatformViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<CozeDataModel2<List<MultiPlatformAgent>>> f18530a;

    /* renamed from: b */
    public final MutableLiveData<MultiPlatformAgent> f18531b;

    /* renamed from: c */
    public final MutableLiveData<Boolean> f18532c;

    /* renamed from: d */
    public final MutableLiveData<Integer> f18533d;

    /* renamed from: a */
    public static /* synthetic */ void m21641a(MultiPlatformViewModel multiPlatformViewModel, LiveData liveData, C40175r c40175r) {
        multiPlatformViewModel.f18530a.removeSource(liveData);
        CozeDataModel2<List<MultiPlatformAgent>> cozeDataModel2 = new CozeDataModel2<>();
        if (c40175r.m163307e() && c40175r.m163305a() != null) {
            CozeDataModel2 cozeDataModel22 = (CozeDataModel2) c40175r.m163305a();
            if (cozeDataModel22.isStatus() && cozeDataModel22.getData() != null) {
                cozeDataModel2.setStatus(true);
                cozeDataModel2.setData((List) cozeDataModel22.getData());
                multiPlatformViewModel.f18530a.postValue(cozeDataModel2);
                return;
            }
        }
        multiPlatformViewModel.f18530a.postValue(cozeDataModel2);
    }

    /* renamed from: b */
    public void m21642b(int i11) {
        this.f18533d.setValue(Integer.valueOf(i11));
    }

    /* renamed from: e */
    public MediatorLiveData<CozeDataModel2<List<MultiPlatformAgent>>> m21645e() {
        return this.f18530a;
    }

    /* renamed from: f */
    public MutableLiveData<Boolean> m21646f() {
        return this.f18532c;
    }

    /* renamed from: g */
    public LiveData<Integer> m21647g() {
        return this.f18533d;
    }

    /* renamed from: h */
    public MultiPlatformAgent m21648h() {
        return this.f18531b.getValue();
    }

    /* renamed from: i */
    public MutableLiveData<MultiPlatformAgent> m21649i() {
        return this.f18531b;
    }

    /* renamed from: j */
    public String m21650j() {
        LearningRobot learningRobot;
        MultiPlatformAgent value = this.f18531b.getValue();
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
    public void m21651k(MultiPlatformAgent multiPlatformAgent) {
        CozeDataModel2<List<MultiPlatformAgent>> value = this.f18530a.getValue();
        if (value == null || value.getData() == null) {
            return;
        }
        Iterator<MultiPlatformAgent> it = value.getData().iterator();
        while (it.hasNext()) {
            MultiPlatformAgent next = it.next();
            next.setSelected(next == multiPlatformAgent);
        }
        this.f18531b.postValue(multiPlatformAgent);
    }

    public MultiPlatformViewModel(@NonNull Application application) {
        super(application);
        this.f18530a = new MediatorLiveData<>();
        this.f18531b = new MutableLiveData<>();
        this.f18532c = new MutableLiveData<>();
        this.f18533d = new MutableLiveData<>(0);
    }

    /* renamed from: c */
    public void m21643c(List<MultiPlatformAgent> list) {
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
        this.f18531b.postValue(next);
    }

    /* renamed from: d */
    public void m21644d(CozeCourse cozeCourse) {
        final LiveData<C40175r<CozeDataModel2<List<MultiPlatformAgent>>>> liveDataM19132h = C5706h.m19132h(cozeCourse);
        this.f18530a.addSource(liveDataM19132h, new Observer() { // from class: e8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MultiPlatformViewModel.m21641a(this.f126331a, liveDataM19132h, (C40175r) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
