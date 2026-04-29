package com.alibaba.sdk.android.utils.crashdefend;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.utils.crashdefend.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4421c implements Cloneable {

    /* renamed from: a */
    public int f9485a;

    /* renamed from: a */
    public long f9486a;

    /* renamed from: a */
    public String f9488a;

    /* renamed from: b */
    public int f9489b;

    /* renamed from: b */
    public long f9490b;

    /* renamed from: b */
    public String f9491b;
    public int crashCount;

    /* renamed from: c */
    public int f9492c = 0;

    /* renamed from: c */
    public volatile boolean f9493c = false;

    /* renamed from: a */
    public SDKMessageCallback f9487a = null;

    public Object clone() {
        try {
            return (C4421c) super.clone();
        } catch (CloneNotSupportedException e11) {
            Log.e("CrashSDK", "clone fail:", e11);
            return null;
        }
    }
}
