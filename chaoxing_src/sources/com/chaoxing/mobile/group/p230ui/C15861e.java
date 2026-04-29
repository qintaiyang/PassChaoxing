package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15861e {
    /* renamed from: a */
    public static String m61118a(Context context, int mChooseMediaType) {
        return mChooseMediaType == 0 ? context.getResources().getString(C8207R.string.album_image) : mChooseMediaType == 1 ? context.getResources().getString(C8207R.string.album_video) : context.getResources().getString(C8207R.string.album_imageVideo);
    }
}
