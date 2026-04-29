package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.data.InterfaceC4898e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p028c4.C2669l;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;
import p284n2.C6273f;
import p381w3.InterfaceC7675e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4940g<DataType, ResourceType, Transcode> {

    /* renamed from: f */
    public static final String f14268f = "DecodePath";

    /* renamed from: a */
    public final Class<DataType> f14269a;

    /* renamed from: b */
    public final List<? extends InterfaceC6227f<DataType, ResourceType>> f14270b;

    /* renamed from: c */
    public final InterfaceC7675e<ResourceType, Transcode> f14271c;

    /* renamed from: d */
    public final Pools.Pool<List<Throwable>> f14272d;

    /* renamed from: e */
    public final String f14273e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.g$a */
    public interface a<ResourceType> {
        @NonNull
        /* renamed from: a */
        InterfaceC4956s<ResourceType> mo14397a(@NonNull InterfaceC4956s<ResourceType> interfaceC4956s);
    }

    @NonNull
    /* renamed from: b */
    public final InterfaceC4956s<ResourceType> m14560b(InterfaceC4898e<DataType> interfaceC4898e, int i9, int i10, @NonNull C6226e c6226e) throws GlideException {
        List<Throwable> list = (List) C2669l.m2151d(this.f14272d.acquire());
        try {
            return m14561c(interfaceC4898e, i9, i10, c6226e, list);
        } finally {
            this.f14272d.release(list);
        }
    }

    @NonNull
    /* renamed from: c */
    public final InterfaceC4956s<ResourceType> m14561c(InterfaceC4898e<DataType> interfaceC4898e, int i9, int i10, @NonNull C6226e c6226e, List<Throwable> list) throws GlideException {
        int size = this.f14270b.size();
        InterfaceC4956s<ResourceType> interfaceC4956sMo14685b = null;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC6227f<DataType, ResourceType> interfaceC6227f = this.f14270b.get(i11);
            try {
                if (interfaceC6227f.mo14684a(interfaceC4898e.mo14352a(), c6226e)) {
                    interfaceC4956sMo14685b = interfaceC6227f.mo14685b(interfaceC4898e.mo14352a(), i9, i10, c6226e);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable(f14268f, 2)) {
                    Log.v(f14268f, "Failed to decode data for " + interfaceC6227f, e10);
                }
                list.add(e10);
            }
            if (interfaceC4956sMo14685b != null) {
                break;
            }
        }
        if (interfaceC4956sMo14685b != null) {
            return interfaceC4956sMo14685b;
        }
        throw new GlideException(this.f14273e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f14269a + ", decoders=" + this.f14270b + ", transcoder=" + this.f14271c + '}';
    }

    public C4940g(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends InterfaceC6227f<DataType, ResourceType>> list, InterfaceC7675e<ResourceType, Transcode> interfaceC7675e, Pools.Pool<List<Throwable>> pool) {
        this.f14269a = cls;
        this.f14270b = list;
        this.f14271c = interfaceC7675e;
        this.f14272d = pool;
        this.f14273e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C6273f.f19310d;
    }

    /* renamed from: a */
    public InterfaceC4956s<Transcode> m14559a(InterfaceC4898e<DataType> interfaceC4898e, int i9, int i10, @NonNull C6226e c6226e, a<ResourceType> aVar) throws GlideException {
        return this.f14271c.mo25133a(aVar.mo14397a(m14560b(interfaceC4898e, i9, i10, c6226e)), c6226e);
    }
}
