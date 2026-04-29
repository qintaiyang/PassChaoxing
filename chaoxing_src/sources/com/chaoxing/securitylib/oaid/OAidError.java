package com.chaoxing.securitylib.oaid;

import android.text.TextUtils;
import com.bun.miitmdid.core.InfoCode;
import com.bun.miitmdid.interfaces.IdSupplier;
import com.tencent.connect.common.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public enum OAidError {
    ERROR_UNKNOWN(Constants.DEFAULT_UIN),
    ERROR_CERT_ERROR("1001"),
    ERROR_DEVICE_NOSUPPORT("1002"),
    ERROR_LOAD_CONFIGFILE("1003"),
    ERROR_MANUFACTURER_NOSUPPORT("1004"),
    ERROR_ERROR_SDK_CALL_ERROR("1005"),
    ERROR_RETURN_NULL("1006"),
    ERROR_RETURN_NOT_SUPPORT("1007"),
    ERROR_RETURN_LIMIT("1008"),
    ERROR_RETURN_PERMISSION_DENIED("1009"),
    OAID_LOADING("2000"),
    OAID_UPDATE_FAIL("2001");

    private final String error;

    public static String errorOAid(int i11) {
        switch (i11) {
            case 1008610:
            case 1008614:
                return "";
            case 1008611:
                return ERROR_MANUFACTURER_NOSUPPORT.value();
            case 1008612:
                return ERROR_DEVICE_NOSUPPORT.value();
            case 1008613:
                return ERROR_LOAD_CONFIGFILE.value();
            case 1008615:
                return ERROR_ERROR_SDK_CALL_ERROR.value();
            case InfoCode.INIT_ERROR_CERT_ERROR /* 1008616 */:
                return ERROR_CERT_ERROR.value();
            default:
                return ERROR_UNKNOWN.value();
        }
    }

    public String value() {
        return this.error;
    }

    OAidError(String str) {
        this.error = str;
    }

    public static boolean isErrorOAid(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (OAidError oAidError : values()) {
                if (TextUtils.equals(oAidError.error, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String msg(int i11) {
        switch (i11) {
            case 1008610:
                return "成功，获取接口是同步的";
            case 1008611:
                return "不支持的设备厂商";
            case 1008612:
                return "不支持的设备";
            case 1008613:
                return "加载配置文件出错";
            case 1008614:
                return "成功，获取接口是异步的";
            case 1008615:
                return "sdk调用出错";
            case InfoCode.INIT_ERROR_CERT_ERROR /* 1008616 */:
                return "证书未初始化或证书无效";
            default:
                return "不确定是否能获取oaid";
        }
    }

    public static String errorOAid(IdSupplier idSupplier) {
        if (idSupplier == null) {
            return ERROR_RETURN_NULL.value();
        }
        if (!idSupplier.isSupported()) {
            return ERROR_RETURN_NOT_SUPPORT.value();
        }
        if (idSupplier.isLimited()) {
            if (idSupplier.isSupportRequestOAIDPermission()) {
                return ERROR_RETURN_PERMISSION_DENIED.value();
            }
            return ERROR_RETURN_LIMIT.value();
        }
        return "";
    }
}
