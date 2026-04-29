package org.webrtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class StatsReport {

    /* renamed from: id */
    public final String f141574id;
    public final double timestamp;
    public final String type;
    public final Value[] values;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Value {
        public final String name;
        public final String value;

        public String toString() {
            return "[" + this.name + ": " + this.value + "]";
        }

        public Value(String str, String str2) {
            this.name = str;
            this.value = str2;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id: ");
        sb2.append(this.f141574id);
        sb2.append(", type: ");
        sb2.append(this.type);
        sb2.append(", timestamp: ");
        sb2.append(this.timestamp);
        sb2.append(", values: ");
        int i11 = 0;
        while (true) {
            Value[] valueArr = this.values;
            if (i11 >= valueArr.length) {
                return sb2.toString();
            }
            sb2.append(valueArr[i11].toString());
            sb2.append(", ");
            i11++;
        }
    }

    public StatsReport(String str, String str2, double d11, Value[] valueArr) {
        this.f141574id = str;
        this.type = str2;
        this.timestamp = d11;
        this.values = valueArr;
    }
}
