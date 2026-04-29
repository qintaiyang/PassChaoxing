package com.networkbench.agent.impl.util;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29710u {

    /* renamed from: a */
    private String f112359a;

    /* renamed from: b */
    private int f112360b;

    /* renamed from: c */
    private int f112361c;

    /* renamed from: d */
    private int f112362d;

    /* renamed from: d */
    private void m120059d() throws Exception {
        String[] strArrSplit = this.f112359a.split("/")[1].split("\\.");
        this.f112360b = Integer.valueOf(strArrSplit[0]).intValue();
        this.f112361c = Integer.valueOf(strArrSplit[1]).intValue();
        this.f112362d = Integer.valueOf(strArrSplit[2]).intValue();
    }

    /* renamed from: a */
    public int m120060a() {
        return this.f112360b;
    }

    /* renamed from: b */
    public int m120061b() {
        return this.f112361c;
    }

    /* renamed from: c */
    public int m120062c() {
        return this.f112362d;
    }

    public C29710u(String str) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            this.f112359a = str;
            m120059d();
            return;
        }
        throw new Exception();
    }
}
