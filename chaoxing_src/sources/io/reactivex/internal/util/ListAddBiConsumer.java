package io.reactivex.internal.util;

import java.util.List;
import r40.InterfaceC39428c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum ListAddBiConsumer implements InterfaceC39428c<List, Object, List> {
    INSTANCE;

    public static <T> InterfaceC39428c<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    @Override // r40.InterfaceC39428c
    public List apply(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }
}
