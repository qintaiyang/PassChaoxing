package com.chaoxing.mobile.chat.util;

import af.C0134a;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import p740le.AbstractC37441f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10009d extends AbstractC37441f<String, C0134a> {

    /* renamed from: d */
    public static C10009d f33491d;

    /* renamed from: h */
    public static C10009d m38194h() {
        if (f33491d == null) {
            f33491d = new C10009d(2000, 1500);
        }
        return f33491d;
    }

    public C10009d(int maxCacheSize, int keepCacheSize) {
        super(maxCacheSize, keepCacheSize);
    }

    /* renamed from: g */
    public C0134a m38195g(String groupId) {
        C0134a c0134aM153793e = m153793e(groupId);
        if (c0134aM153793e == null) {
            EMGroup group = EMClient.getInstance().groupManager().getGroup(groupId);
            if (group == null) {
                return null;
            }
            C0134a c0134a = new C0134a();
            c0134a.m657o(group);
            mo38185a(groupId, c0134a);
            return c0134a;
        }
        return c0134aM153793e;
    }

    /* renamed from: i */
    public void m38196i(EMGroup emGroup) {
        String groupId = emGroup.getGroupId();
        C0134a c0134aM153793e = m153793e(groupId);
        if (c0134aM153793e == null) {
            c0134aM153793e = new C0134a();
            mo38185a(groupId, c0134aM153793e);
        }
        c0134aM153793e.m657o(emGroup);
    }
}
