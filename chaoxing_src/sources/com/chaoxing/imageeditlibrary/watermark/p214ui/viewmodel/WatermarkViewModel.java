package com.chaoxing.imageeditlibrary.watermark.p214ui.viewmodel;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.imageeditlibrary.watermark.CWatermark;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFontData;
import com.chaoxing.imageeditlibrary.watermark.p214ui.viewmodel.WatermarkViewModel;
import com.chaoxing.library.data.DataModel;
import de.C32518b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import lc.InterfaceC37433b;
import p1118yc.C41623a;
import p1144z3.InterfaceC41863p;
import p681jc.C35132b;
import p878q9.C39261d;
import p984uc.C40494a;
import p984uc.C40495b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import q50.InterfaceC39210l;
import tc.C40270a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<C40495b<File>> f24551a;

    /* renamed from: b */
    public MediatorLiveData<List<WatermarkFont>> f24552b;

    /* renamed from: c */
    public InterfaceC41863p<File> f24553c;

    /* renamed from: d */
    public C41623a f24554d;

    /* renamed from: e */
    public List<WatermarkFont> f24555e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.viewmodel.WatermarkViewModel$a */
    public class C7606a implements InterfaceC5575g<File> {
        public C7606a() {
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File file, Object obj, InterfaceC41863p<File> interfaceC41863p, DataSource dataSource, boolean z11) {
            if (file != null && file.isFile() && file.exists()) {
                WatermarkViewModel.this.f24551a.postValue(C40495b.m164879b(file));
                return false;
            }
            WatermarkViewModel.this.f24551a.postValue(C40495b.m164878a("加载图片失败"));
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException glideException, Object obj, InterfaceC41863p<File> interfaceC41863p, boolean z11) {
            WatermarkViewModel.this.f24551a.postValue(C40495b.m164878a("加载图片失败"));
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.viewmodel.WatermarkViewModel$b */
    public class C7607b implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f24557a;

        public C7607b(MutableLiveData mutableLiveData) {
            this.f24557a = mutableLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String str) {
            this.f24557a.postValue(str);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            this.f24557a.postValue(null);
        }
    }

    /* renamed from: f */
    public final LiveData<String> m28616f(final UriFile uriFile) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (uriFile == null) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: yc.b
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return WatermarkViewModel.m28612b(this.f151094a, uriFile);
            }
        }).mo31205b(new C7607b(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public void m28617g(Activity activity) {
        if (this.f24553c != null) {
            ComponentCallbacks2C5403c.m17352C(activity).m17597y(this.f24553c);
        }
    }

    /* renamed from: i */
    public void m28619i(WatermarkFont watermarkFont, InterfaceC37433b.a aVar) {
        this.f24554d.m168536b(getApplication(), watermarkFont, aVar);
    }

    /* renamed from: k */
    public LiveData<List<WatermarkFont>> m28621k() {
        return this.f24552b;
    }

    /* renamed from: l */
    public final String m28622l(String str) {
        return C35132b.m139301b(getApplication()).getAbsolutePath() + "/" + str;
    }

    /* renamed from: m */
    public LiveData<C40495b<File>> m28623m() {
        return this.f24551a;
    }

    /* renamed from: n */
    public WatermarkFont m28624n(String str) {
        for (WatermarkFont watermarkFont : this.f24555e) {
            if (watermarkFont != null && watermarkFont.getUrl().equals(str)) {
                return watermarkFont;
            }
        }
        return null;
    }

    /* renamed from: p */
    public LiveData<C40494a> m28626p(final String str, final int i11, final int i12, final int i13) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: yc.d
            @Override // java.lang.Runnable
            public final void run() {
                mutableLiveData.postValue(C40270a.m163497l(str, i11, i12, i13));
            }
        }).start();
        return mutableLiveData;
    }

    public WatermarkViewModel(@NonNull Application application) {
        super(application);
        this.f24551a = new MediatorLiveData<>();
        this.f24552b = new MediatorLiveData<>();
        this.f24555e = new ArrayList();
        this.f24554d = new C41623a();
    }

    /* renamed from: b */
    public static /* synthetic */ String m28612b(WatermarkViewModel watermarkViewModel, UriFile uriFile) {
        watermarkViewModel.getClass();
        try {
            File file = new File(C35132b.m139300a(watermarkViewModel.getApplication()), "wm_" + System.currentTimeMillis() + "_" + uriFile.getName());
            C39261d.m159725b(watermarkViewModel.getApplication(), uriFile.getUri(), file);
            return file.getAbsolutePath();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m28613c(WatermarkViewModel watermarkViewModel, LiveData liveData, C32518b c32518b) {
        T t11;
        watermarkViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        watermarkViewModel.f24552b.removeSource(liveData);
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            watermarkViewModel.f24555e.clear();
            if (((DataModel) c32518b.f125855c).getData() != null && ((WatermarkFontData) ((DataModel) c32518b.f125855c).getData()).list != null) {
                watermarkViewModel.f24555e.addAll(((WatermarkFontData) ((DataModel) c32518b.f125855c).getData()).list);
            }
            for (WatermarkFont watermarkFont : watermarkViewModel.f24555e) {
                File file = new File(watermarkViewModel.m28622l(watermarkFont.getName()));
                if (file.exists()) {
                    watermarkFont.setFontPath(file.getAbsolutePath());
                    watermarkFont.setProgress(100);
                }
            }
        }
        watermarkViewModel.f24552b.postValue(watermarkViewModel.f24555e);
    }

    /* renamed from: h */
    public LiveData<String> m28618h(Uri uri) {
        return Transformations.switchMap(UriFile.factory().mo22841d().mo22828a(getApplication(), uri), new InterfaceC39210l() { // from class: yc.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return this.f151103a.m28616f((UriFile) obj);
            }
        });
    }

    /* renamed from: j */
    public void m28620j(Activity activity, String str) {
        ComponentCallbacks2C5415k componentCallbacks2C5415kM17352C = ComponentCallbacks2C5403c.m17352C(activity);
        C5414j<File> c5414jMo17562A = componentCallbacks2C5415kM17352C.mo17562A();
        C5576h c5576h = new C5576h();
        c5576h.m18267F().mo17833b();
        componentCallbacks2C5415kM17352C.mo17582U(c5576h);
        this.f24553c = c5414jMo17562A.load(str).mo17550o1(new C7606a()).m17518A1();
    }

    /* renamed from: o */
    public void m28625o() {
        final LiveData<C32518b<DataModel<WatermarkFontData>>> liveDataMo28410c;
        if (CWatermark.m28403b().m28404c() != null && (liveDataMo28410c = CWatermark.m28403b().m28404c().mo28410c()) != null) {
            this.f24552b.addSource(liveDataMo28410c, new Observer() { // from class: yc.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    WatermarkViewModel.m28613c(this.f151096a, liveDataMo28410c, (C32518b) obj);
                }
            });
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        C41623a c41623a = this.f24554d;
        if (c41623a != null) {
            c41623a.m168535a();
        }
    }
}
