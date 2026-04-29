package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.internal.C38212f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n+ 2 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n63#2,12:141\n63#2,12:153\n104#2,2:165\n106#2,26:168\n135#2,5:194\n142#2:199\n145#2,3:200\n63#2,8:203\n148#2,8:211\n71#2,4:219\n156#2:223\n63#2,12:224\n160#2:236\n85#2,10:237\n161#2,9:247\n95#2,4:256\n170#2,2:260\n179#2,4:262\n85#2,10:266\n183#2,3:276\n95#2,4:279\n186#2:283\n195#2,8:284\n85#2,10:292\n203#2,3:302\n95#2,4:305\n206#2:309\n215#2,5:310\n85#2,10:315\n220#2,3:325\n95#2,4:328\n223#2:332\n226#2,4:333\n234#2,6:337\n63#2,8:343\n240#2,7:351\n71#2,4:358\n247#2,2:362\n1#3:167\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n*L\n54#1:141,12\n66#1:153,12\n78#1:165,2\n78#1:168,26\n80#1:194,5\n82#1:199\n84#1:200,3\n84#1:203,8\n84#1:211,8\n84#1:219,4\n84#1:223\n90#1:224,12\n96#1:236\n96#1:237,10\n96#1:247,9\n96#1:256,4\n96#1:260,2\n103#1:262,4\n103#1:266,10\n103#1:276,3\n103#1:279,4\n103#1:283\n110#1:284,8\n110#1:292,10\n110#1:302,3\n110#1:305,4\n110#1:309\n117#1:310,5\n117#1:315,10\n117#1:325,3\n117#1:328,4\n117#1:332\n131#1:333,4\n133#1:337,6\n133#1:343,8\n133#1:351,7\n133#1:358,4\n133#1:362,2\n78#1:167\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SegmentedByteString extends ByteString {

    @NotNull
    private final transient int[] directory;

    @NotNull
    private final transient byte[][] segments;

    @Override // okio.ByteString
    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i11, @NotNull ByteString other, int i12, int i13) {
        C35645f0.m144276p(other, "other");
        if (i11 < 0 || i11 > size() - i13) {
            return false;
        }
        int i14 = i13 + i11;
        int iM157588n = C38212f.m157588n(this, i11);
        while (i11 < i14) {
            int i15 = iM157588n == 0 ? 0 : getDirectory$okio()[iM157588n - 1];
            int i16 = getDirectory$okio()[iM157588n] - i15;
            int i17 = getDirectory$okio()[getSegments$okio().length + iM157588n];
            int iMin = Math.min(i14, i16 + i15) - i11;
            if (!other.rangeEquals(i12, getSegments$okio()[iM157588n], i17 + (i11 - i15), iMin)) {
                return false;
            }
            i12 += iMin;
            i11 += iMin;
            iM157588n++;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(@NotNull byte[][] segments, @NotNull int[] directory) {
        super(ByteString.EMPTY.getData$okio());
        C35645f0.m144276p(segments, "segments");
        C35645f0.m144276p(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final ByteString toByteString() {
        return new ByteString(toByteArray());
    }

    @Override // okio.ByteString
    public void copyInto(int i11, @NotNull byte[] target, int i12, int i13) {
        C35645f0.m144276p(target, "target");
        long j11 = i13;
        C38202i.m157313e(size(), i11, j11);
        C38202i.m157313e(target.length, i12, j11);
        int i14 = i13 + i11;
        int iM157588n = C38212f.m157588n(this, i11);
        while (i11 < i14) {
            int i15 = iM157588n == 0 ? 0 : getDirectory$okio()[iM157588n - 1];
            int i16 = getDirectory$okio()[iM157588n] - i15;
            int i17 = getDirectory$okio()[getSegments$okio().length + iM157588n];
            int iMin = Math.min(i14, i16 + i15) - i11;
            int i18 = i17 + (i11 - i15);
            C35407q.m143091v0(getSegments$okio()[iM157588n], target, i12, i18, i18 + iMin);
            i12 += iMin;
            i11 += iMin;
            iM157588n++;
        }
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString digest$okio(@NotNull String algorithm) throws NoSuchAlgorithmException {
        C35645f0.m144276p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments$okio().length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = getDirectory$okio()[length + i11];
            int i14 = getDirectory$okio()[i11];
            messageDigest.update(getSegments$okio()[i11], i13, i14 - i12);
            i11++;
            i12 = i14;
        }
        byte[] bArrDigest = messageDigest.digest();
        C35645f0.m144273m(bArrDigest);
        return new ByteString(bArrDigest);
    }

    @NotNull
    public final int[] getDirectory$okio() {
        return this.directory;
    }

    @NotNull
    public final byte[][] getSegments$okio() {
        return this.segments;
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString hmac$okio(@NotNull String algorithm, @NotNull ByteString key) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        C35645f0.m144276p(algorithm, "algorithm");
        C35645f0.m144276p(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            int length = getSegments$okio().length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                int i13 = getDirectory$okio()[length + i11];
                int i14 = getDirectory$okio()[i11];
                mac.update(getSegments$okio()[i11], i13, i14 - i12);
                i11++;
                i12 = i14;
            }
            byte[] bArrDoFinal = mac.doFinal();
            C35645f0.m144275o(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    @Override // okio.ByteString
    public int indexOf(@NotNull byte[] other, int i11) {
        C35645f0.m144276p(other, "other");
        return toByteString().indexOf(other, i11);
    }

    @Override // okio.ByteString
    public int lastIndexOf(@NotNull byte[] other, int i11) {
        C35645f0.m144276p(other, "other");
        return toByteString().lastIndexOf(other, i11);
    }

    @Override // okio.ByteString
    @NotNull
    public String string(@NotNull Charset charset) {
        C35645f0.m144276p(charset, "charset");
        return toByteString().string(charset);
    }

    @Override // okio.ByteString
    public void write(@NotNull OutputStream out) throws IOException {
        C35645f0.m144276p(out, "out");
        int length = getSegments$okio().length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = getDirectory$okio()[length + i11];
            int i14 = getDirectory$okio()[i11];
            out.write(getSegments$okio()[i11], i13, i14 - i12);
            i11++;
            i12 = i14;
        }
    }

    @Override // okio.ByteString
    public void write$okio(@NotNull C38223l buffer, int i11, int i12) {
        C35645f0.m144276p(buffer, "buffer");
        int i13 = i11 + i12;
        int iM157588n = C38212f.m157588n(this, i11);
        while (i11 < i13) {
            int i14 = iM157588n == 0 ? 0 : getDirectory$okio()[iM157588n - 1];
            int i15 = getDirectory$okio()[iM157588n] - i14;
            int i16 = getDirectory$okio()[getSegments$okio().length + iM157588n];
            int iMin = Math.min(i13, i15 + i14) - i11;
            int i17 = i16 + (i11 - i14);
            C38186c1 c38186c1 = new C38186c1(getSegments$okio()[iM157588n], i17, i17 + iMin, true, false);
            C38186c1 c38186c12 = buffer.f141074a;
            if (c38186c12 == null) {
                c38186c1.f140983g = c38186c1;
                c38186c1.f140982f = c38186c1;
                buffer.f141074a = c38186c1;
            } else {
                C35645f0.m144273m(c38186c12);
                C38186c1 c38186c13 = c38186c12.f140983g;
                C35645f0.m144273m(c38186c13);
                c38186c13.m157267c(c38186c1);
            }
            i11 += iMin;
            iM157588n++;
        }
        buffer.m157646H0(buffer.size() + i12);
    }

    private final Object writeReplace() {
        ByteString byteString = toByteString();
        C35645f0.m144274n(byteString, "null cannot be cast to non-null type java.lang.Object");
        return byteString;
    }

    @Override // okio.ByteString
    @NotNull
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        C35645f0.m144275o(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.ByteString
    @NotNull
    public String base64() {
        return toByteString().base64();
    }

    @Override // okio.ByteString
    @NotNull
    public String base64Url() {
        return toByteString().base64Url();
    }

    @Override // okio.ByteString
    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = getSegments$okio().length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        while (i11 < length) {
            int i14 = getDirectory$okio()[length + i11];
            int i15 = getDirectory$okio()[i11];
            byte[] bArr = getSegments$okio()[i11];
            int i16 = (i15 - i12) + i14;
            while (i14 < i16) {
                i13 = (i13 * 31) + bArr[i14];
                i14++;
            }
            i11++;
            i12 = i15;
        }
        setHashCode$okio(i13);
        return i13;
    }

    @Override // okio.ByteString
    @NotNull
    public String hex() {
        return toByteString().hex();
    }

    @Override // okio.ByteString
    @NotNull
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public byte internalGet$okio(int i11) {
        int i12;
        C38202i.m157313e(getDirectory$okio()[getSegments$okio().length - 1], i11, 1L);
        int iM157588n = C38212f.m157588n(this, i11);
        if (iM157588n == 0) {
            i12 = 0;
        } else {
            i12 = getDirectory$okio()[iM157588n - 1];
        }
        return getSegments$okio()[iM157588n][(i11 - i12) + getDirectory$okio()[getSegments$okio().length + iM157588n]];
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString substring(int i11, int i12) {
        int iM157320l = C38202i.m157320l(this, i12);
        if (i11 >= 0) {
            if (iM157320l <= size()) {
                int i13 = iM157320l - i11;
                if (i13 >= 0) {
                    if (i11 == 0 && iM157320l == size()) {
                        return this;
                    }
                    if (i11 == iM157320l) {
                        return ByteString.EMPTY;
                    }
                    int iM157588n = C38212f.m157588n(this, i11);
                    int iM157588n2 = C38212f.m157588n(this, iM157320l - 1);
                    byte[][] bArr = (byte[][]) C35407q.m143033l1(getSegments$okio(), iM157588n, iM157588n2 + 1);
                    int[] iArr = new int[bArr.length * 2];
                    int i14 = 0;
                    if (iM157588n <= iM157588n2) {
                        int i15 = iM157588n;
                        int i16 = 0;
                        while (true) {
                            iArr[i16] = Math.min(getDirectory$okio()[i15] - i11, i13);
                            int i17 = i16 + 1;
                            iArr[i16 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i15];
                            if (i15 == iM157588n2) {
                                break;
                            }
                            i15++;
                            i16 = i17;
                        }
                    }
                    if (iM157588n != 0) {
                        i14 = getDirectory$okio()[iM157588n - 1];
                    }
                    int length = bArr.length;
                    iArr[length] = iArr[length] + (i11 - i14);
                    return new SegmentedByteString(bArr, iArr);
                }
                throw new IllegalArgumentException(("endIndex=" + iM157320l + " < beginIndex=" + i11).toString());
            }
            throw new IllegalArgumentException(("endIndex=" + iM157320l + " > length(" + size() + ')').toString());
        }
        throw new IllegalArgumentException(("beginIndex=" + i11 + " < 0").toString());
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @Override // okio.ByteString
    @NotNull
    public ByteString toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @Override // okio.ByteString
    @NotNull
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            int i14 = getDirectory$okio()[length + i11];
            int i15 = getDirectory$okio()[i11];
            int i16 = i15 - i12;
            C35407q.m143091v0(getSegments$okio()[i11], bArr, i13, i14, i14 + i16);
            i13 += i16;
            i11++;
            i12 = i15;
        }
        return bArr;
    }

    @Override // okio.ByteString
    @NotNull
    public String toString() {
        return toByteString().toString();
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i11, @NotNull byte[] other, int i12, int i13) {
        C35645f0.m144276p(other, "other");
        if (i11 < 0 || i11 > size() - i13 || i12 < 0 || i12 > other.length - i13) {
            return false;
        }
        int i14 = i13 + i11;
        int iM157588n = C38212f.m157588n(this, i11);
        while (i11 < i14) {
            int i15 = iM157588n == 0 ? 0 : getDirectory$okio()[iM157588n - 1];
            int i16 = getDirectory$okio()[iM157588n] - i15;
            int i17 = getDirectory$okio()[getSegments$okio().length + iM157588n];
            int iMin = Math.min(i14, i16 + i15) - i11;
            if (!C38202i.m157312d(getSegments$okio()[iM157588n], i17 + (i11 - i15), other, i12, iMin)) {
                return false;
            }
            i12 += iMin;
            i11 += iMin;
            iM157588n++;
        }
        return true;
    }
}
