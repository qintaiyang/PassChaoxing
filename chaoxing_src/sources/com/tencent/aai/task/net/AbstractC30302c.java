package com.tencent.aai.task.net;

import android.text.TextUtils;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.log.AAILogger;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.task.config.C30296b;
import com.tencent.aai.task.net.networktime.C30305c;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.task.net.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30302c {

    /* renamed from: a */
    public static final String f115358a = "c";

    /* renamed from: a */
    public static String m122747a(Map map, C30296b c30296b, AbsCredentialProvider absCredentialProvider) throws UnsupportedEncodingException {
        String strM122746a = m122746a(map);
        String str = "wss://asr.cloud.tencent.com/asr/v2/";
        if (!TextUtils.isEmpty(strM122746a)) {
            str = "wss://asr.cloud.tencent.com/asr/v2/" + c30296b.m122686a() + "?" + strM122746a + "&signature=" + URLEncoder.encode(absCredentialProvider.getAudioRecognizeSign(String.format(Locale.CHINESE, "%s%s%s?%s", "asr.cloud.tencent.com", "/asr/v2/", Integer.valueOf(c30296b.m122686a()), strM122746a)), "UTF-8");
        }
        AAILogger.m122611d(f115358a, "request url: " + str);
        return str;
    }

    /* renamed from: a */
    public static Map m122748a(String str, AudioRecognizeRequest audioRecognizeRequest, C30296b c30296b) {
        C30305c.m122754c().m122758d();
        audioRecognizeRequest.UpdateTimestamp();
        audioRecognizeRequest.getEngineModelType();
        TreeMap treeMap = new TreeMap();
        for (String str2 : audioRecognizeRequest.getApiParams().keySet()) {
            treeMap.put(str2, String.valueOf(audioRecognizeRequest.getApiParam(str2)));
        }
        treeMap.put("secretid", c30296b.m122687b());
        treeMap.put("voice_id", str);
        treeMap.put("timestamp", String.valueOf(audioRecognizeRequest.getTimestamp() + C30305c.m122754c().m122755a()));
        treeMap.put("expired", String.valueOf(audioRecognizeRequest.getTimestamp() + 36000 + C30305c.m122754c().m122755a()));
        treeMap.put("nonce", String.valueOf(audioRecognizeRequest.getTimestamp() + C30305c.m122754c().m122755a()));
        treeMap.put("voice_format", String.valueOf(audioRecognizeRequest.getVoice_format()));
        return treeMap;
    }

    /* renamed from: a */
    public static String m122746a(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!z11) {
                sb2.append("&");
            }
            sb2.append(str);
            sb2.append("=");
            sb2.append(str2);
            z11 = false;
        }
        return sb2.toString();
    }
}
