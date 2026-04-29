package p634hs;

import com.chaoxing.library.data.DataModel;
import com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import com.chaoxing.study.contacts.blacklist.persistence.ListModel;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC33684a {

    /* renamed from: a */
    public static final String f128857a = "https://groupyd2.chaoxing.com/";

    @InterfaceC40242f("apis/user/getMineShieldingUserList")
    /* renamed from: a */
    InterfaceC39530d<DataModel<ListModel<BlackPersonEntity>>> m136293a(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("lastValue") String lastValue, @InterfaceC40256t("lastAuxValue") String lastAuxValue, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/user/getShieldingMeUserList")
    /* renamed from: b */
    InterfaceC39530d<DataModel<ListModel<BlackedPersonEntity>>> m136294b(@InterfaceC40256t("shieldPuid") String shieldPuid, @InterfaceC40256t("lastValue") String lastValue, @InterfaceC40256t("lastAuxValue") String lastAuxValue, @InterfaceC40256t("pageSize") int pageSize);
}
