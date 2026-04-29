package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class SerializedMap implements Externalizable {

    @NotNull
    public static final C35357a Companion = new C35357a(null);
    private static final long serialVersionUID = 0;

    @NotNull
    private Map<?, ?> map;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.SerializedMap$a */
    public static final class C35357a {
        public /* synthetic */ C35357a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35357a() {
        }
    }

    public SerializedMap(@NotNull Map<?, ?> map) {
        C35645f0.m144276p(map, "map");
        this.map = map;
    }

    private final Object readResolve() {
        return this.map;
    }

    @Override // java.io.Externalizable
    public void readExternal(@NotNull ObjectInput input) throws IOException {
        C35645f0.m144276p(input, "input");
        byte b11 = input.readByte();
        if (b11 != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b11));
        }
        int i11 = input.readInt();
        if (i11 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i11 + '.');
        }
        Map mapM142582h = C35388j1.m142582h(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            mapM142582h.put(input.readObject(), input.readObject());
        }
        this.map = C35388j1.m142578d(mapM142582h);
    }

    @Override // java.io.Externalizable
    public void writeExternal(@NotNull ObjectOutput output) throws IOException {
        C35645f0.m144276p(output, "output");
        output.writeByte(0);
        output.writeInt(this.map.size());
        for (Map.Entry<?, ?> entry : this.map.entrySet()) {
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }

    public SerializedMap() {
        this(C35391k1.m142667z());
    }
}
