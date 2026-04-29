package okio;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import e80.C32752f0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36665e;
import kotlin.text.C36670g0;
import okio.internal.C38208b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p054c0.C3046g;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n43#2,7:365\n53#2:372\n56#2:373\n64#2,4:374\n68#2:379\n70#2:381\n76#2,23:382\n104#2,23:405\n131#2,2:428\n133#2,9:431\n145#2:440\n148#2:441\n151#2:442\n154#2:443\n162#2:444\n172#2,3:445\n171#2:448\n185#2,2:449\n190#2:451\n194#2:452\n198#2:453\n202#2:454\n206#2,7:455\n219#2:462\n223#2,8:463\n235#2,4:471\n244#2,5:475\n253#2,6:480\n259#2,9:487\n322#2,8:496\n131#2,2:504\n133#2,9:507\n333#2,9:516\n68#3:378\n74#3:380\n74#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ByteString implements Serializable, Comparable<ByteString> {

    @NotNull
    public static final C38177a Companion = new C38177a(null);

    @InterfaceC38922g
    @NotNull
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;

    @NotNull
    private final byte[] data;
    private transient int hashCode;

    @Nullable
    private transient String utf8;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n271#2:365\n275#2,3:366\n282#2,3:369\n289#2,2:372\n295#2:374\n297#2,7:376\n1#3:375\n1#3:383\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n*L\n234#1:365\n239#1:366,3\n251#1:369,3\n259#1:372,2\n262#1:374\n262#1:376,7\n262#1:375\n*E\n"})
    /* renamed from: okio.ByteString$a */
    public static final class C38177a {
        public /* synthetic */ C38177a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C38177a() {
        }

        /* renamed from: k */
        public static /* synthetic */ ByteString m157171k(C38177a c38177a, String str, Charset charset, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                charset = C36665e.f136435b;
            }
            return c38177a.m157182j(str, charset);
        }

        /* renamed from: p */
        public static /* synthetic */ ByteString m157172p(C38177a c38177a, byte[] bArr, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = C38202i.m157314f();
            }
            return c38177a.m157186o(bArr, i11, i12);
        }

        @InterfaceC38925j(name = "-deprecated_decodeBase64")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "string.decodeBase64()", imports = {"okio.ByteString.Companion.decodeBase64"}))
        @Nullable
        /* renamed from: a */
        public final ByteString m157173a(@NotNull String string) {
            C35645f0.m144276p(string, "string");
            return m157180h(string);
        }

        @InterfaceC38925j(name = "-deprecated_decodeHex")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "string.decodeHex()", imports = {"okio.ByteString.Companion.decodeHex"}))
        @NotNull
        /* renamed from: b */
        public final ByteString m157174b(@NotNull String string) {
            C35645f0.m144276p(string, "string");
            return m157181i(string);
        }

        @InterfaceC38925j(name = "-deprecated_encodeString")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "string.encode(charset)", imports = {"okio.ByteString.Companion.encode"}))
        @NotNull
        /* renamed from: c */
        public final ByteString m157175c(@NotNull String string, @NotNull Charset charset) {
            C35645f0.m144276p(string, "string");
            C35645f0.m144276p(charset, "charset");
            return m157182j(string, charset);
        }

        @InterfaceC38925j(name = "-deprecated_encodeUtf8")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "string.encodeUtf8()", imports = {"okio.ByteString.Companion.encodeUtf8"}))
        @NotNull
        /* renamed from: d */
        public final ByteString m157176d(@NotNull String string) {
            C35645f0.m144276p(string, "string");
            return m157183l(string);
        }

        @InterfaceC38925j(name = "-deprecated_of")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "buffer.toByteString()", imports = {"okio.ByteString.Companion.toByteString"}))
        @NotNull
        /* renamed from: e */
        public final ByteString m157177e(@NotNull ByteBuffer buffer) {
            C35645f0.m144276p(buffer, "buffer");
            return m157184m(buffer);
        }

        @InterfaceC38925j(name = "-deprecated_of")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "array.toByteString(offset, byteCount)", imports = {"okio.ByteString.Companion.toByteString"}))
        @NotNull
        /* renamed from: f */
        public final ByteString m157178f(@NotNull byte[] array, int i11, int i12) {
            C35645f0.m144276p(array, "array");
            return m157186o(array, i11, i12);
        }

        @InterfaceC38925j(name = "-deprecated_read")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "inputstream.readByteString(byteCount)", imports = {"okio.ByteString.Companion.readByteString"}))
        @NotNull
        /* renamed from: g */
        public final ByteString m157179g(@NotNull InputStream inputstream, int i11) {
            C35645f0.m144276p(inputstream, "inputstream");
            return m157187q(inputstream, i11);
        }

        @InterfaceC38930o
        @Nullable
        /* renamed from: h */
        public final ByteString m157180h(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            byte[] bArrM157205a = C38178a.m157205a(str);
            if (bArrM157205a != null) {
                return new ByteString(bArrM157205a);
            }
            return null;
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: i */
        public final ByteString m157181i(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 2;
                bArr[i11] = (byte) ((C38208b.m157442I(str.charAt(i12)) << 4) + C38208b.m157442I(str.charAt(i12 + 1)));
            }
            return new ByteString(bArr);
        }

        @InterfaceC38925j(name = "encodeString")
        @InterfaceC38930o
        @NotNull
        /* renamed from: j */
        public final ByteString m157182j(@NotNull String str, @NotNull Charset charset) {
            C35645f0.m144276p(str, "<this>");
            C35645f0.m144276p(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            C35645f0.m144275o(bytes, "this as java.lang.String).getBytes(charset)");
            return new ByteString(bytes);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: l */
        public final ByteString m157183l(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            ByteString byteString = new ByteString(C38225l1.m157701a(str));
            byteString.setUtf8$okio(str);
            return byteString;
        }

        @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
        @InterfaceC38930o
        @NotNull
        /* renamed from: m */
        public final ByteString m157184m(@NotNull ByteBuffer byteBuffer) {
            C35645f0.m144276p(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new ByteString(bArr);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: n */
        public final ByteString m157185n(@NotNull byte... data) {
            C35645f0.m144276p(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
            return new ByteString(bArrCopyOf);
        }

        @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
        @InterfaceC38930o
        @NotNull
        /* renamed from: o */
        public final ByteString m157186o(@NotNull byte[] bArr, int i11, int i12) {
            C35645f0.m144276p(bArr, "<this>");
            int iM157321m = C38202i.m157321m(bArr, i12);
            C38202i.m157313e(bArr.length, i11, iM157321m);
            return new ByteString(C35407q.m143003f1(bArr, i11, iM157321m + i11));
        }

        @InterfaceC38925j(name = "read")
        @InterfaceC38930o
        @NotNull
        /* renamed from: q */
        public final ByteString m157187q(@NotNull InputStream inputStream, int i11) throws IOException {
            C35645f0.m144276p(inputStream, "<this>");
            if (i11 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + i11).toString());
            }
            byte[] bArr = new byte[i11];
            int i12 = 0;
            while (i12 < i11) {
                int i13 = inputStream.read(bArr, i12, i11 - i12);
                if (i13 == -1) {
                    throw new EOFException();
                }
                i12 += i13;
            }
            return new ByteString(bArr);
        }
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, ByteString byteString2, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return byteString.indexOf(byteString2, i11);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, ByteString byteString2, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i12 & 2) != 0) {
            i11 = C38202i.m157314f();
        }
        return byteString.lastIndexOf(byteString2, i11);
    }

    @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
    @InterfaceC38930o
    @NotNull
    /* renamed from: of */
    public static final ByteString m157168of(@NotNull ByteBuffer byteBuffer) {
        return Companion.m157184m(byteBuffer);
    }

    public final boolean endsWith(@NotNull ByteString suffix) {
        C35645f0.m144276p(suffix, "suffix");
        return rangeEquals(size() - suffix.size(), suffix, 0, suffix.size());
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == getData$okio().length && byteString.rangeEquals(0, getData$okio(), 0, getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC38926k
    public final int indexOf(@NotNull ByteString other) {
        C35645f0.m144276p(other, "other");
        return indexOf$default(this, other, 0, 2, (Object) null);
    }

    @InterfaceC38926k
    public final int lastIndexOf(@NotNull ByteString other) {
        C35645f0.m144276p(other, "other");
        return lastIndexOf$default(this, other, 0, 2, (Object) null);
    }

    public boolean rangeEquals(int i11, @NotNull ByteString other, int i12, int i13) {
        C35645f0.m144276p(other, "other");
        return other.rangeEquals(i12, getData$okio(), i11, i13);
    }

    public final boolean startsWith(@NotNull ByteString prefix) {
        C35645f0.m144276p(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.size());
    }

    @InterfaceC38926k
    @NotNull
    public final ByteString substring() {
        return substring$default(this, 0, 0, 3, null);
    }

    @NotNull
    public ByteString toAsciiLowercase() {
        for (int i11 = 0; i11 < getData$okio().length; i11++) {
            byte b11 = getData$okio()[i11];
            if (b11 >= 65 && b11 <= 90) {
                byte[] data$okio = getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i11] = (byte) (b11 + ISO7816.INS_VERIFY_20);
                for (int i12 = i11 + 1; i12 < bArrCopyOf.length; i12++) {
                    byte b12 = bArrCopyOf[i12];
                    if (b12 >= 65 && b12 <= 90) {
                        bArrCopyOf[i12] = (byte) (b12 + ISO7816.INS_VERIFY_20);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    @NotNull
    public ByteString toAsciiUppercase() {
        for (int i11 = 0; i11 < getData$okio().length; i11++) {
            byte b11 = getData$okio()[i11];
            if (b11 >= 97 && b11 <= 122) {
                byte[] data$okio = getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i11] = (byte) (b11 + SecureStorageProvider.INS_CREATE_SS_ENTRY);
                for (int i12 = i11 + 1; i12 < bArrCopyOf.length; i12++) {
                    byte b12 = bArrCopyOf[i12];
                    if (b12 >= 97 && b12 <= 122) {
                        bArrCopyOf[i12] = (byte) (b12 + SecureStorageProvider.INS_CREATE_SS_ENTRY);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    public ByteString(@NotNull byte[] data) {
        C35645f0.m144276p(data, "data");
        this.data = data;
    }

    public static /* synthetic */ void copyInto$default(ByteString byteString, int i11, byte[] bArr, int i12, int i13, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
        }
        if ((i14 & 1) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        byteString.copyInto(i11, bArr, i12, i13);
    }

    @InterfaceC38930o
    @Nullable
    public static final ByteString decodeBase64(@NotNull String str) {
        return Companion.m157180h(str);
    }

    @InterfaceC38930o
    @NotNull
    public static final ByteString decodeHex(@NotNull String str) {
        return Companion.m157181i(str);
    }

    @InterfaceC38925j(name = "encodeString")
    @InterfaceC38930o
    @NotNull
    public static final ByteString encodeString(@NotNull String str, @NotNull Charset charset) {
        return Companion.m157182j(str, charset);
    }

    @InterfaceC38930o
    @NotNull
    public static final ByteString encodeUtf8(@NotNull String str) {
        return Companion.m157183l(str);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte[] bArr, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return byteString.indexOf(bArr, i11);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: of */
    public static final ByteString m157169of(@NotNull byte... bArr) {
        return Companion.m157185n(bArr);
    }

    @InterfaceC38925j(name = "read")
    @InterfaceC38930o
    @NotNull
    public static final ByteString read(@NotNull InputStream inputStream, int i11) throws IOException {
        return Companion.m157187q(inputStream, i11);
    }

    public static /* synthetic */ ByteString substring$default(ByteString byteString, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = C38202i.m157314f();
        }
        return byteString.substring(i11, i12);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    @NotNull
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        C35645f0.m144275o(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull ByteString other) {
        C35645f0.m144276p(other, "other");
        int size = size();
        int size2 = other.size();
        int iMin = Math.min(size, size2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int i12 = getByte(i11) & 255;
            int i13 = other.getByte(i11) & 255;
            if (i12 != i13) {
                return i12 < i13 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public void copyInto(int i11, @NotNull byte[] target, int i12, int i13) {
        C35645f0.m144276p(target, "target");
        C35407q.m143091v0(getData$okio(), target, i12, i11, i13 + i11);
    }

    @NotNull
    public ByteString digest$okio(@NotNull String algorithm) throws NoSuchAlgorithmException {
        C35645f0.m144276p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, size());
        byte[] bArrDigest = messageDigest.digest();
        C35645f0.m144273m(bArrDigest);
        return new ByteString(bArrDigest);
    }

    public final boolean endsWith(@NotNull byte[] suffix) {
        C35645f0.m144276p(suffix, "suffix");
        return rangeEquals(size() - suffix.length, suffix, 0, suffix.length);
    }

    @NotNull
    public final byte[] getData$okio() {
        return this.data;
    }

    public final int getHashCode$okio() {
        return this.hashCode;
    }

    @Nullable
    public final String getUtf8$okio() {
        return this.utf8;
    }

    @NotNull
    public ByteString hmac$okio(@NotNull String algorithm, @NotNull ByteString key) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        C35645f0.m144276p(algorithm, "algorithm");
        C35645f0.m144276p(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            byte[] bArrDoFinal = mac.doFinal(this.data);
            C35645f0.m144275o(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    @NotNull
    public ByteString hmacSha1(@NotNull ByteString key) {
        C35645f0.m144276p(key, "key");
        return hmac$okio(C32752f0.f126343g, key);
    }

    @NotNull
    public ByteString hmacSha256(@NotNull ByteString key) {
        C35645f0.m144276p(key, "key");
        return hmac$okio("HmacSHA256", key);
    }

    @NotNull
    public ByteString hmacSha512(@NotNull ByteString key) {
        C35645f0.m144276p(key, "key");
        return hmac$okio("HmacSHA512", key);
    }

    @InterfaceC38926k
    public final int indexOf(@NotNull byte[] other) {
        C35645f0.m144276p(other, "other");
        return indexOf$default(this, other, 0, 2, (Object) null);
    }

    @InterfaceC38926k
    public final int lastIndexOf(@NotNull byte[] other) {
        C35645f0.m144276p(other, "other");
        return lastIndexOf$default(this, other, 0, 2, (Object) null);
    }

    @NotNull
    public final ByteString md5() {
        return digest$okio("MD5");
    }

    public boolean rangeEquals(int i11, @NotNull byte[] other, int i12, int i13) {
        C35645f0.m144276p(other, "other");
        return i11 >= 0 && i11 <= getData$okio().length - i13 && i12 >= 0 && i12 <= other.length - i13 && C38202i.m157312d(getData$okio(), i11, other, i12, i13);
    }

    public final void setHashCode$okio(int i11) {
        this.hashCode = i11;
    }

    public final void setUtf8$okio(@Nullable String str) {
        this.utf8 = str;
    }

    @NotNull
    public final ByteString sha1() {
        return digest$okio("SHA-1");
    }

    @NotNull
    public final ByteString sha256() {
        return digest$okio("SHA-256");
    }

    @NotNull
    public final ByteString sha512() {
        return digest$okio("SHA-512");
    }

    public final boolean startsWith(@NotNull byte[] prefix) {
        C35645f0.m144276p(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.length);
    }

    @NotNull
    public String string(@NotNull Charset charset) {
        C35645f0.m144276p(charset, "charset");
        return new String(this.data, charset);
    }

    @InterfaceC38926k
    @NotNull
    public final ByteString substring(int i11) {
        return substring$default(this, i11, 0, 2, null);
    }

    public void write(@NotNull OutputStream out) throws IOException {
        C35645f0.m144276p(out, "out");
        out.write(this.data);
    }

    public void write$okio(@NotNull C38223l buffer, int i11, int i12) {
        C35645f0.m144276p(buffer, "buffer");
        C38208b.m157441H(this, buffer, i11, i12);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte[] bArr, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i12 & 2) != 0) {
            i11 = C38202i.m157314f();
        }
        return byteString.lastIndexOf(bArr, i11);
    }

    @InterfaceC38925j(name = MapBundleKey.MapObjKey.OBJ_OFFSET)
    @InterfaceC38930o
    @NotNull
    /* renamed from: of */
    public static final ByteString m157170of(@NotNull byte[] bArr, int i11, int i12) {
        return Companion.m157186o(bArr, i11, i12);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException {
        ByteString byteStringM157187q = Companion.m157187q(objectInputStream, objectInputStream.readInt());
        Field declaredField = ByteString.class.getDeclaredField("data");
        declaredField.setAccessible(true);
        declaredField.set(this, byteStringM157187q.data);
    }

    @InterfaceC38925j(name = "-deprecated_getByte")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @InterfaceC36765z0(expression = "this[index]", imports = {}))
    /* renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m170660deprecated_getByte(int i11) {
        return getByte(i11);
    }

    @InterfaceC38925j(name = "-deprecated_size")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "size", imports = {}))
    /* renamed from: -deprecated_size, reason: not valid java name */
    public final int m170661deprecated_size() {
        return size();
    }

    @NotNull
    public String base64() {
        return C38178a.m157207c(getData$okio(), null, 1, null);
    }

    @NotNull
    public String base64Url() {
        return C38178a.m157206b(getData$okio(), C38178a.m157210f());
    }

    @InterfaceC38925j(name = "getByte")
    public final byte getByte(int i11) {
        return internalGet$okio(i11);
    }

    public int getSize$okio() {
        return getData$okio().length;
    }

    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(getData$okio());
        setHashCode$okio(iHashCode);
        return iHashCode;
    }

    @NotNull
    public String hex() {
        char[] cArr = new char[getData$okio().length * 2];
        int i11 = 0;
        for (byte b11 : getData$okio()) {
            int i12 = i11 + 1;
            cArr[i11] = C38208b.m157443J()[(b11 >> 4) & 15];
            i11 += 2;
            cArr[i12] = C38208b.m157443J()[b11 & 15];
        }
        return C36670g0.m149887L1(cArr);
    }

    @InterfaceC38926k
    public final int indexOf(@NotNull ByteString other, int i11) {
        C35645f0.m144276p(other, "other");
        return indexOf(other.internalArray$okio(), i11);
    }

    @NotNull
    public byte[] internalArray$okio() {
        return getData$okio();
    }

    public byte internalGet$okio(int i11) {
        return getData$okio()[i11];
    }

    @InterfaceC38926k
    public final int lastIndexOf(@NotNull ByteString other, int i11) {
        C35645f0.m144276p(other, "other");
        return lastIndexOf(other.internalArray$okio(), i11);
    }

    @InterfaceC38925j(name = "size")
    public final int size() {
        return getSize$okio();
    }

    @InterfaceC38926k
    @NotNull
    public ByteString substring(int i11, int i12) {
        int iM157320l = C38202i.m157320l(this, i12);
        if (i11 >= 0) {
            if (iM157320l <= getData$okio().length) {
                if (iM157320l - i11 >= 0) {
                    return (i11 == 0 && iM157320l == getData$okio().length) ? this : new ByteString(C35407q.m143003f1(getData$okio(), i11, iM157320l));
                }
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    @NotNull
    public byte[] toByteArray() {
        byte[] data$okio = getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    @NotNull
    public String toString() {
        ByteString byteString;
        if (getData$okio().length != 0) {
            int iM157447c = C38208b.m157447c(getData$okio(), 64);
            if (iM157447c == -1) {
                if (getData$okio().length <= 64) {
                    return "[hex=" + hex() + ']';
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[size=");
                sb2.append(getData$okio().length);
                sb2.append(" hex=");
                int iM157320l = C38202i.m157320l(this, 64);
                if (iM157320l <= getData$okio().length) {
                    if (iM157320l >= 0) {
                        if (iM157320l == getData$okio().length) {
                            byteString = this;
                        } else {
                            byteString = new ByteString(C35407q.m143003f1(getData$okio(), 0, iM157320l));
                        }
                        sb2.append(byteString.hex());
                        sb2.append("…]");
                        return sb2.toString();
                    }
                    throw new IllegalArgumentException("endIndex < beginIndex");
                }
                throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
            }
            String strUtf8 = utf8();
            String strSubstring = strUtf8.substring(0, iM157447c);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strM149948z2 = C36670g0.m149948z2(C36670g0.m149948z2(C36670g0.m149948z2(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), C3046g.f3414d, "\\r", false, 4, null);
            if (iM157447c < strUtf8.length()) {
                return "[size=" + getData$okio().length + " text=" + strM149948z2 + "…]";
            }
            return "[text=" + strM149948z2 + ']';
        }
        return "[size=0]";
    }

    @NotNull
    public String utf8() {
        String utf8$okio = getUtf8$okio();
        if (utf8$okio == null) {
            String strM157703c = C38225l1.m157703c(internalArray$okio());
            setUtf8$okio(strM157703c);
            return strM157703c;
        }
        return utf8$okio;
    }

    @InterfaceC38926k
    public int indexOf(@NotNull byte[] other, int i11) {
        C35645f0.m144276p(other, "other");
        int length = getData$okio().length - other.length;
        int iMax = Math.max(i11, 0);
        if (iMax > length) {
            return -1;
        }
        while (!C38202i.m157312d(getData$okio(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @InterfaceC38926k
    public int lastIndexOf(@NotNull byte[] other, int i11) {
        C35645f0.m144276p(other, "other");
        for (int iMin = Math.min(C38202i.m157320l(this, i11), getData$okio().length - other.length); -1 < iMin; iMin--) {
            if (C38202i.m157312d(getData$okio(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }
}
