package com.chaoxing.mobile.downloadcenter.download;

import android.content.Context;
import com.chaoxing.mobile.main.Model.ClearCacheItem;
import com.chaoxing.mobile.util.C22784o;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadcenter.download.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12043a {

    /* renamed from: a */
    public static C12043a f41427a;

    /* renamed from: c */
    public static C12043a m46408c() {
        if (f41427a == null) {
            synchronized (C12043a.class) {
                try {
                    if (f41427a == null) {
                        f41427a = new C12043a();
                    }
                } finally {
                }
            }
        }
        return f41427a;
    }

    /* renamed from: a */
    public final List<ClearCacheItem> m46409a(List<DownloadTask> tasks) {
        ArrayList arrayList = new ArrayList();
        if (tasks != null && !tasks.isEmpty()) {
            for (DownloadTask downloadTask : tasks) {
                if (downloadTask.getTotalSize() != 0) {
                    ClearCacheItem clearCacheItem = new ClearCacheItem();
                    clearCacheItem.setItemId(downloadTask.getId());
                    clearCacheItem.setItemName(downloadTask.getTitle());
                    clearCacheItem.setItemType(downloadTask.getCateId());
                    clearCacheItem.setItemSize(downloadTask.getFinishedSize() + C22784o.m91413m(new File(downloadTask.getFilePath())));
                    arrayList.add(clearCacheItem);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public List<ClearCacheItem> m46410b(Context context) {
        return m46409a(C12049g.m46431n(context.getApplicationContext()).m46440j());
    }
}
