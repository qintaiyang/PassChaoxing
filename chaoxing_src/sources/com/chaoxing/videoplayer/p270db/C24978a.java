package com.chaoxing.videoplayer.p270db;

import android.content.Context;
import com.chaoxing.videoplayer.model.VideoItem;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.db.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24978a {

    /* renamed from: b */
    public static C24978a f95254b;

    /* renamed from: a */
    public boolean f95255a = false;

    /* renamed from: a */
    public void m102441a() {
        this.f95255a = false;
        f95254b = null;
    }

    /* renamed from: c */
    public int m102442c(Context context, VideoItem videoItem) {
        if (videoItem == null || C33960f.m137127c(videoItem.getId()) || C33960f.m137127c(videoItem.getPuid())) {
            return -1;
        }
        return (int) C24979b.m102446b().m102448c(context, videoItem);
    }

    /* renamed from: b */
    public static C24978a m102440b() {
        if (f95254b == null) {
            synchronized (C24978a.class) {
                f95254b = new C24978a();
            }
        }
        return f95254b;
    }

    /* renamed from: d */
    public boolean m102443d() {
        return this.f95255a;
    }

    /* renamed from: e */
    public void m102444e(Context context, VideoItem videoItem, int playTime, int duration) {
        if (videoItem == null || C33960f.m137127c(videoItem.getId()) || C33960f.m137127c(videoItem.getPuid())) {
            return;
        }
        C24979b.m102446b().m102451f(context, videoItem, playTime, duration);
    }

    /* renamed from: f */
    public void m102445f(boolean saveRecord) {
        this.f95255a = saveRecord;
    }
}
