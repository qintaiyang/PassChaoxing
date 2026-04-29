package com.iflytek.cloud;

import com.alibaba.android.arouter.utils.C3734b;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.resource.Resource;
import com.xiaomi.mipush.sdk.Constants;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeechError extends Exception {
    public static final int TIP_ERROR_ALREADY_EXIST = 66;
    public static final int TIP_ERROR_AUTHID_NOT_AVAILABLE = 71;
    public static final int TIP_ERROR_GROUP_EMPTY = 68;
    public static final int TIP_ERROR_IVP_EXTRA_RGN_SOPPORT = 56;
    public static final int TIP_ERROR_IVP_GENERAL = 55;
    public static final int TIP_ERROR_IVP_MUCH_NOISE = 58;
    public static final int TIP_ERROR_IVP_NO_ENOUGH_AUDIO = 63;
    public static final int TIP_ERROR_IVP_TEXT_NOT_MATCH = 62;
    public static final int TIP_ERROR_IVP_TOO_LOW = 59;
    public static final int TIP_ERROR_IVP_TRUNCATED = 57;
    public static final int TIP_ERROR_IVP_UTTER_TOO_SHORT = 61;
    public static final int TIP_ERROR_IVP_ZERO_AUDIO = 60;
    public static final int TIP_ERROR_MODEL_IS_CREATING = 65;
    public static final int TIP_ERROR_MODEL_NOT_FOUND = 64;
    public static final int TIP_ERROR_NO_GROUP = 67;
    public static final int TIP_ERROR_NO_USER = 69;
    public static final int TIP_ERROR_OVERFLOW_IN_GROUP = 70;
    private static final long serialVersionUID = 4434424251478985596L;

    /* renamed from: a */
    private int f105871a;

    /* renamed from: b */
    private String f105872b;

    public SpeechError(Exception exc) {
        this.f105872b = "";
        this.f105871a = ErrorCode.ERROR_UNKNOWN;
        this.f105872b = exc.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getPlainDescription(true);
    }

    public int getErrorCode() {
        return this.f105871a;
    }

    public String getErrorDescription() {
        return this.f105872b;
    }

    public String getHtmlDescription(boolean z11) {
        String str = this.f105872b + C35212b.f133044f;
        if (!z11) {
            return str;
        }
        return ((str + "<br>(") + Resource.getErrorTag(0) + Constants.COLON_SEPARATOR) + this.f105871a + ")";
    }

    public String getPlainDescription(boolean z11) {
        String str = this.f105872b;
        if (!z11) {
            return str;
        }
        return ((str + C3734b.f7400h) + "(" + Resource.getErrorTag(0) + Constants.COLON_SEPARATOR) + this.f105871a + ")";
    }

    public SpeechError(Throwable th2, int i11) {
        this(i11);
        initCause(th2);
    }

    public SpeechError(int i11, String str) {
        this(i11);
        if (SpeechConstant.ENG_WFR.equals(str)) {
            if (10118 == i11) {
                this.f105872b = Resource.getErrorDescription(33);
            } else if (10119 == i11) {
                this.f105872b = Resource.getErrorDescription(34);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x011a, code lost:
    
        if (r7 == 11503) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SpeechError(int i11) {
        this.f105872b = "";
        this.f105871a = i11;
        int i12 = 7;
        int i13 = 64;
        int i14 = 3;
        if (i11 < 20001) {
            if (i11 == 10118) {
                i12 = 11;
            } else if (10106 == i11 || 10107 == i11 || 10124 == i11) {
                DebugLog.LogD("sdk errorcode", this.f105871a + "");
            } else if (i11 == 10110) {
                i12 = 32;
            } else if (i11 == 10111) {
                i12 = 28;
            } else if (i11 >= 10200 && i11 < 10300) {
                i12 = 3;
            } else if (i11 == 10117 || i11 == 10101) {
                i12 = 16;
            } else if (i11 == 10113) {
                i12 = 17;
            } else if (i11 == 10116) {
                i12 = 64;
            } else if (i11 == 10121) {
                i12 = 66;
            } else if (i11 < 10400 || i11 > 10407) {
                if (i11 >= 11000 && i11 < 11099) {
                    i12 = i11 == 11005 ? 23 : i11 == 11006 ? 24 : 18;
                } else if (i11 == 10129) {
                    i12 = 19;
                } else if (i11 == 10109) {
                    i12 = 20;
                } else if (i11 == 10702) {
                    i12 = 21;
                } else if (i11 >= 10500 && i11 < 10600) {
                    i12 = 22;
                } else if (i11 >= 11200 && i11 <= 11250) {
                    i12 = 25;
                } else if ((i11 >= 14000 && i11 <= 14006) || (i11 >= 16000 && i11 <= 16006)) {
                    i12 = 31;
                } else if (11401 == i11) {
                    i12 = 35;
                } else if (11402 == i11) {
                    i12 = 36;
                } else if (11403 == i11) {
                    i12 = 37;
                } else if (11404 == i11) {
                    i12 = 38;
                } else if (11405 == i11) {
                    i12 = 39;
                } else if (11406 == i11) {
                    i12 = 40;
                } else if (11407 == i11) {
                    i12 = 41;
                } else if (11408 == i11) {
                    i12 = 42;
                } else if (i11 == 11501) {
                    i12 = 65;
                } else {
                    if (i11 != 11502) {
                    }
                    i12 = 64;
                }
            }
            i14 = i12;
        } else if (i11 < 30000) {
            if (i11 == 20001) {
                i12 = 1;
            } else if (i11 == 20002) {
                i12 = 2;
            } else if (i11 != 20003) {
                if (i11 == 20004) {
                    i12 = 5;
                } else if (i11 == 20005) {
                    i12 = 10;
                } else if (i11 == 20006) {
                    i12 = 9;
                } else if (i11 == 20007) {
                    i12 = 12;
                } else if (i11 != 20008) {
                    if (i11 == 20009) {
                        i12 = 13;
                    } else if (i11 == 20010) {
                        i12 = 14;
                    } else if (i11 != 20012) {
                        if (i11 != 21003) {
                            i12 = (i11 == 21002 || i11 == 21001) ? 29 : i11 == 26001 ? 71 : 30;
                        }
                    }
                }
            }
            i14 = i12;
        }
        int i15 = this.f105871a;
        if (i15 != 10031) {
            if (i15 != 11610) {
                switch (i15) {
                    case ErrorCode.MSP_ERROR_GROUP_EMPTY /* 10141 */:
                        i13 = 68;
                        break;
                    case ErrorCode.MSP_ERROR_NO_USER /* 10142 */:
                        i13 = 69;
                        break;
                    case ErrorCode.MSP_ERROR_NO_GROUP /* 10143 */:
                        i13 = 67;
                        break;
                    case ErrorCode.MSP_ERROR_OVERFLOW_IN_GROUP /* 10144 */:
                        i13 = 70;
                        break;
                    default:
                        switch (i15) {
                            case 11600:
                                i13 = 55;
                                break;
                            case 11601:
                                i13 = 56;
                                break;
                            case 11602:
                                i13 = 57;
                                break;
                            case 11603:
                                i13 = 58;
                                break;
                            case 11604:
                                i13 = 59;
                                break;
                            case 11605:
                                i13 = 60;
                                break;
                            case 11606:
                                i13 = 61;
                                break;
                            case 11607:
                                i13 = 62;
                                break;
                            case 11608:
                                i13 = 63;
                                break;
                            default:
                                switch (i15) {
                                    case ErrorCode.MSP_ERROR_IFR_NOT_FACE_IMAGE /* 11700 */:
                                        i13 = 43;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_IMAGE_FULL_LEFT /* 11701 */:
                                        i13 = 44;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_IMAGE_FULL_RIGHT /* 11702 */:
                                        i13 = 45;
                                        break;
                                    case ErrorCode.MSP_ERROR_IMAGE_CLOCKWISE_WHIRL /* 11703 */:
                                        i13 = 46;
                                        break;
                                    case ErrorCode.MSP_ERROR_IMAGE_COUNTET_CLOCKWISE_WHIRL /* 11704 */:
                                        i13 = 47;
                                        break;
                                    case ErrorCode.MSP_ERROR_VALID_IMAGE_SIZE /* 11705 */:
                                        i13 = 48;
                                        break;
                                    case ErrorCode.MSP_ERROR_ILLUMINATION /* 11706 */:
                                        i13 = 49;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_OCCULTATION /* 11707 */:
                                        i13 = 50;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_INVALID_MODEL /* 11708 */:
                                        i13 = 51;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_INVALID_INPUT_TYPE /* 11709 */:
                                        i13 = 52;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_NO_ENOUGH_DATA /* 11710 */:
                                        i13 = 53;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_ENOUGH_DATA /* 11711 */:
                                        i13 = 54;
                                        break;
                                }
                        }
                }
            }
            this.f105872b = Resource.getErrorDescription(i14);
        }
        i13 = 65;
        i14 = i13;
        this.f105872b = Resource.getErrorDescription(i14);
    }
}
