package okhttp3.internal;

import anet.channel.util.HttpConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.text.C36665e;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.Regex;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Header;
import okhttp3.internal.p818io.FileSystem;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import okio.C38245v0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import sa.C40040e;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nokhttp3/internal/Util\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,636:1\n37#2,2:637\n1627#3,6:639\n1#4:645\n1549#5:646\n1620#5,3:647\n*S KotlinDebug\n*F\n+ 1 Util.kt\nokhttp3/internal/Util\n*L\n127#1:637,2\n167#1:639,6\n300#1:646\n300#1:647,3\n*E\n"})
@InterfaceC38925j(name = C40040e.f145961c)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Util {

    @InterfaceC38922g
    @NotNull
    public static final byte[] EMPTY_BYTE_ARRAY;

    @InterfaceC38922g
    @NotNull
    public static final Headers EMPTY_HEADERS = Headers.Companion.m157127of(new String[0]);

    @InterfaceC38922g
    @NotNull
    public static final RequestBody EMPTY_REQUEST;

    @InterfaceC38922g
    @NotNull
    public static final ResponseBody EMPTY_RESPONSE;

    @NotNull
    private static final C38245v0 UNICODE_BOMS;

    @InterfaceC38922g
    @NotNull
    public static final TimeZone UTC;

    @NotNull
    private static final Regex VERIFY_AS_IP_ADDRESS;

    @InterfaceC38922g
    public static final boolean assertionsEnabled;

    @InterfaceC38922g
    @NotNull
    public static final String okHttpName;

    @NotNull
    public static final String userAgent = "okhttp/4.12.0";

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, bArr, (MediaType) null, 1, (Object) null);
        EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        C38245v0.a aVar = C38245v0.f141122c;
        ByteString.C38177a c38177a = ByteString.Companion;
        UNICODE_BOMS = aVar.m157851d(c38177a.m157181i("efbbbf"), c38177a.m157181i("feff"), c38177a.m157181i("fffe"), c38177a.m157181i("0000ffff"), c38177a.m157181i("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C35645f0.m144273m(timeZone);
        UTC = timeZone;
        VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        assertionsEnabled = false;
        String name = OkHttpClient.class.getName();
        C35645f0.m144275o(name, "OkHttpClient::class.java.name");
        okHttpName = C36680l0.m150090D4(C36680l0.m150246x4(name, "okhttp3."), "Client");
    }

    public static final int and(byte b11, int i11) {
        return b11 & i11;
    }

    public static final void closeQuietly(@NotNull Closeable closeable) throws IOException {
        C35645f0.m144276p(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    public static final int delimiterOffset(@NotNull String str, @NotNull String delimiters, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiters, "delimiters");
        while (i11 < i12) {
            if (C36680l0.m150205m3(delimiters, str.charAt(i11), false, 2, null)) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = str.length();
        }
        return delimiterOffset(str, str2, i11, i12);
    }

    public static final boolean skipAll(@NotNull InterfaceC38198g1 interfaceC38198g1, int i11, @NotNull TimeUnit timeUnit) throws IOException {
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        C35645f0.m144276p(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jDeadlineNanoTime = interfaceC38198g1.timeout().hasDeadline() ? interfaceC38198g1.timeout().deadlineNanoTime() - jNanoTime : Long.MAX_VALUE;
        interfaceC38198g1.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i11)) + jNanoTime);
        try {
            C38223l c38223l = new C38223l();
            while (interfaceC38198g1.read(c38223l, 8192L) != -1) {
                c38223l.clear();
            }
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC38198g1.timeout().clearDeadline();
                return true;
            }
            interfaceC38198g1.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return true;
        } catch (InterruptedIOException unused) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC38198g1.timeout().clearDeadline();
                return false;
            }
            interfaceC38198g1.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return false;
        } catch (Throwable th2) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC38198g1.timeout().clearDeadline();
            } else {
                interfaceC38198g1.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            throw th2;
        }
    }

    @NotNull
    public static final String toHexString(long j11) {
        String hexString = Long.toHexString(j11);
        C35645f0.m144275o(hexString, "toHexString(this)");
        return hexString;
    }

    public static final <E> void addIfAbsent(@NotNull List<E> list, E e11) {
        C35645f0.m144276p(list, "<this>");
        if (list.contains(e11)) {
            return;
        }
        list.add(e11);
    }

    public static final int and(short s11, int i11) {
        return s11 & i11;
    }

    @NotNull
    public static final EventListener.Factory asFactory(@NotNull final EventListener eventListener) {
        C35645f0.m144276p(eventListener, "<this>");
        return new EventListener.Factory() { // from class: l80.a
            @Override // okhttp3.EventListener.Factory
            public final EventListener create(Call call) {
                return Util.asFactory$lambda$8(eventListener, call);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventListener asFactory$lambda$8(EventListener this_asFactory, Call it) {
        C35645f0.m144276p(this_asFactory, "$this_asFactory");
        C35645f0.m144276p(it, "it");
        return this_asFactory;
    }

    public static final void assertThreadDoesntHoldLock(@NotNull Object obj) {
        C35645f0.m144276p(obj, "<this>");
        if (assertionsEnabled && Thread.holdsLock(obj)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + obj);
        }
    }

    public static final void assertThreadHoldsLock(@NotNull Object obj) {
        C35645f0.m144276p(obj, "<this>");
        if (!assertionsEnabled || Thread.holdsLock(obj)) {
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + obj);
    }

    public static final boolean canParseAsIpAddress(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return VERIFY_AS_IP_ADDRESS.matches(str);
    }

    public static final boolean canReuseConnectionFor(@NotNull HttpUrl httpUrl, @NotNull HttpUrl other) {
        C35645f0.m144276p(httpUrl, "<this>");
        C35645f0.m144276p(other, "other");
        return C35645f0.m144267g(httpUrl.host(), other.host()) && httpUrl.port() == other.port() && C35645f0.m144267g(httpUrl.scheme(), other.scheme());
    }

    public static final int checkDuration(@NotNull String name, long j11, @Nullable TimeUnit timeUnit) {
        C35645f0.m144276p(name, "name");
        if (j11 < 0) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j11);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException((name + " too large.").toString());
        }
        if (millis != 0 || j11 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((name + " too small.").toString());
    }

    public static final void checkOffsetAndCount(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @NotNull
    public static final String[] concat(@NotNull String[] strArr, @NotNull String value) {
        C35645f0.m144276p(strArr, "<this>");
        C35645f0.m144276p(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[C35340a0.m140913Fe(strArr2)] = value;
        return strArr2;
    }

    public static final int delimiterOffset(@NotNull String str, char c11, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        while (i11 < i12) {
            if (str.charAt(i11) == c11) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = str.length();
        }
        return delimiterOffset(str, c11, i11, i12);
    }

    public static final boolean discard(@NotNull InterfaceC38198g1 interfaceC38198g1, int i11, @NotNull TimeUnit timeUnit) {
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        C35645f0.m144276p(timeUnit, "timeUnit");
        try {
            return skipAll(interfaceC38198g1, i11, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    @NotNull
    public static final <T> List<T> filterList(@NotNull Iterable<? extends T> iterable, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        List<T> listM142535J = C35381h0.m142535J();
        for (T t11 : iterable) {
            if (predicate.invoke(t11).booleanValue()) {
                if (listM142535J.isEmpty()) {
                    listM142535J = new ArrayList<>();
                }
                C35645f0.m144274n(listM142535J, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                C35679w0.m144476g(listM142535J).add(t11);
            }
        }
        return listM142535J;
    }

    @NotNull
    public static final String format(@NotNull String format, @NotNull Object... args) {
        C35645f0.m144276p(format, "format");
        C35645f0.m144276p(args, "args");
        C35677v0 c35677v0 = C35677v0.f133720a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C35645f0.m144275o(str, "format(locale, format, *args)");
        return str;
    }

    public static final boolean hasIntersection(@NotNull String[] strArr, @Nullable String[] strArr2, @NotNull Comparator<? super String> comparator) {
        C35645f0.m144276p(strArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator itM144289a = C35648h.m144289a(strArr2);
                while (itM144289a.hasNext()) {
                    if (comparator.compare(str, (String) itM144289a.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long headersContentLength(@NotNull Response response) {
        C35645f0.m144276p(response, "<this>");
        String str = response.headers().get("Content-Length");
        if (str != null) {
            return toLongOrDefault(str, -1L);
        }
        return -1L;
    }

    public static final void ignoreIoExceptions(@NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(block, "block");
        try {
            block.invoke();
        } catch (IOException unused) {
        }
    }

    @SafeVarargs
    @NotNull
    public static final <T> List<T> immutableListOf(@NotNull T... elements) {
        C35645f0.m144276p(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(C35381h0.m142542Q(Arrays.copyOf(objArr, objArr.length)));
        C35645f0.m144275o(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int indexOf(@NotNull String[] strArr, @NotNull String value, @NotNull Comparator<String> comparator) {
        C35645f0.m144276p(strArr, "<this>");
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(comparator, "comparator");
        int length = strArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (comparator.compare(strArr[i11], value) == 0) {
                return i11;
            }
        }
        return -1;
    }

    public static final int indexOfControlOrNonAscii(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (C35645f0.m144280t(cCharAt, 31) <= 0 || C35645f0.m144280t(cCharAt, 127) >= 0) {
                return i11;
            }
        }
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(@NotNull String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        while (i11 < i12) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i11, i12);
    }

    public static final int indexOfLastNonAsciiWhitespace(@NotNull String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        int i13 = i12 - 1;
        if (i11 <= i13) {
            while (true) {
                char cCharAt = str.charAt(i13);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i13 + 1;
                }
                if (i13 == i11) {
                    break;
                }
                i13--;
            }
        }
        return i11;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i11, i12);
    }

    public static final int indexOfNonWhitespace(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        int length = str.length();
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i11;
            }
            i11++;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return indexOfNonWhitespace(str, i11);
    }

    @NotNull
    public static final String[] intersect(@NotNull String[] strArr, @NotNull String[] other, @NotNull Comparator<? super String> comparator) {
        C35645f0.m144276p(strArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = other.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (comparator.compare(str, other[i11]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i11++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean isCivilized(@NotNull FileSystem fileSystem, @NotNull File file) throws IOException {
        C35645f0.m144276p(fileSystem, "<this>");
        C35645f0.m144276p(file, "file");
        InterfaceC38192e1 interfaceC38192e1Sink = fileSystem.sink(file);
        try {
            try {
                fileSystem.delete(file);
                C35493b.m143717a(interfaceC38192e1Sink, null);
                return true;
            } catch (IOException unused) {
                C35487h2 c35487h2 = C35487h2.f133515a;
                C35493b.m143717a(interfaceC38192e1Sink, null);
                fileSystem.delete(file);
                return false;
            }
        } finally {
        }
    }

    public static final boolean isHealthy(@NotNull Socket socket, @NotNull BufferedSource source) throws SocketException {
        C35645f0.m144276p(socket, "<this>");
        C35645f0.m144276p(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !source.mo157153d0();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean isSensitiveHeader(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return C36670g0.m149920c2(name, "Authorization", true) || C36670g0.m149920c2(name, HttpConstant.COOKIE, true) || C36670g0.m149920c2(name, "Proxy-Authorization", true) || C36670g0.m149920c2(name, HttpConstant.SET_COOKIE, true);
    }

    public static final void notify(@NotNull Object obj) {
        C35645f0.m144276p(obj, "<this>");
        obj.notify();
    }

    public static final void notifyAll(@NotNull Object obj) {
        C35645f0.m144276p(obj, "<this>");
        obj.notifyAll();
    }

    public static final int parseHexDigit(char c11) {
        if ('0' <= c11 && c11 < ':') {
            return c11 - '0';
        }
        if ('a' <= c11 && c11 < 'g') {
            return c11 - 'W';
        }
        if ('A' > c11 || c11 >= 'G') {
            return -1;
        }
        return c11 - '7';
    }

    @NotNull
    public static final String peerName(@NotNull Socket socket) {
        C35645f0.m144276p(socket, "<this>");
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof InetSocketAddress)) {
            return remoteSocketAddress.toString();
        }
        String hostName = ((InetSocketAddress) remoteSocketAddress).getHostName();
        C35645f0.m144275o(hostName, "address.hostName");
        return hostName;
    }

    @NotNull
    public static final Charset readBomAsCharset(@NotNull BufferedSource bufferedSource, @NotNull Charset charset) throws IOException {
        C35645f0.m144276p(bufferedSource, "<this>");
        C35645f0.m144276p(charset, "default");
        int iMo157159k0 = bufferedSource.mo157159k0(UNICODE_BOMS);
        if (iMo157159k0 == -1) {
            return charset;
        }
        if (iMo157159k0 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            C35645f0.m144275o(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iMo157159k0 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            C35645f0.m144275o(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iMo157159k0 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            C35645f0.m144275o(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iMo157159k0 == 3) {
            return C36665e.f136434a.m149803b();
        }
        if (iMo157159k0 == 4) {
            return C36665e.f136434a.m149804c();
        }
        throw new AssertionError();
    }

    @Nullable
    public static final <T> T readFieldOrNull(@NotNull Object instance, @NotNull Class<T> fieldType, @NotNull String fieldName) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        T tCast;
        Object fieldOrNull;
        C35645f0.m144276p(instance, "instance");
        C35645f0.m144276p(fieldType, "fieldType");
        C35645f0.m144276p(fieldName, "fieldName");
        Class<?> superclass = instance.getClass();
        while (true) {
            tCast = null;
            if (C35645f0.m144267g(superclass, Object.class)) {
                if (C35645f0.m144267g(fieldName, "delegate") || (fieldOrNull = readFieldOrNull(instance, Object.class, "delegate")) == null) {
                    return null;
                }
                return (T) readFieldOrNull(fieldOrNull, fieldType, fieldName);
            }
            try {
                Field declaredField = superclass.getDeclaredField(fieldName);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(instance);
                if (!fieldType.isInstance(obj)) {
                    break;
                }
                tCast = fieldType.cast(obj);
                break;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                C35645f0.m144275o(superclass, "c.superclass");
            }
        }
        return tCast;
    }

    public static final int readMedium(@NotNull BufferedSource bufferedSource) throws IOException {
        C35645f0.m144276p(bufferedSource, "<this>");
        return and(bufferedSource.readByte(), 255) | (and(bufferedSource.readByte(), 255) << 16) | (and(bufferedSource.readByte(), 255) << 8);
    }

    @NotNull
    public static final ThreadFactory threadFactory(@NotNull final String name, final boolean z11) {
        C35645f0.m144276p(name, "name");
        return new ThreadFactory() { // from class: l80.b
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Util.threadFactory$lambda$1(name, z11, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread threadFactory$lambda$1(String name, boolean z11, Runnable runnable) {
        C35645f0.m144276p(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(z11);
        return thread;
    }

    public static final void threadName(@NotNull String name, @NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(block, "block");
        Thread threadCurrentThread = Thread.currentThread();
        String name2 = threadCurrentThread.getName();
        threadCurrentThread.setName(name);
        try {
            block.invoke();
        } finally {
            C35639c0.m144233d(1);
            threadCurrentThread.setName(name2);
            C35639c0.m144232c(1);
        }
    }

    @NotNull
    public static final List<Header> toHeaderList(@NotNull Headers headers) {
        C35645f0.m144276p(headers, "<this>");
        C41568l c41568lM168316W1 = C41577u.m168316W1(0, headers.size());
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(c41568lM168316W1, 10));
        Iterator<Integer> it = c41568lM168316W1.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC35366c1) it).nextInt();
            arrayList.add(new Header(headers.name(iNextInt), headers.value(iNextInt)));
        }
        return arrayList;
    }

    @NotNull
    public static final Headers toHeaders(@NotNull List<Header> list) {
        C35645f0.m144276p(list, "<this>");
        Headers.Builder builder = new Headers.Builder();
        for (Header header : list) {
            builder.addLenient$okhttp(header.component1().utf8(), header.component2().utf8());
        }
        return builder.build();
    }

    @NotNull
    public static final String toHexString(int i11) {
        String hexString = Integer.toHexString(i11);
        C35645f0.m144275o(hexString, "toHexString(this)");
        return hexString;
    }

    @NotNull
    public static final String toHostHeader(@NotNull HttpUrl httpUrl, boolean z11) {
        String strHost;
        C35645f0.m144276p(httpUrl, "<this>");
        if (C36680l0.m150209n3(httpUrl.host(), Constants.COLON_SEPARATOR, false, 2, null)) {
            strHost = '[' + httpUrl.host() + ']';
        } else {
            strHost = httpUrl.host();
        }
        if (!z11 && httpUrl.port() == HttpUrl.Companion.defaultPort(httpUrl.scheme())) {
            return strHost;
        }
        return strHost + ':' + httpUrl.port();
    }

    public static /* synthetic */ String toHostHeader$default(HttpUrl httpUrl, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return toHostHeader(httpUrl, z11);
    }

    @NotNull
    public static final <T> List<T> toImmutableList(@NotNull List<? extends T> list) {
        C35645f0.m144276p(list, "<this>");
        List<T> listUnmodifiableList = Collections.unmodifiableList(C35411r0.m143303d6(list));
        C35645f0.m144275o(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    @NotNull
    public static final <K, V> Map<K, V> toImmutableMap(@NotNull Map<K, ? extends V> map) {
        C35645f0.m144276p(map, "<this>");
        if (map.isEmpty()) {
            return C35391k1.m142667z();
        }
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        C35645f0.m144275o(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return mapUnmodifiableMap;
    }

    public static final long toLongOrDefault(@NotNull String str, long j11) {
        C35645f0.m144276p(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j11;
        }
    }

    public static final int toNonNegativeInt(@Nullable String str, int i11) throws NumberFormatException {
        if (str == null) {
            return i11;
        }
        try {
            long j11 = Long.parseLong(str);
            if (j11 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j11 < 0) {
                return 0;
            }
            return (int) j11;
        } catch (NumberFormatException unused) {
            return i11;
        }
    }

    @NotNull
    public static final String trimSubstring(@NotNull String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        int iIndexOfFirstNonAsciiWhitespace = indexOfFirstNonAsciiWhitespace(str, i11, i12);
        String strSubstring = str.substring(iIndexOfFirstNonAsciiWhitespace, indexOfLastNonAsciiWhitespace(str, iIndexOfFirstNonAsciiWhitespace, i12));
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return trimSubstring(str, i11, i12);
    }

    public static final void wait(@NotNull Object obj) throws InterruptedException {
        C35645f0.m144276p(obj, "<this>");
        obj.wait();
    }

    @NotNull
    public static final Throwable withSuppressed(@NotNull Exception exc, @NotNull List<? extends Exception> suppressed) {
        C35645f0.m144276p(exc, "<this>");
        C35645f0.m144276p(suppressed, "suppressed");
        Iterator<? extends Exception> it = suppressed.iterator();
        while (it.hasNext()) {
            C36585s.m149258a(exc, it.next());
        }
        return exc;
    }

    public static final void writeMedium(@NotNull InterfaceC38226m interfaceC38226m, int i11) throws IOException {
        C35645f0.m144276p(interfaceC38226m, "<this>");
        interfaceC38226m.writeByte((i11 >>> 16) & 255);
        interfaceC38226m.writeByte((i11 >>> 8) & 255);
        interfaceC38226m.writeByte(i11 & 255);
    }

    public static final long and(int i11, long j11) {
        return j11 & i11;
    }

    public static final void closeQuietly(@NotNull Socket socket) throws IOException {
        C35645f0.m144276p(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e11) {
            throw e11;
        } catch (RuntimeException e12) {
            if (!C35645f0.m144267g(e12.getMessage(), "bio == null")) {
                throw e12;
            }
        } catch (Exception unused) {
        }
    }

    public static final void closeQuietly(@NotNull ServerSocket serverSocket) throws IOException {
        C35645f0.m144276p(serverSocket, "<this>");
        try {
            serverSocket.close();
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    public static final int skipAll(@NotNull C38223l c38223l, byte b11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        int i11 = 0;
        while (!c38223l.mo157153d0() && c38223l.m157685s0(0L) == b11) {
            i11++;
            c38223l.readByte();
        }
        return i11;
    }
}
