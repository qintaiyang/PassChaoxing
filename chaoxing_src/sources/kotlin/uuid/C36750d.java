package kotlin.uuid;

import io.noties.markwon.ext.latex.C34207e;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUuidJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n1#1,277:1\n277#1:278\n277#1:279\n277#1:280\n277#1:281\n277#1:282\n277#1:283\n277#1:284\n277#1:285\n*S KotlinDebug\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n139#1:278\n140#1:279\n184#1:280\n185#1:281\n224#1:282\n225#1:283\n271#1:284\n272#1:285\n*E\n"})
/* renamed from: kotlin.uuid.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36750d {
    @InterfaceC36747a
    /* renamed from: a */
    public static final void m150872a(long j11, @NotNull byte[] dst, int i11, int i12, int i13) {
        C35645f0.m144276p(dst, "dst");
        C36751e.m150889r(j11, dst, i11, i12, i13);
    }

    @InterfaceC36747a
    /* renamed from: b */
    public static final long m150873b(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        return C36751e.m150890s(bArr, i11);
    }

    @InterfaceC35332b1(version = "2.0")
    @InterfaceC36747a
    @NotNull
    /* renamed from: c */
    public static final Uuid m150874c(@NotNull ByteBuffer byteBuffer) {
        C35645f0.m144276p(byteBuffer, "<this>");
        if (byteBuffer.position() + 15 >= byteBuffer.limit()) {
            throw new BufferUnderflowException();
        }
        long jReverseBytes = byteBuffer.getLong();
        long jReverseBytes2 = byteBuffer.getLong();
        if (C35645f0.m144267g(byteBuffer.order(), ByteOrder.LITTLE_ENDIAN)) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
        }
        return Uuid.Companion.m150862b(jReverseBytes, jReverseBytes2);
    }

    @InterfaceC35332b1(version = "2.0")
    @InterfaceC36747a
    @NotNull
    /* renamed from: d */
    public static final Uuid m150875d(@NotNull ByteBuffer byteBuffer, int i11) {
        C35645f0.m144276p(byteBuffer, "<this>");
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Negative index: " + i11);
        }
        if (i11 + 15 < byteBuffer.limit()) {
            long jReverseBytes = byteBuffer.getLong(i11);
            long jReverseBytes2 = byteBuffer.getLong(i11 + 8);
            if (C35645f0.m144267g(byteBuffer.order(), ByteOrder.LITTLE_ENDIAN)) {
                jReverseBytes = Long.reverseBytes(jReverseBytes);
                jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
            }
            return Uuid.Companion.m150862b(jReverseBytes, jReverseBytes2);
        }
        throw new IndexOutOfBoundsException("Not enough bytes to read a uuid at index: " + i11 + ", with limit: " + byteBuffer.limit() + C34207e.f129636e);
    }

    @InterfaceC35332b1(version = "2.0")
    @InterfaceC36747a
    @NotNull
    /* renamed from: e */
    public static final ByteBuffer m150876e(@NotNull ByteBuffer byteBuffer, int i11, @NotNull Uuid uuid) {
        ByteBuffer byteBufferPutLong;
        C35645f0.m144276p(byteBuffer, "<this>");
        C35645f0.m144276p(uuid, "uuid");
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Negative index: " + i11);
        }
        if (i11 + 15 < byteBuffer.limit()) {
            if (C35645f0.m144267g(byteBuffer.order(), ByteOrder.BIG_ENDIAN)) {
                byteBuffer.putLong(i11, mostSignificantBits);
                byteBufferPutLong = byteBuffer.putLong(i11 + 8, leastSignificantBits);
            } else {
                byteBuffer.putLong(i11, Long.reverseBytes(mostSignificantBits));
                byteBufferPutLong = byteBuffer.putLong(i11 + 8, Long.reverseBytes(leastSignificantBits));
            }
            C35645f0.m144275o(byteBufferPutLong, "toLongs(...)");
            return byteBufferPutLong;
        }
        throw new IndexOutOfBoundsException("Not enough capacity to write a uuid at index: " + i11 + ", with limit: " + byteBuffer.limit() + C34207e.f129636e);
    }

    @InterfaceC35332b1(version = "2.0")
    @InterfaceC36747a
    @NotNull
    /* renamed from: f */
    public static final ByteBuffer m150877f(@NotNull ByteBuffer byteBuffer, @NotNull Uuid uuid) {
        ByteBuffer byteBufferPutLong;
        C35645f0.m144276p(byteBuffer, "<this>");
        C35645f0.m144276p(uuid, "uuid");
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        if (byteBuffer.position() + 15 >= byteBuffer.limit()) {
            throw new BufferOverflowException();
        }
        if (C35645f0.m144267g(byteBuffer.order(), ByteOrder.BIG_ENDIAN)) {
            byteBuffer.putLong(mostSignificantBits);
            byteBufferPutLong = byteBuffer.putLong(leastSignificantBits);
        } else {
            byteBuffer.putLong(Long.reverseBytes(mostSignificantBits));
            byteBufferPutLong = byteBuffer.putLong(Long.reverseBytes(leastSignificantBits));
        }
        C35645f0.m144275o(byteBufferPutLong, "toLongs(...)");
        return byteBufferPutLong;
    }

    @InterfaceC36747a
    @NotNull
    /* renamed from: h */
    public static final Uuid m150879h() {
        byte[] bArr = new byte[16];
        C36748b.f136657a.m150871a().nextBytes(bArr);
        return C36751e.m150894w(bArr);
    }

    @InterfaceC36747a
    @NotNull
    /* renamed from: i */
    public static final Object m150880i(@NotNull Uuid uuid) {
        C35645f0.m144276p(uuid, "uuid");
        return new UuidSerialized(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }

    @InterfaceC36747a
    /* renamed from: j */
    public static final void m150881j(@NotNull byte[] bArr, int i11, long j11) {
        C35645f0.m144276p(bArr, "<this>");
        C36751e.m150891t(bArr, i11, j11);
    }

    @InterfaceC35332b1(version = "2.0")
    @InterfaceC36747a
    @NotNull
    /* renamed from: k */
    public static final UUID m150882k(@NotNull Uuid uuid) {
        C35645f0.m144276p(uuid, "<this>");
        return new UUID(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }

    @InterfaceC35332b1(version = "2.0")
    @InterfaceC36747a
    @NotNull
    /* renamed from: l */
    public static final Uuid m150883l(@NotNull UUID uuid) {
        C35645f0.m144276p(uuid, "<this>");
        return Uuid.Companion.m150862b(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }

    @InterfaceC36747a
    @NotNull
    /* renamed from: m */
    public static final Uuid m150884m(@NotNull String hexString) {
        C35645f0.m144276p(hexString, "hexString");
        return C36751e.m150895x(hexString);
    }

    @InterfaceC36747a
    @NotNull
    /* renamed from: n */
    public static final Uuid m150885n(@NotNull String hexDashString) {
        C35645f0.m144276p(hexDashString, "hexDashString");
        return C36751e.m150896y(hexDashString);
    }

    /* renamed from: g */
    public static final long m150878g(long j11) {
        return Long.reverseBytes(j11);
    }
}
