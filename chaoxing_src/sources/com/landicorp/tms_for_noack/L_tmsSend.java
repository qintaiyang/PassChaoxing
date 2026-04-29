package com.landicorp.tms_for_noack;

import android.bluetooth.BluetoothSocket;
import com.landicorp.liu.comm.api.DownloadCallback;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_tmsSend {
    private static final String DEBUG_TAG = "L_tmsSend";
    public int errCode;
    public String errMsg;

    public L_tmsSend(BluetoothSocket bluetoothSocket, String str) throws IOException {
        this.errMsg = "";
        this.errCode = 0;
        if (bluetoothSocket != null && str != null) {
            L_BluetoothLog.m114703d(DEBUG_TAG, "bluetoothSocket=" + bluetoothSocket + ",path=" + str);
            File[] fileArrListFiles = new File(str).listFiles();
            if (fileArrListFiles != null) {
                for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                    L_BluetoothLog.m114703d(DEBUG_TAG, "i=" + i11 + ",file name=" + fileArrListFiles[i11].getName());
                    String absolutePath = fileArrListFiles[i11].getAbsolutePath();
                    L_BluetoothLog.m114703d(DEBUG_TAG, "i=" + i11 + ",filePath=" + absolutePath);
                    L_landiDownload l_landiDownload = new L_landiDownload(bluetoothSocket, absolutePath);
                    int iDownLoad = l_landiDownload.downLoad(absolutePath, (DownloadCallback) null);
                    if (iDownLoad != 0) {
                        L_BluetoothLog.m114704e(DEBUG_TAG, "landi_download.downLoad failed,ret=" + iDownLoad);
                        if (iDownLoad != -8) {
                            if (iDownLoad != -7) {
                                if (iDownLoad != -5) {
                                    if (iDownLoad != -4) {
                                        if (iDownLoad != -3) {
                                            if (iDownLoad != -2) {
                                                if (iDownLoad != -1) {
                                                    this.errMsg = String.valueOf(this.errMsg) + "unknown error";
                                                } else {
                                                    this.errMsg = String.valueOf(this.errMsg) + "unsurpported file error";
                                                }
                                            } else {
                                                this.errMsg = String.valueOf(this.errMsg) + "handshark error";
                                            }
                                        } else {
                                            this.errMsg = String.valueOf(this.errMsg) + "file path error";
                                        }
                                    } else {
                                        this.errMsg = String.valueOf(this.errMsg) + "Failed to operate the file";
                                    }
                                } else {
                                    this.errMsg = String.valueOf(this.errMsg) + "file transmit error";
                                }
                            } else {
                                this.errMsg = String.valueOf(this.errMsg) + "it is downloading currently, it can not download now.";
                            }
                        } else {
                            this.errMsg = String.valueOf(this.errMsg) + "unknown error";
                        }
                        this.errCode = 1;
                    } else {
                        this.errMsg = String.valueOf(this.errMsg) + "tmsSend successful";
                        this.errCode = 0;
                    }
                    l_landiDownload.downloadEnd();
                    if (this.errCode != 0) {
                        L_BluetoothLog.m114704e(DEBUG_TAG, "i=" + i11 + ",download error happen");
                        return;
                    }
                }
                return;
            }
            this.errMsg = String.valueOf(this.errMsg) + "path error";
            this.errCode = 1;
            return;
        }
        L_BluetoothLog.m114704e(DEBUG_TAG, "(bluetoothSocket==null)||(path==null)");
        this.errCode = 1;
        this.errMsg = String.valueOf(this.errMsg) + "bluetoothSocket=null||path=null";
    }
}
