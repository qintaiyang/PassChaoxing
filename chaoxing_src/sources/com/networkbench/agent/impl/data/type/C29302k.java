package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.util.C29713x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29302k {

    /* renamed from: a */
    public String f110694a = "";

    /* renamed from: b */
    public String f110695b = "";

    /* renamed from: c */
    public String f110696c = "";

    /* renamed from: b */
    private boolean m117944b(String str, String str2) {
        return !C29713x.m120074c(str) && str.equals(str2);
    }

    /* renamed from: a */
    public void m117945a(String str, String str2) {
        this.f110695b = str;
        this.f110696c = str2;
        if (m117944b(str, str2)) {
            this.f110694a = str;
        }
    }

    /* renamed from: b */
    public void m117947b() {
        this.f110695b = "";
        this.f110696c = "";
        this.f110694a = "";
    }

    /* renamed from: a */
    public boolean m117946a() {
        return m117944b(this.f110695b, this.f110696c) || C29713x.m120074c(this.f110694a);
    }
}
