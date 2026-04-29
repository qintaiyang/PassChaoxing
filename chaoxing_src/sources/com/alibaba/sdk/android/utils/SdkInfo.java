package com.alibaba.sdk.android.utils;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SdkInfo {

    /* renamed from: a */
    String f9468a;

    /* renamed from: b */
    String f9469b;

    /* renamed from: c */
    String f9470c;

    /* renamed from: c */
    Map<String, String> f9471c;

    public SdkInfo setAppKey(String str) {
        this.f9470c = str;
        return this;
    }

    public SdkInfo setExt(Map<String, String> map) {
        this.f9471c = map;
        return this;
    }

    public SdkInfo setSdkId(String str) {
        this.f9468a = str;
        return this;
    }

    public SdkInfo setSdkVersion(String str) {
        this.f9469b = str;
        return this;
    }
}
