package com.landicorp.android.band;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.landicorp.lklB3.HeathDataType;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDBandDataReceiver extends BroadcastReceiver {
    public static final String ACTION_BANDDATA = "com.landicorp.andoroid.ldlklbandcontroller.LDBandDataBroadCast";
    public static final String KEY_HEALTHDATA = "LANDI_BAND_HEALTH_DATA";
    public static final String KEY_STEP = "LANDI_BAND_STEP";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (LDBandControllerProxy.HealthDataChangelistener == null || (extras = intent.getExtras()) == null) {
            return;
        }
        int i11 = extras.getInt(KEY_STEP);
        if (i11 > 0) {
            LDBandControllerProxy.HealthDataChangelistener.onStepChange(i11);
        }
        ArrayList<Integer> integerArrayList = extras.getIntegerArrayList(KEY_HEALTHDATA);
        if (integerArrayList == null || integerArrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = integerArrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            for (HeathDataType heathDataType : HeathDataType.valuesCustom()) {
                if (iIntValue == heathDataType.ordinal()) {
                    arrayList.add(heathDataType);
                }
            }
        }
        LDBandControllerProxy.HealthDataChangelistener.onHeathDataChange(arrayList);
    }
}
