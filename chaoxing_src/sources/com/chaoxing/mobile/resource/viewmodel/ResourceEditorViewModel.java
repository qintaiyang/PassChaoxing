package com.chaoxing.mobile.resource.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.bean.SortResult;
import com.chaoxing.mobile.resource.persistence.C21240f;
import com.chaoxing.mobile.resource.persistence.C21245k;
import com.chaoxing.mobile.resource.viewmodel.ResourceEditorViewModel;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26108n;
import de.C32518b;
import java.util.ArrayList;
import java.util.Map;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceEditorViewModel extends AndroidViewModel {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ LiveData m85319b(final C32518b c32518b) {
        T t11;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((Result) t11).getStatus() == 1) {
            mediatorLiveData.addSource(C21240f.m83875h().m83877e((Resource) ((Result) c32518b.f125855c).getData()), new Observer() { // from class: pl.d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData.postValue(c32518b);
                }
            });
            return mediatorLiveData;
        }
        mediatorLiveData.postValue(c32518b);
        return mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ LiveData m85320c(final C32518b c32518b) {
        T t11;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (!c32518b.m132376g() || (t11 = c32518b.f125855c) == 0 || ((Data1) t11).getResult() != 1 || ((Data1) c32518b.f125855c).getData() == null) {
            mediatorLiveData.postValue(c32518b);
            return mediatorLiveData;
        }
        SortResult sortResult = (SortResult) ((Data1) c32518b.f125855c).getData();
        if (sortResult.getSuccessList() == null) {
            sortResult.setSuccessList(new ArrayList());
        }
        mediatorLiveData.addSource(C21240f.m83875h().m83879g(sortResult.getSuccessList()), new Observer() { // from class: pl.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ResourceEditorViewModel.m85321d(c32518b, mediatorLiveData, (Boolean) obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m85321d(C32518b c32518b, MediatorLiveData mediatorLiveData, Boolean bool) {
        ((Data1) c32518b.f125855c).setMsg("操作成功");
        mediatorLiveData.postValue(c32518b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ LiveData m85323f(String str, final C32518b c32518b) {
        T t11;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((Result) t11).getStatus() == 1) {
            mediatorLiveData.addSource(C21240f.m83875h().m83878f((Resource) ((Result) c32518b.f125855c).getData(), str), new Observer() { // from class: pl.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData.postValue(c32518b);
                }
            });
            return mediatorLiveData;
        }
        mediatorLiveData.postValue(c32518b);
        return mediatorLiveData;
    }

    public ResourceEditorViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: g */
    public LiveData<C32518b<Result<Resource>>> m85324g(Map<String, String> params) {
        return Transformations.switchMap(C21245k.m83889e().m83890d(params), new InterfaceC39210l() { // from class: pl.a
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return ResourceEditorViewModel.m85319b((C32518b) obj);
            }
        });
    }

    /* renamed from: h */
    public LiveData<C32518b<Data1<SortResult>>> m85325h(Map<String, String> params) {
        return Transformations.switchMap(C21245k.m83889e().m83896k(C26108n.f100229c, params), new InterfaceC39210l() { // from class: pl.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return ResourceEditorViewModel.m85320c((C32518b) obj);
            }
        });
    }

    /* renamed from: i */
    public LiveData<C32518b<Result<Resource>>> m85326i(Map<String, String> params, final String editFolderKey) {
        return Transformations.switchMap(C21245k.m83889e().m83898m(params), new InterfaceC39210l() { // from class: pl.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return ResourceEditorViewModel.m85323f(editFolderKey, (C32518b) obj);
            }
        });
    }
}
