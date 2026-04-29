package com.chaoxing.mobile.recent;

import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.loader.Result;
import java.util.List;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40251o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.recent.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC20733a {

    /* renamed from: a */
    public static final String f76176a = "https://apps.chaoxing.com/";

    @InterfaceC40251o("apis/recent/getRecord.jspx")
    @InterfaceC40241e
    /* renamed from: a */
    InterfaceC39530d<Result<List<Resource>>> m82033a(@InterfaceC40239c("pageSize") int pageSize);

    @InterfaceC40251o("apis/recent/syncRecord.jspx")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<ResponseBody> m82034b(@InterfaceC40239c("channelList") String channelList);
}
