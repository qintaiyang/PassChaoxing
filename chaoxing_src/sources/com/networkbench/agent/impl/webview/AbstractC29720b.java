package com.networkbench.agent.impl.webview;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29720b extends HarvestableArray {

    /* renamed from: a */
    protected String f112384a;

    /* renamed from: b */
    protected String f112385b;

    /* renamed from: c */
    protected RequestMethodType f112386c;

    /* renamed from: d */
    private String f112387d;

    /* renamed from: a */
    public void m120131a(RequestMethodType requestMethodType) {
        this.f112386c = requestMethodType;
    }

    /* renamed from: b */
    public String m120132b(String str) {
        if (str == null) {
            return null;
        }
        String strM119617b = C29682ag.m119617b(str);
        this.f112384a = strM119617b;
        return strM119617b;
    }

    /* renamed from: c */
    public void m120133c(String str) {
        this.f112387d = str;
    }

    /* renamed from: d */
    public void m120134d(String str) {
        this.f112385b = str;
    }

    /* renamed from: i */
    public String m120136i() {
        return this.f112387d;
    }

    /* renamed from: j */
    public String m120137j() {
        return this.f112385b;
    }

    /* renamed from: k */
    public RequestMethodType m120138k() {
        return this.f112386c;
    }

    /* renamed from: l */
    public String m120139l() {
        return this.f112384a;
    }

    /* renamed from: e */
    public JsonPrimitive m120135e(String str) {
        if (!TextUtils.isEmpty(str) && !str.equalsIgnoreCase("null")) {
            return new JsonPrimitive(str);
        }
        return new JsonPrimitive("");
    }
}
