package p328r1;

import a1.j;
import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import p263l1.C6119a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6741d implements RedisSerializer<Object> {

    /* renamed from: a */
    public final C6119a f20302a;

    public C6741d() {
        C6119a c6119a = new C6119a();
        this.f20302a = c6119a;
        c6119a.m20511m(JSONReader.Feature.SupportAutoType);
        c6119a.m20515q(JSONWriter.Feature.WriteClassName);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: a */
    public Object m22169a(byte[] bArr) throws SerializationException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            return this.f20302a.m20506h() ? C3347i.m7297v(bArr, Object.class, null, this.f20302a.m20502d(), this.f20302a.m20501c()) : C3327d.m7134C0(bArr, Object.class, null, this.f20302a.m20502d(), this.f20302a.m20501c());
        } catch (Exception e10) {
            throw new SerializationException("Could not deserialize: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* renamed from: b */
    public byte[] m22170b(Object obj) throws SerializationException {
        if (obj == null) {
            return new byte[0];
        }
        try {
            return this.f20302a.m20506h() ? C3347i.m7267G(obj, this.f20302a.m20504f()) : C3327d.m7178Y0(obj, this.f20302a.m20504f());
        } catch (Exception e10) {
            throw new SerializationException("Could not serialize: " + e10.getMessage(), e10);
        }
    }

    public C6741d(String[] strArr, boolean z9) {
        this();
        this.f20302a.m20512n(new j(strArr));
        this.f20302a.m20510l(z9);
    }

    public C6741d(String[] strArr) {
        this(strArr, false);
    }

    public C6741d(boolean z9) {
        this(new String[0], z9);
    }
}
