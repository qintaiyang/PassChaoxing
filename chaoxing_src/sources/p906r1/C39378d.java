package p906r1;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import p002a1.C0035j;
import p730l1.C37292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39378d implements RedisSerializer<Object> {

    /* renamed from: a */
    public final C37292a f143116a;

    public C39378d() {
        C37292a c37292a = new C37292a();
        this.f143116a = c37292a;
        c37292a.m153282m(JSONReader.Feature.SupportAutoType);
        c37292a.m153286q(JSONWriter.Feature.WriteClassName);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public Object m160163a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return this.f143116a.m153277h() ? C3873i.m10579v(bArr, Object.class, null, this.f143116a.m153273d(), this.f143116a.m153272c()) : C3853d.m10416C0(bArr, Object.class, null, this.f143116a.m153273d(), this.f143116a.m153272c());
        } catch (Exception e11) {
            throw new SerializationException("Could not deserialize: " + e11.getMessage(), e11);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: b */
    public byte[] m160164b(Object obj) throws SerializationException {
        if (obj == null) {
            return new byte[0];
        }
        try {
            return this.f143116a.m153277h() ? C3873i.m10549G(obj, this.f143116a.m153275f()) : C3853d.m10460Y0(obj, this.f143116a.m153275f());
        } catch (Exception e11) {
            throw new SerializationException("Could not serialize: " + e11.getMessage(), e11);
        }
    }

    public C39378d(String[] strArr, boolean z11) {
        this();
        this.f143116a.m153283n(new C0035j(strArr));
        this.f143116a.m153281l(z11);
    }

    public C39378d(String[] strArr) {
        this(strArr, false);
    }

    public C39378d(boolean z11) {
        this(new String[0], z11);
    }
}
