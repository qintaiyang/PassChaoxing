package com.chaoxing.mobile.redpaper;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.Note;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import okhttp3.FormBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.redpaper.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20770b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$attachmentList;
        final /* synthetic */ Group val$group;
        final /* synthetic */ List val$imgs;
        final /* synthetic */ Topic val$topic;

        public a(final Group val$group, final Topic val$topic, final List val$imgs, final List val$attachmentList) {
            this.val$group = val$group;
            this.val$topic = val$topic;
            this.val$imgs = val$imgs;
            this.val$attachmentList = val$attachmentList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RedPaperParam redPaperParam = new RedPaperParam();
            redPaperParam.setSid(this.val$group.getId());
            redPaperParam.setSid2(this.val$topic.getId() + "");
            redPaperParam.setName(this.val$group.getName());
            redPaperParam.setName2(C20770b.m82160b(this.val$topic, this.val$imgs, this.val$attachmentList));
            redPaperParam.setStype("3");
            JSONArray jSONArray = new JSONArray();
            for (Attachment attachment : this.val$attachmentList) {
                if (attachment != null && attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
                    try {
                        AttRedPacket att_red_packet = attachment.getAtt_red_packet();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", att_red_packet.getId());
                        jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
                        jSONArray.put(jSONObject);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    C6335d.m22919d().mo22952m(C26107m.m106679l(C21883s.m87284ud(), new FormBody.Builder().add("redpacketAttach", jSONArray.toString()).build()));
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$attachmentList;
        final /* synthetic */ Group val$group;
        final /* synthetic */ TopicReply val$reply;
        final /* synthetic */ Topic val$topic;

        public b(final Group val$group, final Topic val$topic, final TopicReply val$reply, final List val$attachmentList) {
            this.val$group = val$group;
            this.val$topic = val$topic;
            this.val$reply = val$reply;
            this.val$attachmentList = val$attachmentList;
        }

        @Override // java.lang.Runnable
        public void run() {
            String title;
            NBSRunnableInstrumentation.preRunMethod(this);
            RedPaperParam redPaperParam = new RedPaperParam();
            redPaperParam.setSid(this.val$group.getId());
            redPaperParam.setSid2(this.val$topic.getId() + "");
            redPaperParam.setSid3(this.val$reply.getId() + "");
            redPaperParam.setName(this.val$group.getName());
            redPaperParam.setName3(this.val$reply.getContent());
            if (!C26117w.m106867s(this.val$topic.getTitle())) {
                title = this.val$topic.getTitle();
                if (title.length() > 30) {
                    title = title.substring(0, 30);
                }
            } else if (this.val$topic.getContent_imgs() != null && !this.val$topic.getContent_imgs().isEmpty()) {
                title = "[图片]";
            } else if (this.val$topic.getAttachment() != null && !this.val$topic.getAttachment().isEmpty() && this.val$topic.getAttachment().get(0).getAttachmentType() == 19) {
                title = "[红包]";
            } else {
                title = "[附件]";
            }
            redPaperParam.setName2(title);
            redPaperParam.setStype("6");
            JSONArray jSONArray = new JSONArray();
            for (Attachment attachment : this.val$attachmentList) {
                if (attachment != null && attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
                    try {
                        AttRedPacket att_red_packet = attachment.getAtt_red_packet();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", att_red_packet.getId());
                        jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
                        jSONArray.put(jSONObject);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    C6335d.m22919d().mo22952m(C26107m.m106679l(C21883s.m87284ud(), new FormBody.Builder().add("redpacketAttach", jSONArray.toString()).build()));
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.b$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$attachmentList;
        final /* synthetic */ Note val$note;

        public c(final Note val$note, final List val$attachmentList) {
            this.val$note = val$note;
            this.val$attachmentList = val$attachmentList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RedPaperParam redPaperParam = new RedPaperParam();
            redPaperParam.setSid(this.val$note.getCid());
            redPaperParam.setName(this.val$note.getTitle());
            redPaperParam.setStype("3");
            JSONArray jSONArray = new JSONArray();
            for (Attachment attachment : this.val$attachmentList) {
                if (attachment != null && attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
                    try {
                        AttRedPacket att_red_packet = attachment.getAtt_red_packet();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", att_red_packet.getId());
                        jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
                        jSONArray.put(jSONObject);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    C6335d.m22919d().mo22952m(C26107m.m106679l(C21883s.m87284ud(), new FormBody.Builder().add("redpacketAttach", jSONArray.toString()).build()));
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static String m82160b(Topic topic, List<AlbumItem> imgs, List<Attachment> attachmentList) {
        if (topic == null) {
            return "";
        }
        String title = topic.getTitle();
        String content = topic.getContent();
        return !C26117w.m106867s(title) ? title.length() > 30 ? title.substring(0, 30) : title : !C26117w.m106867s(content) ? content.length() > 30 ? content.substring(0, 30) : content : (imgs == null || imgs.isEmpty()) ? (attachmentList == null || attachmentList.isEmpty() || attachmentList.get(0).getAttachmentType() != 19) ? "[附件]" : "[红包]" : "[图片]";
    }

    /* renamed from: c */
    public static void m82161c(final Note note, final List<Attachment> attachmentList) {
        if (note == null || attachmentList == null || attachmentList.isEmpty()) {
            return;
        }
        new Thread(new c(note, attachmentList)).start();
    }

    /* renamed from: d */
    public static void m82162d(final Group group, final Topic topic, final List<AlbumItem> imgs, final List<Attachment> attachmentList) {
        if (group == null || topic == null || attachmentList == null || attachmentList.isEmpty()) {
            return;
        }
        new Thread(new a(group, topic, imgs, attachmentList)).start();
    }

    /* renamed from: f */
    public static void m82164f(final Group group, final Topic topic, final TopicReply reply, final List<Attachment> attachmentList) {
        if (group == null || topic == null || attachmentList == null || attachmentList.isEmpty() || reply == null) {
            return;
        }
        new Thread(new b(group, topic, reply, attachmentList)).start();
    }

    /* renamed from: e */
    public static void m82163e(List<Group> groupList, Topic topic, List<AlbumItem> imgs, List<Attachment> attachmentList) {
        Iterator<Group> it = groupList.iterator();
        while (it.hasNext()) {
            m82162d(it.next(), topic, imgs, attachmentList);
        }
    }
}
