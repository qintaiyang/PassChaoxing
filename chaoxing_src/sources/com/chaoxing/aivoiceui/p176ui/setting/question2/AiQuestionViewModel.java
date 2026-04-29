package com.chaoxing.aivoiceui.p176ui.setting.question2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.persistent.find.C5245i;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestion;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.p176ui.setting.question2.AiQuestionViewModel;
import java.util.List;
import p323q6.C6694a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiQuestionViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<AiCommonQuestionTab>> f17041a;

    /* renamed from: b */
    public final MediatorLiveData<List<AiCommonQuestion>> f17042b;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m18741a(AiQuestionViewModel aiQuestionViewModel, LiveData liveData, C6694a c6694a) {
        T t9;
        aiQuestionViewModel.f17042b.removeSource(liveData);
        if (!c6694a.m22081g() || (t9 = c6694a.f20197c) == 0) {
            aiQuestionViewModel.f17042b.postValue(null);
        } else {
            aiQuestionViewModel.f17042b.postValue((List) ((AiDataModel) t9).getData());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m18742b(AiQuestionViewModel aiQuestionViewModel, LiveData liveData, C6694a c6694a) {
        T t9;
        aiQuestionViewModel.f17041a.removeSource(liveData);
        if (!c6694a.m22081g() || (t9 = c6694a.f20197c) == 0) {
            aiQuestionViewModel.f17041a.postValue(null);
        } else {
            aiQuestionViewModel.f17041a.postValue((List) ((AiDataModel) t9).getData());
        }
    }

    /* renamed from: c */
    public LiveData<List<AiCommonQuestionTab>> m18743c() {
        return this.f17041a;
    }

    /* renamed from: f */
    public LiveData<List<AiCommonQuestion>> m18746f() {
        return this.f17042b;
    }

    public AiQuestionViewModel(@NonNull Application application) {
        super(application);
        this.f17041a = new MediatorLiveData<>();
        this.f17042b = new MediatorLiveData<>();
    }

    /* renamed from: d */
    public void m18744d() {
        final LiveData<C6694a<AiDataModel<List<AiCommonQuestionTab>>>> liveDataM16015i = C5245i.m16015i(getApplication());
        this.f17041a.addSource(liveDataM16015i, new Observer() { // from class: r8.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiQuestionViewModel.m18742b(this.f20351a, liveDataM16015i, (C6694a) obj);
            }
        });
    }

    /* renamed from: e */
    public void m18745e(String str) {
        final LiveData<C6694a<AiDataModel<List<AiCommonQuestion>>>> liveDataM16016j = C5245i.m16016j(getApplication(), str);
        this.f17042b.addSource(liveDataM16016j, new Observer() { // from class: r8.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiQuestionViewModel.m18741a(this.f20349a, liveDataM16016j, (C6694a) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
