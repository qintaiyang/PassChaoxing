package com.panoramagl.enumerations;

import com.panoramagl.structs.PLCameraParameters;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLCameraParameterType {
    public static final int PLCameraParameterTypeAll = 8191;
    public static final int PLCameraParameterTypeAllRotation = 255;
    public static final int PLCameraParameterTypeAllZoom = 7936;
    public static final int PLCameraParameterTypeAthMax = 8;
    public static final int PLCameraParameterTypeAthMin = 4;
    public static final int PLCameraParameterTypeAthRange = 12;
    public static final int PLCameraParameterTypeAtvMax = 2;
    public static final int PLCameraParameterTypeAtvMin = 1;
    public static final int PLCameraParameterTypeAtvRange = 3;
    public static final int PLCameraParameterTypeFov = 4096;
    public static final int PLCameraParameterTypeFovMax = 1024;
    public static final int PLCameraParameterTypeFovMin = 512;
    public static final int PLCameraParameterTypeFovRange = 1536;
    public static final int PLCameraParameterTypeFovSensitivity = 2048;
    public static final int PLCameraParameterTypeHLookAt = 128;
    public static final int PLCameraParameterTypeNone = 0;
    public static final int PLCameraParameterTypeReverseRotation = 16;
    public static final int PLCameraParameterTypeRotation = 192;
    public static final int PLCameraParameterTypeRotationSensitivity = 32;
    public static final int PLCameraParameterTypeVLookAt = 64;
    public static final int PLCameraParameterTypeZoomLevels = 256;

    public static PLCameraParameters checkCameraParametersWithStringMask(String str) {
        String[] strArrSplit = str.split("\\|");
        int i11 = 0;
        if (strArrSplit.length > 0) {
            HashMap map = new HashMap(21);
            map.put("none", 0);
            map.put("atvMin", 1);
            map.put("atvMax", 2);
            map.put("atvRange", 3);
            map.put("athMin", 4);
            map.put("athMax", 8);
            map.put("athRange", 12);
            map.put("reverseRotation", 16);
            map.put("rotationSensitivity", 32);
            map.put("vLookAt", 64);
            map.put("hLookAt", 128);
            map.put("rotation", 192);
            map.put("zoomLevels", 256);
            map.put("fovMin", 512);
            map.put("fovMax", 1024);
            map.put("fovRange", Integer.valueOf(PLCameraParameterTypeFovRange));
            map.put("fovSensitivity", 2048);
            map.put("fov", 4096);
            map.put("allRotation", 255);
            map.put("allZoom", Integer.valueOf(PLCameraParameterTypeAllZoom));
            map.put("all", 8191);
            int iIntValue = 0;
            for (String str2 : strArrSplit) {
                String strTrim = str2.trim();
                if (strTrim.length() > 0) {
                    boolean z11 = strTrim.charAt(0) == '~';
                    if (z11) {
                        strTrim = strTrim.substring(1).trim();
                    }
                    if (map.containsKey(strTrim)) {
                        iIntValue = z11 ? iIntValue & (~((Integer) map.get(strTrim)).intValue()) : iIntValue | ((Integer) map.get(strTrim)).intValue();
                    }
                }
            }
            i11 = iIntValue;
        }
        return checkCameraParametersWithMask(i11);
    }

    public static PLCameraParameters checkCameraParametersWithMask(int i11) {
        PLCameraParameters pLCameraParametersPLCameraParametersMake = PLCameraParameters.PLCameraParametersMake();
        if ((i11 & 1) == 1) {
            pLCameraParametersPLCameraParametersMake.atvMin = true;
        }
        if ((i11 & 2) == 2) {
            pLCameraParametersPLCameraParametersMake.atvMax = true;
        }
        if ((i11 & 4) == 4) {
            pLCameraParametersPLCameraParametersMake.athMin = true;
        }
        if ((i11 & 8) == 8) {
            pLCameraParametersPLCameraParametersMake.athMax = true;
        }
        if ((i11 & 16) == 16) {
            pLCameraParametersPLCameraParametersMake.reverseRotation = true;
        }
        if ((i11 & 32) == 32) {
            pLCameraParametersPLCameraParametersMake.rotationSensitivity = true;
        }
        if ((i11 & 64) == 64) {
            pLCameraParametersPLCameraParametersMake.vLookAt = true;
        }
        if ((i11 & 128) == 128) {
            pLCameraParametersPLCameraParametersMake.hLookAt = true;
        }
        if ((i11 & 256) == 256) {
            pLCameraParametersPLCameraParametersMake.zoomLevels = true;
        }
        if ((i11 & 512) == 512) {
            pLCameraParametersPLCameraParametersMake.fovMin = true;
        }
        if ((i11 & 1024) == 1024) {
            pLCameraParametersPLCameraParametersMake.fovMax = true;
        }
        if ((i11 & 2048) == 2048) {
            pLCameraParametersPLCameraParametersMake.fovSensitivity = true;
        }
        if ((i11 & 4096) == 4096) {
            pLCameraParametersPLCameraParametersMake.fov = true;
        }
        return pLCameraParametersPLCameraParametersMake;
    }
}
