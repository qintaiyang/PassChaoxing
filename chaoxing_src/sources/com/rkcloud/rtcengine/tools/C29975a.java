package com.rkcloud.rtcengine.tools;

import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.tools.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29975a extends LinkedList {

    /* renamed from: a */
    public final int f113866a;

    public C29975a(int i11) {
        this.f113866a = i11;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(Object obj) {
        super.add(obj);
        while (size() > this.f113866a) {
            super.remove();
        }
        return true;
    }
}
