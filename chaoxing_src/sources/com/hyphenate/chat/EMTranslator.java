package com.hyphenate.chat;

import android.os.AsyncTask;
import androidx.activity.C0264s;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.cloud.HttpClientManager;
import com.hyphenate.cloud.HttpResponse;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class EMTranslator {
    static final String mGetLanguagePath = "/languages?api-version=3.0";
    private static EMTranslateParams mParams = null;
    static final String mTranslatePath = "/translate?api-version=3.0";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface TranslationCallback {
        void onResult(String str, String str2);
    }

    private List<EMLanguage> getLanguageListFromResponse(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("translation");
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                JSONObject jSONObject2 = (JSONObject) jSONObject.get(str2);
                if (C0264s.m968a(jSONObject2)) {
                    EMLanguage eMLanguage = new EMLanguage();
                    eMLanguage.LanguageCode = str2;
                    eMLanguage.LanguageName = jSONObject2.getString("name");
                    eMLanguage.LanguageLocalName = jSONObject2.getString("nativeName");
                    arrayList.add(eMLanguage);
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTranslationFromResponse(String str) {
        try {
            return new JSONArray(str).get(0).toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public List<EMLanguage> getSupportedLanguages() {
        String str = mParams.EndPoint + mGetLanguagePath;
        ArrayList arrayList = new ArrayList();
        try {
            HttpResponse httpResponseHttpExecute = HttpClientManager.httpExecute(str, new HashMap(), "", EMHttpClient.GET);
            if (httpResponseHttpExecute.code == 200) {
                return getLanguageListFromResponse(httpResponseHttpExecute.content);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return arrayList;
    }

    public String getTranslatedText(String str) {
        try {
            Object obj = new JSONObject(str).getJSONArray("translations").get(0);
            return obj instanceof JSONObject ? ((JSONObject) obj).getString("text") : "";
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public void translate(final String str, final String str2, final TranslationCallback translationCallback) {
        new AsyncTask<String, Void, HttpResponse>() { // from class: com.hyphenate.chat.EMTranslator.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.AsyncTask
            public /* bridge */ /* synthetic */ HttpResponse doInBackground(String[] strArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                HttpResponse httpResponseDoInBackground2 = doInBackground2(strArr);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return httpResponseDoInBackground2;
            }

            /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
            public HttpResponse doInBackground2(String... strArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    String str3 = EMTranslator.mParams.EndPoint + EMTranslator.mTranslatePath + "&to=" + str2;
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Text", str);
                    jSONArray.put(jSONObject);
                    HashMap map = new HashMap();
                    map.put("Ocp-Apim-Subscription-Key", EMTranslator.mParams.SubscriptionKey);
                    map.put("Content-Type", "application/json; charset=UTF-8");
                    HttpResponse httpResponseHttpExecute = HttpClientManager.httpExecute(str3, map, jSONArray.toString(), EMHttpClient.POST);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return httpResponseHttpExecute;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(HttpResponse httpResponse) {
                if (httpResponse != null) {
                    try {
                        int i11 = httpResponse.code;
                        if (i11 == 200) {
                            String str3 = httpResponse.content;
                            if (str3 != null && str3.length() > 0) {
                                translationCallback.onResult(EMTranslator.this.getTranslatedText(EMTranslator.this.getTranslationFromResponse(str3)), "");
                                return;
                            }
                        } else {
                            EMLog.m113210d("EMTranslator", i11 + Constants.COLON_SEPARATOR + httpResponse.content);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                translationCallback.onResult("", "Fail to translation");
            }
        }.execute(new String[0]);
    }

    public EMTranslator(EMTranslateParams eMTranslateParams) {
        mParams = eMTranslateParams;
        eMTranslateParams.EndPoint = eMTranslateParams.EndPoint.replaceAll("/$", "");
    }
}
