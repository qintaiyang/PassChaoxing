package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36230h {

    /* renamed from: a */
    public static final byte[] f135475a;

    /* renamed from: b */
    public static final ByteBuffer f135476b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.h$a */
    public interface a {
        int getNumber();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.h$b */
    public interface b<T extends a> {
        /* renamed from: a */
        T mo146694a(int i11);
    }

    static {
        byte[] bArr = new byte[0];
        f135475a = bArr;
        f135476b = ByteBuffer.wrap(bArr);
    }

    /* renamed from: b */
    public static String m147603b(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("UTF-8 not supported?", e11);
        }
    }

    /* renamed from: a */
    public static boolean m147602a(byte[] bArr) {
        return C36243u.m147676e(bArr);
    }
}
