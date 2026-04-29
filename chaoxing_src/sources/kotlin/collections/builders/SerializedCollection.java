package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/SerializedCollection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SerializedCollection implements Externalizable {

    @NotNull
    public static final C35356a Companion = new C35356a(null);
    private static final long serialVersionUID = 0;
    public static final int tagList = 0;
    public static final int tagSet = 1;

    @NotNull
    private Collection<?> collection;
    private final int tag;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.SerializedCollection$a */
    public static final class C35356a {
        public /* synthetic */ C35356a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35356a() {
        }
    }

    public SerializedCollection(@NotNull Collection<?> collection, int i11) {
        C35645f0.m144276p(collection, "collection");
        this.collection = collection;
        this.tag = i11;
    }

    private final Object readResolve() {
        return this.collection;
    }

    @Override // java.io.Externalizable
    public void readExternal(@NotNull ObjectInput input) throws IOException {
        List listM142507b;
        C35645f0.m144276p(input, "input");
        byte b11 = input.readByte();
        int i11 = b11 & 1;
        if ((b11 & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b11) + '.');
        }
        int i12 = input.readInt();
        if (i12 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i12 + '.');
        }
        int i13 = 0;
        if (i11 == 0) {
            List listM142516k = C35378g0.m142516k(i12);
            while (i13 < i12) {
                listM142516k.add(input.readObject());
                i13++;
            }
            listM142507b = C35378g0.m142507b(listM142516k);
        } else {
            if (i11 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i11 + '.');
            }
            Set setM143430e = C35421u1.m143430e(i12);
            while (i13 < i12) {
                setM143430e.add(input.readObject());
                i13++;
            }
            listM142507b = C35421u1.m143426a(setM143430e);
        }
        this.collection = listM142507b;
    }

    @Override // java.io.Externalizable
    public void writeExternal(@NotNull ObjectOutput output) throws IOException {
        C35645f0.m144276p(output, "output");
        output.writeByte(this.tag);
        output.writeInt(this.collection.size());
        Iterator<?> it = this.collection.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }

    public SerializedCollection() {
        this(C35381h0.m142535J(), 0);
    }
}
