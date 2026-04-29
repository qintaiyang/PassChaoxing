package com.landicorp.android.band.services;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.ContactsContract;
import android.telephony.PhoneStateListener;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDPhoneReminder extends PhoneStateListener {
    private boolean called = false;
    private Context context;
    private String incomingNumber;
    private int lastState;
    private long lastTime;
    private LDDeviceOperatorServices services;

    private void sendMissCall(int i11) {
        final byte b11 = 0;
        if (i11 != 0) {
            if (i11 == 1) {
                b11 = 1;
            } else if (i11 == 2) {
                b11 = 2;
            } else if (i11 == 3) {
                b11 = 3;
            }
        }
        new Thread() { // from class: com.landicorp.android.band.services.LDPhoneReminder.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                LDPhoneReminder.this.services.sendCallRemoved(b11);
            }
        }.start();
    }

    private String formatNumber(Context context, String str) {
        Log.e("phoneReminder", "incomingNumber is" + str);
        String[] strArr = {"display_name", "data1"};
        if (str == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 23 || context.getPackageManager().checkPermission("android.permission.READ_CONTACTS", context.getPackageName()) == 0) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, strArr, null, null, null);
                if (cursorQuery != null) {
                    for (int i11 = 0; i11 < cursorQuery.getCount(); i11++) {
                        cursorQuery.moveToPosition(i11);
                        int columnIndex = cursorQuery.getColumnIndex("display_name");
                        int columnIndex2 = cursorQuery.getColumnIndex("data1");
                        String string = cursorQuery.getString(columnIndex);
                        String string2 = cursorQuery.getString(columnIndex2);
                        if (!TextUtils.isEmpty(string2)) {
                            String strReplaceAll = string2.replaceAll("[^0-9]", "");
                            if (!TextUtils.isEmpty(strReplaceAll) && strReplaceAll.length() >= 8 && str.contains(strReplaceAll)) {
                                Log.e("phoneReminder", "number is" + string2 + " displayName is" + string);
                                cursorQuery.close();
                                return string;
                            }
                        }
                    }
                    cursorQuery.close();
                    return str;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return str;
            }
        }
        return str;
    }

    private void sendCallRemind() {
        new Thread() { // from class: com.landicorp.android.band.services.LDPhoneReminder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                LDPhoneReminder.this.services.sendCallRemind(LDPhoneReminder.this.incomingNumber);
            }
        }.start();
    }

    public LDPhoneReminder(LDDeviceOperatorServices lDDeviceOperatorServices) {
        this.services = lDDeviceOperatorServices;
        this.context = lDDeviceOperatorServices.getApplicationContext();
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i11, String str) {
        super.onCallStateChanged(i11, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2 && this.called) {
                    this.called = false;
                    sendMissCall(1);
                }
            } else {
                this.called = true;
                if (str == null) {
                    str = "";
                }
                this.incomingNumber = formatNumber(this.context, str);
                sendCallRemind();
            }
        } else if ((jCurrentTimeMillis - this.lastTime >= C23470c.f86893b || this.lastState == 0) && this.called) {
            this.called = false;
            sendMissCall(3);
        }
        this.lastState = i11;
        this.lastTime = jCurrentTimeMillis;
    }
}
