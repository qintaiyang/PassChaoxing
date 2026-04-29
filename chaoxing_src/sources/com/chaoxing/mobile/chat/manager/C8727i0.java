package com.chaoxing.mobile.chat.manager;

import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import p740le.AbstractC37441f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8727i0 extends AbstractC37441f<String, ChatMsgReply> {

    /* renamed from: d */
    public static C8727i0 f28880d;

    /* renamed from: g */
    public static C8727i0 m33466g() {
        if (f28880d == null) {
            f28880d = new C8727i0(200, 160);
        }
        return f28880d;
    }

    public C8727i0(int maxCacheSize, int keepCacheSize) {
        super(maxCacheSize, keepCacheSize);
    }
}
