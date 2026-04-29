package com.chaoxing.aivoiceui.p176ui.setting.skill2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.persistent.find.C5245i;
import com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.p176ui.setting.skill2.AiSkillStrategyViewModel;
import java.util.List;
import p323q6.C6694a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSkillStrategyViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<AiSkillStrategy>> f17052a;

    /* renamed from: b */
    public AiSkillStrategy m18766b(int i9) {
        List<AiSkillStrategy> value = this.f17052a.getValue();
        if (value == null || i9 < 0 || i9 >= value.size()) {
            return null;
        }
        return value.get(i9);
    }

    /* renamed from: c */
    public LiveData<List<AiSkillStrategy>> m18767c() {
        return this.f17052a;
    }

    public AiSkillStrategyViewModel(@NonNull Application application) {
        super(application);
        this.f17052a = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m18765a(AiSkillStrategyViewModel aiSkillStrategyViewModel, C6694a c6694a) {
        T t9;
        aiSkillStrategyViewModel.getClass();
        if (c6694a.m22081g() && (t9 = c6694a.f20197c) != 0) {
            aiSkillStrategyViewModel.f17052a.postValue((List) ((AiDataModel) t9).getData());
        } else {
            aiSkillStrategyViewModel.f17052a.postValue(null);
        }
    }

    /* renamed from: d */
    public void m18768d() {
        this.f17052a.addSource(C5245i.m16018l(getApplication()), new Observer() { // from class: s8.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiSkillStrategyViewModel.m18765a(this.f22649a, (C6694a) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
