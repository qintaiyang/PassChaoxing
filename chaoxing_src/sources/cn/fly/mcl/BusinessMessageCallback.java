package cn.fly.mcl;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class BusinessMessageCallback implements BusinessMessageListener {
    public static final int STATUS_NO_RECEIVED = 0;
    public static final int STATUS_RECEIVED = 1;

    public abstract void messageReceived(int i11, int i12, String str, String str2);

    @Override // cn.fly.mcl.BusinessMessageListener
    public void messageReceived(int i11, String str, String str2) {
    }
}
