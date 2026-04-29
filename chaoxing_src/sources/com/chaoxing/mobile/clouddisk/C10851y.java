package com.chaoxing.mobile.clouddisk;

import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResLive;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10851y {
    /* renamed from: a */
    public static String m41377a(Resource resource) {
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            return ((AppInfo) contents).getName();
        }
        if (contents instanceof RssChannelInfo) {
            return ((RssChannelInfo) contents).getChannel();
        }
        if (contents instanceof Clazz) {
            return ((Clazz) contents).course.name;
        }
        if (contents instanceof Course) {
            return ((Course) contents).name;
        }
        if (contents instanceof FolderInfo) {
            return ((FolderInfo) contents).getFolderName();
        }
        if (contents instanceof ResVideo) {
            return ((ResVideo) contents).getTitle();
        }
        if (contents instanceof ResWeb) {
            return ((ResWeb) contents).getResTitle();
        }
        if (contents instanceof Region) {
            return ((Region) contents).getName();
        }
        if (contents instanceof YunPan) {
            return ((YunPan) contents).getName();
        }
        if (contents instanceof ResTopic) {
            return ((ResTopic) contents).getTitle();
        }
        if (contents instanceof ResNote) {
            return ((ResNote) contents).getTitle();
        }
        if (contents instanceof NoteBook) {
            return ((NoteBook) contents).getName();
        }
        if (contents instanceof ResMicroCourse) {
            return ((ResMicroCourse) contents).getTitle();
        }
        if (contents instanceof ResNotice) {
            return ((ResNotice) contents).getTitle();
        }
        if (contents instanceof ExcellentCourse) {
            return ((ExcellentCourse) contents).getName();
        }
        if (contents instanceof ResLive) {
            ResLive resLive = (ResLive) contents;
            if (C33960f.m137127c(resLive.getTitle())) {
                if (C33960f.m137127c(resLive.getLiveTitle())) {
                    if (C33960f.m137127c(resLive.getViewerName())) {
                        return "直播";
                    }
                    return resLive.getViewerName();
                }
                return resLive.getLiveTitle();
            }
            return resLive.getTitle();
        }
        return "";
    }
}
