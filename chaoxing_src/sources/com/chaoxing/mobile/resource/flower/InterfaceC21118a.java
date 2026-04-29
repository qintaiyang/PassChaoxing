package com.chaoxing.mobile.resource.flower;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.attention.model.SelfAction;
import com.chaoxing.mobile.main.Model.PersonalPrivacy;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsgList;
import de.C32518b;
import p929rq.C39598f;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC21118a {

    /* renamed from: a */
    public static final String f77572a = "https://floweryd.chaoxing.com/";

    /* renamed from: b */
    public static final String f77573b = "https://apps.chaoxing.com/";

    /* renamed from: c */
    public static final String f77574c = "https://learn.chaoxing.com/";

    @InterfaceC40242f("apis/subscribe/isExistsSharedSubscribe.jspx")
    /* renamed from: a */
    LiveData<C32518b<String>> m83420a(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/activity/getActivity")
    /* renamed from: b */
    LiveData<C32518b<TDataList<SelfAction>>> m83421b(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("types") String types, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/flower/getUserTong")
    @InterfaceC40241e
    /* renamed from: c */
    InterfaceC39530d<TDataList<UserFlower>> m83422c(@InterfaceC40256t("puid") String puid, @InterfaceC40239c("puids") String puids, @InterfaceC40239c(C39598f.f143720f) int f11);

    @InterfaceC40251o("apis/flower/getUserTong")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<TDataList<UserFlower>>> m83423d(@InterfaceC40256t("puid") String puid, @InterfaceC40239c("puids") String puids);

    @InterfaceC40242f("apis/user/getUserRights")
    /* renamed from: e */
    LiveData<C32518b<TMsgList<PersonalPrivacy>>> m83424e(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("rights") String rights);
}
