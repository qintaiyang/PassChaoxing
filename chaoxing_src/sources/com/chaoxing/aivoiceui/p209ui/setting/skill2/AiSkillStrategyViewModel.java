package com.chaoxing.aivoiceui.p209ui.setting.skill2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.persistent.find.C5771i;
import com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.p209ui.setting.skill2.AiSkillStrategyViewModel;
import java.util.List;
import p875q6.C39223a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSkillStrategyViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<AiSkillStrategy>> f18779a;

    /* renamed from: b */
    public AiSkillStrategy m22005b(int i11) {
        List<AiSkillStrategy> value = this.f18779a.getValue();
        if (value == null || i11 < 0 || i11 >= value.size()) {
            return null;
        }
        return value.get(i11);
    }

    /* renamed from: c */
    public LiveData<List<AiSkillStrategy>> m22006c() {
        return this.f18779a;
    }

    public AiSkillStrategyViewModel(@NonNull Application application) {
        super(application);
        this.f18779a = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m22004a(AiSkillStrategyViewModel aiSkillStrategyViewModel, C39223a c39223a) {
        T t11;
        aiSkillStrategyViewModel.getClass();
        if (c39223a.m159631g() && (t11 = c39223a.f142519c) != 0) {
            aiSkillStrategyViewModel.f18779a.postValue((List) ((AiDataModel) t11).getData());
        } else {
            aiSkillStrategyViewModel.f18779a.postValue(null);
        }
    }

    /* renamed from: d */
    public void m22007d() {
        this.f18779a.addSource(C5771i.m19278l(getApplication()), new Observer() { // from class: s8.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSkillStrategyViewModel.m22004a(this.f145940a, (C39223a) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
