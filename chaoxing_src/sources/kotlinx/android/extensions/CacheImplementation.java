package kotlinx.android.extensions;

import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CacheImplementation {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ CacheImplementation[] $VALUES;

    @NotNull
    public static final C36767a Companion;

    @NotNull
    private static final CacheImplementation DEFAULT;
    public static final CacheImplementation HASH_MAP;
    public static final CacheImplementation NO_CACHE;
    public static final CacheImplementation SPARSE_ARRAY = new CacheImplementation("SPARSE_ARRAY", 0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.android.extensions.CacheImplementation$a */
    public static final class C36767a {
        public /* synthetic */ C36767a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36767a() {
        }

        @NotNull
        /* renamed from: a */
        public final CacheImplementation m151003a() {
            return CacheImplementation.DEFAULT;
        }
    }

    private static final /* synthetic */ CacheImplementation[] $values() {
        return new CacheImplementation[]{SPARSE_ARRAY, HASH_MAP, NO_CACHE};
    }

    static {
        CacheImplementation cacheImplementation = new CacheImplementation("HASH_MAP", 1);
        HASH_MAP = cacheImplementation;
        NO_CACHE = new CacheImplementation("NO_CACHE", 2);
        CacheImplementation[] cacheImplementationArr$values = $values();
        $VALUES = cacheImplementationArr$values;
        $ENTRIES = C35475c.m143652c(cacheImplementationArr$values);
        Companion = new C36767a(null);
        DEFAULT = cacheImplementation;
    }

    @NotNull
    public static InterfaceC35473a<CacheImplementation> getEntries() {
        return $ENTRIES;
    }

    public static CacheImplementation valueOf(String str) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, str);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) $VALUES.clone();
    }

    private CacheImplementation(String str, int i11) {
    }
}
