package p892qo;

import android.content.Context;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity;
import com.networkbench.agent.impl.instrumentation.NBSWebChromeClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p636hw.InterfaceC33699a;
import ro.C39590a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39306a implements InterfaceC33699a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qo.a$a */
    public class a implements Observer<List<WhitelistEntity>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f142967a;

        public a(final MediatorLiveData val$whiteList) {
            this.f142967a = val$whiteList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<WhitelistEntity> list) {
            ArrayList arrayList = new ArrayList();
            Iterator<WhitelistEntity> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getBlackData());
            }
            this.f142967a.postValue(arrayList);
        }
    }

    @Override // p636hw.InterfaceC33699a
    /* renamed from: a */
    public LiveData<List<String>> mo136433a(Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C39590a.m160590n(context).m160595o().observeForever(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    @Override // p636hw.InterfaceC33699a
    /* renamed from: b */
    public void mo136434b(WebView view, int newProgress) {
        NBSWebChromeClient.initJSMonitor(view, newProgress);
    }
}
