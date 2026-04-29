package org.threeten.p836bp;

import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.zone.ZoneRules;
import org.threeten.p836bp.zone.ZoneRulesException;
import org.threeten.p836bp.zone.ZoneRulesProvider;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class ZoneRegion extends ZoneId implements Serializable {
    private static final Pattern PATTERN = Pattern.compile("[A-Za-z][A-Za-z0-9~/._+-]+");
    private static final long serialVersionUID = 8386373296231747096L;

    /* renamed from: id */
    private final String f141564id;
    private final transient ZoneRules rules;

    @Override // org.threeten.p836bp.ZoneId
    public void write(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(7);
        writeExternal(dataOutput);
    }

    public static ZoneRegion ofId(String str, boolean z11) {
        ZoneRules rules;
        Jdk8Methods.requireNonNull(str, "zoneId");
        if (str.length() < 2 || !PATTERN.matcher(str).matches()) {
            throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: " + str);
        }
        try {
            rules = ZoneRulesProvider.getRules(str, true);
        } catch (ZoneRulesException e11) {
            if (str.equals("GMT0")) {
                rules = ZoneOffset.UTC.getRules();
            } else {
                if (z11) {
                    throw e11;
                }
                rules = null;
            }
        }
        return new ZoneRegion(str, rules);
    }

    private static ZoneRegion ofLenient(String str) {
        if (str.equals("Z") || str.startsWith("+") || str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: " + str);
        }
        if (str.equals(C41784a.f151568a) || str.equals("GMT") || str.equals("UT")) {
            return new ZoneRegion(str, ZoneOffset.UTC.getRules());
        }
        if (str.startsWith("UTC+") || str.startsWith("GMT+") || str.startsWith("UTC-") || str.startsWith("GMT-")) {
            ZoneOffset zoneOffsetM158348of = ZoneOffset.m158348of(str.substring(3));
            if (zoneOffsetM158348of.getTotalSeconds() == 0) {
                return new ZoneRegion(str.substring(0, 3), zoneOffsetM158348of.getRules());
            }
            return new ZoneRegion(str.substring(0, 3) + zoneOffsetM158348of.getId(), zoneOffsetM158348of.getRules());
        }
        if (!str.startsWith("UT+") && !str.startsWith("UT-")) {
            return ofId(str, false);
        }
        ZoneOffset zoneOffsetM158348of2 = ZoneOffset.m158348of(str.substring(2));
        if (zoneOffsetM158348of2.getTotalSeconds() == 0) {
            return new ZoneRegion("UT", zoneOffsetM158348of2.getRules());
        }
        return new ZoneRegion("UT" + zoneOffsetM158348of2.getId(), zoneOffsetM158348of2.getRules());
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 7, this);
    }

    @Override // org.threeten.p836bp.ZoneId
    public String getId() {
        return this.f141564id;
    }

    @Override // org.threeten.p836bp.ZoneId
    public ZoneRules getRules() {
        ZoneRules zoneRules = this.rules;
        return zoneRules != null ? zoneRules : ZoneRulesProvider.getRules(this.f141564id, false);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.f141564id);
    }

    public ZoneRegion(String str, ZoneRules zoneRules) {
        this.f141564id = str;
        this.rules = zoneRules;
    }

    public static ZoneId readExternal(DataInput dataInput) throws IOException {
        return ofLenient(dataInput.readUTF());
    }
}
