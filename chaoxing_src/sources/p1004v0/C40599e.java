package p1004v0;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.C3763e;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40599e implements RedisSerializer<Object> {

    /* renamed from: a */
    public C3763e f148111a;

    public C40599e() {
        this.f148111a = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: b */
    public byte[] m165217b(Object obj) throws SerializationException {
        if (obj == null) {
            return new byte[0];
        }
        try {
            return AbstractC3746g.toJSONBytes(obj, SerializerFeature.WriteClassName);
        } catch (Exception e11) {
            throw new SerializationException("Could not serialize: " + e11.getMessage(), e11);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public Object m165216a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return AbstractC3746g.parseObject(bArr, Object.class, this.f148111a, Feature.SupportAutoType);
        } catch (Exception e11) {
            throw new SerializationException("Could not deserialize: " + e11.getMessage(), e11);
        }
    }

    public C40599e(String[] strArr) {
        this.f148111a = new C3763e(strArr);
    }
}
