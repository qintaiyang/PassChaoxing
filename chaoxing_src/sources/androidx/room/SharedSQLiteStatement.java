package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class SharedSQLiteStatement {

    @NotNull
    private final RoomDatabase database;

    @NotNull
    private final AtomicBoolean lock;

    @NotNull
    private final InterfaceC35477f0 stmt$delegate;

    private final SupportSQLiteStatement getStmt() {
        return (SupportSQLiteStatement) this.stmt$delegate.getValue();
    }

    @NotNull
    public abstract String createQuery();

    public SharedSQLiteStatement(@NotNull RoomDatabase database) {
        C35645f0.m144276p(database, "database");
        this.database = database;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = C35485h0.m143661c(new InterfaceC39199a() { // from class: androidx.room.b0
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return this.f1751a.createNewStatement();
            }
        });
    }

    private final SupportSQLiteStatement getStmt(boolean z11) {
        return z11 ? getStmt() : createNewStatement();
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public void release(@NotNull SupportSQLiteStatement statement) {
        C35645f0.m144276p(statement, "statement");
        if (statement == getStmt()) {
            this.lock.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SupportSQLiteStatement createNewStatement() {
        return this.database.compileStatement(createQuery());
    }

    @NotNull
    public SupportSQLiteStatement acquire() {
        assertNotMainThread();
        return getStmt(this.lock.compareAndSet(false, true));
    }
}
