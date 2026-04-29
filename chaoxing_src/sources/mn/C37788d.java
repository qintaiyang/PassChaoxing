package mn;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.provider.ContextProvider;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelData;
import com.chaoxing.mobile.study.home.mainpage.bean.RefreshData;
import ie.C33960f;
import ie.C33967m;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mn.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37788d {

    /* renamed from: a */
    public static final String f139497a = "sp_mainpage_data";

    /* renamed from: b */
    public static final String f139498b = "_last_channel";

    /* renamed from: c */
    public static final String f139499c = "sp_mainpage_page";

    /* renamed from: d */
    public static final String f139500d = "_mainpage_last_loadTag";

    /* renamed from: e */
    public static volatile C37788d f139501e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mn.d$a */
    public class a implements InterfaceC40499d<ChannelData> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f139502a;

        public a(final MutableLiveData val$channelLiveData) {
            this.f139502a = val$channelLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ChannelData data) {
            this.f139502a.postValue(data);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f139502a.postValue(new ChannelData());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mn.d$b */
    public class b implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f139504a;

        public b(final MutableLiveData val$liveData) {
            this.f139504a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            this.f139504a.postValue(aBoolean);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f139504a.postValue(Boolean.FALSE);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ ChannelData m155441a(Context context, String str) {
        String strM137208o = C33967m.m137208o(context, "sp_mainpage_data", str + f139498b, "");
        return C33960f.m137127c(strM137208o) ? new ChannelData() : (ChannelData) C41243d.m166798a().m107935r(strM137208o, ChannelData.class);
    }

    /* renamed from: e */
    public static C37788d m155444e() {
        if (f139501e == null) {
            synchronized (C37788d.class) {
                try {
                    if (f139501e == null) {
                        f139501e = new C37788d();
                    }
                } finally {
                }
            }
        }
        return f139501e;
    }

    /* renamed from: d */
    public LiveData<Boolean> m155445d(final String puid, final RefreshData data) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (data == null) {
            mutableLiveData.postValue(Boolean.FALSE);
            return mutableLiveData;
        }
        final Context contextM23416a = ContextProvider.m23416a();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: mn.a
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C37788d.m155443c(data, contextM23416a, puid);
            }
        }).mo31205b(new b(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: f */
    public LiveData<ChannelData> m155446f(final String puid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final Context contextM23416a = ContextProvider.m23416a();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: mn.c
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C37788d.m155441a(contextM23416a, puid);
            }
        }).mo31205b(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public void m155447g(final String puid, final ChannelData data) {
        if (data != null) {
            final Context contextM23416a = ContextProvider.m23416a();
            C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: mn.b
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C37788d.m155442b(data, contextM23416a, puid);
                }
            }).execute();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m155442b(ChannelData channelData, Context context, String str) {
        C33967m.m137187A(context, "sp_mainpage_data", str + f139498b, C41243d.m166798a().m107913D(channelData));
        return Boolean.TRUE;
    }

    /* renamed from: c */
    public static /* synthetic */ Boolean m155443c(RefreshData refreshData, Context context, String str) {
        boolean z11;
        long taskTimestamp = refreshData.getTaskTimestamp();
        if (taskTimestamp != C33967m.m137206m(context, "sp_mainpage_page", str + f139500d, 0L)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            C33967m.m137196c(context, "sp_mainpage_page");
            C33967m.m137218y(context, "sp_mainpage_page", str + f139500d, taskTimestamp);
        }
        return Boolean.valueOf(z11);
    }
}
