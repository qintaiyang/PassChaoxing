package androidx.room;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.room.RoomDatabase;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Room {

    @NotNull
    public static final Room INSTANCE = new Room();

    @NotNull
    public static final String LOG_TAG = "ROOM";

    @NotNull
    public static final String MASTER_TABLE_NAME = "room_master_table";

    @InterfaceC38930o
    @NotNull
    public static final <T extends RoomDatabase> RoomDatabase.Builder<T> databaseBuilder(@NotNull Context context, @NotNull Class<T> klass, @Nullable String str) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(klass, "klass");
        if (str == null || C36680l0.m150122O3(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (C35645f0.m144267g(str, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new RoomDatabase.Builder<>(context, klass, str);
    }

    public static /* synthetic */ RoomDatabase.Builder databaseBuilder$default(Room room, Context context, String name, InterfaceC39199a factory, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            C35645f0.m144283w();
            factory = C19403.INSTANCE;
        }
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(factory, "factory");
        if (C36680l0.m150122O3(name)) {
            throw new IllegalArgumentException("Cannot build a database with empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
        }
        if (C35645f0.m144267g(name, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
        }
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return new RoomDatabase.Builder(C35661n0.m144339d(RoomDatabase.class), name, factory, context);
    }

    @InterfaceC38930o
    @NotNull
    public static final <T extends RoomDatabase> RoomDatabase.Builder<T> inMemoryDatabaseBuilder(@NotNull Context context, @NotNull Class<T> klass) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(klass, "klass");
        return new RoomDatabase.Builder<>(context, klass, null);
    }

    public static /* synthetic */ RoomDatabase.Builder inMemoryDatabaseBuilder$default(Room room, Context context, InterfaceC39199a factory, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            C35645f0.m144283w();
            factory = C19411.INSTANCE;
        }
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(factory, "factory");
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return new RoomDatabase.Builder(C35661n0.m144339d(RoomDatabase.class), null, factory, context);
    }

    public final /* synthetic */ <T extends RoomDatabase> RoomDatabase.Builder<T> inMemoryDatabaseBuilder(Context context, InterfaceC39199a<? extends T> factory) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(factory, "factory");
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return new RoomDatabase.Builder<>(C35661n0.m144339d(RoomDatabase.class), null, factory, context);
    }

    private Room() {
    }

    public final /* synthetic */ <T extends RoomDatabase> RoomDatabase.Builder<T> databaseBuilder(Context context, String name, InterfaceC39199a<? extends T> factory) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(factory, "factory");
        if (!C36680l0.m150122O3(name)) {
            if (!C35645f0.m144267g(name, ":memory:")) {
                C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
                return new RoomDatabase.Builder<>(C35661n0.m144339d(RoomDatabase.class), name, factory, context);
            }
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
        }
        throw new IllegalArgumentException("Cannot build a database with empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
    }
}
