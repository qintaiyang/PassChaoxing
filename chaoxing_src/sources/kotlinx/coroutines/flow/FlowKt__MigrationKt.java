package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;
import q50.InterfaceC39217s;
import q50.InterfaceC39218t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMigration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Migration.kt\nkotlinx/coroutines/flow/FlowKt__MigrationKt\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,496:1\n193#2:497\n*S KotlinDebug\n*F\n+ 1 Migration.kt\nkotlinx/coroutines/flow/FlowKt__MigrationKt\n*L\n435#1:497\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__MigrationKt {
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @InterfaceC36765z0(expression = "this.flatMapLatest(transform)", imports = {}))
    @NotNull
    /* renamed from: K */
    public static final <T, R> InterfaceC36951e<R> m151899K(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super InterfaceC36951e<? extends R>>, ? extends Object> interfaceC39214p) {
        return C36953g.m152164d2(interfaceC36951e, new FlowKt__MigrationKt$switchMap$$inlined$flatMapLatest$1(interfaceC39214p, null));
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @InterfaceC36765z0(expression = "onEach { delay(timeMillis) }", imports = {}))
    @NotNull
    /* renamed from: j */
    public static final <T> InterfaceC36951e<T> m151909j(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, long j11) {
        return C36953g.m152171f1(interfaceC36951e, new FlowKt__MigrationKt$delayEach$1(j11, null));
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @InterfaceC36765z0(expression = "onStart { delay(timeMillis) }", imports = {}))
    @NotNull
    /* renamed from: k */
    public static final <T> InterfaceC36951e<T> m151910k(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, long j11) {
        return C36953g.m152195m1(interfaceC36951e, new FlowKt__MigrationKt$delayFlow$1(j11, null));
    }

    @NotNull
    /* renamed from: p */
    public static final Void m151915p() {
        throw new UnsupportedOperationException("Not implemented, should not be called");
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @InterfaceC36765z0(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    @NotNull
    /* renamed from: u */
    public static final <T> InterfaceC36951e<T> m151920u(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, T t11, @NotNull InterfaceC39210l<? super Throwable, Boolean> interfaceC39210l) {
        return C36953g.m152217u(interfaceC36951e, new FlowKt__MigrationKt$onErrorReturn$2(interfaceC39210l, t11, null));
    }

    /* renamed from: v */
    public static /* synthetic */ InterfaceC36951e m151921v(InterfaceC36951e interfaceC36951e, Object obj, InterfaceC39210l interfaceC39210l, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            interfaceC39210l = new InterfaceC39210l<Throwable, Boolean>() { // from class: kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull Throwable th2) {
                    return Boolean.TRUE;
                }
            };
        }
        return C36953g.m152189k1(interfaceC36951e, obj, interfaceC39210l);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC36765z0(expression = "this.shareIn(scope, bufferSize)", imports = {}))
    @NotNull
    /* renamed from: A */
    public static final <T> InterfaceC36951e<T> m151889A(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, int i11) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @InterfaceC36765z0(expression = "scan(initial, operation)", imports = {}))
    @NotNull
    /* renamed from: B */
    public static final <T, R> InterfaceC36951e<R> m151890B(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, R r11, @InterfaceC35330b @NotNull InterfaceC39215q<? super R, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library", replaceWith = @InterfaceC36765z0(expression = "runningReduce(operation)", imports = {}))
    @NotNull
    /* renamed from: C */
    public static final <T> InterfaceC36951e<T> m151891C(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39215q<? super T, ? super T, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39215q) {
        return C36953g.m152073A1(interfaceC36951e, interfaceC39215q);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @InterfaceC36765z0(expression = "drop(count)", imports = {}))
    @NotNull
    /* renamed from: D */
    public static final <T> InterfaceC36951e<T> m151892D(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, int i11) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @InterfaceC36765z0(expression = "onStart { emit(value) }", imports = {}))
    @NotNull
    /* renamed from: E */
    public static final <T> InterfaceC36951e<T> m151893E(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, T t11) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @InterfaceC36765z0(expression = "onStart { emitAll(other) }", imports = {}))
    @NotNull
    /* renamed from: F */
    public static final <T> InterfaceC36951e<T> m151894F(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC36951e<? extends T> interfaceC36951e2) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    /* renamed from: G */
    public static final <T> void m151895G(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    /* renamed from: H */
    public static final <T> void m151896H(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    /* renamed from: I */
    public static final <T> void m151897I(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, @NotNull InterfaceC39214p<? super Throwable, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p2) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use 'flowOn' instead")
    @NotNull
    /* renamed from: J */
    public static final <T> InterfaceC36951e<T> m151898J(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStared.Lazily' argument'", replaceWith = @InterfaceC36765z0(expression = "this.shareIn(scope, Int.MAX_VALUE, started = SharingStared.Lazily)", imports = {}))
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36951e<T> m151900a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC36765z0(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, T3, T4, T5, R> InterfaceC36951e<R> m151901b(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @NotNull InterfaceC36951e<? extends T4> interfaceC36951e4, @NotNull InterfaceC36951e<? extends T5> interfaceC36951e5, @NotNull InterfaceC39218t<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39218t) {
        return C36953g.m152080D(interfaceC36951e, interfaceC36951e2, interfaceC36951e3, interfaceC36951e4, interfaceC36951e5, interfaceC39218t);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC36765z0(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @NotNull
    /* renamed from: c */
    public static final <T1, T2, T3, T4, R> InterfaceC36951e<R> m151902c(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @NotNull InterfaceC36951e<? extends T4> interfaceC36951e4, @NotNull InterfaceC39217s<? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39217s) {
        return C36953g.m152083E(interfaceC36951e, interfaceC36951e2, interfaceC36951e3, interfaceC36951e4, interfaceC39217s);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC36765z0(expression = "combine(this, other, other2, transform)", imports = {}))
    @NotNull
    /* renamed from: d */
    public static final <T1, T2, T3, R> InterfaceC36951e<R> m151903d(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @NotNull InterfaceC39216r<? super T1, ? super T2, ? super T3, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39216r) {
        return C36953g.m152086F(interfaceC36951e, interfaceC36951e2, interfaceC36951e3, interfaceC39216r);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC36765z0(expression = "this.combine(other, transform)", imports = {}))
    @NotNull
    /* renamed from: e */
    public static final <T1, T2, R> InterfaceC36951e<R> m151904e(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return C36953g.m152089G(interfaceC36951e, interfaceC36951e2, interfaceC39215q);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @InterfaceC36765z0(expression = "let(transformer)", imports = {}))
    @NotNull
    /* renamed from: f */
    public static final <T, R> InterfaceC36951e<R> m151905f(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39210l<? super InterfaceC36951e<? extends T>, ? extends InterfaceC36951e<? extends R>> interfaceC39210l) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @InterfaceC36765z0(expression = "flatMapConcat(mapper)", imports = {}))
    @NotNull
    /* renamed from: g */
    public static final <T, R> InterfaceC36951e<R> m151906g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39210l<? super T, ? extends InterfaceC36951e<? extends R>> interfaceC39210l) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @InterfaceC36765z0(expression = "onCompletion { emit(value) }", imports = {}))
    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC36951e<T> m151907h(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, T t11) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { if (it == null) emitAll(other) }'", replaceWith = @InterfaceC36765z0(expression = "onCompletion { if (it == null) emitAll(other) }", imports = {}))
    @NotNull
    /* renamed from: i */
    public static final <T> InterfaceC36951e<T> m151908i(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC36951e<? extends T> interfaceC36951e2) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue is 'flatMapConcat'", replaceWith = @InterfaceC36765z0(expression = "flatMapConcat(mapper)", imports = {}))
    @NotNull
    /* renamed from: l */
    public static final <T, R> InterfaceC36951e<R> m151911l(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super InterfaceC36951e<? extends R>>, ? extends Object> interfaceC39214p) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @InterfaceC36765z0(expression = "flattenConcat()", imports = {}))
    @NotNull
    /* renamed from: m */
    public static final <T> InterfaceC36951e<T> m151912m(@NotNull InterfaceC36951e<? extends InterfaceC36951e<? extends T>> interfaceC36951e) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @InterfaceC36765z0(expression = "collect(action)", imports = {}))
    /* renamed from: n */
    public static final <T> void m151913n(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @InterfaceC36765z0(expression = "flattenConcat()", imports = {}))
    @NotNull
    /* renamed from: o */
    public static final <T> InterfaceC36951e<T> m151914o(@NotNull InterfaceC36951e<? extends InterfaceC36951e<? extends T>> interfaceC36951e) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @NotNull
    /* renamed from: q */
    public static final <T> InterfaceC36951e<T> m151916q(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @InterfaceC36765z0(expression = "catch { emitAll(fallback) }", imports = {}))
    @NotNull
    /* renamed from: r */
    public static final <T> InterfaceC36951e<T> m151917r(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC36951e<? extends T> interfaceC36951e2) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @InterfaceC36765z0(expression = "catch { emitAll(fallback) }", imports = {}))
    @NotNull
    /* renamed from: s */
    public static final <T> InterfaceC36951e<T> m151918s(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC36951e<? extends T> interfaceC36951e2) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @InterfaceC36765z0(expression = "catch { emit(fallback) }", imports = {}))
    @NotNull
    /* renamed from: t */
    public static final <T> InterfaceC36951e<T> m151919t(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, T t11) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC36765z0(expression = "this.shareIn(scope, 0)", imports = {}))
    @NotNull
    /* renamed from: w */
    public static final <T> InterfaceC36951e<T> m151922w(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC36765z0(expression = "this.buffer(bufferSize).shareIn(scope, 0)", imports = {}))
    @NotNull
    /* renamed from: x */
    public static final <T> InterfaceC36951e<T> m151923x(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, int i11) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @NotNull
    /* renamed from: y */
    public static final <T> InterfaceC36951e<T> m151924y(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC36765z0(expression = "this.shareIn(scope, Int.MAX_VALUE)", imports = {}))
    @NotNull
    /* renamed from: z */
    public static final <T> InterfaceC36951e<T> m151925z(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }
}
