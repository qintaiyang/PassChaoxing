package com.chaoxing.aivoiceui.p209ui.coze;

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
import com.chaoxing.aicore.coze.C5704f;
import com.chaoxing.aicore.coze.C5706h;
import com.chaoxing.aicore.coze.CozeConMode;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aivoiceui.p209ui.coze.CozeViewModel;
import com.chaoxing.mobile.rklive.C21760v1;
import java.util.HashMap;
import p942s5.C40005o;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<CozeDataModel<Void>> f18529a;

    /* renamed from: a */
    public static /* synthetic */ void m21637a(CozeViewModel cozeViewModel, LiveData liveData, Boolean bool) {
        cozeViewModel.f18529a.removeSource(liveData);
        CozeDataModel<Void> cozeDataModel = new CozeDataModel<>();
        cozeDataModel.setResult(bool.booleanValue() ? 1 : 0);
        cozeViewModel.f18529a.postValue(cozeDataModel);
    }

    /* renamed from: b */
    public LiveData<CozeDataModel<Void>> m21638b() {
        return this.f18529a;
    }

    /* renamed from: d */
    public void m21640d(MultiPlatformAgent multiPlatformAgent, CozeCourse cozeCourse) {
        final LiveData<Boolean> liveDataM19114l = C5704f.m19114l((AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class), true, cozeCourse, (multiPlatformAgent.getRequestConfig() == null || !multiPlatformAgent.getRequestConfig().m445f()) ? CozeConMode.normal : CozeConMode.create);
        this.f18529a.addSource(liveDataM19114l, new Observer() { // from class: e8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CozeViewModel.m21637a(this.f126329a, liveDataM19114l, (Boolean) obj);
            }
        });
    }

    public CozeViewModel(@NonNull Application application) {
        super(application);
        this.f18529a = new MediatorLiveData<>();
    }

    /* renamed from: c */
    public void m21639c(AbstractC40454m abstractC40454m, AiCozeConfig aiCozeConfig, CozeCourse cozeCourse, boolean z11) {
        MessageExtra messageExtraM164476i;
        String str;
        if (abstractC40454m.m164476i() == null) {
            messageExtraM164476i = new MessageExtra();
        } else {
            messageExtraM164476i = abstractC40454m.m164476i();
        }
        messageExtraM164476i.setPraiseCount(z11 ? 1 : 0);
        abstractC40454m.m164457X(messageExtraM164476i);
        C40005o.m162632P(getApplication(), abstractC40454m.m164478j(), messageExtraM164476i).observeForever(new AiEmptyObserver());
        HashMap map = new HashMap();
        map.put("app_id", aiCozeConfig.getAppId());
        map.put(SpeechConstant.BOT_ID, aiCozeConfig.getRobotId());
        map.put("user_id", AiAccountManager.m18917c().m18919d().getUid());
        map.put("conversationId", abstractC40454m.m164439A());
        map.put("recordId", abstractC40454m.m164440B());
        if (z11) {
            str = "1";
        } else {
            str = "0";
        }
        map.put("praise", str);
        if (cozeCourse != null) {
            map.put(C21760v1.f80264f, cozeCourse.getCourseId());
            map.put("clazz_id", cozeCourse.getClazzId());
        }
        C5706h.m19139o(map).observeForever(new AiEmptyObserver());
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
