package com.chaoxing.mobile.study.home.mainpage2.recommend;

import android.content.Context;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22475e {
    /* renamed from: b */
    public static NoteInfo m89674b(RecommendNote recommendNote) {
        NoteInfo noteInfo = new NoteInfo();
        noteInfo.setCid(recommendNote.getCid());
        noteInfo.setTitle(recommendNote.getTitle());
        noteInfo.setContent(recommendNote.getContent());
        if (recommendNote.getAttachment() != null) {
            noteInfo.setAttachment(new ArrayList<>(recommendNote.getAttachment()));
        }
        noteInfo.setCreaterId(recommendNote.getCreaterId());
        noteInfo.setCreaterPuid(recommendNote.getCreaterId());
        noteInfo.setCreaterName(recommendNote.getCreaterName());
        noteInfo.setIsRtf(recommendNote.getIsRtf());
        if (recommendNote.getImgs() != null) {
            ArrayList<NoteImage> arrayList = new ArrayList<>();
            for (String str : recommendNote.getImgs()) {
                NoteImage noteImage = new NoteImage();
                noteImage.setImgUrl(str);
                arrayList.add(noteImage);
            }
            noteInfo.setImgs(arrayList);
        }
        return noteInfo;
    }

    /* renamed from: a */
    public static SourceData m89673a(Context context, Resource resource) {
        if (resource.getContents() instanceof RecommendTopic) {
            Attachment attachmentM51853n = C13449m.m51853n(m89675c(resource));
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(9);
            sourceData.setChatAttachment(attachmentM51853n);
            return sourceData;
        }
        if (resource.getContents() instanceof RecommendNote) {
            Attachment attachmentM51839b = C13449m.m51839b(context.getApplicationContext(), m89674b((RecommendNote) resource.getContents()));
            SourceData sourceData2 = new SourceData();
            sourceData2.setSourceType(9);
            sourceData2.setChatAttachment(attachmentM51839b);
            return sourceData2;
        }
        return null;
    }

    /* renamed from: c */
    public static Topic m89675c(Resource resource) {
        RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
        Topic topic = new Topic();
        topic.setGroup(recommendTopic.getGroup());
        topic.setBbsid(recommendTopic.getBbsid());
        topic.setUuid(recommendTopic.getUuid());
        topic.setTitle(recommendTopic.getTitle());
        topic.setContent(recommendTopic.getContent());
        topic.setAttachment(recommendTopic.getAttachment());
        topic.setCreate_puid(recommendTopic.getCreaterPuid());
        topic.setCreaterName(recommendTopic.getCreaterName());
        topic.setShareUrl(recommendTopic.getShareUrl());
        if (recommendTopic.getImgs() != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : recommendTopic.getImgs()) {
                TopicImage topicImage = new TopicImage();
                topicImage.setImgUrl(str);
                arrayList.add(topicImage);
            }
            topic.setContent_imgs(arrayList);
        }
        return topic;
    }
}
