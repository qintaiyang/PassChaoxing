package com.chaoxing.mobile.clouddisk.upload;

import androidx.annotation.NonNull;
import com.fanzhou.util.C26117w;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.upload.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10811f {

    /* renamed from: a */
    public static final String f36461a = "multipart/form-data";

    @NonNull
    /* renamed from: a */
    public static RequestBody m41166a(String descriptionString) {
        if (descriptionString == null) {
            descriptionString = "";
        }
        return RequestBody.create(MediaType.parse("multipart/form-data"), descriptionString);
    }

    /* renamed from: b */
    public static void m41167b(Map map, String key, String value) {
        m41168c(map, key, m41166a(value));
    }

    /* renamed from: c */
    public static void m41168c(Map map, String key, RequestBody body) {
        if (!C26117w.m106867s(key) && body != null) {
            map.put(key, body);
        }
    }
}
