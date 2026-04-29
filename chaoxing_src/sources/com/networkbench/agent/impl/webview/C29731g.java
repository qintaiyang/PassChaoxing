package com.networkbench.agent.impl.webview;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.util.C29705p;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29731g extends AbstractC29736l {

    /* renamed from: f */
    private int f112517f;

    /* renamed from: g */
    private String f112518g;

    /* renamed from: h */
    private String f112519h;

    /* renamed from: i */
    private Map<String, String> f112520i;

    /* renamed from: j */
    private boolean f112521j;

    /* renamed from: a */
    public void m120277a(String str) {
        this.f112518g = str;
    }

    /* renamed from: a */
    public void m120276a(int i11) {
        this.f112517f = i11;
    }

    /* renamed from: b */
    public void m120279b(String str) {
        this.f112519h = str;
    }

    public C29731g(String str) {
        super(str);
    }

    /* renamed from: a */
    public void m120278a(Map<String, String> map) {
        this.f112520i = map;
    }

    @Override // com.networkbench.agent.impl.webview.AbstractC29736l
    /* renamed from: a */
    public ActionData mo120275a() {
        ActionData actionData = new ActionData();
        actionData.setDataTag(C29705p.m119822v().m119922f());
        actionData.setStatusCode(this.f112517f);
        actionData.setErrorCode(this.f112517f);
        actionData.setRequestMethod(RequestMethodType.GET);
        if (!TextUtils.isEmpty(this.f112519h)) {
            actionData.setRequestMethod(NBSTransactionStateUtil.setRequestMethod(this.f112519h));
        }
        return actionData;
    }
}
