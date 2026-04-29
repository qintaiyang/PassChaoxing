package p368v0;

import com.alibaba.fastjson.AbstractC3221g;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.C3238e;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7415e implements RedisSerializer<Object> {

    /* renamed from: a */
    public C3238e f23081a;

    public C7415e() {
        this.f23081a = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: b */
    public byte[] m24839b(Object obj) throws SerializationException {
        if (obj == null) {
            return new byte[0];
        }
        try {
            return AbstractC3221g.toJSONBytes(obj, SerializerFeature.WriteClassName);
        } catch (Exception e10) {
            throw new SerializationException("Could not serialize: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public Object m24838a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return AbstractC3221g.parseObject(bArr, Object.class, this.f23081a, Feature.SupportAutoType);
        } catch (Exception e10) {
            throw new SerializationException("Could not deserialize: " + e10.getMessage(), e10);
        }
    }

    public C7415e(String[] strArr) {
        this.f23081a = new C3238e(strArr);
    }
}
