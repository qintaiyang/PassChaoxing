package com.chaoxing.aivoiceui.p209ui.setting.question2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.persistent.find.C5771i;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestion;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.p209ui.setting.question2.AiQuestionViewModel;
import java.util.List;
import p875q6.C39223a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiQuestionViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<AiCommonQuestionTab>> f18768a;

    /* renamed from: b */
    public final MediatorLiveData<List<AiCommonQuestion>> f18769b;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m21980a(AiQuestionViewModel aiQuestionViewModel, LiveData liveData, C39223a c39223a) {
        T t11;
        aiQuestionViewModel.f18769b.removeSource(liveData);
        if (!c39223a.m159631g() || (t11 = c39223a.f142519c) == 0) {
            aiQuestionViewModel.f18769b.postValue(null);
        } else {
            aiQuestionViewModel.f18769b.postValue((List) ((AiDataModel) t11).getData());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m21981b(AiQuestionViewModel aiQuestionViewModel, LiveData liveData, C39223a c39223a) {
        T t11;
        aiQuestionViewModel.f18768a.removeSource(liveData);
        if (!c39223a.m159631g() || (t11 = c39223a.f142519c) == 0) {
            aiQuestionViewModel.f18768a.postValue(null);
        } else {
            aiQuestionViewModel.f18768a.postValue((List) ((AiDataModel) t11).getData());
        }
    }

    /* renamed from: c */
    public LiveData<List<AiCommonQuestionTab>> m21982c() {
        return this.f18768a;
    }

    /* renamed from: f */
    public LiveData<List<AiCommonQuestion>> m21985f() {
        return this.f18769b;
    }

    public AiQuestionViewModel(@NonNull Application application) {
        super(application);
        this.f18768a = new MediatorLiveData<>();
        this.f18769b = new MediatorLiveData<>();
    }

    /* renamed from: d */
    public void m21983d() {
        final LiveData<C39223a<AiDataModel<List<AiCommonQuestionTab>>>> liveDataM19275i = C5771i.m19275i(getApplication());
        this.f18768a.addSource(liveDataM19275i, new Observer() { // from class: r8.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiQuestionViewModel.m21981b(this.f143279a, liveDataM19275i, (C39223a) obj);
            }
        });
    }

    /* renamed from: e */
    public void m21984e(String str) {
        final LiveData<C39223a<AiDataModel<List<AiCommonQuestion>>>> liveDataM19276j = C5771i.m19276j(getApplication(), str);
        this.f18769b.addSource(liveDataM19276j, new Observer() { // from class: r8.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiQuestionViewModel.m21980a(this.f143277a, liveDataM19276j, (C39223a) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
