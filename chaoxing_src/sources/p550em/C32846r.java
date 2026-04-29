package p550em;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import p678j9.C35095f;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: em.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32846r {
    /* renamed from: b */
    public LiveData<ResponseData<VersionInfo>> m133664b(@NonNull String apkId, String puid) {
        final LiveData<C35109t<ResponseMsg<VersionInfo>>> liveDataM133640a = ((InterfaceC32829a) C35095f.m139223e("https://apps.chaoxing.com/").m140462o(InterfaceC32829a.class)).m133640a(apkId, puid);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM133640a, new Observer() { // from class: em.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32846r.m133663a(mediatorLiveData, liveDataM133640a, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: a */
    public static /* synthetic */ void m133663a(MediatorLiveData mediatorLiveData, LiveData liveData, C35109t c35109t) {
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful()) {
            ResponseMsg responseMsg = (ResponseMsg) c35109t.m139286g();
            mediatorLiveData.setValue(new ResponseData(responseMsg.getResult(), (VersionInfo) responseMsg.getMsg(), responseMsg.getErrorMsg()));
            return;
        }
        mediatorLiveData.setValue(new ResponseData(0, null, C6759c.m24571b(C8207R.string.settings_fetch_version_info_failed) + "(" + c35109t.m139287h() + ")"));
    }
}
