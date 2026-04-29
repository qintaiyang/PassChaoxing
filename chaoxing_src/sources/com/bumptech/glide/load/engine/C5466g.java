package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.data.InterfaceC5424e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p058c4.C3114l;
import p1037w3.InterfaceC41113e;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5466g<DataType, ResourceType, Transcode> {

    /* renamed from: f */
    public static final String f15995f = "DecodePath";

    /* renamed from: a */
    public final Class<DataType> f15996a;

    /* renamed from: b */
    public final List<? extends InterfaceC37616f<DataType, ResourceType>> f15997b;

    /* renamed from: c */
    public final InterfaceC41113e<ResourceType, Transcode> f15998c;

    /* renamed from: d */
    public final Pools.Pool<List<Throwable>> f15999d;

    /* renamed from: e */
    public final String f16000e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.g$a */
    public interface a<ResourceType> {
        @NonNull
        /* renamed from: a */
        InterfaceC5482s<ResourceType> mo17667a(@NonNull InterfaceC5482s<ResourceType> interfaceC5482s);
    }

    @NonNull
    /* renamed from: b */
    public final InterfaceC5482s<ResourceType> m17830b(InterfaceC5424e<DataType> interfaceC5424e, int i11, int i12, @NonNull C37615e c37615e) throws GlideException {
        List<Throwable> list = (List) C3114l.m5082d(this.f15999d.acquire());
        try {
            return m17831c(interfaceC5424e, i11, i12, c37615e, list);
        } finally {
            this.f15999d.release(list);
        }
    }

    @NonNull
    /* renamed from: c */
    public final InterfaceC5482s<ResourceType> m17831c(InterfaceC5424e<DataType> interfaceC5424e, int i11, int i12, @NonNull C37615e c37615e, List<Throwable> list) throws GlideException {
        int size = this.f15997b.size();
        InterfaceC5482s<ResourceType> interfaceC5482sMo17955b = null;
        for (int i13 = 0; i13 < size; i13++) {
            InterfaceC37616f<DataType, ResourceType> interfaceC37616f = this.f15997b.get(i13);
            try {
                if (interfaceC37616f.mo17954a(interfaceC5424e.mo17622a(), c37615e)) {
                    interfaceC5482sMo17955b = interfaceC37616f.mo17955b(interfaceC5424e.mo17622a(), i11, i12, c37615e);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e11) {
                if (Log.isLoggable(f15995f, 2)) {
                    Log.v(f15995f, "Failed to decode data for " + interfaceC37616f, e11);
                }
                list.add(e11);
            }
            if (interfaceC5482sMo17955b != null) {
                break;
            }
        }
        if (interfaceC5482sMo17955b != null) {
            return interfaceC5482sMo17955b;
        }
        throw new GlideException(this.f16000e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f15996a + ", decoders=" + this.f15997b + ", transcoder=" + this.f15998c + '}';
    }

    public C5466g(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends InterfaceC37616f<DataType, ResourceType>> list, InterfaceC41113e<ResourceType, Transcode> interfaceC41113e, Pools.Pool<List<Throwable>> pool) {
        this.f15996a = cls;
        this.f15997b = list;
        this.f15998c = interfaceC41113e;
        this.f15999d = pool;
        this.f16000e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C37850f.f139769d;
    }

    /* renamed from: a */
    public InterfaceC5482s<Transcode> m17829a(InterfaceC5424e<DataType> interfaceC5424e, int i11, int i12, @NonNull C37615e c37615e, a<ResourceType> aVar) throws GlideException {
        return this.f15998c.mo166210a(aVar.mo17667a(m17830b(interfaceC5424e, i11, i12, c37615e)), c37615e);
    }
}
