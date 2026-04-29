package com.baidu.platform.base;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.core.district.C4745b;
import com.baidu.platform.core.district.C4746c;
import com.baidu.platform.core.geocode.C4751d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.base.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4611a {

    /* renamed from: a */
    private AsyncHttpClient f12841a = new AsyncHttpClient();

    /* renamed from: b */
    private Handler f12842b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    protected final Lock f12843c = new ReentrantLock();

    /* renamed from: d */
    private boolean f12844d = true;

    /* renamed from: e */
    private DistrictResult f12845e = null;

    /* renamed from: f */
    private SearchType f12846f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.base.a$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* renamed from: a */
        final /* synthetic */ AbstractC4612b f12847a;

        /* renamed from: b */
        final /* synthetic */ Object f12848b;

        public a(AbstractC4612b abstractC4612b, Object obj) {
            this.f12847a = abstractC4612b;
            this.f12848b = obj;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            AbstractC4611a.this.m12726a(httpStateError, this.f12847a, this.f12848b);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onSuccess(String str) {
            String str2;
            if (AbstractC4611a.this.m12734b(str)) {
                str2 = str;
            } else {
                String strM12735c = this.f12847a instanceof C4751d ? AbstractC4611a.this.m12735c(str) : "";
                if (!TextUtils.isEmpty(strM12735c)) {
                    str2 = strM12735c;
                }
            }
            AbstractC4611a abstractC4611a = AbstractC4611a.this;
            abstractC4611a.m12730a(str2, this.f12847a, this.f12848b, abstractC4611a.f12841a, this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.base.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC4612b f12850a;

        /* renamed from: b */
        final /* synthetic */ SearchResult f12851b;

        /* renamed from: c */
        final /* synthetic */ Object f12852c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(AbstractC4612b abstractC4612b, SearchResult searchResult, Object obj) {
            this.f12850a = abstractC4612b;
            this.f12851b = searchResult;
            this.f12852c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f12850a != null) {
                AbstractC4611a.this.f12843c.lock();
                try {
                    this.f12850a.mo12739a(this.f12851b, this.f12852c);
                    AbstractC4611a.this.f12843c.unlock();
                } catch (Throwable th) {
                    AbstractC4611a.this.f12843c.unlock();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m12735c(String str) {
        byte[] urlNeedInfo = {102, 97, InterfaceC3351j.a.f6129s0, 108, 100};
        try {
            urlNeedInfo = AlgorithmUtil.getUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), Base64.decode(str.getBytes(), 0));
        } catch (Exception unused) {
            Log.e("BaseSearch", "transform result failed");
        }
        return new String(urlNeedInfo).trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m12734b(String str) {
        int iPermissionCheck;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") && !jSONObject.has("status_sp")) {
                return true;
            }
            int i9 = jSONObject.has("status") ? jSONObject.getInt("status") : jSONObject.getInt("status_sp");
            if ((i9 != 105 && i9 != 106) || (iPermissionCheck = PermissionCheck.permissionCheck()) == 0) {
                return true;
            }
            Log.e("BaseSearch", "permissionCheck result is: " + iPermissionCheck);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m12736a(AbstractC4613c abstractC4613c, Object obj, AbstractC4612b abstractC4612b) {
        if (abstractC4612b == null) {
            Log.e(AbstractC4611a.class.getSimpleName(), "The SearchParser is null, must be applied.");
            return false;
        }
        SearchType searchTypeM12738a = abstractC4612b.m12738a();
        this.f12846f = searchTypeM12738a;
        String strM12748b = abstractC4613c.m12748b(searchTypeM12738a);
        if (strM12748b == null) {
            Log.e("BaseSearch", "The sendurl is: " + strM12748b);
            m12727a(abstractC4612b.mo12737a("{SDK_InnerError:{PermissionCheckError:Error}}"), obj, abstractC4612b);
            return false;
        }
        this.f12841a.get(strM12748b, new a(abstractC4612b, obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12730a(String str, AbstractC4612b abstractC4612b, Object obj, AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback) {
        SearchResult searchResultMo12737a = abstractC4612b.mo12737a(str);
        searchResultMo12737a.status = m12723a(str);
        if (m12732a(abstractC4612b, searchResultMo12737a)) {
            m12725a(asyncHttpClient, protoResultCallback, searchResultMo12737a);
            return;
        }
        if (abstractC4612b instanceof C4745b) {
            DistrictResult districtResult = this.f12845e;
            if (districtResult != null) {
                DistrictResult districtResult2 = (DistrictResult) searchResultMo12737a;
                districtResult2.setCityCode(districtResult.getCityCode());
                districtResult2.setCenterPt(this.f12845e.getCenterPt());
            }
            m12727a(searchResultMo12737a, obj, abstractC4612b);
            this.f12844d = true;
            this.f12845e = null;
            ((C4745b) abstractC4612b).m13360a(false);
            return;
        }
        m12727a(searchResultMo12737a, obj, abstractC4612b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12726a(HttpClient.HttpStateError httpStateError, AbstractC4612b abstractC4612b, Object obj) {
        m12727a(abstractC4612b.mo12737a("{SDK_InnerError:{httpStateError:" + httpStateError + "}}"), obj, abstractC4612b);
    }

    /* renamed from: a */
    private void m12727a(SearchResult searchResult, Object obj, AbstractC4612b abstractC4612b) {
        this.f12842b.post(new b(abstractC4612b, searchResult, obj));
    }

    /* renamed from: a */
    private boolean m12732a(AbstractC4612b abstractC4612b, SearchResult searchResult) {
        if (!(abstractC4612b instanceof C4745b)) {
            return false;
        }
        DistrictResult districtResult = (DistrictResult) searchResult;
        if (SearchResult.ERRORNO.RESULT_NOT_FOUND != districtResult.error || districtResult.getCityName() == null || !this.f12844d) {
            return false;
        }
        this.f12844d = false;
        this.f12845e = districtResult;
        ((C4745b) abstractC4612b).m13360a(true);
        return true;
    }

    /* renamed from: a */
    private void m12725a(AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback, SearchResult searchResult) {
        asyncHttpClient.get(new C4746c(((DistrictResult) searchResult).getCityName()).m12748b(this.f12846f), protoResultCallback);
    }

    /* renamed from: a */
    private int m12723a(String str) {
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
                if (!jSONObject.has(C6276i.f19320c) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(C6276i.f19320c)) == null) {
                    return 10204;
                }
                return jSONObjectOptJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
            } catch (JSONException unused) {
                Log.e("BaseSearch", "Create JSONObject failed when get response result status");
            }
        }
        return 10204;
    }
}
