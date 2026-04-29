package p328r1;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3347i;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import p263l1.C6119a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6739b<T> implements RedisSerializer<T> {

    /* renamed from: a */
    public C6119a f20300a = new C6119a();

    /* renamed from: b */
    public final Class<T> f20301b;

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public T m22166a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return this.f20300a.m20506h() ? (T) C3347i.m7297v(bArr, this.f20301b, this.f20300a.m20503e(), this.f20300a.m20502d(), this.f20300a.m20501c()) : (T) C3327d.m7134C0(bArr, this.f20301b, this.f20300a.m20500b(), this.f20300a.m20502d(), this.f20300a.m20501c());
        } catch (Exception e10) {
            throw new SerializationException("Could not deserialize: " + e10.getMessage(), e10);
        }
    }

    /* renamed from: b */
    public C6119a m22167b() {
        return this.f20300a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: c */
    public byte[] m22168c(T t9) throws SerializationException {
        if (t9 == null) {
            return new byte[0];
        }
        try {
            return this.f20300a.m20506h() ? C3347i.m7265E(t9, this.f20300a.m20503e(), this.f20300a.m20505g(), this.f20300a.m20504f()) : C3327d.m7172V0(t9, this.f20300a.m20500b(), this.f20300a.m20505g(), this.f20300a.m20504f());
        } catch (Exception e10) {
            throw new SerializationException("Could not serialize: " + e10.getMessage(), e10);
        }
    }

    /* renamed from: d */
    public void mo22165d(C6119a c6119a) {
        this.f20300a = c6119a;
    }

    public C6739b(Class<T> cls) {
        this.f20301b = cls;
    }
}
