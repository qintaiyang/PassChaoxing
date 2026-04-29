package com.android.common.utils;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import com.chaoxing.fanya.common.model.DownloadBean;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DownloadUtils {
    private static List<DownloadBean> list_download = new ArrayList();
    public static long lastDownloadId = -1;

    public static synchronized long addDownload(Context context, DownloadBean downloadBean) {
        if (downloadBean == null) {
            return -1L;
        }
        for (DownloadBean downloadBean2 : list_download) {
            if (downloadBean.equals(downloadBean2)) {
                long j11 = downloadBean2.downloadId;
                lastDownloadId = j11;
                return j11;
            }
        }
        long jAddNewDownload = addNewDownload(context, downloadBean);
        lastDownloadId = jAddNewDownload;
        return jAddNewDownload;
    }

    private static long addNewDownload(Context context, DownloadBean downloadBean) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(downloadBean.downloadUrl));
        request.setDestinationUri(Uri.fromFile(downloadBean.filePath));
        request.setMimeType(MimeTypes.getMIMETypeByFileType(downloadBean.fileType));
        long jEnqueue = downloadManager.enqueue(request);
        downloadBean.downloadId = jEnqueue;
        list_download.add(downloadBean);
        return jEnqueue;
    }

    public static synchronized DownloadBean downloadOver(long downloadId) {
        lastDownloadId = -1L;
        for (int size = list_download.size() - 1; size >= 0; size--) {
            if (list_download.get(size).downloadId == downloadId) {
                return list_download.remove(size);
            }
        }
        return null;
    }
}
