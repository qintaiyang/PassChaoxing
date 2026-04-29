package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36680l0;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipFilesKt;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C38241t0 {

    /* renamed from: a */
    public static final Logger f141121a = Logger.getLogger("okio.Okio");

    @NotNull
    /* renamed from: b */
    public static final InterfaceC38192e1 m157817b(@NotNull File file) throws FileNotFoundException {
        C35645f0.m144276p(file, "<this>");
        return C38239s0.m157781p(new FileOutputStream(file, true));
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC38240t m157818c(@NotNull ClassLoader classLoader) {
        C35645f0.m144276p(classLoader, "<this>");
        return new ResourceFileSystem(classLoader, true, null, 4, null);
    }

    @NotNull
    /* renamed from: d */
    public static final C38228n m157819d(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull Cipher cipher) {
        C35645f0.m144276p(interfaceC38192e1, "<this>");
        C35645f0.m144276p(cipher, "cipher");
        return new C38228n(C38239s0.m157769d(interfaceC38192e1), cipher);
    }

    @NotNull
    /* renamed from: e */
    public static final C38230o m157820e(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull Cipher cipher) {
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        C35645f0.m144276p(cipher, "cipher");
        return new C38230o(C38239s0.m157770e(interfaceC38198g1), cipher);
    }

    @NotNull
    /* renamed from: f */
    public static final C38252z m157821f(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull MessageDigest digest) {
        C35645f0.m144276p(interfaceC38192e1, "<this>");
        C35645f0.m144276p(digest, "digest");
        return new C38252z(interfaceC38192e1, digest);
    }

    @NotNull
    /* renamed from: g */
    public static final C38252z m157822g(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull Mac mac) {
        C35645f0.m144276p(interfaceC38192e1, "<this>");
        C35645f0.m144276p(mac, "mac");
        return new C38252z(interfaceC38192e1, mac);
    }

    @NotNull
    /* renamed from: h */
    public static final C38179a0 m157823h(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull MessageDigest digest) {
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        C35645f0.m144276p(digest, "digest");
        return new C38179a0(interfaceC38198g1, digest);
    }

    @NotNull
    /* renamed from: i */
    public static final C38179a0 m157824i(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull Mac mac) {
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        C35645f0.m144276p(mac, "mac");
        return new C38179a0(interfaceC38198g1, mac);
    }

    /* renamed from: j */
    public static final boolean m157825j(@NotNull AssertionError assertionError) {
        C35645f0.m144276p(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? C36680l0.m150209n3(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC38240t m157826k(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 zipPath) throws IOException {
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(zipPath, "zipPath");
        return ZipFilesKt.m157361e(zipPath, abstractC38240t, null, 4, null);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: l */
    public static final InterfaceC38192e1 m157827l(@NotNull File file) throws FileNotFoundException {
        C35645f0.m144276p(file, "<this>");
        return m157832q(file, false, 1, null);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: m */
    public static final InterfaceC38192e1 m157828m(@NotNull File file, boolean z11) throws FileNotFoundException {
        C35645f0.m144276p(file, "<this>");
        return C38239s0.m157781p(new FileOutputStream(file, z11));
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC38192e1 m157829n(@NotNull OutputStream outputStream) {
        C35645f0.m144276p(outputStream, "<this>");
        return new C38247w0(outputStream, new C38204i1());
    }

    @NotNull
    /* renamed from: o */
    public static final InterfaceC38192e1 m157830o(@NotNull Socket socket) throws IOException {
        C35645f0.m144276p(socket, "<this>");
        C38195f1 c38195f1 = new C38195f1(socket);
        OutputStream outputStream = socket.getOutputStream();
        C35645f0.m144275o(outputStream, "getOutputStream(...)");
        return c38195f1.sink(new C38247w0(outputStream, c38195f1));
    }

    @NotNull
    /* renamed from: p */
    public static final InterfaceC38192e1 m157831p(@NotNull Path path, @NotNull OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(outputStreamNewOutputStream, "newOutputStream(...)");
        return C38239s0.m157781p(outputStreamNewOutputStream);
    }

    /* renamed from: q */
    public static /* synthetic */ InterfaceC38192e1 m157832q(File file, boolean z11, int i11, Object obj) throws FileNotFoundException {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return C38239s0.m157780o(file, z11);
    }

    @NotNull
    /* renamed from: r */
    public static final InterfaceC38198g1 m157833r(@NotNull File file) throws FileNotFoundException {
        C35645f0.m144276p(file, "<this>");
        return new C38185c0(new FileInputStream(file), C38204i1.NONE);
    }

    @NotNull
    /* renamed from: s */
    public static final InterfaceC38198g1 m157834s(@NotNull InputStream inputStream) {
        C35645f0.m144276p(inputStream, "<this>");
        return new C38185c0(inputStream, new C38204i1());
    }

    @NotNull
    /* renamed from: t */
    public static final InterfaceC38198g1 m157835t(@NotNull Socket socket) throws IOException {
        C35645f0.m144276p(socket, "<this>");
        C38195f1 c38195f1 = new C38195f1(socket);
        InputStream inputStream = socket.getInputStream();
        C35645f0.m144275o(inputStream, "getInputStream(...)");
        return c38195f1.source(new C38185c0(inputStream, c38195f1));
    }

    @NotNull
    /* renamed from: u */
    public static final InterfaceC38198g1 m157836u(@NotNull Path path, @NotNull OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(inputStreamNewInputStream, "newInputStream(...)");
        return C38239s0.m157786u(inputStreamNewInputStream);
    }
}
