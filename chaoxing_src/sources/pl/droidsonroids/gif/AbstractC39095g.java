package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import o80.InterfaceC38114a;
import okhttp3.internal.p819ws.WebSocketProtocol;
import pl.droidsonroids.gif.AbstractC39095g;
import pl.droidsonroids.gif.AbstractC39100l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39095g<T extends AbstractC39095g<T>> {

    /* renamed from: a */
    public AbstractC39100l f142181a;

    /* renamed from: b */
    public C39093e f142182b;

    /* renamed from: c */
    public ScheduledThreadPoolExecutor f142183c;

    /* renamed from: d */
    public boolean f142184d = true;

    /* renamed from: e */
    public final C39096h f142185e = new C39096h();

    /* renamed from: t */
    public abstract T mo159174t();

    /* renamed from: a */
    public C39093e m159176a() throws IOException {
        AbstractC39100l abstractC39100l = this.f142181a;
        if (abstractC39100l != null) {
            return abstractC39100l.m159224a(this.f142182b, this.f142183c, this.f142184d, this.f142185e);
        }
        throw new NullPointerException("Source is not set");
    }

    /* renamed from: b */
    public T m159177b(ContentResolver contentResolver, Uri uri) {
        this.f142181a = new AbstractC39100l.j(contentResolver, uri);
        return (T) mo159174t();
    }

    /* renamed from: c */
    public T m159178c(AssetFileDescriptor assetFileDescriptor) {
        this.f142181a = new AbstractC39100l.b(assetFileDescriptor);
        return (T) mo159174t();
    }

    /* renamed from: d */
    public T m159179d(AssetManager assetManager, String str) {
        this.f142181a = new AbstractC39100l.c(assetManager, str);
        return (T) mo159174t();
    }

    /* renamed from: e */
    public T m159180e(Resources resources, int i11) {
        this.f142181a = new AbstractC39100l.i(resources, i11);
        return (T) mo159174t();
    }

    /* renamed from: f */
    public T m159181f(File file) {
        this.f142181a = new AbstractC39100l.g(file);
        return (T) mo159174t();
    }

    /* renamed from: g */
    public T m159182g(FileDescriptor fileDescriptor) {
        this.f142181a = new AbstractC39100l.f(fileDescriptor);
        return (T) mo159174t();
    }

    /* renamed from: h */
    public T m159183h(InputStream inputStream) {
        this.f142181a = new AbstractC39100l.h(inputStream);
        return (T) mo159174t();
    }

    /* renamed from: i */
    public T m159184i(String str) {
        this.f142181a = new AbstractC39100l.g(str);
        return (T) mo159174t();
    }

    /* renamed from: j */
    public T m159185j(ByteBuffer byteBuffer) {
        this.f142181a = new AbstractC39100l.e(byteBuffer);
        return (T) mo159174t();
    }

    /* renamed from: k */
    public T m159186k(byte[] bArr) {
        this.f142181a = new AbstractC39100l.d(bArr);
        return (T) mo159174t();
    }

    /* renamed from: l */
    public ScheduledThreadPoolExecutor m159187l() {
        return this.f142183c;
    }

    /* renamed from: m */
    public AbstractC39100l m159188m() {
        return this.f142181a;
    }

    /* renamed from: n */
    public C39093e m159189n() {
        return this.f142182b;
    }

    /* renamed from: o */
    public C39096h m159190o() {
        return this.f142185e;
    }

    /* renamed from: p */
    public boolean m159191p() {
        return this.f142184d;
    }

    @InterfaceC38114a
    /* renamed from: q */
    public T m159192q(@Nullable C39096h c39096h) {
        this.f142185e.m159200b(c39096h);
        return (T) mo159174t();
    }

    /* renamed from: r */
    public T m159193r(boolean z11) {
        this.f142184d = z11;
        return (T) mo159174t();
    }

    /* renamed from: s */
    public T m159194s(@IntRange(from = 1, m970to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i11) {
        this.f142185e.m159202d(i11);
        return (T) mo159174t();
    }

    /* renamed from: v */
    public T m159196v(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f142183c = scheduledThreadPoolExecutor;
        return (T) mo159174t();
    }

    /* renamed from: w */
    public T m159197w(int i11) {
        this.f142183c = new ScheduledThreadPoolExecutor(i11);
        return (T) mo159174t();
    }

    /* renamed from: x */
    public T m159198x(C39093e c39093e) {
        this.f142182b = c39093e;
        return (T) mo159174t();
    }

    /* renamed from: u */
    public T m159195u(boolean z11) {
        return (T) m159193r(z11);
    }
}
