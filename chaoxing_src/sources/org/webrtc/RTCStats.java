package org.webrtc;

import java.util.Map;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RTCStats {

    /* renamed from: id */
    private final String f141572id;
    private final Map<String, Object> members;
    private final long timestampUs;
    private final String type;

    private static void appendValue(StringBuilder sb2, Object obj) {
        if (!(obj instanceof Object[])) {
            if (!(obj instanceof String)) {
                sb2.append(obj);
                return;
            }
            sb2.append(C36700v0.f136558b);
            sb2.append(obj);
            sb2.append(C36700v0.f136558b);
            return;
        }
        Object[] objArr = (Object[]) obj;
        sb2.append('[');
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (i11 != 0) {
                sb2.append(", ");
            }
            appendValue(sb2, objArr[i11]);
        }
        sb2.append(']');
    }

    public static RTCStats create(long j11, String str, String str2, Map map) {
        return new RTCStats(j11, str, str2, map);
    }

    public String getId() {
        return this.f141572id;
    }

    public Map<String, Object> getMembers() {
        return this.members;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{ timestampUs: ");
        sb2.append(this.timestampUs);
        sb2.append(", type: ");
        sb2.append(this.type);
        sb2.append(", id: ");
        sb2.append(this.f141572id);
        for (Map.Entry<String, Object> entry : this.members.entrySet()) {
            sb2.append(", ");
            sb2.append(entry.getKey());
            sb2.append(": ");
            appendValue(sb2, entry.getValue());
        }
        sb2.append(" }");
        return sb2.toString();
    }

    public RTCStats(long j11, String str, String str2, Map<String, Object> map) {
        this.timestampUs = j11;
        this.type = str;
        this.f141572id = str2;
        this.members = map;
    }
}
