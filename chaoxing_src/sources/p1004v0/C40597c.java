package p1004v0;

import com.alibaba.fastjson.AbstractC3746g;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import p869q0.C39157a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40597c<T> implements RedisSerializer<T> {

    /* renamed from: a */
    public final Class<T> f148108a;

    /* renamed from: b */
    public C39157a f148109b = new C39157a();

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public T m165206a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return (T) AbstractC3746g.parseObject(bArr, this.f148108a, this.f148109b.m159489d());
        } catch (Exception e11) {
            throw new SerializationException("Could not deserialize: " + e11.getMessage(), e11);
        }
    }

    /* renamed from: b */
    public C39157a m165207b() {
        return this.f148109b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: c */
    public byte[] m165208c(T t11) throws SerializationException {
        if (t11 == null) {
            return new byte[0];
        }
        try {
            return AbstractC3746g.toJSONBytes(t11, this.f148109b.m159493h(), this.f148109b.m159494i());
        } catch (Exception e11) {
            throw new SerializationException("Could not serialize: " + e11.getMessage(), e11);
        }
    }

    /* renamed from: d */
    public void m165209d(C39157a c39157a) {
        this.f148109b = c39157a;
    }

    public C40597c(Class<T> cls) {
        this.f148108a = cls;
    }
}
