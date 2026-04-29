package com.chaoxing.mobile.settings.about.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p550em.C32844p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ApkDownloadCompleteReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        DownloadInfo downloadInfoM133652i = C32844p.m133652i(context);
        if (downloadInfoM133652i != null) {
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            if (longExtra == downloadInfoM133652i.downloadId) {
                C32844p.m133659p(longExtra);
            }
        }
    }
}
