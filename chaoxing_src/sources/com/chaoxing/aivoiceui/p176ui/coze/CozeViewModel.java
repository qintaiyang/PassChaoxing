package com.chaoxing.aivoiceui.p176ui.coze;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicommon.AiEmptyObserver;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.C5178f;
import com.chaoxing.aicore.coze.C5180h;
import com.chaoxing.aicore.coze.CozeConMode;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aivoiceui.p176ui.coze.CozeViewModel;
import java.util.HashMap;
import p026c2.C2656b;
import p343s5.C7202o;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<CozeDataModel<Void>> f16802a;

    /* renamed from: a */
    public static /* synthetic */ void m18388a(CozeViewModel cozeViewModel, LiveData liveData, Boolean bool) {
        cozeViewModel.f16802a.removeSource(liveData);
        CozeDataModel<Void> cozeDataModel = new CozeDataModel<>();
        cozeDataModel.setResult(bool.booleanValue() ? 1 : 0);
        cozeViewModel.f16802a.postValue(cozeDataModel);
    }

    /* renamed from: b */
    public LiveData<CozeDataModel<Void>> m18389b() {
        return this.f16802a;
    }

    /* renamed from: d */
    public void m18391d(MultiPlatformAgent multiPlatformAgent, CozeCourse cozeCourse) {
        final LiveData<Boolean> liveDataM15854l = C5178f.m15854l((AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class), true, cozeCourse, (multiPlatformAgent.getRequestConfig() == null || !multiPlatformAgent.getRequestConfig().f()) ? CozeConMode.normal : CozeConMode.create);
        this.f16802a.addSource(liveDataM15854l, new Observer() { // from class: e8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CozeViewModel.m18388a(this.f18223a, liveDataM15854l, (Boolean) obj);
            }
        });
    }

    public CozeViewModel(@NonNull Application application) {
        super(application);
        this.f16802a = new MediatorLiveData<>();
    }

    /* renamed from: c */
    public void m18390c(AbstractC7384m abstractC7384m, AiCozeConfig aiCozeConfig, CozeCourse cozeCourse, boolean z9) {
        MessageExtra messageExtraM24698i;
        String str;
        if (abstractC7384m.m24698i() == null) {
            messageExtraM24698i = new MessageExtra();
        } else {
            messageExtraM24698i = abstractC7384m.m24698i();
        }
        messageExtraM24698i.setPraiseCount(z9 ? 1 : 0);
        abstractC7384m.m24679X(messageExtraM24698i);
        C7202o.m24117P(getApplication(), abstractC7384m.m24700j(), messageExtraM24698i).observeForever(new AiEmptyObserver());
        HashMap map = new HashMap();
        map.put(C2656b.f2097K0, aiCozeConfig.getAppId());
        map.put(SpeechConstant.BOT_ID, aiCozeConfig.getRobotId());
        map.put("user_id", AiAccountManager.m15657c().m15659d().getUid());
        map.put("conversationId", abstractC7384m.m24661A());
        map.put("recordId", abstractC7384m.m24662B());
        if (z9) {
            str = "1";
        } else {
            str = "0";
        }
        map.put("praise", str);
        if (cozeCourse != null) {
            map.put("course_id", cozeCourse.getCourseId());
            map.put("clazz_id", cozeCourse.getClazzId());
        }
        C5180h.m15879o(map).observeForever(new AiEmptyObserver());
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
