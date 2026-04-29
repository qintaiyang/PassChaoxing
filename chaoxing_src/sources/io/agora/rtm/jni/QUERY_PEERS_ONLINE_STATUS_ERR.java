package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class QUERY_PEERS_ONLINE_STATUS_ERR {
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_FAILURE;
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_INVALID_ARGUMENT;
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_NOT_INITIALIZED;
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_OK;
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_REJECTED;
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_TIMEOUT;
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_TOO_OFTEN;
    public static final QUERY_PEERS_ONLINE_STATUS_ERR QUERY_PEERS_ONLINE_STATUS_ERR_USER_NOT_LOGGED_IN;
    private static int swigNext;
    private static QUERY_PEERS_ONLINE_STATUS_ERR[] swigValues;
    private final String swigName;
    private final int swigValue;

    private QUERY_PEERS_ONLINE_STATUS_ERR(String str) {
        this.swigName = str;
        int i11 = swigNext;
        swigNext = i11 + 1;
        this.swigValue = i11;
    }

    static {
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_OK", 0);
        QUERY_PEERS_ONLINE_STATUS_ERR_OK = query_peers_online_status_err;
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err2 = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_FAILURE", 1);
        QUERY_PEERS_ONLINE_STATUS_ERR_FAILURE = query_peers_online_status_err2;
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err3 = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_INVALID_ARGUMENT", 2);
        QUERY_PEERS_ONLINE_STATUS_ERR_INVALID_ARGUMENT = query_peers_online_status_err3;
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err4 = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_REJECTED", 3);
        QUERY_PEERS_ONLINE_STATUS_ERR_REJECTED = query_peers_online_status_err4;
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err5 = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_TIMEOUT", 4);
        QUERY_PEERS_ONLINE_STATUS_ERR_TIMEOUT = query_peers_online_status_err5;
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err6 = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_TOO_OFTEN", 5);
        QUERY_PEERS_ONLINE_STATUS_ERR_TOO_OFTEN = query_peers_online_status_err6;
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err7 = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_NOT_INITIALIZED", 101);
        QUERY_PEERS_ONLINE_STATUS_ERR_NOT_INITIALIZED = query_peers_online_status_err7;
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err8 = new QUERY_PEERS_ONLINE_STATUS_ERR("QUERY_PEERS_ONLINE_STATUS_ERR_USER_NOT_LOGGED_IN", 102);
        QUERY_PEERS_ONLINE_STATUS_ERR_USER_NOT_LOGGED_IN = query_peers_online_status_err8;
        swigValues = new QUERY_PEERS_ONLINE_STATUS_ERR[]{query_peers_online_status_err, query_peers_online_status_err2, query_peers_online_status_err3, query_peers_online_status_err4, query_peers_online_status_err5, query_peers_online_status_err6, query_peers_online_status_err7, query_peers_online_status_err8};
        swigNext = 0;
    }

    public static QUERY_PEERS_ONLINE_STATUS_ERR swigToEnum(int i11) {
        QUERY_PEERS_ONLINE_STATUS_ERR[] query_peers_online_status_errArr = swigValues;
        if (i11 < query_peers_online_status_errArr.length && i11 >= 0) {
            QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err = query_peers_online_status_errArr[i11];
            if (query_peers_online_status_err.swigValue == i11) {
                return query_peers_online_status_err;
            }
        }
        int i12 = 0;
        while (true) {
            QUERY_PEERS_ONLINE_STATUS_ERR[] query_peers_online_status_errArr2 = swigValues;
            if (i12 >= query_peers_online_status_errArr2.length) {
                return (QUERY_PEERS_ONLINE_STATUS_ERR) AgoraRtmServiceJNI.swigToEnumOnError(i11, QUERY_PEERS_ONLINE_STATUS_ERR_FAILURE);
            }
            QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err2 = query_peers_online_status_errArr2[i12];
            if (query_peers_online_status_err2.swigValue == i11) {
                return query_peers_online_status_err2;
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

    private QUERY_PEERS_ONLINE_STATUS_ERR(String str, int i11) {
        this.swigName = str;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }

    private QUERY_PEERS_ONLINE_STATUS_ERR(String str, QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err) {
        this.swigName = str;
        int i11 = query_peers_online_status_err.swigValue;
        this.swigValue = i11;
        swigNext = i11 + 1;
    }
}
