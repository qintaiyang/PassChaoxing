package com.chaoxing.fanya.common.model;

import java.io.File;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DownloadBean implements Serializable {
    private static final long serialVersionUID = -3641786438543912102L;
    public String docName;
    public long downloadId;
    public String downloadUrl;
    public File filePath;
    public String fileType;

    public boolean equals(Object o11) {
        if (o11 != null && o11.getClass().equals(DownloadBean.class)) {
            DownloadBean downloadBean = (DownloadBean) o11;
            String str = this.downloadUrl;
            if (str != null && this.filePath != null && str.equals(downloadBean.downloadUrl) && this.filePath.equals(downloadBean.filePath)) {
                return true;
            }
        }
        return false;
    }
}
