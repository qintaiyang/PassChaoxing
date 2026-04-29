package kotlin.enums;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.InterfaceC35332b1;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.8")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class EnumEntriesList<T extends Enum<T>> extends AbstractC35368d<T> implements InterfaceC35473a<T>, Serializable {

    @NotNull
    private final T[] entries;

    @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return contains((EnumEntriesList<T>) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((EnumEntriesList<T>) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return lastIndexOf((EnumEntriesList<T>) obj);
        }
        return -1;
    }

    public EnumEntriesList(@NotNull T[] entries) {
        C35645f0.m144276p(entries, "entries");
        this.entries = entries;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.entries);
    }

    public boolean contains(@NotNull T element) {
        C35645f0.m144276p(element, "element");
        return ((Enum) C35340a0.m141526Ye(this.entries, element.ordinal())) == element;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    @NotNull
    public T get(int i11) {
        AbstractC35368d.Companion.m142476b(i11, this.entries.length);
        return this.entries[i11];
    }

    @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
    public int getSize() {
        return this.entries.length;
    }

    public int indexOf(@NotNull T element) {
        C35645f0.m144276p(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) C35340a0.m141526Ye(this.entries, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    public int lastIndexOf(@NotNull T element) {
        C35645f0.m144276p(element, "element");
        return indexOf((EnumEntriesList<T>) element);
    }
}
