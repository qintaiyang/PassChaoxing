package com.efs.sdk.base.core.p282c;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p282c.p283a.AbstractC25501a;
import com.efs.sdk.base.core.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25500a {

    /* renamed from: a */
    private AbstractC25501a f97138a;

    /* renamed from: a */
    public abstract AbstractC25501a mo104275a();

    /* renamed from: a */
    public final void m104276a(LogDto logDto) {
        try {
            if (this.f97138a == null) {
                synchronized (this) {
                    try {
                        if (this.f97138a == null) {
                            AbstractC25501a abstractC25501aMo104275a = mo104275a();
                            this.f97138a = abstractC25501aMo104275a;
                            if (abstractC25501aMo104275a == null) {
                                return;
                            }
                        }
                    } finally {
                    }
                }
            }
            this.f97138a.mo104277a(logDto);
        } catch (Throwable th2) {
            Log.m104356e("efs.processor", "log handle error", th2);
        }
    }
}
