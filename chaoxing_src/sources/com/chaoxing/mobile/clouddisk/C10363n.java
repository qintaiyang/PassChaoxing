package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.clouddisk.p219ui.UploadListActivity;
import java.util.ArrayList;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10363n {
    /* renamed from: a */
    public static Intent m39540a(Context context, ArrayList<Uri> fileUriList, UploadParams params) {
        Intent intent = new Intent(context, (Class<?>) UploadListActivity.class);
        intent.putParcelableArrayListExtra("selectFile", fileUriList);
        intent.putExtra("mode", params.getMode());
        intent.putExtra(C41761b.f151458f, params.getDestination());
        intent.putExtra("uploadConfig", params.getUploadConfig());
        intent.putExtra("uploadParams", params.getUploadParams());
        intent.putExtra("folderId", params.getFolderId());
        intent.putExtra("shareId", params.getShareId());
        intent.putExtra("fid", params.getFid());
        intent.putExtra(CloudFragment.f35806r1, params.getYunPanType());
        intent.putExtra("mirrorConfig", params.getMirrorConfig());
        intent.putExtra("compressImage", params.isCompressImage());
        return intent;
    }
}
