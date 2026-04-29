package androidx.room.support;

import androidx.sqlite.p020db.SupportSQLiteDatabase;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public /* synthetic */ class C2020x2da6dfee extends FunctionReferenceImpl implements InterfaceC39210l<SupportSQLiteDatabase, Boolean> {
    public static final C2020x2da6dfee INSTANCE = new C2020x2da6dfee();

    @Override // q50.InterfaceC39210l
    public final Boolean invoke(SupportSQLiteDatabase p02) {
        C35645f0.m144276p(p02, "p0");
        return Boolean.valueOf(p02.yieldIfContendedSafely());
    }

    public C2020x2da6dfee() {
        super(1, SupportSQLiteDatabase.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
    }
}
