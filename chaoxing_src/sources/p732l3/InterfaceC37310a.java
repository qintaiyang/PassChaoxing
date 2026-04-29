package p732l3;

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
public interface InterfaceC37310a {

    /* renamed from: a */
    public static final int f137804a = 0;

    /* renamed from: b */
    public static final int f137805b = 1;

    /* renamed from: c */
    public static final int f137806c = 2;

    /* renamed from: d */
    public static final int f137807d = 3;

    /* renamed from: e */
    public static final int f137808e = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l3.a$a */
    public interface a {
        @NonNull
        /* renamed from: a */
        byte[] mo153525a(int i11);

        @NonNull
        /* renamed from: b */
        Bitmap mo153526b(int i11, int i12, @NonNull Bitmap.Config config);

        /* renamed from: c */
        void mo153527c(@NonNull Bitmap bitmap);

        @NonNull
        /* renamed from: d */
        int[] mo153528d(int i11);

        /* renamed from: e */
        void mo153529e(@NonNull byte[] bArr);

        /* renamed from: f */
        void mo153530f(@NonNull int[] iArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: l3.a$b */
    public @interface b {
    }

    /* renamed from: a */
    void mo153511a(@NonNull C37312c c37312c, @NonNull ByteBuffer byteBuffer, int i11);

    void advance();

    /* renamed from: b */
    void mo153512b(@NonNull Bitmap.Config config);

    /* renamed from: c */
    void mo153513c(@NonNull C37312c c37312c, @NonNull byte[] bArr);

    void clear();

    @Deprecated
    /* renamed from: d */
    int mo153514d();

    /* renamed from: e */
    void mo153515e();

    /* renamed from: f */
    int mo153516f();

    /* renamed from: g */
    int mo153517g(@Nullable InputStream inputStream, int i11);

    @NonNull
    ByteBuffer getData();

    int getHeight();

    @Nullable
    Bitmap getNextFrame();

    int getStatus();

    int getWidth();

    /* renamed from: h */
    int mo153518h();

    /* renamed from: i */
    int mo153519i();

    /* renamed from: j */
    int mo153520j(int i11);

    /* renamed from: k */
    int mo153521k();

    /* renamed from: l */
    void mo153522l(@NonNull C37312c c37312c, @NonNull ByteBuffer byteBuffer);

    /* renamed from: m */
    int mo153523m();

    /* renamed from: n */
    int mo153524n();

    int read(@Nullable byte[] bArr);
}
