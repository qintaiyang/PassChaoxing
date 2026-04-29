package androidx.room;

import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import h50.InterfaceC33546d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35725d;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRoomDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.kt\nandroidx/room/RoomDatabaseKt__RoomDatabaseKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,596:1\n1#2:597\n216#3,2:598\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.kt\nandroidx/room/RoomDatabaseKt__RoomDatabaseKt\n*L\n565#1:598,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final /* synthetic */ class RoomDatabaseKt__RoomDatabaseKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt$useReaderConnection$2", m135786f = "RoomDatabase.kt", m135787i = {}, m135788l = {468}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.RoomDatabaseKt__RoomDatabaseKt$useReaderConnection$2 */
    public static final class C19432<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $this_useReaderConnection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C19432(RoomDatabase roomDatabase, InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C19432> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$this_useReaderConnection = roomDatabase;
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19432(this.$this_useReaderConnection, this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C19432) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            RoomDatabase roomDatabase = this.$this_useReaderConnection;
            InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> interfaceC39214p = this.$block;
            this.label = 1;
            Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(true, interfaceC39214p, this);
            if (objUseConnection$room_runtime_release == objM143544l) {
                return objM143544l;
            }
            return objUseConnection$room_runtime_release;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt", m135786f = "RoomDatabase.kt", m135787i = {0}, m135788l = {496}, m135789m = "useWriterConnection", m135790n = {"$this$useWriterConnection"}, m135791s = {"L$0"})
    /* renamed from: androidx.room.RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$1 */
    public static final class C19441<R> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoomDatabaseKt.useWriterConnection(null, null, this);
        }

        public C19441(InterfaceC35446e<? super C19441> interfaceC35446e) {
            super(interfaceC35446e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2", m135786f = "RoomDatabase.kt", m135787i = {}, m135788l = {496}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2 */
    public static final class C19452<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $this_useWriterConnection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C19452(RoomDatabase roomDatabase, InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C19452> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$this_useWriterConnection = roomDatabase;
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19452(this.$this_useWriterConnection, this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C19452) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            RoomDatabase roomDatabase = this.$this_useWriterConnection;
            InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> interfaceC39214p = this.$block;
            this.label = 1;
            Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(false, interfaceC39214p, this);
            if (objUseConnection$room_runtime_release == objM143544l) {
                return objM143544l;
            }
            return objUseConnection$room_runtime_release;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object useWriterConnection(@NotNull RoomDatabase roomDatabase, @NotNull InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        C19441 c19441;
        if (interfaceC35446e instanceof C19441) {
            c19441 = (C19441) interfaceC35446e;
            int i11 = c19441.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19441.label = i11 - Integer.MIN_VALUE;
            } else {
                c19441 = new C19441(interfaceC35446e);
            }
        }
        Object objM152350h = c19441.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19441.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM152350h);
            InterfaceC35450i coroutineContext = roomDatabase.getCoroutineScope().getCoroutineContext();
            C19452 c19452 = new C19452(roomDatabase, interfaceC39214p, null);
            c19441.L$0 = roomDatabase;
            c19441.label = 1;
            objM152350h = C37017h.m152350h(coroutineContext, c19452, c19441);
            if (objM152350h == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            roomDatabase = (RoomDatabase) c19441.L$0;
            C35328a1.m140697n(objM152350h);
        }
        roomDatabase.getInvalidationTracker().refreshAsync();
        return objM152350h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a3, code lost:
    
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void validateAutoMigrations(@NotNull RoomDatabase roomDatabase, @NotNull DatabaseConfiguration configuration) {
        C35645f0.m144276p(roomDatabase, "<this>");
        C35645f0.m144276p(configuration, "configuration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<InterfaceC35725d<? extends AutoMigrationSpec>> requiredAutoMigrationSpecClasses = roomDatabase.getRequiredAutoMigrationSpecClasses();
        int size = configuration.autoMigrationSpecs.size();
        boolean[] zArr = new boolean[size];
        Iterator<InterfaceC35725d<? extends AutoMigrationSpec>> it = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            int i11 = -1;
            if (!it.hasNext()) {
                int size2 = configuration.autoMigrationSpecs.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            break;
                        } else if (i12 < 0) {
                            break;
                        } else {
                            size2 = i12;
                        }
                    }
                }
                for (Migration migration : roomDatabase.createAutoMigrations(linkedHashMap)) {
                    if (!configuration.migrationContainer.contains(migration.startVersion, migration.endVersion)) {
                        configuration.migrationContainer.addMigration(migration);
                    }
                }
                return;
            }
            InterfaceC35725d<? extends AutoMigrationSpec> next = it.next();
            int size3 = configuration.autoMigrationSpecs.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i13 = size3 - 1;
                    if (next.mo144417D(configuration.autoMigrationSpecs.get(size3))) {
                        zArr[size3] = true;
                        i11 = size3;
                        break;
                    } else if (i13 < 0) {
                        break;
                    } else {
                        size3 = i13;
                    }
                }
            }
            if (i11 < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + next.mo144428z() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(next, configuration.autoMigrationSpecs.get(i11));
        }
    }

    public static final void validateMigrationsNotRequired(@NotNull Set<Integer> migrationStartAndEndVersions, @NotNull Set<Integer> migrationsNotRequiredFrom) {
        C35645f0.m144276p(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        C35645f0.m144276p(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (migrationStartAndEndVersions.isEmpty()) {
            return;
        }
        Iterator<Integer> it = migrationStartAndEndVersions.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + iIntValue).toString());
            }
        }
    }

    public static final void validateTypeConverters(@NotNull RoomDatabase roomDatabase, @NotNull DatabaseConfiguration configuration) {
        C35645f0.m144276p(roomDatabase, "<this>");
        C35645f0.m144276p(configuration, "configuration");
        Map<InterfaceC35725d<?>, List<InterfaceC35725d<?>>> requiredTypeConverterClassesMap$room_runtime_release = roomDatabase.getRequiredTypeConverterClassesMap$room_runtime_release();
        boolean[] zArr = new boolean[configuration.typeConverters.size()];
        for (Map.Entry<InterfaceC35725d<?>, List<InterfaceC35725d<?>>> entry : requiredTypeConverterClassesMap$room_runtime_release.entrySet()) {
            InterfaceC35725d<?> key = entry.getKey();
            for (InterfaceC35725d<?> interfaceC35725d : entry.getValue()) {
                int size = configuration.typeConverters.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (interfaceC35725d.mo144417D(configuration.typeConverters.get(size))) {
                            zArr[size] = true;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                    size = -1;
                } else {
                    size = -1;
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + interfaceC35725d.mo144428z() + ") for " + key.mo144428z() + " is missing in the database configuration.").toString());
                }
                roomDatabase.addTypeConverter$room_runtime_release(interfaceC35725d, configuration.typeConverters.get(size));
            }
        }
        int size2 = configuration.typeConverters.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i12 = size2 - 1;
            if (!zArr[size2]) {
                throw new IllegalArgumentException("Unexpected type converter " + configuration.typeConverters.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i12 < 0) {
                return;
            } else {
                size2 = i12;
            }
        }
    }

    @Nullable
    public static final <R> Object useReaderConnection(@NotNull RoomDatabase roomDatabase, @NotNull InterfaceC39214p<? super Transactor, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return C37017h.m152350h(roomDatabase.getCoroutineScope().getCoroutineContext(), new C19432(roomDatabase, interfaceC39214p, null), interfaceC35446e);
    }
}
