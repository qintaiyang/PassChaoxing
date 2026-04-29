package com.chaoxing.mobile.study.home.search;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import de.C32518b;
import java.util.List;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchSourceTipViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MutableLiveData<C32518b<List<String>>> f83697a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchSourceTipViewModel$a */
    public class C22648a implements Observer<C32518b<List<String>>> {
        public C22648a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                SearchSourceTipViewModel.this.f83697a.setValue(apiResponse);
            }
        }
    }

    /* renamed from: b */
    public MutableLiveData<C32518b<List<String>>> m90704b() {
        return this.f83697a;
    }

    public SearchSourceTipViewModel(@NonNull Application application) {
        super(application);
        this.f83697a = new MutableLiveData<>();
    }

    /* renamed from: c */
    public void m90705c(LifecycleOwner owner, String searchWord) {
        try {
            C22652d.m90709b().m90711c(C41488a.m167901a(searchWord)).observe(owner, new C22648a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
