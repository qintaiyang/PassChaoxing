package com.networkbench.agent.impl.p377b;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29142l<String> extends ArrayList<String> {

    /* renamed from: a */
    public final int f109937a = 10;

    /* renamed from: a */
    public void m117014a(String string) {
        if (string == null || string == "") {
            return;
        }
        if (size() > 10) {
            remove(0);
        }
        add(string);
    }
}
