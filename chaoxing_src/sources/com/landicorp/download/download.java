package com.landicorp.download;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import anet.channel.entity.EventType;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.liu.comm.api.BluetoothLog;
import com.landicorp.liu.comm.api.CRC16;
import com.landicorp.liu.comm.api.DownloadCallback;
import com.landicorp.robert.comm.api.CommunicationCallBack;
import com.landicorp.robert.comm.api.CommunicationManagerBase;
import com.landicorp.utils.Util;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import kotlin.C35467d2;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class download implements CommunicationCallBack {
    public static final int BTFW = 8;
    public static final int CTRL = 0;
    private static final int DATA_READ = 2;
    public static final int DBCFG = 6;
    private static final String DEBUG_TAG = "download";
    public static final int DOWNLOAD_ERROR_BLUETOOTH_DISCONNECTED = -11;
    public static final int DOWNLOAD_ERROR_CLEAR_DEVICE_BUFFER_FAILED = -16;
    public static final int DOWNLOAD_ERROR_COM_MODE_NOT_DUPLEX = -17;
    public static final int DOWNLOAD_ERROR_DEVICE_NOT_OPEN = -6;
    public static final int DOWNLOAD_ERROR_EXCHANGE_ERROR_STATE = -10;
    public static final int DOWNLOAD_ERROR_FILEPATH_WRONG = -4;
    public static final int DOWNLOAD_ERROR_FILE_OPERATE_FAILED = -5;
    public static final int DOWNLOAD_ERROR_HANDSHARK_FAILED = -3;
    public static final int DOWNLOAD_ERROR_HANDSHARK_TIMEOUT = -12;
    public static final int DOWNLOAD_ERROR_IS_DOWNLOADING_STATE = -7;
    public static final int DOWNLOAD_ERROR_NOT_FIND_MATCH_FILE = -18;
    public static final int DOWNLOAD_ERROR_NOT_SURPPORT_FILE_TYPE = -1;
    public static final int DOWNLOAD_ERROR_NOT_SURPPORT_FILE_TYPE_IN_UNS = -2;
    public static final int DOWNLOAD_ERROR_NO_RESPOND_ACK = -8;
    public static final int DOWNLOAD_ERROR_SUSPEND_FAILED = -15;
    public static final int DOWNLOAD_ERROR_SUSPEND_OK = -14;
    public static final int DOWNLOAD_ERROR_UNKNOWN_ERROR = -100;
    public static final int DOWNLOAD_ERROR_UNS_FILE_CRC_ERROR = -13;
    public static final int DOWNLOAD_ERROR_WRONG_FRAM = -9;
    private static final int ERROR_HAPPEN = 3;
    public static final int FONT = 4;

    /* renamed from: GM */
    public static final int f108347GM = 9;
    public static final int NEWLAND = 50;
    public static final int NO_SUPPORT = 51;
    public static final int PARA = 2;
    public static final int PROMPT = 7;
    private static final int SEND_OK = 1;
    public static final int UNS = 3;
    public static final int USCFG = 5;
    public static final int USER = 1;
    private boolean bAbroadVersion = false;
    private final int SECTOR_SIZE = 4096;
    private final int BULK_SIZE = 1024;
    private final int DOWNLOAD_VENDOR_LANDI = 0;
    private final int DOWNLOAD_VENDOR_NEWLAND = 1;
    private int downloadVendor = 0;
    private DownloadCallback dlCallback_temp = null;
    private List<Byte> dataArray = new ArrayList();
    private byte[] downloadRcvData = new byte[512];
    private ConditionVariable mDataReadCondition = null;
    private ConditionVariable mSendOkCondition = null;
    private notifyEventThread mNotifyEventThread = null;
    private Handler mNotifyEventHandler = null;
    private int error = 0;
    private int downloadRcvLen = 0;
    private boolean bDownloadClear = false;
    private boolean bDownloadSuspend = false;
    private int tempValue1 = 0;
    private int tempValue2 = 0;
    private byte[] downloadFinishData = {96, 85, 85, 85, 85};
    private boolean isUnsFileDownload = false;
    private int AllFileTotalFrame = 0;
    private int currentDownloadFrame = 0;
    private int sendTimeout = 3000;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class notifyEventThread extends Thread {
        private notifyEventThread() {
        }

        public /* synthetic */ notifyEventThread(download downloadVar, notifyEventThread notifyeventthread) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            download.this.mNotifyEventHandler = new Handler() { // from class: com.landicorp.download.download.notifyEventThread.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    BluetoothLog.m114698w("download", "NotifyEventHandler--handle event=:" + message.what);
                    int i11 = message.what;
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                BluetoothLog.m114698w("download", "NotifyEventHandler--error happen,errorCode=" + message.arg1);
                                download.this.error = message.arg1;
                                download.this.mSendOkCondition.open();
                            }
                        } else {
                            BluetoothLog.m114698w("download", "NotifyEventHandler--received data, len=:" + message.arg1);
                            byte[] bArr = (byte[]) message.obj;
                            for (int i12 = 0; i12 < bArr.length; i12++) {
                                download.this.downloadRcvData[i12] = bArr[i12];
                            }
                            download.this.downloadRcvLen = message.arg1;
                            download.this.mDataReadCondition.open();
                        }
                    } else {
                        BluetoothLog.m114698w("download", "NotifyEventHandler--send ok");
                        download.this.mSendOkCondition.open();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
            Looper.loop();
        }
    }

    private void downLoad_Abroad(CommunicationManagerBase communicationManagerBase, String str, DownloadCallback downloadCallback) throws InterruptedException, IOException {
        boolean z11;
        String str2;
        this.dlCallback_temp = downloadCallback;
        int i11 = 0;
        this.downloadRcvLen = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.downloadRcvData;
            if (i12 >= bArr.length) {
                break;
            }
            bArr[i12] = 0;
            i12++;
            i11 = 0;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                int iAvailable = fileInputStream.available();
                byte[] bArr2 = new byte[iAvailable];
                try {
                    int i13 = fileInputStream.read(bArr2);
                    if (i13 != iAvailable) {
                        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "file size!=readLen,size=" + iAvailable + ",readLen=" + i13);
                        this.dataArray.clear();
                        this.downloadRcvLen = i11;
                        try {
                            fileInputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                        new Thread() { // from class: com.landicorp.download.download.11
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (download.this.dlCallback_temp != null) {
                                    download.this.dlCallback_temp.onDownloadError(-5);
                                }
                            }
                        }.start();
                        return;
                    }
                    if (i13 < 16) {
                        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
                        this.dataArray.clear();
                        this.downloadRcvLen = i11;
                        try {
                            fileInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                        new Thread() { // from class: com.landicorp.download.download.12
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (download.this.dlCallback_temp != null) {
                                    download.this.dlCallback_temp.onDownloadError(-1);
                                }
                            }
                        }.start();
                        return;
                    }
                    try {
                        fileInputStream.close();
                        byte[] bArr3 = new byte[16];
                        int i14 = 0;
                        while (i14 < 16) {
                            bArr3[i14] = bArr2[i14];
                            i14++;
                            i11 = 0;
                        }
                        try {
                            str2 = new String(bArr3, new String("UTF-8"));
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "fileTypeString=" + str2);
                        } catch (UnsupportedEncodingException e13) {
                            e13.printStackTrace();
                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "UnsupportedEncodingException");
                        }
                        if (!str2.contains("LANDI-UNS")) {
                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "no surport type");
                            this.dataArray.clear();
                            this.downloadRcvLen = i11;
                            new Thread() { // from class: com.landicorp.download.download.14
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-1);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is UNS file");
                        String str3 = "onSendOk not called, failed";
                        long j11 = 3000;
                        if (this.bDownloadClear) {
                            BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "clear device buffer");
                            this.dataArray.clear();
                            this.dataArray.add((byte) 48);
                            this.dataArray.add((byte) 67);
                            this.downloadRcvLen = i11;
                            int i15 = 0;
                            while (true) {
                                byte[] bArr4 = this.downloadRcvData;
                                if (i15 >= bArr4.length) {
                                    break;
                                }
                                bArr4[i15] = 0;
                                i15++;
                                j11 = 3000;
                            }
                            communicationManagerBase.exchangeData(this.dataArray, j11, this);
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
                            boolean zBlock = this.mSendOkCondition.block(j11);
                            this.mSendOkCondition.close();
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                            if (!zBlock || this.error != 0) {
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called, failed");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                this.bDownloadClear = false;
                                new Thread() { // from class: com.landicorp.download.download.15
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-16);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition block");
                            boolean zBlock2 = this.mDataReadCondition.block(10000L);
                            this.mDataReadCondition.close();
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition close");
                            if (!zBlock2) {
                                BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "read data timeout");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                this.bDownloadClear = false;
                                new Thread() { // from class: com.landicorp.download.download.16
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-16);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            byte[] bArr5 = this.downloadRcvData;
                            if (bArr5[0] != 48 || bArr5[1] != 5) {
                                BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "clear device buf failed");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                this.bDownloadClear = false;
                                new Thread() { // from class: com.landicorp.download.download.17
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-16);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "clear device buf successful");
                        }
                        short crc = new CRC16().getCrc(bArr2);
                        byte b11 = (byte) (crc & 255);
                        byte b12 = (byte) ((crc >> 8) & 255);
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "cac_uns_CRC16_hi=" + (b12 & 255) + ",cac_uns_CRC16_low=" + (b11 & 255) + ",cac_uns_CRC16=" + (crc & C35467d2.f133506d));
                        int i16 = (iAvailable + EventType.ALL) / 4096;
                        byte[] bArr6 = new byte[20];
                        bArr6[0] = ISO7816.INS_MANAGE_CHANNEL;
                        bArr6[1] = b12;
                        bArr6[2] = b11;
                        bArr6[3] = (byte) ((iAvailable >> 24) & 255);
                        bArr6[4] = (byte) ((iAvailable >> 16) & 255);
                        bArr6[5] = (byte) ((iAvailable >> 8) & 255);
                        bArr6[6] = (byte) (iAvailable & 255);
                        byte b13 = 6;
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "size=" + iAvailable + ",data[3]=" + (bArr6[3] & 255) + ",data[4]=" + (bArr6[4] & 255) + ",data[5]=" + (bArr6[5] & 255) + ",data[6]=" + (bArr6[6] & 255));
                        this.dataArray.clear();
                        int i17 = 0;
                        while (i17 < 7) {
                            byte[] bArr7 = bArr6;
                            this.dataArray.add(Byte.valueOf(bArr7[i17]));
                            i17++;
                            str3 = str3;
                            i16 = i16;
                            iAvailable = iAvailable;
                            b13 = 6;
                            bArr6 = bArr7;
                        }
                        this.downloadRcvLen = 0;
                        int i18 = 0;
                        while (true) {
                            byte[] bArr8 = this.downloadRcvData;
                            if (i18 >= bArr8.length) {
                                break;
                            }
                            bArr8[i18] = 0;
                            i18++;
                            str3 = str3;
                            iAvailable = iAvailable;
                            b13 = 6;
                        }
                        String str4 = str3;
                        communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
                        boolean zBlock3 = this.mSendOkCondition.block(3000L);
                        this.mSendOkCondition.close();
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                        if (!zBlock3 || this.error != 0) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called,failed");
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.18
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition block");
                        boolean zBlock4 = this.mDataReadCondition.block(10000L);
                        this.mDataReadCondition.close();
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition close");
                        if (!zBlock4) {
                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "read data timeout");
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.19
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        byte[] bArr9 = this.downloadRcvData;
                        if (bArr9[0] != 112) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x70");
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.20
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        byte b14 = bArr9[1];
                        byte b15 = bArr9[2];
                        int i19 = (bArr9[4] & 255) + ((bArr9[3] * 256) & 65280);
                        if (i19 == 65535) {
                            i19 = 0;
                        }
                        int i21 = iAvailable;
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + " rcv_CRC16_hi = " + ((int) b14) + ",rcv_CRC16_low=" + ((int) b15) + ",rcvFrameno=" + i19);
                        if (b12 == b14 && b11 == b15) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + " receive crc==send crc");
                            z11 = false;
                        } else {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + " receive crc!=send crc");
                            z11 = true;
                        }
                        this.dataArray.clear();
                        this.dataArray.add(Byte.valueOf(b13));
                        this.dataArray.add((byte) 66);
                        this.downloadRcvLen = 0;
                        int i22 = 0;
                        while (true) {
                            byte[] bArr10 = this.downloadRcvData;
                            if (i22 >= bArr10.length) {
                                break;
                            }
                            bArr10[i22] = 0;
                            i22++;
                            z11 = z11;
                        }
                        communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
                        boolean zBlock5 = this.mSendOkCondition.block(3000L);
                        this.mSendOkCondition.close();
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                        if (!zBlock5 || this.error != 0) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + str4);
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.21
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition block");
                        boolean zBlock6 = this.mDataReadCondition.block(10000L);
                        this.mDataReadCondition.close();
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition close");
                        if (!zBlock6) {
                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "read data timeout");
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.22
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        byte[] bArr11 = this.downloadRcvData;
                        if (bArr11[0] != 6 || bArr11[1] != 66) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "hand shake failed,downloadRcvData[0]!=0x06||downloadRcvData[1]!=B");
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.23
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        try {
                            Thread.sleep(100L);
                            byte[] bArr12 = new byte[1024];
                            byte[] bArr13 = new byte[1028];
                            int i23 = i21;
                            int i24 = 0;
                            int i25 = 0;
                            while (i24 < i16) {
                                String str5 = str4;
                                int i26 = i21;
                                boolean z12 = z11;
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "totalFrame=" + i16 + ",rcvFrameno=" + i19 + ",i=" + i24);
                                int i27 = 0;
                                while (i27 < 4096) {
                                    if (this.bDownloadSuspend) {
                                        if (downloadSuspend_internal(communicationManagerBase) == 0) {
                                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + " downLoadSuspend ok");
                                            new Thread() { // from class: com.landicorp.download.download.25
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (download.this.dlCallback_temp != null) {
                                                        download.this.dlCallback_temp.onDownloadError(-14);
                                                    }
                                                }
                                            }.start();
                                        } else {
                                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "downLoadSuspend failed");
                                            new Thread() { // from class: com.landicorp.download.download.26
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (download.this.dlCallback_temp != null) {
                                                        download.this.dlCallback_temp.onDownloadError(-15);
                                                    }
                                                }
                                            }.start();
                                        }
                                        this.dataArray.clear();
                                        this.downloadRcvLen = 0;
                                        this.bDownloadSuspend = false;
                                        return;
                                    }
                                    int i28 = i23 > 1024 ? 1024 : i23;
                                    int i29 = i16;
                                    int i31 = i26;
                                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "h=0,sendLen=" + i25 + ",sendLeft=" + i23);
                                    int i32 = 0;
                                    while (i32 < i28) {
                                        bArr12[i32] = bArr2[i32 + i25];
                                        i32++;
                                        i19 = i19;
                                    }
                                    int i33 = i25 + i32;
                                    int i34 = i31 - i33;
                                    if (z12 || i24 >= i19) {
                                        bArr13[0] = (byte) (i24 / 256);
                                        bArr13[1] = (byte) (i24 % 256);
                                        if (i27 == 3072 || i32 < 1024) {
                                            bArr13[2] = Byte.MIN_VALUE;
                                        } else {
                                            bArr13[2] = 0;
                                        }
                                        bArr13[3] = 0;
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "sendData[2]=" + ((int) bArr13[2]) + ",sendData[3]=" + ((int) bArr13[3]) + ",realsize=" + i32);
                                        System.arraycopy(bArr12, 0, bArr13, 4, i32);
                                        this.dataArray.clear();
                                        int i35 = 0;
                                        while (i35 < i32 + 4) {
                                            this.dataArray.add(Byte.valueOf(bArr13[i35]));
                                            i35++;
                                            i19 = i19;
                                        }
                                        communicationManagerBase.exchangeData(this.dataArray, this.sendTimeout, this);
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
                                        boolean zBlock7 = this.mSendOkCondition.block((long) this.sendTimeout);
                                        this.mSendOkCondition.close();
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                                        if (!zBlock7 || this.error != 0) {
                                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + str5);
                                            this.dataArray.clear();
                                            this.downloadRcvLen = 0;
                                            new Thread() { // from class: com.landicorp.download.download.27
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (download.this.dlCallback_temp != null) {
                                                        download.this.dlCallback_temp.onDownloadError(-100);
                                                    }
                                                }
                                            }.start();
                                            return;
                                        }
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                                        try {
                                            Thread.sleep(30L);
                                        } catch (InterruptedException e14) {
                                            e14.printStackTrace();
                                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad IOException");
                                            this.dataArray.clear();
                                            this.downloadRcvLen = 0;
                                            new Thread() { // from class: com.landicorp.download.download.28
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (download.this.dlCallback_temp != null) {
                                                        download.this.dlCallback_temp.onDownloadError(-100);
                                                    }
                                                }
                                            }.start();
                                            return;
                                        }
                                    }
                                    i27 += 1024;
                                    i25 = i33;
                                    i23 = i34;
                                    i16 = i29;
                                    i26 = i31;
                                }
                                if (z12 || i24 >= i19) {
                                    this.tempValue1 = i24;
                                    this.tempValue2 = i16;
                                    new Thread() { // from class: com.landicorp.download.download.29
                                        @Override // java.lang.Thread, java.lang.Runnable
                                        public void run() {
                                            if (download.this.dlCallback_temp != null) {
                                                int i36 = download.this.tempValue1;
                                                download.this.dlCallback_temp.onDownloadProgress(i36 + 1, download.this.tempValue2);
                                            }
                                        }
                                    }.start();
                                }
                                i24++;
                                z11 = z12;
                                i21 = i26;
                                str4 = str5;
                            }
                            if (i24 != i16) {
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "Download failed--" + i24 + " files downloaded");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                new Thread() { // from class: com.landicorp.download.download.34
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            this.dataArray.clear();
                            int i36 = 0;
                            while (true) {
                                byte[] bArr14 = this.downloadFinishData;
                                if (i36 >= bArr14.length) {
                                    break;
                                }
                                this.dataArray.add(Byte.valueOf(bArr14[i36]));
                                i36++;
                            }
                            this.downloadRcvLen = 0;
                            int i37 = 0;
                            while (true) {
                                byte[] bArr15 = this.downloadRcvData;
                                if (i37 >= bArr15.length) {
                                    break;
                                }
                                bArr15[i37] = 0;
                                i37++;
                            }
                            int i38 = i21;
                            long j12 = (long) (i38 * 0.04d);
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "size=" + i38 + ",timeout=" + (6000 + j12));
                            communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(Util.getMethodLine()));
                            sb2.append("mSendOkCondition block");
                            BluetoothLog.m114698w("download", sb2.toString());
                            boolean zBlock8 = this.mSendOkCondition.block(3000L);
                            this.mSendOkCondition.close();
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                            if (!zBlock8 || this.error != 0) {
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + str4);
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                new Thread() { // from class: com.landicorp.download.download.30
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                            boolean zBlock9 = this.mDataReadCondition.block(j12 + 6005);
                            this.mDataReadCondition.close();
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDownLoadCondition close");
                            if (!zBlock9) {
                                BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "DOWNLOAD_TIMEOUT");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                new Thread() { // from class: com.landicorp.download.download.31
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            byte[] bArr16 = this.downloadRcvData;
                            if (bArr16[0] != 96 || bArr16[1] != 5) {
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "download failed,downloadRcvData[0]!=0x60||downloadRcvData[1]!=0x05");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                new Thread() { // from class: com.landicorp.download.download.32
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "Download successful");
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.33
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadComplete();
                                    }
                                }
                            }.start();
                            communicationManagerBase.closeResource();
                        } catch (InterruptedException e15) {
                            e15.printStackTrace();
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad IOException");
                            this.dataArray.clear();
                            this.downloadRcvLen = 0;
                            new Thread() { // from class: com.landicorp.download.download.24
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-100);
                                    }
                                }
                            }.start();
                        }
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "is.close() failed--IOException--11--");
                        this.dataArray.clear();
                        this.downloadRcvLen = 0;
                        new Thread() { // from class: com.landicorp.download.download.13
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (download.this.dlCallback_temp != null) {
                                    download.this.dlCallback_temp.onDownloadError(-5);
                                }
                            }
                        }.start();
                    }
                } catch (IOException e17) {
                    e17.printStackTrace();
                    BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "is.read failed--IOException--");
                    this.dataArray.clear();
                    this.downloadRcvLen = 0;
                    try {
                        fileInputStream.close();
                    } catch (IOException e18) {
                        e18.printStackTrace();
                    }
                    new Thread() { // from class: com.landicorp.download.download.10
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            if (download.this.dlCallback_temp != null) {
                                download.this.dlCallback_temp.onDownloadError(-5);
                            }
                        }
                    }.start();
                }
            } catch (IOException e19) {
                e19.printStackTrace();
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad IOException--1");
                this.dataArray.clear();
                this.downloadRcvLen = 0;
                try {
                    fileInputStream.close();
                } catch (IOException e21) {
                    e21.printStackTrace();
                }
                new Thread() { // from class: com.landicorp.download.download.9
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (download.this.dlCallback_temp != null) {
                            download.this.dlCallback_temp.onDownloadError(-5);
                        }
                    }
                }.start();
            }
        } catch (FileNotFoundException e22) {
            e22.printStackTrace();
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException--1");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            new Thread() { // from class: com.landicorp.download.download.8
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-4);
                    }
                }
            }.start();
        }
    }

    private void downLoad_old(CommunicationManagerBase communicationManagerBase, String str, DownloadCallback downloadCallback) throws IOException {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        this.downloadVendor = 0;
        this.dlCallback_temp = downloadCallback;
        if (str.endsWith("NLP") || str.endsWith("nlp")) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "newLand download--0");
            this.downloadVendor = 1;
        }
        byte[] bArrFile2Bytes = file2Bytes(str);
        int length = bArrFile2Bytes.length;
        if (length != 1) {
            if (length >= 16) {
                downLoad_old(communicationManagerBase, bArrFile2Bytes, downloadCallback);
                return;
            }
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
            new Thread() { // from class: com.landicorp.download.download.37
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-1);
                    }
                }
            }.start();
            return;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException");
        byte b11 = bArrFile2Bytes[0];
        if (b11 == 1) {
            new Thread() { // from class: com.landicorp.download.download.35
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-4);
                    }
                }
            }.start();
        } else {
            if (b11 != 2) {
                return;
            }
            new Thread() { // from class: com.landicorp.download.download.36
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-5);
                    }
                }
            }.start();
        }
    }

    public void downLoad(CommunicationManagerBase communicationManagerBase, String str, DownloadCallback downloadCallback) throws InterruptedException, IOException {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad(mManager, path, dlCB) begin");
        this.dlCallback_temp = downloadCallback;
        if (!communicationManagerBase.isConnected()) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "device is not open");
            new Thread() { // from class: com.landicorp.download.download.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        if (communicationManagerBase.getCommunicationMode() != 1) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "Communication Mode is not MODE_DUPLEX");
            new Thread() { // from class: com.landicorp.download.download.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-17);
                    }
                }
            }.start();
            return;
        }
        if (communicationManagerBase.getDeviceCommunicationChannel() == CommunicationManagerBase.DeviceCommunicationChannel.AUDIOJACK) {
            this.sendTimeout = 25000;
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "sendTimeout=" + this.sendTimeout);
        } else {
            this.sendTimeout = 3000;
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "sendTimeout=" + this.sendTimeout);
        }
        this.error = 0;
        this.mDataReadCondition = new ConditionVariable();
        this.mSendOkCondition = new ConditionVariable();
        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "creat receiveDataThread");
        notifyEventThread notifyeventthread = new notifyEventThread(this, null);
        this.mNotifyEventThread = notifyeventthread;
        notifyeventthread.start();
        if (!this.bAbroadVersion) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "bAbroadVersion=false,old protocal");
            downLoad_old(communicationManagerBase, str, downloadCallback);
            exitNotifyEventThread();
            return;
        }
        this.dataArray.clear();
        this.dataArray.add(Byte.MIN_VALUE);
        int i11 = 0;
        while (true) {
            byte[] bArr = this.downloadRcvData;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.downloadRcvLen = 0;
        communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
        boolean zBlock = this.mSendOkCondition.block(3000L);
        this.mSendOkCondition.close();
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
        if (!zBlock || this.error != 0) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called,failed...");
            exitNotifyEventThread();
            new Thread() { // from class: com.landicorp.download.download.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        if (download.this.error == 20) {
                            download.this.dlCallback_temp.onDownloadError(-11);
                        } else {
                            download.this.dlCallback_temp.onDownloadError(-3);
                        }
                    }
                }
            }.start();
            return;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition block");
        boolean zBlock2 = this.mDataReadCondition.block(3000L);
        this.mDataReadCondition.close();
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition close");
        if (!zBlock2) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "old protocal");
            downLoad_old(communicationManagerBase, str, downloadCallback);
            exitNotifyEventThread();
            return;
        }
        if (this.downloadRcvLen < 2) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "downloadRcvLen<2");
            exitNotifyEventThread();
            new Thread() { // from class: com.landicorp.download.download.4
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-3);
                    }
                }
            }.start();
            return;
        }
        byte[] bArr2 = this.downloadRcvData;
        byte b11 = bArr2[0];
        byte b12 = bArr2[1];
        if (b11 == 128 || b12 == 1) {
            downLoad_Abroad(communicationManagerBase, str, downloadCallback);
            exitNotifyEventThread();
            return;
        }
        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "(tmprcv1!=0x80)&&(tmprcv2!=0x01)");
        exitNotifyEventThread();
        new Thread() { // from class: com.landicorp.download.download.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (download.this.dlCallback_temp != null) {
                    download.this.dlCallback_temp.onDownloadError(-3);
                }
            }
        }.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0539 A[LOOP:5: B:111:0x04a2->B:121:0x0539, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int downLoadSingleFile(CommunicationManagerBase communicationManagerBase, byte[] bArr, int i11, int i12) throws InterruptedException {
        byte b11;
        int i13;
        byte[] bArr2;
        boolean zBlock;
        byte[] bArr3 = bArr;
        int i14 = i12;
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "begin,type=" + i11);
        int i15 = 0;
        this.downloadRcvLen = 0;
        int i16 = 0;
        while (true) {
            byte[] bArr4 = this.downloadRcvData;
            if (i16 >= bArr4.length) {
                break;
            }
            bArr4[i16] = 0;
            i16++;
            bArr3 = bArr;
            i14 = i12;
            i15 = 0;
        }
        this.dataArray.clear();
        this.dataArray.add((byte) 80);
        if (i11 == 0) {
            this.dataArray.add((byte) 67);
        } else if (i11 == 1) {
            this.dataArray.add((byte) 85);
        } else if (i11 == 2) {
            this.dataArray.add((byte) 80);
        } else if (i11 == 4) {
            this.dataArray.add((byte) 68);
        } else if (i11 == 5) {
            this.dataArray.add(Byte.valueOf(InterfaceC3877j.a.f7836i0));
        } else if (i11 == 6) {
            this.dataArray.add(Byte.valueOf(InterfaceC3877j.a.f7838j0));
        } else if (i11 == 7) {
            this.dataArray.add(Byte.valueOf(ASN1.TAG_ApplIdentifier));
        } else if (i11 == 8) {
            this.dataArray.add(Byte.valueOf(ASN1.TAG_ApplPath));
        } else if (i11 == 9) {
            this.dataArray.add((byte) 73);
        } else {
            if (i11 != 50 && i11 != 51) {
                BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "no surport type");
                this.dataArray.clear();
                this.downloadRcvLen = 0;
                new Thread() { // from class: com.landicorp.download.download.49
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (download.this.dlCallback_temp != null) {
                            download.this.dlCallback_temp.onDownloadError(-1);
                        }
                    }
                }.start();
                return -1;
            }
            this.dataArray.add((byte) 78);
        }
        communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
        boolean zBlock2 = this.mSendOkCondition.block(3000L);
        this.mSendOkCondition.close();
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
        if (!zBlock2 || this.error != 0) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called, failed");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            new Thread() { // from class: com.landicorp.download.download.50
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition block");
        boolean zBlock3 = this.mDataReadCondition.block(10000L);
        this.mDataReadCondition.close();
        char c11 = 1;
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition close");
        if (!zBlock3) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "read data timeout");
            this.dataArray.clear();
            this.downloadRcvLen = i15;
            new Thread() { // from class: com.landicorp.download.download.51
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        byte[] bArr5 = this.downloadRcvData;
        if (bArr5[i15] != 80) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x50");
            this.dataArray.clear();
            this.downloadRcvLen = i15;
            new Thread() { // from class: com.landicorp.download.download.52
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        byte b12 = bArr5[1];
        byte b13 = bArr5[2];
        int i17 = ((bArr5[3] * 256) & 65280) + (bArr5[4] & 255);
        if (i17 == 65535) {
            i17 = 0;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + " rcv_CRC16_hi = " + ((int) b12) + ",rcv_CRC16_low=" + ((int) b13) + ",rcvFrameno=" + i17);
        this.dataArray.clear();
        byte[] bArr6 = new byte[20];
        bArr6[0] = 6;
        short crc = new CRC16().getCrc(bArr3);
        byte b14 = (byte) (crc & 255);
        byte b15 = (byte) ((crc >> 8) & 255);
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "data_CRC16 = " + (65535 & crc) + ",data_CRC16_hi=" + (b15 & 255) + ",data_CRC16_low=" + (b14 & 255));
        boolean z11 = (b15 == b12 && b14 == b13) ? false : true;
        bArr6[1] = b15;
        bArr6[2] = b14;
        int i18 = (i14 + EventType.ALL) / 4096;
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + " size = " + i14 + ",totalframe=" + i18 + ",rcvFrameno=" + i17);
        bArr6[3] = (byte) ((i14 >> 24) & 255);
        bArr6[4] = (byte) ((i14 >> 16) & 255);
        bArr6[5] = (byte) ((i14 >> 8) & 255);
        bArr6[6] = (byte) (i14 & 255);
        int i19 = 0;
        while (i19 < 7) {
            this.dataArray.add(Byte.valueOf(bArr6[i19]));
            i19++;
            i14 = i12;
            i18 = i18;
            z11 = z11;
            c11 = 1;
        }
        communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
        boolean zBlock4 = this.mSendOkCondition.block(3000L);
        this.mSendOkCondition.close();
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
        if (!zBlock4 || this.error != 0) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called,failed");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            new Thread() { // from class: com.landicorp.download.download.53
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition block");
        boolean zBlock5 = this.mDataReadCondition.block(10000L);
        this.mDataReadCondition.close();
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition close");
        if (!zBlock5) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "read data timeout");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            new Thread() { // from class: com.landicorp.download.download.54
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        if (this.downloadRcvData[0] != 6) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "hand shake failed,tmprcv!=0x06");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            new Thread() { // from class: com.landicorp.download.download.55
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-3);
                    }
                }
            }.start();
            return -1;
        }
        try {
            Thread.sleep(100L);
            byte[] bArr7 = new byte[1024];
            byte[] bArr8 = new byte[1028];
            int i21 = i14;
            int i22 = 0;
            int i23 = 0;
            while (i22 < i18) {
                boolean z12 = z11;
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "totalFrame=" + i18 + ",rcvFrameno=" + i17 + ",i=" + i22);
                int i24 = 0;
                while (i24 < 4096) {
                    int i25 = i21 > 1024 ? 1024 : i21;
                    int i26 = i18;
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + " h=0,sendLen=" + i23 + ",sendLeft=" + i21);
                    int i27 = 0;
                    while (i27 < i25) {
                        bArr7[i27] = bArr[i27 + i23];
                        i27++;
                        c11 = 1;
                    }
                    i23 += i27;
                    i21 = i12 - i23;
                    if ((z12 || i22 >= i17) && i27 > 0) {
                        bArr8[0] = (byte) (i22 / 256);
                        bArr8[c11] = (byte) (i22 % 256);
                        if (i24 == 3072 || i27 < 1024) {
                            b11 = 1;
                        } else {
                            b11 = 1;
                            if (i21 >= 1) {
                                bArr8[2] = 0;
                            }
                            bArr8[3] = 0;
                            System.arraycopy(bArr7, 0, bArr8, 4, i27);
                            this.dataArray.clear();
                            i13 = 0;
                            while (i13 < i27 + 4) {
                                this.dataArray.add(Byte.valueOf(bArr8[i13]));
                                i13++;
                                bArr7 = bArr7;
                            }
                            bArr2 = bArr7;
                            communicationManagerBase.exchangeData(this.dataArray, this.sendTimeout, this);
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
                            zBlock = this.mSendOkCondition.block((long) this.sendTimeout);
                            this.mSendOkCondition.close();
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                            if (zBlock || this.error != 0) {
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called,failed");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                new Thread() { // from class: com.landicorp.download.download.57
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-100);
                                        }
                                    }
                                }.start();
                                return -1;
                            }
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                        }
                        bArr8[2] = b11;
                        bArr8[3] = 0;
                        System.arraycopy(bArr7, 0, bArr8, 4, i27);
                        this.dataArray.clear();
                        i13 = 0;
                        while (i13 < i27 + 4) {
                        }
                        bArr2 = bArr7;
                        communicationManagerBase.exchangeData(this.dataArray, this.sendTimeout, this);
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
                        zBlock = this.mSendOkCondition.block((long) this.sendTimeout);
                        this.mSendOkCondition.close();
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                        if (zBlock) {
                        }
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called,failed");
                        this.dataArray.clear();
                        this.downloadRcvLen = 0;
                        new Thread() { // from class: com.landicorp.download.download.57
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (download.this.dlCallback_temp != null) {
                                    download.this.dlCallback_temp.onDownloadError(-100);
                                }
                            }
                        }.start();
                        return -1;
                    }
                    bArr2 = bArr7;
                    i24 += 1024;
                    i18 = i26;
                    bArr7 = bArr2;
                    c11 = 1;
                }
                if (z12 || i22 >= i17) {
                    if (this.isUnsFileDownload) {
                        this.tempValue1 = i22;
                        this.tempValue2 = this.currentDownloadFrame;
                        new Thread() { // from class: com.landicorp.download.download.58
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (download.this.dlCallback_temp != null) {
                                    int i28 = download.this.tempValue1;
                                    int i29 = download.this.tempValue2;
                                    download.this.dlCallback_temp.onDownloadProgress(i28 + 1 + i29, download.this.AllFileTotalFrame);
                                }
                            }
                        }.start();
                    } else {
                        this.tempValue1 = i22;
                        this.tempValue2 = i18;
                        new Thread() { // from class: com.landicorp.download.download.59
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (download.this.dlCallback_temp != null) {
                                    int i28 = download.this.tempValue1;
                                    download.this.dlCallback_temp.onDownloadProgress(i28 + 1, download.this.tempValue2);
                                }
                            }
                        }.start();
                    }
                }
                i22++;
                z11 = z12;
            }
            return i22 == i18 ? 0 : -1;
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad IOException");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            new Thread() { // from class: com.landicorp.download.download.56
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-100);
                    }
                }
            }.start();
            return -1;
        }
    }

    private void downLoad_cfg(CommunicationManagerBase communicationManagerBase, String str, DownloadCallback downloadCallback, String str2) throws IOException {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        this.downloadVendor = 0;
        this.dlCallback_temp = downloadCallback;
        if (str.endsWith("NLP") || str.endsWith("nlp")) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "newLand download--0");
            this.downloadVendor = 1;
        }
        byte[] bArrFile2Bytes = file2Bytes(str);
        int length = bArrFile2Bytes.length;
        if (length == 1) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException");
            byte b11 = bArrFile2Bytes[0];
            if (b11 == 1) {
                new Thread() { // from class: com.landicorp.download.download.45
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (download.this.dlCallback_temp != null) {
                            download.this.dlCallback_temp.onDownloadError(-4);
                        }
                    }
                }.start();
                return;
            } else {
                if (b11 != 2) {
                    return;
                }
                new Thread() { // from class: com.landicorp.download.download.46
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (download.this.dlCallback_temp != null) {
                            download.this.dlCallback_temp.onDownloadError(-5);
                        }
                    }
                }.start();
                return;
            }
        }
        if (length < 16) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "fileLen<16, no surport this file");
            new Thread() { // from class: com.landicorp.download.download.47
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-1);
                    }
                }
            }.start();
            return;
        }
        byte[] bArrUnsFileFilter = unsFileFilter(bArrFile2Bytes, str2);
        if (bArrUnsFileFilter.length != 1 || bArrUnsFileFilter[0] != 1) {
            downLoad_old(communicationManagerBase, bArrUnsFileFilter, downloadCallback);
            return;
        }
        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "NOT_FIND_MATCH_FILE");
        new Thread() { // from class: com.landicorp.download.download.48
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (download.this.dlCallback_temp != null) {
                    download.this.dlCallback_temp.onDownloadError(-18);
                }
            }
        }.start();
    }

    private int downloadSuspend_internal(CommunicationManagerBase communicationManagerBase) {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "download suspend");
        byte[] bArr = new byte[20];
        bArr[0] = -1;
        bArr[1] = -1;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = 83;
        this.dataArray.clear();
        for (int i11 = 0; i11 < 5; i11++) {
            this.dataArray.add(Byte.valueOf(bArr[i11]));
        }
        this.downloadRcvLen = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = this.downloadRcvData;
            if (i12 >= bArr2.length) {
                break;
            }
            bArr2[i12] = 0;
            i12++;
        }
        communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
        boolean zBlock = this.mSendOkCondition.block(3000L);
        this.mSendOkCondition.close();
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
        if (!zBlock || this.error != 0) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called, failed");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            return -1;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition block");
        boolean zBlock2 = this.mDataReadCondition.block(10000L);
        this.mDataReadCondition.close();
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDataReadCondition close");
        if (!zBlock2) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "read data timeout");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            return -1;
        }
        byte[] bArr3 = this.downloadRcvData;
        if (bArr3[0] == 6 && bArr3[1] == 83) {
            return 0;
        }
        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "downloadRcvData[0]!=0x06||downloadRcvData[1]!='S'");
        return -1;
    }

    private void exitNotifyEventThread() {
        Handler handler = this.mNotifyEventHandler;
        if (handler != null) {
            handler.removeMessages(0);
            this.mNotifyEventHandler.getLooper().quit();
            this.mNotifyEventHandler = null;
            this.mNotifyEventThread = null;
        }
    }

    private byte[] file2Bytes(String str) throws IOException {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "filePath=" + str);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                int iAvailable = fileInputStream.available();
                byte[] bArr = new byte[iAvailable];
                try {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 == iAvailable) {
                        try {
                            fileInputStream.close();
                            return bArr;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + " is.close() failed--IOException--");
                            return new byte[]{2};
                        }
                    }
                    BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + " file size!=readLen,size=" + iAvailable + ",readLen=" + i11);
                    try {
                        fileInputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    return new byte[]{2};
                } catch (IOException e13) {
                    e13.printStackTrace();
                    BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "is.read failed--IOException--");
                    try {
                        fileInputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    return new byte[]{2};
                }
            } catch (IOException e15) {
                e15.printStackTrace();
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad IOException--1");
                try {
                    fileInputStream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
                return new byte[]{2};
            }
        } catch (FileNotFoundException e17) {
            e17.printStackTrace();
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad FileNotFoundException--1");
            return new byte[]{1};
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0237  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] unsFileFilter(byte[] bArr, String str) {
        char c11;
        String str2;
        int i11;
        int i12;
        int i13;
        byte[] bArr2;
        BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "config=" + str);
        int length = bArr.length;
        int i14 = (bArr[18] & 255) | ((bArr[19] & 255) << 8);
        BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "readLen=" + length + ",fileNum2=" + i14);
        byte[] bArr3 = new byte[length];
        byte[] bArr4 = new byte[length];
        int i15 = 0;
        System.arraycopy(bArr, 0, bArr3, 0, 128);
        int i16 = 1;
        if (str.contains("H1S1")) {
            str2 = "H1S1";
        } else {
            if (!str.contains("H2S2")) {
                if (!str.contains("H3S3")) {
                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "the parameter config is illegal");
                    return new byte[]{1};
                }
                if (str.length() < 7) {
                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "the parameter config is illegal--config.length()<7");
                    return new byte[]{1};
                }
                String strSubstring = str.substring(5);
                c11 = 19;
                if (strSubstring.length() < 3) {
                    strSubstring = strSubstring + " ";
                }
                str2 = strSubstring;
                i11 = 3;
                BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "strcfg=" + str2);
                byte[] bArr5 = new byte[i11];
                i12 = 0;
                i13 = 0;
                int i17 = 128;
                int i18 = 0;
                while (i13 < i14) {
                    int i19 = i17;
                    int i21 = i18;
                    int i22 = i13 * 32;
                    int i23 = i12;
                    int i24 = i22 + 128;
                    int i25 = i14;
                    int i26 = i13;
                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "subFileHead=" + i24);
                    int i27 = ((((((bArr[i22 + 131] & 255) << 8) | (bArr[i22 + 130] & 255)) << 8) | (bArr[i22 + InterfaceC32369r.f125233q0] & 255)) << 8) | (bArr[i24] & 255);
                    byte[] bArr6 = bArr4;
                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "addr=" + i27);
                    int i28 = ((((((bArr[i22 + 135] & 255) << 8) | (bArr[i22 + 134] & 255)) << 8) | (bArr[i22 + 133] & 255)) << 8) | (bArr[i22 + InterfaceC32369r.f125242t0] & 255);
                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "singleFileLen=" + i28);
                    if (str.compareTo("H1S1") == 0 || str.compareTo("H2S2") == 0) {
                        System.arraycopy(bArr, i27 + 5, bArr5, 0, i11);
                    } else {
                        System.arraycopy(bArr, i27 + 48, bArr5, 0, i11);
                    }
                    try {
                        String str3 = new String(bArr5, new String("UTF-8"));
                        BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "strFileName=" + str3 + C3734b.f7400h);
                        if (str3.compareTo(str2) == 0) {
                            System.arraycopy(bArr, i24, bArr3, i19, 32);
                            int i29 = 0;
                            while (i29 < 4) {
                                bArr2 = bArr6;
                                try {
                                    bArr3[i19] = (byte) ((i21 >> (i29 * 8)) & 255);
                                    i19++;
                                    i29++;
                                    bArr6 = bArr2;
                                } catch (UnsupportedEncodingException e11) {
                                    e = e11;
                                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "get hardconfig UnsupportedEncodingException");
                                    e.printStackTrace();
                                    bArr4 = bArr2;
                                    i17 = i19;
                                    i18 = i21;
                                    i12 = i23;
                                    i14 = i25;
                                    i15 = 0;
                                    i16 = 1;
                                    i13 = i26 + 1;
                                }
                            }
                            int i31 = i19 + 28;
                            bArr2 = bArr6;
                            try {
                                System.arraycopy(bArr, i27, bArr2, i21, i28);
                                i21 = i28 + i21;
                                i23++;
                                i19 = i31;
                            } catch (UnsupportedEncodingException e12) {
                                e = e12;
                                i19 = i31;
                                i21 = i21;
                                BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "get hardconfig UnsupportedEncodingException");
                                e.printStackTrace();
                                bArr4 = bArr2;
                                i17 = i19;
                                i18 = i21;
                                i12 = i23;
                                i14 = i25;
                                i15 = 0;
                                i16 = 1;
                                i13 = i26 + 1;
                            }
                        } else {
                            bArr2 = bArr6;
                        }
                    } catch (UnsupportedEncodingException e13) {
                        e = e13;
                        bArr2 = bArr6;
                    }
                    bArr4 = bArr2;
                    i17 = i19;
                    i18 = i21;
                    i12 = i23;
                    i14 = i25;
                    i15 = 0;
                    i16 = 1;
                    i13 = i26 + 1;
                }
                if (i12 >= i16) {
                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "not find bin files");
                    byte[] bArr7 = new byte[i16];
                    bArr7[i15] = i16;
                    return bArr7;
                }
                bArr3[18] = (byte) (i12 & 255);
                bArr3[c11] = (byte) ((i12 >> 8) & 255);
                BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "subFileNum=" + i12 + ",newFileData[18]=" + ((int) bArr3[18]) + ",newFileData[19]=" + ((int) bArr3[c11]));
                int i32 = i17;
                int i33 = i18;
                System.arraycopy(bArr4, i15, bArr3, i32, i33);
                int i34 = i32 + i33;
                BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "subFilesLen=" + i33);
                for (int i35 = 0; i35 < i12; i35++) {
                    int i36 = i35 * 32;
                    int i37 = i36 + 128;
                    int i38 = i36 + 131;
                    int i39 = i36 + 130;
                    int i41 = (((bArr3[i38] & 255) << 8) | (bArr3[i39] & 255)) << 8;
                    int i42 = i36 + InterfaceC32369r.f125233q0;
                    int i43 = ((i41 | (bArr3[i42] & 255)) << 8) | (bArr3[i37] & 255);
                    int i44 = i43 + (i12 * 32) + 128;
                    BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "addr=" + i44 + ",subfileLen=" + ((bArr3[i36 + InterfaceC32369r.f125242t0] & 255) | ((((((bArr3[i36 + 135] & 255) << 8) | (bArr3[i36 + 134] & 255)) << 8) | (bArr3[i36 + 133] & 255)) << 8)));
                    bArr3[i38] = (byte) ((i44 >> 24) & 255);
                    bArr3[i39] = (byte) ((i44 >> 16) & 255);
                    bArr3[i42] = (byte) ((i44 >> 8) & 255);
                    bArr3[i37] = (byte) (i44 & 255);
                }
                int i45 = i34 - 18;
                byte[] bArr8 = new byte[i45];
                System.arraycopy(bArr3, 18, bArr8, i15, i45);
                short crc = new CRC16().getCrc(bArr8);
                bArr3[16] = (byte) (crc & 255);
                bArr3[17] = (byte) ((crc >> 8) & 255);
                byte[] bArr9 = new byte[i34];
                System.arraycopy(bArr3, i15, bArr9, i15, i34);
                return bArr9;
            }
            str2 = "H2S2";
        }
        i11 = 4;
        c11 = 19;
        BluetoothLog.m114693d("download", String.valueOf(Util.getMethodLine()) + "strcfg=" + str2);
        byte[] bArr52 = new byte[i11];
        i12 = 0;
        i13 = 0;
        int i172 = 128;
        int i182 = 0;
        while (i13 < i14) {
        }
        if (i12 >= i16) {
        }
    }

    public void cancelDownload() {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "set bDownloadSuspend = true");
        this.bDownloadSuspend = true;
    }

    public void newDownload(CommunicationManagerBase communicationManagerBase, String str, DownloadCallback downloadCallback) throws InterruptedException, IOException {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "set bDownloadClear = true");
        this.bDownloadClear = true;
        downLoad(communicationManagerBase, str, downloadCallback);
        this.bDownloadClear = false;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onError(int i11, String str) {
        BluetoothLog.m114698w("download", "onError-code=" + i11 + ",msg=" + str);
        Handler handler = this.mNotifyEventHandler;
        if (handler != null) {
            handler.obtainMessage(2, i11, -1, null).sendToTarget();
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onReceive(byte[] bArr) {
        BluetoothLog.m114698w("download", "onReceive-data=" + Util.byte2string(bArr, Boolean.TRUE));
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr2[i11] = bArr[i11];
        }
        Handler handler = this.mNotifyEventHandler;
        if (handler != null) {
            handler.obtainMessage(2, length, -1, bArr2).sendToTarget();
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onSendOK() {
        BluetoothLog.m114698w("download", "onSendOK");
        Handler handler = this.mNotifyEventHandler;
        if (handler != null) {
            handler.obtainMessage(1, -1, -1, null).sendToTarget();
        }
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onTimeout() {
        BluetoothLog.m114698w("download", "onTimeout");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0c12  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0c48  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0d4e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void downLoad_old(CommunicationManagerBase communicationManagerBase, byte[] bArr, DownloadCallback downloadCallback) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        String str;
        int length = bArr.length;
        int i21 = 0;
        this.downloadRcvLen = 0;
        int i22 = 0;
        while (true) {
            byte[] bArr2 = this.downloadRcvData;
            if (i22 >= bArr2.length) {
                break;
            }
            bArr2[i22] = 0;
            i22++;
        }
        byte[] bArr3 = new byte[16];
        int i23 = this.downloadVendor;
        if (i23 == 0) {
            for (int i24 = 0; i24 < 16; i24++) {
                bArr3[i24] = bArr[i24];
            }
            try {
                String str2 = new String(bArr3, new String("UTF-8"));
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "fileTypeString=" + str2);
                if (str2.contains("CTRL")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is CTRL file");
                    i11 = 0;
                } else if (str2.contains("USER")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is USER file");
                    i11 = 1;
                } else if (str2.contains("PAR")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is PARA file");
                    i11 = 2;
                } else if (str2.contains("LANDI-UNS")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is UNS file");
                    i11 = 3;
                } else if (str2.contains("FONT")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is FONT file");
                    i11 = 4;
                } else if (str2.contains("USCFG")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is USCFG file");
                    i11 = 5;
                } else if (str2.contains("DBCFG")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is DBCFG file");
                    i11 = 6;
                } else if (str2.contains("PMPT")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is PROMPT file");
                    i11 = 7;
                } else if (str2.contains("BTFW")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is BTFW file");
                    i11 = 8;
                } else if (str2.contains("GM")) {
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "file is GM file");
                    i11 = 9;
                } else {
                    BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "no surport type, set type=NO_SUPPORT, then download it to mPOS directly");
                    i11 = 51;
                }
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "download:UnsupportedEncodingException");
            }
        } else {
            i11 = i23 == 1 ? 50 : -1;
        }
        if (i11 == 3) {
            this.isUnsFileDownload = true;
            byte b11 = bArr[16];
            byte b12 = bArr[17];
            int i25 = (bArr[18] & 255) + ((bArr[19] * 256) & 65280);
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "rawFileData[16]=" + ((int) bArr[16]) + ",rawFileData[17]=" + ((int) bArr[17]) + ",rawFileData[18]=" + ((int) bArr[18]) + ",rawFileData[19]=" + ((int) bArr[19]));
            StringBuilder sb2 = new StringBuilder(String.valueOf(Util.getMethodLine()));
            sb2.append("((int)rawFileData[18])&0xff=");
            sb2.append(bArr[18] & 255);
            BluetoothLog.m114698w("download", sb2.toString());
            StringBuilder sb3 = new StringBuilder(String.valueOf(Util.getMethodLine()));
            sb3.append("fileNum=");
            sb3.append(i25);
            BluetoothLog.m114698w("download", sb3.toString());
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "uns_CRC16_hi=" + ((int) b12) + ",uns_CRC16_low=" + ((int) b11));
            byte[] bArr4 = new byte[length + (-18)];
            int i26 = 18;
            while (i26 < length) {
                bArr4[i26 - 18] = bArr[i26];
                i26++;
                i21 = 0;
            }
            short crc = new CRC16().getCrc(bArr4);
            byte b13 = (byte) (crc & 255);
            byte b14 = (byte) ((crc >> 8) & 255);
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "cac_uns_CRC16_hi=" + (b14 & 255) + ",cac_uns_CRC16_low=" + (b13 & 255) + ",cac_uns_CRC16=" + (crc & C35467d2.f133506d));
            if (b13 == b11 && b14 == b12) {
                this.AllFileTotalFrame = i21;
                this.currentDownloadFrame = i21;
                int i27 = 0;
                while (true) {
                    int i28 = -16777216;
                    if (i27 >= i25) {
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                        this.dataArray.clear();
                        this.dataArray.add(Byte.valueOf(ISO7816.INS_MANAGE_CHANNEL));
                        this.dataArray.add(Byte.valueOf(b12));
                        this.dataArray.add(Byte.valueOf(b11));
                        communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
                        boolean zBlock = this.mSendOkCondition.block(3000L);
                        this.mSendOkCondition.close();
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
                        if (!zBlock || this.error != 0) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called, failed");
                            this.dataArray.clear();
                            this.downloadRcvLen = i21;
                            new Thread() { // from class: com.landicorp.download.download.40
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    if (download.this.dlCallback_temp != null) {
                                        download.this.dlCallback_temp.onDownloadError(-3);
                                    }
                                }
                            }.start();
                            return;
                        }
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                        i12 = 0;
                        while (true) {
                            if (i12 >= i25) {
                                i15 = i25;
                                break;
                            }
                            int i29 = i12 * 32;
                            int i31 = ((bArr[i29 + 131] * 16777216) & i28) + ((bArr[i29 + 130] * 65536) & 16711680) + ((bArr[i29 + InterfaceC32369r.f125233q0] * 256) & 65280) + (bArr[i29 + 128] & 255);
                            int i32 = ((bArr[i29 + 135] * 16777216) & i28) + ((bArr[i29 + 134] * 65536) & 16711680) + ((bArr[i29 + 133] * 256) & 65280) + (bArr[i29 + InterfaceC32369r.f125242t0] & 255);
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",fileOffSet=" + i31 + ",fileLen=" + i32);
                            byte[] bArr5 = new byte[i32];
                            for (int i33 = i31; i33 < i31 + i32; i33++) {
                                bArr5[i33 - i31] = bArr[i33];
                            }
                            for (int i34 = 0; i34 < 16; i34++) {
                                bArr3[i34] = bArr5[i34];
                            }
                            try {
                                String str3 = new String(bArr3, new String("UTF-8"));
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",fileTypeString=" + str3);
                                if (str3.contains("CTRL")) {
                                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is CTRL file");
                                    i17 = i25;
                                    i18 = 0;
                                } else if (str3.contains("USER")) {
                                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is USER file");
                                    i17 = i25;
                                    i18 = 1;
                                } else if (str3.contains("PAR")) {
                                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is PARA file");
                                    if (i32 > 8192) {
                                        try {
                                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",PARA file--fileLen=" + i32 + ",set it to 8192");
                                            i17 = i25;
                                            i18 = 2;
                                            i32 = 8192;
                                        } catch (UnsupportedEncodingException e12) {
                                            e = e12;
                                            i16 = 2;
                                            e.printStackTrace();
                                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",UnsupportedEncodingException--11");
                                            i17 = i25;
                                            i18 = i16;
                                            if (i18 != 2) {
                                            }
                                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "fileNum=" + i13 + ",i=" + i12);
                                            if (i12 != i13) {
                                            }
                                        }
                                    } else {
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",PARA file--fileLen=" + i32);
                                        i17 = i25;
                                        i18 = 2;
                                    }
                                } else {
                                    if (str3.contains("FONT")) {
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is FONT file");
                                        i18 = 4;
                                    } else if (str3.contains("USCFG")) {
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is USCFG file");
                                        i18 = 5;
                                    } else if (str3.contains("DBCFG")) {
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is DBCFG file");
                                        i18 = 6;
                                    } else if (str3.contains("PMPT")) {
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is PROMPT file");
                                        i18 = 7;
                                    } else if (str3.contains("BTFW")) {
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is BTFW file");
                                        i17 = i25;
                                        i18 = 8;
                                    } else {
                                        if (!str3.contains("GM")) {
                                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",no surport type--0");
                                            this.dataArray.clear();
                                            this.downloadRcvLen = i21;
                                            new Thread() { // from class: com.landicorp.download.download.41
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    if (download.this.dlCallback_temp != null) {
                                                        download.this.dlCallback_temp.onDownloadError(-2);
                                                    }
                                                }
                                            }.start();
                                            return;
                                        }
                                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "i=" + i12 + ",file is GM file");
                                        i18 = 9;
                                    }
                                    i17 = i25;
                                }
                            } catch (UnsupportedEncodingException e13) {
                                e = e13;
                                i16 = -1;
                            }
                            if (i18 != 2) {
                                i15 = i17;
                                byte[] bArr6 = new byte[i32];
                                for (int i35 = 0; i35 < i32; i35++) {
                                    bArr6[i35] = bArr5[i35];
                                }
                                if (downLoadSingleFile(communicationManagerBase, bArr6, i18, i32) != 0) {
                                    break;
                                }
                                this.currentDownloadFrame += (i32 + EventType.ALL) / 4096;
                                i12++;
                                i25 = i15;
                                i28 = -16777216;
                            } else {
                                i15 = i17;
                                if (downLoadSingleFile(communicationManagerBase, bArr5, i18, i32) != 0) {
                                    break;
                                }
                                this.currentDownloadFrame += (i32 + EventType.ALL) / 4096;
                                i12++;
                                i25 = i15;
                                i28 = -16777216;
                            }
                        }
                        i13 = i15;
                    } else {
                        int i36 = i25;
                        int i37 = i27 * 32;
                        int i38 = ((bArr[i37 + 131] * 16777216) & (-16777216)) + ((bArr[i37 + 130] * 65536) & 16711680) + ((bArr[i37 + InterfaceC32369r.f125233q0] * 256) & 65280) + (bArr[i37 + 128] & 255);
                        int i39 = ((bArr[i37 + 135] * 16777216) & (-16777216)) + ((bArr[i37 + 134] * 65536) & 16711680) + ((bArr[i37 + 133] * 256) & 65280) + (bArr[i37 + InterfaceC32369r.f125242t0] & 255);
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",fileOffSet=" + i38 + ",fileLen=" + i39);
                        for (int i41 = 0; i41 < 16; i41++) {
                            bArr3[i41] = bArr[i41 + i38];
                        }
                        try {
                            str = new String(bArr3, new String("UTF-8"));
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",fileTypeString=" + str);
                        } catch (UnsupportedEncodingException e14) {
                            e14.printStackTrace();
                            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "i=0,UnsupportedEncodingException--11");
                        }
                        if (str.contains("CTRL")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is CTRL file");
                        } else if (str.contains("USER")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is USER file");
                        } else if (str.contains("PAR")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is PARA file");
                            if (i39 > 8192) {
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",PARA file--fileLen=" + i39 + ",set it to 8192");
                                i19 = 8192;
                                int i42 = (i19 + EventType.ALL) / 4096;
                                this.AllFileTotalFrame += i42;
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",fileLen=" + i19 + ",singleFileTotalFrame=" + i42);
                                i27++;
                                i25 = i36;
                                i21 = 0;
                            } else {
                                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",PARA file--fileLen=" + i39);
                            }
                        } else if (str.contains("FONT")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is FONT file");
                        } else if (str.contains("USCFG")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is USCFG file");
                        } else if (str.contains("DBCFG")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is DBCFG file");
                        } else if (str.contains("PMPT")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is PROMPT file");
                        } else if (str.contains("BTFW")) {
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is BTFW file");
                        } else {
                            if (!str.contains("GM")) {
                                BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",no surport type--0");
                                this.dataArray.clear();
                                this.downloadRcvLen = 0;
                                new Thread() { // from class: com.landicorp.download.download.39
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        if (download.this.dlCallback_temp != null) {
                                            download.this.dlCallback_temp.onDownloadError(-2);
                                        }
                                    }
                                }.start();
                                return;
                            }
                            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",file is GM file");
                        }
                        i19 = i39;
                        int i422 = (i19 + EventType.ALL) / 4096;
                        this.AllFileTotalFrame += i422;
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "k=" + i27 + ",fileLen=" + i19 + ",singleFileTotalFrame=" + i422);
                        i27++;
                        i25 = i36;
                        i21 = 0;
                    }
                }
            } else {
                BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "uns CRC wrong");
                this.dataArray.clear();
                this.downloadRcvLen = 0;
                new Thread() { // from class: com.landicorp.download.download.38
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (download.this.dlCallback_temp != null) {
                            download.this.dlCallback_temp.onDownloadError(-13);
                        }
                    }
                }.start();
                return;
            }
        } else {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "not uns file");
            short crc2 = new CRC16().getCrc(bArr);
            byte b15 = (byte) (crc2 & 255);
            byte b16 = (byte) ((crc2 >> 8) & 255);
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "0x70+crc-- data_CRC16 = " + (crc2 & C35467d2.f133506d) + ",data_CRC16_hi=" + (b16 & 255) + ",data_CRC16_low=" + (b15 & 255));
            this.dataArray.clear();
            this.dataArray.add(Byte.valueOf(ISO7816.INS_MANAGE_CHANNEL));
            this.dataArray.add(Byte.valueOf(b16));
            this.dataArray.add(Byte.valueOf(b15));
            communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
            boolean zBlock2 = this.mSendOkCondition.block(3000L);
            this.mSendOkCondition.close();
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
            if (zBlock2 && this.error == 0) {
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                this.currentDownloadFrame = 0;
                this.isUnsFileDownload = false;
                if (i11 == 2) {
                    if (length > 8192) {
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "PARA file--size=" + length + ",set it to 8192");
                        i14 = 8192;
                    } else {
                        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "PARA file--fileLen=" + length);
                        i14 = length;
                    }
                    this.AllFileTotalFrame = (i14 + EventType.ALL) / 4096;
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                    byte[] bArr7 = new byte[i14];
                    for (int i43 = 0; i43 < i14; i43++) {
                        bArr7[i43] = bArr[i43];
                    }
                    i12 = downLoadSingleFile(communicationManagerBase, bArr7, i11, i14) == 0 ? 1 : 0;
                } else {
                    this.AllFileTotalFrame = (length + EventType.ALL) / 4096;
                    BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "AllFileTotalFrame=" + this.AllFileTotalFrame);
                    if (downLoadSingleFile(communicationManagerBase, bArr, i11, length) == 0) {
                    }
                }
                i13 = 1;
            } else {
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called, failed-");
                this.dataArray.clear();
                this.downloadRcvLen = 0;
                new Thread() { // from class: com.landicorp.download.download.42
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (download.this.dlCallback_temp != null) {
                            download.this.dlCallback_temp.onDownloadError(-3);
                        }
                    }
                }.start();
                return;
            }
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "fileNum=" + i13 + ",i=" + i12);
        if (i12 != i13) {
            this.dataArray.clear();
            int i44 = 0;
            while (true) {
                byte[] bArr8 = this.downloadFinishData;
                if (i44 >= bArr8.length) {
                    break;
                }
                this.dataArray.add(Byte.valueOf(bArr8[i44]));
                i44++;
            }
            communicationManagerBase.exchangeData(this.dataArray, 3000L, this);
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition block");
            boolean zBlock3 = this.mSendOkCondition.block(3000L);
            this.mSendOkCondition.close();
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mSendOkCondition close");
            if (zBlock3 && this.error == 0) {
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "mDownLoadCondition block");
                BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "Download successful");
                this.dataArray.clear();
                this.downloadRcvLen = 0;
                new Thread() { // from class: com.landicorp.download.download.44
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (download.this.dlCallback_temp != null) {
                            download.this.dlCallback_temp.onDownloadComplete();
                        }
                    }
                }.start();
                communicationManagerBase.closeResource();
                return;
            }
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "onSendOk not called, failed");
            this.dataArray.clear();
            this.downloadRcvLen = 0;
            new Thread() { // from class: com.landicorp.download.download.43
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-100);
                    }
                }
            }.start();
            return;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "Download failed--" + i12 + " files downloaded");
        this.dataArray.clear();
        this.downloadRcvLen = 0;
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onHealthDataChange(byte[] bArr) {
    }

    @Override // com.landicorp.robert.comm.api.CommunicationCallBack
    public void onProgress(byte[] bArr) {
    }

    public void downLoad(CommunicationManagerBase communicationManagerBase, String str, DownloadCallback downloadCallback, String str2) throws IOException {
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "downLoad(mManager, path, dlCB, hardcfg) begin");
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "filePath=" + str + ",hardcfg=" + str2);
        this.dlCallback_temp = downloadCallback;
        if (!communicationManagerBase.isConnected()) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "device is not open");
            new Thread() { // from class: com.landicorp.download.download.6
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-6);
                    }
                }
            }.start();
            return;
        }
        if (communicationManagerBase.getCommunicationMode() != 1) {
            BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "Communication Mode is not MODE_DUPLEX");
            new Thread() { // from class: com.landicorp.download.download.7
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (download.this.dlCallback_temp != null) {
                        download.this.dlCallback_temp.onDownloadError(-17);
                    }
                }
            }.start();
            return;
        }
        if (communicationManagerBase.getDeviceCommunicationChannel() == CommunicationManagerBase.DeviceCommunicationChannel.AUDIOJACK) {
            this.sendTimeout = 25000;
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "sendTimeout=" + this.sendTimeout);
        } else {
            this.sendTimeout = 3000;
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "sendTimeout=" + this.sendTimeout);
        }
        this.error = 0;
        this.mDataReadCondition = new ConditionVariable();
        this.mSendOkCondition = new ConditionVariable();
        BluetoothLog.m114694e("download", String.valueOf(Util.getMethodLine()) + "creat receiveDataThread");
        notifyEventThread notifyeventthread = new notifyEventThread(this, null);
        this.mNotifyEventThread = notifyeventthread;
        notifyeventthread.start();
        if (!this.bAbroadVersion) {
            BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "bAbroadVersion=false,old protocal");
            downLoad_cfg(communicationManagerBase, str, downloadCallback, str2);
            exitNotifyEventThread();
            return;
        }
        BluetoothLog.m114698w("download", String.valueOf(Util.getMethodLine()) + "no support");
        exitNotifyEventThread();
    }
}
