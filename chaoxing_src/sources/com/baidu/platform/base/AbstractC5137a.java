package com.baidu.platform.base;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.core.district.C5271b;
import com.baidu.platform.core.district.C5272c;
import com.baidu.platform.core.geocode.C5277d;
import com.iflytek.cloud.ErrorCode;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.base.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5137a {

    /* renamed from: a */
    private AsyncHttpClient f14568a = new AsyncHttpClient();

    /* renamed from: b */
    private Handler f14569b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    protected final Lock f14570c = new ReentrantLock();

    /* renamed from: d */
    private boolean f14571d = true;

    /* renamed from: e */
    private DistrictResult f14572e = null;

    /* renamed from: f */
    private SearchType f14573f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.base.a$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* renamed from: a */
        final /* synthetic */ AbstractC5138b f14574a;

        /* renamed from: b */
        final /* synthetic */ Object f14575b;

        public a(AbstractC5138b abstractC5138b, Object obj) {
            this.f14574a = abstractC5138b;
            this.f14575b = obj;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            AbstractC5137a.this.m16007a(httpStateError, this.f14574a, this.f14575b);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onSuccess(String str) {
            String str2;
            if (AbstractC5137a.this.m16015b(str)) {
                str2 = str;
            } else {
                String strM16016c = this.f14574a instanceof C5277d ? AbstractC5137a.this.m16016c(str) : "";
                if (!TextUtils.isEmpty(strM16016c)) {
                    str2 = strM16016c;
                }
            }
            AbstractC5137a abstractC5137a = AbstractC5137a.this;
            abstractC5137a.m16011a(str2, this.f14574a, this.f14575b, abstractC5137a.f14568a, this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.base.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC5138b f14577a;

        /* renamed from: b */
        final /* synthetic */ SearchResult f14578b;

        /* renamed from: c */
        final /* synthetic */ Object f14579c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(AbstractC5138b abstractC5138b, SearchResult searchResult, Object obj) {
            this.f14577a = abstractC5138b;
            this.f14578b = searchResult;
            this.f14579c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f14577a != null) {
                AbstractC5137a.this.f14570c.lock();
                try {
                    this.f14577a.mo16020a(this.f14578b, this.f14579c);
                    AbstractC5137a.this.f14570c.unlock();
                } catch (Throwable th2) {
                    AbstractC5137a.this.f14570c.unlock();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m16016c(String str) {
        byte[] urlNeedInfo = {102, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 108, 100};
        try {
            urlNeedInfo = AlgorithmUtil.getUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), Base64.decode(str.getBytes(), 0));
        } catch (Exception unused) {
            Log.e("BaseSearch", "transform result failed");
        }
        return new String(urlNeedInfo).trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m16015b(String str) {
        int iPermissionCheck;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") && !jSONObject.has("status_sp")) {
                return true;
            }
            int i11 = jSONObject.has("status") ? jSONObject.getInt("status") : jSONObject.getInt("status_sp");
            if ((i11 != 105 && i11 != 106) || (iPermissionCheck = PermissionCheck.permissionCheck()) == 0) {
                return true;
            }
            Log.e("BaseSearch", "permissionCheck result is: " + iPermissionCheck);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m16017a(AbstractC5139c abstractC5139c, Object obj, AbstractC5138b abstractC5138b) {
        if (abstractC5138b == null) {
            Log.e(AbstractC5137a.class.getSimpleName(), "The SearchParser is null, must be applied.");
            return false;
        }
        SearchType searchTypeM16019a = abstractC5138b.m16019a();
        this.f14573f = searchTypeM16019a;
        String strM16029b = abstractC5139c.m16029b(searchTypeM16019a);
        if (strM16029b == null) {
            Log.e("BaseSearch", "The sendurl is: " + strM16029b);
            m16008a(abstractC5138b.mo16018a("{SDK_InnerError:{PermissionCheckError:Error}}"), obj, abstractC5138b);
            return false;
        }
        this.f14568a.get(strM16029b, new a(abstractC5138b, obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16011a(String str, AbstractC5138b abstractC5138b, Object obj, AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback) {
        SearchResult searchResultMo16018a = abstractC5138b.mo16018a(str);
        searchResultMo16018a.status = m16004a(str);
        if (m16013a(abstractC5138b, searchResultMo16018a)) {
            m16006a(asyncHttpClient, protoResultCallback, searchResultMo16018a);
            return;
        }
        if (abstractC5138b instanceof C5271b) {
            DistrictResult districtResult = this.f14572e;
            if (districtResult != null) {
                DistrictResult districtResult2 = (DistrictResult) searchResultMo16018a;
                districtResult2.setCityCode(districtResult.getCityCode());
                districtResult2.setCenterPt(this.f14572e.getCenterPt());
            }
            m16008a(searchResultMo16018a, obj, abstractC5138b);
            this.f14571d = true;
            this.f14572e = null;
            ((C5271b) abstractC5138b).m16641a(false);
            return;
        }
        m16008a(searchResultMo16018a, obj, abstractC5138b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16007a(HttpClient.HttpStateError httpStateError, AbstractC5138b abstractC5138b, Object obj) {
        m16008a(abstractC5138b.mo16018a("{SDK_InnerError:{httpStateError:" + httpStateError + "}}"), obj, abstractC5138b);
    }

    /* renamed from: a */
    private void m16008a(SearchResult searchResult, Object obj, AbstractC5138b abstractC5138b) {
        this.f14569b.post(new b(abstractC5138b, searchResult, obj));
    }

    /* renamed from: a */
    private boolean m16013a(AbstractC5138b abstractC5138b, SearchResult searchResult) {
        if (!(abstractC5138b instanceof C5271b)) {
            return false;
        }
        DistrictResult districtResult = (DistrictResult) searchResult;
        if (SearchResult.ERRORNO.RESULT_NOT_FOUND != districtResult.error || districtResult.getCityName() == null || !this.f14571d) {
            return false;
        }
        this.f14571d = false;
        this.f14572e = districtResult;
        ((C5271b) abstractC5138b).m16641a(true);
        return true;
    }

    /* renamed from: a */
    private void m16006a(AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback, SearchResult searchResult) {
        asyncHttpClient.get(new C5272c(((DistrictResult) searchResult).getCityName()).m16029b(this.f14573f), protoResultCallback);
    }

    /* renamed from: a */
    private int m16004a(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    return jSONObject.getInt("status");
                }
                if (jSONObject.has("status_sp")) {
                    return jSONObject.getInt("status_sp");
                }
                return (!jSONObject.has("result") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("result")) == null) ? ErrorCode.MSP_ERROR_NET_SENDSOCK : jSONObjectOptJSONObject.optInt("error");
            } catch (JSONException unused) {
                Log.e("BaseSearch", "Create JSONObject failed when get response result status");
            }
        }
        return ErrorCode.MSP_ERROR_NET_SENDSOCK;
    }
}
