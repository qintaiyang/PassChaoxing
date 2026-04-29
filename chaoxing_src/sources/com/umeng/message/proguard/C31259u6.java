package com.umeng.message.proguard;

import android.text.TextUtils;
import com.umeng.message.entity.UMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31259u6 {

    /* renamed from: a */
    public final UMessage f120273a;

    /* renamed from: b */
    public C31309z1 f120274b;

    /* renamed from: c */
    public int f120275c;

    public final boolean equals(Object obj) {
        if (obj == null || C31259u6.class != obj.getClass()) {
            return false;
        }
        C31259u6 c31259u6 = (C31259u6) obj;
        return TextUtils.equals(this.f120273a.getNotifyTag(), c31259u6.f120273a.getNotifyTag()) && this.f120273a.getNotifyId() == c31259u6.f120273a.getNotifyId();
    }

    public C31259u6(UMessage uMessage) {
        this.f120273a = uMessage;
    }
}
