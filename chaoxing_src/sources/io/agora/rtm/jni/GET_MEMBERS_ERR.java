package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class GET_MEMBERS_ERR {
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_FAILURE;
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_NOT_INITIALIZED;
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_NOT_IN_CHANNEL;
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_OK;
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_REJECTED;
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_TIMEOUT;
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_TOO_OFTEN;
    public static final GET_MEMBERS_ERR GET_MEMBERS_ERR_USER_NOT_LOGGED_IN;
    private static int swigNext;
    private static GET_MEMBERS_ERR[] swigValues;
    private final String swigName;
    private final int swigValue;

    private GET_MEMBERS_ERR(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        GET_MEMBERS_ERR get_members_err = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_OK", 0);
        GET_MEMBERS_ERR_OK = get_members_err;
        GET_MEMBERS_ERR get_members_err2 = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_FAILURE", 1);
        GET_MEMBERS_ERR_FAILURE = get_members_err2;
        GET_MEMBERS_ERR get_members_err3 = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_REJECTED", 2);
        GET_MEMBERS_ERR_REJECTED = get_members_err3;
        GET_MEMBERS_ERR get_members_err4 = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_TIMEOUT", 3);
        GET_MEMBERS_ERR_TIMEOUT = get_members_err4;
        GET_MEMBERS_ERR get_members_err5 = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_TOO_OFTEN", 4);
        GET_MEMBERS_ERR_TOO_OFTEN = get_members_err5;
        GET_MEMBERS_ERR get_members_err6 = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_NOT_IN_CHANNEL", 5);
        GET_MEMBERS_ERR_NOT_IN_CHANNEL = get_members_err6;
        GET_MEMBERS_ERR get_members_err7 = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_NOT_INITIALIZED", 101);
        GET_MEMBERS_ERR_NOT_INITIALIZED = get_members_err7;
        GET_MEMBERS_ERR get_members_err8 = new GET_MEMBERS_ERR("GET_MEMBERS_ERR_USER_NOT_LOGGED_IN", 102);
        GET_MEMBERS_ERR_USER_NOT_LOGGED_IN = get_members_err8;
        swigValues = new GET_MEMBERS_ERR[]{get_members_err, get_members_err2, get_members_err3, get_members_err4, get_members_err5, get_members_err6, get_members_err7, get_members_err8};
        swigNext = 0;
    }

    public static GET_MEMBERS_ERR swigToEnum(int i11) {
        GET_MEMBERS_ERR[] get_members_errArr = swigValues;
        if (i11 < get_members_errArr.length && i11 >= 0) {
            GET_MEMBERS_ERR get_members_err = get_members_errArr[i11];
            if (get_members_err.swigValue == i11) {
                return get_members_err;
            }
        }
        int i12 = 0;
        while (true) {
            GET_MEMBERS_ERR[] get_members_errArr2 = swigValues;
            if (i12 >= get_members_errArr2.length) {
                return (GET_MEMBERS_ERR) AgoraRtmServiceJNI.swigToEnumOnError(i11, GET_MEMBERS_ERR_FAILURE);
            }
            GET_MEMBERS_ERR get_members_err2 = get_members_errArr2[i12];
            if (get_members_err2.swigValue == i11) {
                return get_members_err2;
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

    private GET_MEMBERS_ERR(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private GET_MEMBERS_ERR(String str, GET_MEMBERS_ERR get_members_err) {
        this.swigName = str;
        int i11 = get_members_err.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
