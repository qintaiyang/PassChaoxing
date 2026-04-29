package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5456n;
import java.util.Queue;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5446d<T extends InterfaceC5456n> {

    /* renamed from: b */
    public static final int f15886b = 20;

    /* renamed from: a */
    public final Queue<T> f15887a = C3116n.m5089f(20);

    /* renamed from: a */
    public abstract T mo17707a();

    /* renamed from: b */
    public T m17710b() {
        T tPoll = this.f15887a.poll();
        return tPoll == null ? (T) mo17707a() : tPoll;
    }

    /* renamed from: c */
    public void m17711c(T t11) {
        if (this.f15887a.size() < 20) {
            this.f15887a.offer(t11);
        }
    }
}
