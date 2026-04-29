package org.android.spdy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TnetStatusCode {
    public static final int EASY_DEFAULT_ERROR = -3800;
    public static final int EASY_EAGAIN = -3848;
    public static final int EASY_OK = 0;
    public static final int EASY_REASON_CANCEL = -2005;
    public static final int EASY_REASON_CONN_ERROR = -2500;
    public static final int EASY_REASON_CONN_NOT_EXISTS = -2001;
    public static final int EASY_REASON_CONN_TIMEOUT = -2003;
    public static final int EASY_REASON_DISCONNECT = -2002;
    public static final int EASY_REASON_HANDSHAKE_ERROR = -3000;
    public static final int EASY_REASON_INVALID_DATA = -2037;
    public static final int EASY_REASON_IO_STOPED = -2030;
    public static final int EASY_REASON_NO_MEM = -2031;
    public static final int EASY_REASON_READ_ERROR = -2100;
    public static final int EASY_REASON_SERVER_CLOSE = -2032;
    public static final int EASY_REASON_SESSION_TIMEOUT = -2004;
    public static final int EASY_REASON_SLIGHTSSL_ERROR = -3500;
    public static final int EASY_REASON_SPDYINIT_ERROR = -2036;
    public static final int EASY_REASON_WRITE_ERROR = -2300;
    public static final int EASY_REQ_STAGE_NOT_SEND = -1;
    public static final int EASY_REQ_STAGE_SEND_FAIL = -2;
    public static final int EASY_REQ_STATE_OK = 0;
    public static final int EASY_REQ_STATE_PROCESS_RSP_FAIL = -3;
    public static final int EASY_SPDY_CANCEL = -2014;
    public static final int EASY_SPDY_FLOW_CONTROL_ERROR = -2016;
    public static final int EASY_SPDY_FRAME_TOO_LARGE = -2020;
    public static final int EASY_SPDY_INTERNAL_ERROR = -2015;
    public static final int EASY_SPDY_INVALID_CREDENTIALS = -2019;
    public static final int EASY_SPDY_INVALID_STREAM = -2011;
    public static final int EASY_SPDY_PROTOCOL_ERROR = -2010;
    public static final int EASY_SPDY_REFUSED_STREAM = -2012;
    public static final int EASY_SPDY_SESSION_INTERNAL_ERROR = -2022;
    public static final int EASY_SPDY_SESSION_PROTOCOL_ERROR = -2021;
    public static final int EASY_SPDY_STREAM_ALREADY_CLOSED = -2018;
    public static final int EASY_SPDY_STREAM_IN_USE = -2017;
    public static final int EASY_SPDY_UNSUPPORTED_VERSION = -2013;
    public static final int TNET_JNI_ERR_ASYNC_CLOSE = -1104;
    public static final int TNET_JNI_ERR_BASE = -1101;
    public static final int TNET_JNI_ERR_INVLID_PARAM = -1102;
    public static final int TNET_JNI_ERR_LOAD_SO_FAIL = -1108;
    public static final int TNET_JNI_ERR_NOT_SUPPORT_API = -1107;
    public static final int TNET_JNI_ERR_NO_MEM = -1101;
    public static final int TNET_JNI_ERR_STATUS_ERR = -1103;
    public static final int TNET_SESSION_EXCEED_MAXED = -1105;

    public static final int getErrno(int i11) {
        if (i11 <= -3800) {
            return 0;
        }
        if (i11 <= -3500) {
            return EASY_REASON_SLIGHTSSL_ERROR - i11;
        }
        if (i11 <= -3000) {
            return (-3000) - i11;
        }
        if (i11 <= -2500) {
            return EASY_REASON_CONN_ERROR - i11;
        }
        if (i11 <= -2300) {
            return EASY_REASON_WRITE_ERROR - i11;
        }
        if (i11 <= -2100) {
            return EASY_REASON_READ_ERROR - i11;
        }
        return 0;
    }

    public static final int getStatusCode(int i11) {
        if (i11 > -3800) {
            if (i11 <= -3500) {
                return EASY_REASON_SLIGHTSSL_ERROR;
            }
            if (i11 <= -3000) {
                return -3000;
            }
            if (i11 <= -2500) {
                return EASY_REASON_CONN_ERROR;
            }
            if (i11 <= -2300) {
                return EASY_REASON_WRITE_ERROR;
            }
            if (i11 <= -2100) {
                return EASY_REASON_READ_ERROR;
            }
        }
        return i11;
    }

    public static final int getReqStage(int i11) {
        int statusCode = getStatusCode(i11);
        if (statusCode != -3000 && statusCode != -2500 && statusCode != -2030) {
            if (statusCode != -2017 && statusCode != -2010) {
                if (statusCode != -2003 && statusCode != -2001) {
                    if (statusCode != 0) {
                        if (statusCode != -2037 && statusCode != -2036) {
                            return -2;
                        }
                        return -1;
                    }
                    return 0;
                }
                return -1;
            }
            return -3;
        }
        return -1;
    }
}
