package com.chaoxing.mobile.notify;

import androidx.lifecycle.LiveData;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.fanzhou.p294to.TData;
import de.C32518b;
import java.util.Map;
import p678j9.C35109t;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC19063c {

    /* renamed from: a */
    public static final String f69657a = "https://appswh.chaoxing.com/";

    @InterfaceC40251o("apis/summary/sendSummary")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<TData<String>>> m74956a(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/summary/deleteSummary")
    /* renamed from: b */
    LiveData<C32518b<TData<String>>> m74957b(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("cid") String cid);

    @InterfaceC40251o("apis/summary/updateSummary")
    @InterfaceC40241e
    /* renamed from: c */
    LiveData<C32518b<TData<String>>> m74958c(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/summary/recallSummary")
    /* renamed from: d */
    LiveData<C32518b<TData<String>>> m74959d(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("cid") String cid);

    @InterfaceC40242f("apis/appraise/insertUserAppraise")
    /* renamed from: e */
    LiveData<C35109t<ResponseData2>> m74960e(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("type") String type);
}
