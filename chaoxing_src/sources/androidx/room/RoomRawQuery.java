package androidx.room;

import androidx.sqlite.SQLiteStatement;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RoomRawQuery {

    @NotNull
    private final InterfaceC39210l<SQLiteStatement, C35487h2> bindingFunction;

    @NotNull
    private final String sql;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38926k
    public RoomRawQuery(@NotNull String sql) {
        this(sql, null, 2, 0 == true ? 1 : 0);
        C35645f0.m144276p(sql, "sql");
    }

    @InterfaceC38926k
    public RoomRawQuery(@NotNull String sql, @NotNull final InterfaceC39210l<? super SQLiteStatement, C35487h2> onBindStatement) {
        C35645f0.m144276p(sql, "sql");
        C35645f0.m144276p(onBindStatement, "onBindStatement");
        this.sql = sql;
        this.bindingFunction = new InterfaceC39210l() { // from class: androidx.room.p
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return RoomRawQuery.bindingFunction$lambda$1(onBindStatement, (SQLiteStatement) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C35487h2 _init_$lambda$0(SQLiteStatement it) {
        C35645f0.m144276p(it, "it");
        return C35487h2.f133515a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C35487h2 bindingFunction$lambda$1(InterfaceC39210l interfaceC39210l, SQLiteStatement it) {
        C35645f0.m144276p(it, "it");
        interfaceC39210l.invoke(new BindOnlySQLiteStatement(it));
        return C35487h2.f133515a;
    }

    @NotNull
    public final InterfaceC39210l<SQLiteStatement, C35487h2> getBindingFunction() {
        return this.bindingFunction;
    }

    @NotNull
    public final String getSql() {
        return this.sql;
    }

    public /* synthetic */ RoomRawQuery(String str, InterfaceC39210l interfaceC39210l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? new InterfaceC39210l() { // from class: androidx.room.q
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return RoomRawQuery._init_$lambda$0((SQLiteStatement) obj);
            }
        } : interfaceC39210l);
    }
}
