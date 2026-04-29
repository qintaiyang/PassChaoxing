package com.baidu.speech.utils.auth;

import com.baidu.speech.utils.LogUtil;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JsonResponseHandler extends ResponseHandler {
    private static final String TAG = "JsonResponseHandler";
    public static final String UTF8_BOM = "\ufeff";

    private static String getResponseString(byte[] bArr, String str) {
        String str2;
        if (bArr == null) {
            str2 = null;
        } else {
            try {
                str2 = new String(bArr, str);
            } catch (UnsupportedEncodingException e11) {
                LogUtil.m16924e(TAG, "Encoding response into string failed" + e11.toString());
                return null;
            }
        }
        return (str2 == null || !str2.startsWith("\ufeff")) ? str2 : str2.substring(1);
    }

    private JSONObject parseResponse(byte[] bArr) throws JSONException {
        String responseString;
        if (bArr == null || (responseString = getResponseString(bArr, "utf-8")) == null) {
            return null;
        }
        return new JSONObject(responseString.trim());
    }

    public void onFailure(int i11, Map<String, List<String>> map, String str, Throwable th2) {
    }

    @Override // com.baidu.speech.utils.auth.ResponseHandler
    public void onSuccess(int i11, Map<String, List<String>> map, String str, byte[] bArr) {
        try {
            JSONObject response = parseResponse(bArr);
            if (response != null) {
                onSuccess(i11, map, response);
            } else {
                onFailure(i11, map, new JSONException("Unexpected response type JsonResponseHandler"), (JSONObject) null);
            }
        } catch (JSONException e11) {
            onFailure(i11, map, e11, (JSONObject) null);
            e11.printStackTrace();
        }
    }

    @Override // com.baidu.speech.utils.auth.ResponseHandler
    public void onFailure(int i11, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2) {
        if (bArr != null) {
            try {
                JSONObject response = parseResponse(bArr);
                if (response != null) {
                    onFailure(i11, map, th2, response);
                } else {
                    onFailure(i11, map, new JSONException("Unexpected response type JsonResponseHandler"), (JSONObject) null);
                }
            } catch (JSONException e11) {
                onFailure(i11, map, e11, (JSONObject) null);
            }
        }
    }

    public void onSuccess(int i11, Map<String, List<String>> map, JSONObject jSONObject) {
    }

    public void onFailure(int i11, Map<String, List<String>> map, Throwable th2, JSONObject jSONObject) {
    }
}
