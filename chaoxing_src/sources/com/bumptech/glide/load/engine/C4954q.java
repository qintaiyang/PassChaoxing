package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.data.InterfaceC4898e;
import com.bumptech.glide.load.engine.C4940g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p028c4.C2669l;
import p275m3.C6226e;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4954q<Data, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<Data> f14373a;

    /* renamed from: b */
    public final Pools.Pool<List<Throwable>> f14374b;

    /* renamed from: c */
    public final List<? extends C4940g<Data, ResourceType, Transcode>> f14375c;

    /* renamed from: d */
    public final String f14376d;

    /* renamed from: a */
    public Class<Data> m14635a() {
        return this.f14373a;
    }

    /* renamed from: b */
    public InterfaceC4956s<Transcode> m14636b(InterfaceC4898e<Data> interfaceC4898e, @NonNull C6226e c6226e, int i9, int i10, C4940g.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) C2669l.m2151d(this.f14374b.acquire());
        try {
            return m14637c(interfaceC4898e, c6226e, i9, i10, aVar, list);
        } finally {
            this.f14374b.release(list);
        }
    }

    /* renamed from: c */
    public final InterfaceC4956s<Transcode> m14637c(InterfaceC4898e<Data> interfaceC4898e, @NonNull C6226e c6226e, int i9, int i10, C4940g.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f14375c.size();
        InterfaceC4956s<Transcode> interfaceC4956sM14559a = null;
        for (int i11 = 0; i11 < size; i11++) {
            try {
                interfaceC4956sM14559a = this.f14375c.get(i11).m14559a(interfaceC4898e, i9, i10, c6226e, aVar);
            } catch (GlideException e10) {
                list.add(e10);
            }
            if (interfaceC4956sM14559a != null) {
                break;
            }
        }
        if (interfaceC4956sM14559a != null) {
            return interfaceC4956sM14559a;
        }
        throw new GlideException(this.f14376d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f14375c.toArray()) + '}';
    }

    public C4954q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C4940g<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.f14373a = cls;
        this.f14374b = pool;
        this.f14375c = (List) C2669l.m2150c(list);
        this.f14376d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C6273f.f19310d;
    }
}
