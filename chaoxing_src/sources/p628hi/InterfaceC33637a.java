package p628hi;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeInfo;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeValidateInfo;
import de.C32518b;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC33637a {
    @InterfaceC40242f("apis/toScreen/getNewConnectCode")
    /* renamed from: a */
    LiveData<C32518b<ConnectCodeInfo>> m136000a();

    @InterfaceC40242f("apis/toScreen/toScreenSwitchStatus")
    /* renamed from: b */
    LiveData<C32518b<String>> m136001b(@InterfaceC40256t("status") String status);

    @InterfaceC40242f("api/getScreenSharedStatus")
    /* renamed from: c */
    LiveData<C32518b<String>> m136002c();

    @InterfaceC40242f("apis/toScreen/isCodeValid")
    /* renamed from: d */
    LiveData<C32518b<ConnectCodeValidateInfo>> m136003d(@InterfaceC40256t("connectCode") int connectCode);
}
