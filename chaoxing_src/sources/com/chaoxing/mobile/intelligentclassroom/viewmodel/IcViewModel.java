package com.chaoxing.mobile.intelligentclassroom.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeInfo;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeValidateInfo;
import com.chaoxing.mobile.intelligentclassroom.viewmodel.IcViewModel;
import de.C32518b;
import p686ji.C35152a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IcViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<ConnectCodeInfo> f57789a;

    /* renamed from: b */
    public final MediatorLiveData<ConnectCodeValidateInfo> f57790b;

    /* renamed from: c */
    public final MediatorLiveData<String> f57791c;

    /* renamed from: e */
    public LiveData<String> m62502e() {
        return this.f57791c;
    }

    /* renamed from: g */
    public LiveData<ConnectCodeInfo> m62504g() {
        return this.f57789a;
    }

    /* renamed from: h */
    public LiveData<ConnectCodeValidateInfo> m62505h() {
        return this.f57790b;
    }

    public IcViewModel(@NonNull Application application) {
        super(application);
        this.f57789a = new MediatorLiveData<>();
        this.f57790b = new MediatorLiveData<>();
        this.f57791c = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m62498a(IcViewModel icViewModel, LiveData liveData, C32518b c32518b) {
        icViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            icViewModel.f57790b.removeSource(liveData);
            if (c32518b.m132376g()) {
                icViewModel.f57790b.setValue((ConnectCodeValidateInfo) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                icViewModel.f57790b.setValue(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m62499b(IcViewModel icViewModel, LiveData liveData, C32518b c32518b) {
        icViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            icViewModel.f57789a.removeSource(liveData);
            if (c32518b.m132376g()) {
                icViewModel.f57789a.setValue((ConnectCodeInfo) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                icViewModel.f57789a.setValue(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m62500c(IcViewModel icViewModel, LiveData liveData, C32518b c32518b) {
        icViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            icViewModel.f57791c.removeSource(liveData);
            if (c32518b.m132376g()) {
                icViewModel.f57791c.setValue((String) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                icViewModel.f57791c.setValue(null);
            }
        }
    }

    /* renamed from: d */
    public void m62501d(String status) {
        final LiveData<C32518b<String>> liveDataM139505a = C35152a.m139504b().m139505a(status);
        this.f57791c.addSource(liveDataM139505a, new Observer() { // from class: mi.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IcViewModel.m62500c(this.f139314a, liveDataM139505a, (C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public void m62503f() {
        final LiveData<C32518b<ConnectCodeInfo>> liveDataM139506c = C35152a.m139504b().m139506c();
        this.f57789a.addSource(liveDataM139506c, new Observer() { // from class: mi.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IcViewModel.m62499b(this.f139316a, liveDataM139506c, (C32518b) obj);
            }
        });
    }

    /* renamed from: i */
    public void m62506i(int connectCode) {
        final LiveData<C32518b<ConnectCodeValidateInfo>> liveDataM139507d = C35152a.m139504b().m139507d(connectCode);
        this.f57790b.addSource(liveDataM139507d, new Observer() { // from class: mi.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IcViewModel.m62498a(this.f139312a, liveDataM139507d, (C32518b) obj);
            }
        });
    }
}
