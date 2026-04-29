package com.chaoxing.mobile.intelligentclassroomfeitu.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.ConnectCodeInfo;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.ConnectCodeValidateInfo;
import com.chaoxing.mobile.intelligentclassroomfeitu.viewmodel.IcViewModel;
import de.C32518b;
import p965ti.C40306a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IcViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<ConnectCodeInfo> f58362a;

    /* renamed from: b */
    public final MediatorLiveData<ConnectCodeValidateInfo> f58363b;

    /* renamed from: c */
    public final MediatorLiveData<String> f58364c;

    /* renamed from: e */
    public LiveData<String> m63111e() {
        return this.f58364c;
    }

    /* renamed from: g */
    public LiveData<ConnectCodeInfo> m63113g() {
        return this.f58362a;
    }

    /* renamed from: h */
    public LiveData<ConnectCodeValidateInfo> m63114h() {
        return this.f58363b;
    }

    public IcViewModel(@NonNull Application application) {
        super(application);
        this.f58362a = new MediatorLiveData<>();
        this.f58363b = new MediatorLiveData<>();
        this.f58364c = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m63107a(IcViewModel icViewModel, LiveData liveData, C32518b c32518b) {
        icViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            icViewModel.f58362a.removeSource(liveData);
            if (c32518b.m132376g()) {
                icViewModel.f58362a.setValue((ConnectCodeInfo) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                icViewModel.f58362a.setValue(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m63108b(IcViewModel icViewModel, LiveData liveData, C32518b c32518b) {
        icViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            icViewModel.f58364c.removeSource(liveData);
            if (c32518b.m132376g()) {
                icViewModel.f58364c.setValue((String) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                icViewModel.f58364c.setValue(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m63109c(IcViewModel icViewModel, LiveData liveData, C32518b c32518b) {
        icViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            icViewModel.f58363b.removeSource(liveData);
            if (c32518b.m132376g()) {
                icViewModel.f58363b.setValue((ConnectCodeValidateInfo) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                icViewModel.f58363b.setValue(null);
            }
        }
    }

    /* renamed from: d */
    public void m63110d(String status) {
        final LiveData<C32518b<String>> liveDataM163682a = C40306a.m163681b().m163682a(status);
        this.f58364c.addSource(liveDataM163682a, new Observer() { // from class: vi.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IcViewModel.m63108b(this.f148420a, liveDataM163682a, (C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public void m63112f() {
        final LiveData<C32518b<ConnectCodeInfo>> liveDataM163683c = C40306a.m163681b().m163683c();
        this.f58362a.addSource(liveDataM163683c, new Observer() { // from class: vi.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IcViewModel.m63107a(this.f148422a, liveDataM163683c, (C32518b) obj);
            }
        });
    }

    /* renamed from: i */
    public void m63115i(int connectCode) {
        final LiveData<C32518b<ConnectCodeValidateInfo>> liveDataM163684d = C40306a.m163681b().m163684d(connectCode);
        this.f58363b.addSource(liveDataM163684d, new Observer() { // from class: vi.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IcViewModel.m63109c(this.f148418a, liveDataM163684d, (C32518b) obj);
            }
        });
    }
}
