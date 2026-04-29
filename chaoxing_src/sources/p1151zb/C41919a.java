package p1151zb;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.album.bean.AlbumFolder;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ec.C32803b;
import java.util.ArrayList;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41919a {

    /* renamed from: a */
    public static volatile C41919a f152177a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zb.a$a */
    public class a implements InterfaceC40499d<List<AlbumFolder>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f152178a;

        public a(MutableLiveData mutableLiveData) {
            this.f152178a = mutableLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<AlbumFolder> list) {
            this.f152178a.postValue(list);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            this.f152178a.postValue(new ArrayList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: zb.a$b */
    public class b implements InterfaceC40498c<List<AlbumFolder>> {

        /* renamed from: a */
        public final /* synthetic */ Context f152180a;

        /* renamed from: b */
        public final /* synthetic */ int f152181b;

        /* renamed from: c */
        public final /* synthetic */ AlbumSelector.UriMode f152182c;

        /* renamed from: d */
        public final /* synthetic */ List f152183d;

        public b(Context context, int i11, AlbumSelector.UriMode uriMode, List list) {
            this.f152180a = context;
            this.f152181b = i11;
            this.f152182c = uriMode;
            this.f152183d = list;
        }

        /* renamed from: a */
        public List<AlbumFolder> m169505a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<AlbumFolder> listM133373e = C32803b.m133373e(this.f152180a, this.f152181b, this.f152182c, this.f152183d);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM133373e;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<AlbumFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<AlbumFolder> listM169505a = m169505a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM169505a;
        }
    }

    /* renamed from: a */
    public static C41919a m169502a() {
        if (f152177a == null) {
            synchronized (C41919a.class) {
                try {
                    if (f152177a == null) {
                        f152177a = new C41919a();
                    }
                } finally {
                }
            }
        }
        return f152177a;
    }

    /* renamed from: b */
    public LiveData<List<AlbumFolder>> m169503b(Context context, int i11, AlbumSelector.UriMode uriMode, List<String> list) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C40496a.m164886b().mo31222a(new b(context, i11, uriMode, list)).mo31205b(new a(mutableLiveData));
        return mutableLiveData;
    }
}
