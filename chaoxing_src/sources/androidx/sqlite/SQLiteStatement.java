package androidx.sqlite;

import androidx.annotation.IntRange;
import java.util.List;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSQLiteStatement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SQLiteStatement.kt\nandroidx/sqlite/SQLiteStatement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface SQLiteStatement extends AutoCloseable {
    /* renamed from: bindBlob */
    void mo170252bindBlob(@IntRange(from = 1) int i11, @NotNull byte[] bArr);

    void bindBoolean(@IntRange(from = 1) int i11, boolean z11);

    /* renamed from: bindDouble */
    void mo170253bindDouble(@IntRange(from = 1) int i11, double d11);

    void bindFloat(@IntRange(from = 1) int i11, float f11);

    void bindInt(@IntRange(from = 1) int i11, int i12);

    /* renamed from: bindLong */
    void mo170254bindLong(@IntRange(from = 1) int i11, long j11);

    /* renamed from: bindNull */
    void mo170255bindNull(@IntRange(from = 1) int i11);

    /* renamed from: bindText */
    void mo170256bindText(@IntRange(from = 1) int i11, @NotNull String str);

    /* renamed from: clearBindings */
    void mo170257clearBindings();

    @Override // java.lang.AutoCloseable
    void close();

    @NotNull
    byte[] getBlob(@IntRange(from = 0) int i11);

    boolean getBoolean(@IntRange(from = 0) int i11);

    int getColumnCount();

    @NotNull
    String getColumnName(@IntRange(from = 0) int i11);

    @NotNull
    List<String> getColumnNames();

    int getColumnType(@IntRange(from = 0) int i11);

    double getDouble(@IntRange(from = 0) int i11);

    float getFloat(@IntRange(from = 0) int i11);

    int getInt(@IntRange(from = 0) int i11);

    long getLong(@IntRange(from = 0) int i11);

    @NotNull
    String getText(@IntRange(from = 0) int i11);

    boolean isNull(@IntRange(from = 0) int i11);

    void reset();

    boolean step();
}
