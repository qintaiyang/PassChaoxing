package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4930n;
import java.util.Queue;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4920d<T extends InterfaceC4930n> {

    /* renamed from: b */
    public static final int f14159b = 20;

    /* renamed from: a */
    public final Queue<T> f14160a = C2671n.m2158f(20);

    /* renamed from: a */
    public abstract T mo14437a();

    /* renamed from: b */
    public T m14440b() {
        T tPoll = this.f14160a.poll();
        return tPoll == null ? (T) mo14437a() : tPoll;
    }

    /* renamed from: c */
    public void m14441c(T t9) {
        if (this.f14160a.size() < 20) {
            this.f14160a.offer(t9);
        }
    }
}
