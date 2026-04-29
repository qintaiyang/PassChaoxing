package com.ksy.statlibrary.log;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LogParams {
    String accesskey;
    JSONObject header;
    String secretkey;
    String uniquename;

    public LogParams() {
    }

    public LogParams(JSONObject jSONObject, String str, String str2, String str3) {
        this.header = jSONObject;
        this.secretkey = str2;
        this.uniquename = str3;
        this.accesskey = str;
    }
}
