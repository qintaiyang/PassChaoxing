package p368v0;

import com.alibaba.fastjson.AbstractC3221g;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import p317q0.C6666a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7413c<T> implements RedisSerializer<T> {

    /* renamed from: a */
    public final Class<T> f23078a;

    /* renamed from: b */
    public C6666a f23079b = new C6666a();

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public T m24828a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return (T) AbstractC3221g.parseObject(bArr, this.f23078a, this.f23079b.m22005d());
        } catch (Exception e10) {
            throw new SerializationException("Could not deserialize: " + e10.getMessage(), e10);
        }
    }

    /* renamed from: b */
    public C6666a m24829b() {
        return this.f23079b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: c */
    public byte[] m24830c(T t9) throws SerializationException {
        if (t9 == null) {
            return new byte[0];
        }
        try {
            return AbstractC3221g.toJSONBytes(t9, this.f23079b.m22009h(), this.f23079b.m22010i());
        } catch (Exception e10) {
            throw new SerializationException("Could not serialize: " + e10.getMessage(), e10);
        }
    }

    /* renamed from: d */
    public void m24831d(C6666a c6666a) {
        this.f23079b = c6666a;
    }

    public C7413c(Class<T> cls) {
        this.f23078a = cls;
    }
}
