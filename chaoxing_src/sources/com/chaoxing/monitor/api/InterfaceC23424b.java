package com.chaoxing.monitor.api;

import com.chaoxing.library.data.DataModel;
import com.chaoxing.xingyun.apm.bean.ApmCheckResponse;
import java.util.Map;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.monitor.api.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23424b {

    /* renamed from: a */
    public static final String f86698a = "https://xingyun.chaoxing.com/";

    @InterfaceC40251o("app/collect")
    @InterfaceC40241e
    /* renamed from: a */
    InterfaceC39530d<Map<String, String>> m94036a(@InterfaceC40240d Map<String, String> fields, @InterfaceC40256t("version") String version);

    @InterfaceC40251o("app/transfer/config")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<ApmCheckResponse> m94037b(@InterfaceC40240d Map<String, String> map, @InterfaceC40256t("version") String version);

    @InterfaceC40251o("app/collect/mobileInfo")
    @InterfaceC40241e
    /* renamed from: c */
    InterfaceC39530d<DataModel<String>> m94038c(@InterfaceC40240d Map<String, String> map, @InterfaceC40256t("version") String version);
}
