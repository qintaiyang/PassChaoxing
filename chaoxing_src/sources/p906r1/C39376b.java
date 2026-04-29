package p906r1;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3873i;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import p730l1.C37292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39376b<T> implements RedisSerializer<T> {

    /* renamed from: a */
    public C37292a f143114a = new C37292a();

    /* renamed from: b */
    public final Class<T> f143115b;

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public T m160160a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return this.f143114a.m153277h() ? (T) C3873i.m10579v(bArr, this.f143115b, this.f143114a.m153274e(), this.f143114a.m153273d(), this.f143114a.m153272c()) : (T) C3853d.m10416C0(bArr, this.f143115b, this.f143114a.m153271b(), this.f143114a.m153273d(), this.f143114a.m153272c());
        } catch (Exception e11) {
            throw new SerializationException("Could not deserialize: " + e11.getMessage(), e11);
        }
    }

    /* renamed from: b */
    public C37292a m160161b() {
        return this.f143114a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: c */
    public byte[] m160162c(T t11) throws SerializationException {
        if (t11 == null) {
            return new byte[0];
        }
        try {
            return this.f143114a.m153277h() ? C3873i.m10547E(t11, this.f143114a.m153274e(), this.f143114a.m153276g(), this.f143114a.m153275f()) : C3853d.m10454V0(t11, this.f143114a.m153271b(), this.f143114a.m153276g(), this.f143114a.m153275f());
        } catch (Exception e11) {
            throw new SerializationException("Could not serialize: " + e11.getMessage(), e11);
        }
    }

    /* renamed from: d */
    public void mo160159d(C37292a c37292a) {
        this.f143114a = c37292a;
    }

    public C39376b(Class<T> cls) {
        this.f143115b = cls;
    }
}
