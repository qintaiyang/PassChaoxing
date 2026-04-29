package com.panoramagl.enumerations;

import com.panoramagl.structs.PLViewParameters;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLViewParameterType {
    public static final int PLViewParameterTypeAccelerometer = 8;
    public static final int PLViewParameterTypeAll = 31;
    public static final int PLViewParameterTypeInertia = 4;
    public static final int PLViewParameterTypeNone = 0;
    public static final int PLViewParameterTypeReset = 1;
    public static final int PLViewParameterTypeScrolling = 2;
    public static final int PLViewParameterTypeSensorialRotation = 16;

    public static PLViewParameters checkViewParametersWithStringMask(String str) {
        String[] strArrSplit = str.split("\\|");
        int i11 = 0;
        if (strArrSplit.length > 0) {
            HashMap map = new HashMap(7);
            map.put("none", 0);
            map.put("reset", 1);
            map.put("scrolling", 2);
            map.put("inertia", 4);
            map.put("accelerometer", 8);
            map.put("sensorialRotation", 16);
            map.put("all", 31);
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
        return checkViewParametersWithMask(i11);
    }

    public static PLViewParameters checkViewParametersWithMask(int i11) {
        PLViewParameters pLViewParametersPLViewParametersMake = PLViewParameters.PLViewParametersMake();
        if ((i11 & 1) == 1) {
            pLViewParametersPLViewParametersMake.reset = true;
        }
        if ((i11 & 2) == 2) {
            pLViewParametersPLViewParametersMake.scrolling = true;
        }
        if ((i11 & 4) == 4) {
            pLViewParametersPLViewParametersMake.inertia = true;
        }
        if ((i11 & 8) == 8) {
            pLViewParametersPLViewParametersMake.accelerometer = true;
        }
        if ((i11 & 16) == 16) {
            pLViewParametersPLViewParametersMake.sensorialRotation = true;
        }
        return pLViewParametersPLViewParametersMake;
    }
}
