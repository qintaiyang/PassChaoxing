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
import o80.InterfaceC6343a;
import pl.droidsonroids.gif.AbstractC6645g;
import pl.droidsonroids.gif.AbstractC6650l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC6645g<T extends AbstractC6645g<T>> {

    /* renamed from: a */
    public AbstractC6650l f20053a;

    /* renamed from: b */
    public C6643e f20054b;

    /* renamed from: c */
    public ScheduledThreadPoolExecutor f20055c;

    /* renamed from: d */
    public boolean f20056d = true;

    /* renamed from: e */
    public final C6646h f20057e = new C6646h();

    /* renamed from: t */
    public abstract T mo21910t();

    /* renamed from: a */
    public C6643e m21912a() throws IOException {
        AbstractC6650l abstractC6650l = this.f20053a;
        if (abstractC6650l != null) {
            return abstractC6650l.m21960a(this.f20054b, this.f20055c, this.f20056d, this.f20057e);
        }
        throw new NullPointerException("Source is not set");
    }

    /* renamed from: b */
    public T m21913b(ContentResolver contentResolver, Uri uri) {
        this.f20053a = new AbstractC6650l.j(contentResolver, uri);
        return (T) mo21910t();
    }

    /* renamed from: c */
    public T m21914c(AssetFileDescriptor assetFileDescriptor) {
        this.f20053a = new AbstractC6650l.b(assetFileDescriptor);
        return (T) mo21910t();
    }

    /* renamed from: d */
    public T m21915d(AssetManager assetManager, String str) {
        this.f20053a = new AbstractC6650l.c(assetManager, str);
        return (T) mo21910t();
    }

    /* renamed from: e */
    public T m21916e(Resources resources, int i9) {
        this.f20053a = new AbstractC6650l.i(resources, i9);
        return (T) mo21910t();
    }

    /* renamed from: f */
    public T m21917f(File file) {
        this.f20053a = new AbstractC6650l.g(file);
        return (T) mo21910t();
    }

    /* renamed from: g */
    public T m21918g(FileDescriptor fileDescriptor) {
        this.f20053a = new AbstractC6650l.f(fileDescriptor);
        return (T) mo21910t();
    }

    /* renamed from: h */
    public T m21919h(InputStream inputStream) {
        this.f20053a = new AbstractC6650l.h(inputStream);
        return (T) mo21910t();
    }

    /* renamed from: i */
    public T m21920i(String str) {
        this.f20053a = new AbstractC6650l.g(str);
        return (T) mo21910t();
    }

    /* renamed from: j */
    public T m21921j(ByteBuffer byteBuffer) {
        this.f20053a = new AbstractC6650l.e(byteBuffer);
        return (T) mo21910t();
    }

    /* renamed from: k */
    public T m21922k(byte[] bArr) {
        this.f20053a = new AbstractC6650l.d(bArr);
        return (T) mo21910t();
    }

    /* renamed from: l */
    public ScheduledThreadPoolExecutor m21923l() {
        return this.f20055c;
    }

    /* renamed from: m */
    public AbstractC6650l m21924m() {
        return this.f20053a;
    }

    /* renamed from: n */
    public C6643e m21925n() {
        return this.f20054b;
    }

    /* renamed from: o */
    public C6646h m21926o() {
        return this.f20057e;
    }

    /* renamed from: p */
    public boolean m21927p() {
        return this.f20056d;
    }

    @InterfaceC6343a
    /* renamed from: q */
    public T m21928q(@Nullable C6646h c6646h) {
        this.f20057e.m21936b(c6646h);
        return (T) mo21910t();
    }

    /* renamed from: r */
    public T m21929r(boolean z9) {
        this.f20056d = z9;
        return (T) mo21910t();
    }

    /* renamed from: s */
    public T m21930s(@IntRange(from = 1, m34to = 65535) int i9) {
        this.f20057e.m21938d(i9);
        return (T) mo21910t();
    }

    /* renamed from: v */
    public T m21932v(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f20055c = scheduledThreadPoolExecutor;
        return (T) mo21910t();
    }

    /* renamed from: w */
    public T m21933w(int i9) {
        this.f20055c = new ScheduledThreadPoolExecutor(i9);
        return (T) mo21910t();
    }

    /* renamed from: x */
    public T m21934x(C6643e c6643e) {
        this.f20054b = c6643e;
        return (T) mo21910t();
    }

    /* renamed from: u */
    public T m21931u(boolean z9) {
        return (T) m21929r(z9);
    }
}
