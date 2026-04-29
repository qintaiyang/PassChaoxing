package com.alibaba.sdk.android.utils.crashdefend;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.utils.crashdefend.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3895c implements Cloneable {

    /* renamed from: a */
    public int f7758a;

    /* renamed from: a */
    public long f7759a;

    /* renamed from: a */
    public String f7761a;

    /* renamed from: b */
    public int f7762b;

    /* renamed from: b */
    public long f7763b;

    /* renamed from: b */
    public String f7764b;
    public int crashCount;

    /* renamed from: c */
    public int f7765c = 0;

    /* renamed from: c */
    public volatile boolean f7766c = false;

    /* renamed from: a */
    public SDKMessageCallback f7760a = null;

    public Object clone() {
        try {
            return (C3895c) super.clone();
        } catch (CloneNotSupportedException e10) {
            Log.e("CrashSDK", "clone fail:", e10);
            return null;
        }
    }
}
