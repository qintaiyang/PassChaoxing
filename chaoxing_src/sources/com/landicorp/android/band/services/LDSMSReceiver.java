package com.landicorp.android.band.services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSMSReceiver extends BroadcastReceiver {
    OnSmsReceiveListener onSmsReceiveListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnSmsReceiveListener {
        void onReceive(String str, String str2);
    }

    public void setOnSmsReceiveListener(OnSmsReceiveListener onSmsReceiveListener) {
        this.onSmsReceiveListener = onSmsReceiveListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (Object obj : (Object[]) extras.get("pdus")) {
                SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) obj);
                System.out.println("number:" + smsMessageCreateFromPdu.getOriginatingAddress() + "   body:" + smsMessageCreateFromPdu.getDisplayMessageBody() + "  time:" + smsMessageCreateFromPdu.getTimestampMillis());
                OnSmsReceiveListener onSmsReceiveListener = this.onSmsReceiveListener;
                if (onSmsReceiveListener != null) {
                    onSmsReceiveListener.onReceive(smsMessageCreateFromPdu.getOriginatingAddress(), smsMessageCreateFromPdu.getDisplayMessageBody());
                }
            }
        }
    }
}
