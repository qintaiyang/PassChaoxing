package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class CONNECTION_CHANGE_REASON {
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_BANNED_BY_SERVER;
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_INTERRUPTED;
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_LOGIN;
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_LOGIN_FAILURE;
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_LOGIN_SUCCESS;
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_LOGIN_TIMEOUT;
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_LOGOUT;
    public static final CONNECTION_CHANGE_REASON CONNECTION_CHANGE_REASON_REMOTE_LOGIN;
    private static int swigNext;
    private static CONNECTION_CHANGE_REASON[] swigValues;
    private final String swigName;
    private final int swigValue;

    private CONNECTION_CHANGE_REASON(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        CONNECTION_CHANGE_REASON connection_change_reason = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_LOGIN", 1);
        CONNECTION_CHANGE_REASON_LOGIN = connection_change_reason;
        CONNECTION_CHANGE_REASON connection_change_reason2 = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_LOGIN_SUCCESS", 2);
        CONNECTION_CHANGE_REASON_LOGIN_SUCCESS = connection_change_reason2;
        CONNECTION_CHANGE_REASON connection_change_reason3 = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_LOGIN_FAILURE", 3);
        CONNECTION_CHANGE_REASON_LOGIN_FAILURE = connection_change_reason3;
        CONNECTION_CHANGE_REASON connection_change_reason4 = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_LOGIN_TIMEOUT", 4);
        CONNECTION_CHANGE_REASON_LOGIN_TIMEOUT = connection_change_reason4;
        CONNECTION_CHANGE_REASON connection_change_reason5 = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_INTERRUPTED", 5);
        CONNECTION_CHANGE_REASON_INTERRUPTED = connection_change_reason5;
        CONNECTION_CHANGE_REASON connection_change_reason6 = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_LOGOUT", 6);
        CONNECTION_CHANGE_REASON_LOGOUT = connection_change_reason6;
        CONNECTION_CHANGE_REASON connection_change_reason7 = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_BANNED_BY_SERVER", 7);
        CONNECTION_CHANGE_REASON_BANNED_BY_SERVER = connection_change_reason7;
        CONNECTION_CHANGE_REASON connection_change_reason8 = new CONNECTION_CHANGE_REASON("CONNECTION_CHANGE_REASON_REMOTE_LOGIN", 8);
        CONNECTION_CHANGE_REASON_REMOTE_LOGIN = connection_change_reason8;
        swigValues = new CONNECTION_CHANGE_REASON[]{connection_change_reason, connection_change_reason2, connection_change_reason3, connection_change_reason4, connection_change_reason5, connection_change_reason6, connection_change_reason7, connection_change_reason8};
        swigNext = 0;
    }

    public static CONNECTION_CHANGE_REASON swigToEnum(int i11) {
        CONNECTION_CHANGE_REASON[] connection_change_reasonArr = swigValues;
        if (i11 < connection_change_reasonArr.length && i11 >= 0) {
            CONNECTION_CHANGE_REASON connection_change_reason = connection_change_reasonArr[i11];
            if (connection_change_reason.swigValue == i11) {
                return connection_change_reason;
            }
        }
        int i12 = 0;
        while (true) {
            CONNECTION_CHANGE_REASON[] connection_change_reasonArr2 = swigValues;
            if (i12 >= connection_change_reasonArr2.length) {
                throw new IllegalArgumentException("No enum " + CONNECTION_CHANGE_REASON.class + " with value " + i11);
            }
            CONNECTION_CHANGE_REASON connection_change_reason2 = connection_change_reasonArr2[i12];
            if (connection_change_reason2.swigValue == i11) {
                return connection_change_reason2;
            }
            i12++;
        }
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }

    private CONNECTION_CHANGE_REASON(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private CONNECTION_CHANGE_REASON(String str, CONNECTION_CHANGE_REASON connection_change_reason) {
        this.swigName = str;
        int i11 = connection_change_reason.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
