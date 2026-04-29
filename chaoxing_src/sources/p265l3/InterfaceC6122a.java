package p265l3;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC6122a {

    /* renamed from: a */
    public static final int f18931a = 0;

    /* renamed from: b */
    public static final int f18932b = 1;

    /* renamed from: c */
    public static final int f18933c = 2;

    /* renamed from: d */
    public static final int f18934d = 3;

    /* renamed from: e */
    public static final int f18935e = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l3.a$a */
    public interface a {
        @NonNull
        /* renamed from: a */
        byte[] mo20556a(int i9);

        @NonNull
        /* renamed from: b */
        Bitmap mo20557b(int i9, int i10, @NonNull Bitmap.Config config);

        /* renamed from: c */
        void mo20558c(@NonNull Bitmap bitmap);

        @NonNull
        /* renamed from: d */
        int[] mo20559d(int i9);

        /* renamed from: e */
        void mo20560e(@NonNull byte[] bArr);

        /* renamed from: f */
        void mo20561f(@NonNull int[] iArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: l3.a$b */
    public @interface b {
    }

    /* renamed from: a */
    void mo20542a(@NonNull C6124c c6124c, @NonNull ByteBuffer byteBuffer, int i9);

    void advance();

    /* renamed from: b */
    void mo20543b(@NonNull Bitmap.Config config);

    /* renamed from: c */
    void mo20544c(@NonNull C6124c c6124c, @NonNull byte[] bArr);

    void clear();

    @Deprecated
    /* renamed from: d */
    int mo20545d();

    /* renamed from: e */
    void mo20546e();

    /* renamed from: f */
    int mo20547f();

    /* renamed from: g */
    int mo20548g(@Nullable InputStream inputStream, int i9);

    @NonNull
    ByteBuffer getData();

    int getHeight();

    @Nullable
    Bitmap getNextFrame();

    int getStatus();

    int getWidth();

    /* renamed from: h */
    int mo20549h();

    /* renamed from: i */
    int mo20550i();

    /* renamed from: j */
    int mo20551j(int i9);

    /* renamed from: k */
    int mo20552k();

    /* renamed from: l */
    void mo20553l(@NonNull C6124c c6124c, @NonNull ByteBuffer byteBuffer);

    /* renamed from: m */
    int mo20554m();

    /* renamed from: n */
    int mo20555n();

    int read(@Nullable byte[] bArr);
}
