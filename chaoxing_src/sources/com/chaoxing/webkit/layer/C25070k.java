package com.chaoxing.webkit.layer;

import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.webkit.layer.bean.AttDom;
import com.taobao.accs.common.Constants;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.webkit.layer.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25070k {

    /* renamed from: a */
    public static volatile C25070k f95548a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.k$a */
    public class a implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f95549a;

        public a(final MutableLiveData val$authorityLiveData) {
            this.f95549a = val$authorityLiveData;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String value) {
            this.f95549a.postValue(Boolean.valueOf("1".equals(value)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.k$b */
    public class b implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f95551a;

        public b(final MediatorLiveData val$infoLiveData) {
            this.f95551a = val$infoLiveData;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String attJson) {
            MediatorLiveData mediatorLiveData = this.f95551a;
            LiveData<List<AttDom>> liveDataM102750b = C25073n.m102750b(attJson);
            final MediatorLiveData mediatorLiveData2 = this.f95551a;
            Objects.requireNonNull(mediatorLiveData2);
            mediatorLiveData.addSource(liveDataM102750b, new Observer() { // from class: com.chaoxing.webkit.layer.l
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData2.postValue((List) obj);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.k$c */
    public class c implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f95553a;

        public c(final MutableLiveData val$boundsLiveData) {
            this.f95553a = val$boundsLiveData;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String attJson) {
            this.f95553a.postValue(C25073n.m102754f(attJson));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.k$d */
    public class d implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f95555a;

        public d(final MutableLiveData val$changeLiveData) {
            this.f95555a = val$changeLiveData;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String value) {
            this.f95555a.postValue(Boolean.TRUE);
        }
    }

    /* renamed from: c */
    public static C25070k m102738c() {
        if (f95548a == null) {
            synchronized (C25070k.class) {
                try {
                    if (f95548a == null) {
                        f95548a = new C25070k();
                    }
                } finally {
                }
            }
        }
        return f95548a;
    }

    /* renamed from: a */
    public LiveData<Boolean> m102739a(WebView webView, String sizeJson) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        webView.evaluateJavascript(String.format("javascript:changeAttachmentSize(%s)", sizeJson), new d(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: d */
    public LiveData<Boolean> m102741d(WebView webView) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (webView == null) {
            mutableLiveData.postValue(Boolean.FALSE);
            return mutableLiveData;
        }
        webView.evaluateJavascript(String.format("javascript:getUIAttachmentAuthority(%s)", m102744g()), new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: e */
    public LiveData<List<AttDom>> m102742e(WebView webView) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        webView.evaluateJavascript("javascript:getAttachmentBounds()", new c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: f */
    public LiveData<List<AttDom>> m102743f(WebView webView) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        webView.evaluateJavascript("javascript:getAttachmentInfo()", new b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public String m102744g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("system", Build.VERSION.RELEASE);
            jSONObject.put(Constants.KEY_MODEL, Build.MODEL);
            jSONObject.put("brand", Build.BRAND);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: b */
    public LiveData<List<AttDom>> m102740b(String json) {
        return C25073n.m102750b(json);
    }
}
