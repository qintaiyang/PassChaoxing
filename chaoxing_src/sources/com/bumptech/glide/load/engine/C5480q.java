package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.data.InterfaceC5424e;
import com.bumptech.glide.load.engine.C5466g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p058c4.C3114l;
import p758m3.C37615e;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5480q<Data, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<Data> f16100a;

    /* renamed from: b */
    public final Pools.Pool<List<Throwable>> f16101b;

    /* renamed from: c */
    public final List<? extends C5466g<Data, ResourceType, Transcode>> f16102c;

    /* renamed from: d */
    public final String f16103d;

    /* renamed from: a */
    public Class<Data> m17905a() {
        return this.f16100a;
    }

    /* renamed from: b */
    public InterfaceC5482s<Transcode> m17906b(InterfaceC5424e<Data> interfaceC5424e, @NonNull C37615e c37615e, int i11, int i12, C5466g.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) C3114l.m5082d(this.f16101b.acquire());
        try {
            return m17907c(interfaceC5424e, c37615e, i11, i12, aVar, list);
        } finally {
            this.f16101b.release(list);
        }
    }

    /* renamed from: c */
    public final InterfaceC5482s<Transcode> m17907c(InterfaceC5424e<Data> interfaceC5424e, @NonNull C37615e c37615e, int i11, int i12, C5466g.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f16102c.size();
        InterfaceC5482s<Transcode> interfaceC5482sM17829a = null;
        for (int i13 = 0; i13 < size; i13++) {
            try {
                interfaceC5482sM17829a = this.f16102c.get(i13).m17829a(interfaceC5424e, i11, i12, c37615e, aVar);
            } catch (GlideException e11) {
                list.add(e11);
            }
            if (interfaceC5482sM17829a != null) {
                break;
            }
        }
        if (interfaceC5482sM17829a != null) {
            return interfaceC5482sM17829a;
        }
        throw new GlideException(this.f16103d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f16102c.toArray()) + '}';
    }

    public C5480q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C5466g<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.f16100a = cls;
        this.f16101b = pool;
        this.f16102c = (List) C3114l.m5081c(list);
        this.f16103d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C37850f.f139769d;
    }
}
