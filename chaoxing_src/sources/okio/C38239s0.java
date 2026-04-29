package okio;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import q50.InterfaceC39210l;

/* renamed from: okio.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38239s0 {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC38192e1 m157766a(@NotNull File file) throws FileNotFoundException {
        return C38241t0.m157817b(file);
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC38240t m157767b(@NotNull ClassLoader classLoader) {
        return C38241t0.m157818c(classLoader);
    }

    @InterfaceC38925j(name = "blackhole")
    @NotNull
    /* renamed from: c */
    public static final InterfaceC38192e1 m157768c() {
        return C38243u0.m157837a();
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC38226m m157769d(@NotNull InterfaceC38192e1 interfaceC38192e1) {
        return C38243u0.m157838b(interfaceC38192e1);
    }

    @NotNull
    /* renamed from: e */
    public static final BufferedSource m157770e(@NotNull InterfaceC38198g1 interfaceC38198g1) {
        return C38243u0.m157839c(interfaceC38198g1);
    }

    @NotNull
    /* renamed from: f */
    public static final C38228n m157771f(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull Cipher cipher) {
        return C38241t0.m157819d(interfaceC38192e1, cipher);
    }

    @NotNull
    /* renamed from: g */
    public static final C38230o m157772g(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull Cipher cipher) {
        return C38241t0.m157820e(interfaceC38198g1, cipher);
    }

    @NotNull
    /* renamed from: h */
    public static final C38252z m157773h(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull MessageDigest messageDigest) {
        return C38241t0.m157821f(interfaceC38192e1, messageDigest);
    }

    @NotNull
    /* renamed from: i */
    public static final C38252z m157774i(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull Mac mac) {
        return C38241t0.m157822g(interfaceC38192e1, mac);
    }

    @NotNull
    /* renamed from: j */
    public static final C38179a0 m157775j(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull MessageDigest messageDigest) {
        return C38241t0.m157823h(interfaceC38198g1, messageDigest);
    }

    @NotNull
    /* renamed from: k */
    public static final C38179a0 m157776k(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull Mac mac) {
        return C38241t0.m157824i(interfaceC38198g1, mac);
    }

    /* renamed from: l */
    public static final boolean m157777l(@NotNull AssertionError assertionError) {
        return C38241t0.m157825j(assertionError);
    }

    @NotNull
    /* renamed from: m */
    public static final AbstractC38240t m157778m(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 c38249x0) throws IOException {
        return C38241t0.m157826k(abstractC38240t, c38249x0);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: n */
    public static final InterfaceC38192e1 m157779n(@NotNull File file) throws FileNotFoundException {
        return C38241t0.m157827l(file);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: o */
    public static final InterfaceC38192e1 m157780o(@NotNull File file, boolean z11) throws FileNotFoundException {
        return C38241t0.m157828m(file, z11);
    }

    @NotNull
    /* renamed from: p */
    public static final InterfaceC38192e1 m157781p(@NotNull OutputStream outputStream) {
        return C38241t0.m157829n(outputStream);
    }

    @NotNull
    /* renamed from: q */
    public static final InterfaceC38192e1 m157782q(@NotNull Socket socket) throws IOException {
        return C38241t0.m157830o(socket);
    }

    @NotNull
    /* renamed from: r */
    public static final InterfaceC38192e1 m157783r(@NotNull Path path, @NotNull OpenOption... openOptionArr) throws IOException {
        return C38241t0.m157831p(path, openOptionArr);
    }

    @NotNull
    /* renamed from: t */
    public static final InterfaceC38198g1 m157785t(@NotNull File file) throws FileNotFoundException {
        return C38241t0.m157833r(file);
    }

    @NotNull
    /* renamed from: u */
    public static final InterfaceC38198g1 m157786u(@NotNull InputStream inputStream) {
        return C38241t0.m157834s(inputStream);
    }

    @NotNull
    /* renamed from: v */
    public static final InterfaceC38198g1 m157787v(@NotNull Socket socket) throws IOException {
        return C38241t0.m157835t(socket);
    }

    @NotNull
    /* renamed from: w */
    public static final InterfaceC38198g1 m157788w(@NotNull Path path, @NotNull OpenOption... openOptionArr) throws IOException {
        return C38241t0.m157836u(path, openOptionArr);
    }

    /* renamed from: x */
    public static final <T extends Closeable, R> R m157789x(T t11, @NotNull InterfaceC39210l<? super T, ? extends R> interfaceC39210l) {
        return (R) C38243u0.m157840d(t11, interfaceC39210l);
    }
}
