package com.umeng.analytics.pro;

import com.umeng.analytics.pro.InterfaceC30792ch;
import com.umeng.analytics.pro.InterfaceC30799co;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ch */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC30792ch<T extends InterfaceC30792ch<?, ?>, F extends InterfaceC30799co> extends Serializable {
    void clear();

    InterfaceC30792ch<T, F> deepCopy();

    F fieldForId(int i11);

    void read(AbstractC30818dg abstractC30818dg) throws C30798cn;

    void write(AbstractC30818dg abstractC30818dg) throws C30798cn;
}
