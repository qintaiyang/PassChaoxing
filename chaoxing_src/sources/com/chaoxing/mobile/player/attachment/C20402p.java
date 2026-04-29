package com.chaoxing.mobile.player.attachment;

import android.app.Activity;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.ExtendVideoPlayer;
import com.chaoxing.videoplayer.playermanager.C25003e;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import tt.C40352c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.attachment.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20402p {

    /* renamed from: c */
    public static C20402p f75205c;

    /* renamed from: a */
    public ExtendVideoPlayer f75206a;

    /* renamed from: b */
    public Activity f75207b = null;

    /* renamed from: a */
    public void m80784a() {
        this.f75206a = null;
        this.f75207b = null;
        f75205c = null;
    }

    /* renamed from: c */
    public static C20402p m80783c() {
        if (f75205c == null) {
            f75205c = new C20402p();
        }
        return f75205c;
    }

    /* renamed from: b */
    public final VideoItem m80785b(Activity activity, String url, String name, String hd2, String sd2) {
        VideoItem videoItem = new VideoItem((String) null);
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(url);
        clarityItem.setClarityString(activity.getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        if (!C26117w.m106867s(sd2)) {
            ClarityItem clarityItem2 = new ClarityItem();
            clarityItem2.setType(ClarityItem.f95265SD);
            clarityItem2.setUrl(sd2);
            clarityItem2.setClarityString(activity.getString(C24946R.string.clarity_SD));
            arrayList.add(clarityItem2);
        }
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName(name);
        return videoItem;
    }

    /* renamed from: d */
    public ExtendVideoPlayer m80786d() {
        return this.f75206a;
    }

    /* renamed from: e */
    public void m80787e(Activity activity, String path, String hd2, String sd2, String md2, Attachment attachment) {
        if (this.f75206a == null || !this.f75207b.equals(activity)) {
            ExtendVideoPlayer extendVideoPlayer = new ExtendVideoPlayer(activity);
            this.f75206a = extendVideoPlayer;
            C25003e c25003e = (C25003e) extendVideoPlayer.getVideoManager();
            List<C40352c> listM102546L = c25003e.m102546L();
            if (listM102546L == null) {
                listM102546L = new ArrayList<>();
            }
            C40352c c40352c = new C40352c(1, "analyzeduration", 100);
            C40352c c40352c2 = new C40352c(4, "packet-buffering", 0);
            C40352c c40352c3 = new C40352c(4, "enable-accurate-seek", 1);
            C40352c c40352c4 = new C40352c(1, "probesize", BmLocated.HALF_RIGHT_BOTTOM);
            C40352c c40352c5 = new C40352c(1, "fflags", "fastseek");
            C40352c c40352c6 = new C40352c(4, "framedrop", 1);
            listM102546L.add(c40352c);
            listM102546L.add(c40352c2);
            listM102546L.add(c40352c3);
            listM102546L.add(c40352c4);
            listM102546L.add(c40352c5);
            listM102546L.add(c40352c6);
            c25003e.m102557W(listM102546L);
            m80788f(activity, path, hd2, sd2, md2, attachment);
            this.f75207b = activity;
        }
    }

    /* renamed from: f */
    public final void m80788f(Activity activity, String path, String hd2, String sd2, String md2, Attachment mAttachment) {
        String fileTitle;
        if (mAttachment.getAtt_video() != null) {
            fileTitle = mAttachment.getAtt_video().getFileTitle();
        } else if (mAttachment.getAtt_clouddisk() != null) {
            fileTitle = mAttachment.getAtt_clouddisk().getName();
        } else if (mAttachment.getAtt_noteVideo() != null) {
            fileTitle = mAttachment.getAtt_noteVideo().getFileTitle();
        } else {
            fileTitle = "";
        }
        VideoItem videoItemM80785b = m80785b(activity, path, fileTitle, hd2, sd2);
        this.f75206a.m102526M2(videoItemM80785b, CacheConfig.noCache(), videoItemM80785b.getName());
        if (!C26117w.m106867s(videoItemM80785b.getSubtitleUrl())) {
            this.f75206a.m102262V0(videoItemM80785b.getSubtitleUrl());
        }
        this.f75206a.setDismissControlTime(4000);
        this.f75206a.getTitleTextView().setVisibility(0);
        this.f75206a.getBackButton().setVisibility(0);
        this.f75206a.getSpeedButton().setVisibility(0);
        this.f75206a.setFullscreenButtonVisibility(0);
        this.f75206a.mo102327n0();
        this.f75206a.mo81229a();
    }
}
