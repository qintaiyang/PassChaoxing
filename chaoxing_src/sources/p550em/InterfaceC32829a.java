package p550em;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import p678j9.C35109t;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40251o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: em.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC32829a {

    /* renamed from: a */
    public static final String f126635a = "https://apps.chaoxing.com/";

    @InterfaceC40251o("apis/apk/apkInfos.jspx")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C35109t<ResponseMsg<VersionInfo>>> m133640a(@InterfaceC40239c("apkid") String apkid, @InterfaceC40239c("puid") String puid);
}
