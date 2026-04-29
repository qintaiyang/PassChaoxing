package com.chaoxing.mobile.forward;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.forward.bean.ShareData;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import de.C32518b;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p1133ys.C41761b;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40247k;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC13435a {

    /* renamed from: a */
    public static final String f46159a = "https://los.chaoxingbook.com/";

    /* renamed from: b */
    public static final String f46160b = "https://lib.chaoxingbook.com/";

    /* renamed from: c */
    public static final String f46161c = "http://dev.lib.chaoxingbook.com/";

    /* renamed from: d */
    public static final String f46162d = "http://dev.los.chaoxingbook.com/";

    /* renamed from: e */
    public static final String f46163e = "https://sharewh.chaoxing.com/";

    @InterfaceC40251o("/apis/forward/addForward")
    @InterfaceC40241e
    /* renamed from: a */
    InterfaceC39530d<ResponseBody> m51756a(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("sourceInfo") String sourceInfo, @InterfaceC40239c(C41761b.f151458f) String destination);

    @InterfaceC40242f("/api/plat/device/bind/check")
    /* renamed from: b */
    LiveData<C32518b<String>> m51757b(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40247k({"Content-type:application/json;charset=UTF-8"})
    @InterfaceC40251o("/api/plat/magazine/push")
    /* renamed from: c */
    LiveData<C32518b<String>> m51758c(@InterfaceC40237a RequestBody body);

    @InterfaceC40247k({"Content-type:application/json;charset=UTF-8"})
    @InterfaceC40251o("/api/plat/course/push")
    /* renamed from: d */
    LiveData<C32518b<String>> m51759d(@InterfaceC40237a RequestBody body);

    @InterfaceC40251o("/apis/share/getShare")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<TDataListNew<ShareData>>> m51760e(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("shares") String shares, @InterfaceC40239c("needCount") int needCount);

    @InterfaceC40251o("/apis/superdun/superDunContentCheck")
    @InterfaceC40241e
    /* renamed from: f */
    LiveData<C32518b<TData<String>>> m51761f(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("json") String json);
}
