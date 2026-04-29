package anet.channel.statist;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class AlarmObject {
    public String arg;
    public String errorCode;
    public String errorMsg;
    public boolean isSuccess;
    public String module;
    public String modulePoint;

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("[module:");
        sb2.append(this.module);
        sb2.append(" modulePoint:");
        sb2.append(this.modulePoint);
        sb2.append(" arg:");
        sb2.append(this.arg);
        sb2.append(" isSuccess:");
        sb2.append(this.isSuccess);
        sb2.append(" errorCode:");
        sb2.append(this.errorCode);
        sb2.append("]");
        return sb2.toString();
    }
}
