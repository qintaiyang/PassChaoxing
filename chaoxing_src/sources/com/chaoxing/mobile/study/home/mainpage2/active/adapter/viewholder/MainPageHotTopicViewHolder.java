package com.chaoxing.mobile.study.home.mainpage2.active.adapter.viewholder;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.active.HotImageLayout;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainHotGroup;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import ie.C33960f;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageHotTopicViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public View f82637a;

    /* renamed from: b */
    public ImageView f82638b;

    /* renamed from: c */
    public TextView f82639c;

    /* renamed from: d */
    public TextView f82640d;

    /* renamed from: e */
    public TextView f82641e;

    /* renamed from: f */
    public ImageView f82642f;

    /* renamed from: g */
    public View f82643g;

    /* renamed from: h */
    public TextView f82644h;

    /* renamed from: i */
    public TextView f82645i;

    /* renamed from: j */
    public HotImageLayout f82646j;

    /* renamed from: k */
    public AttachmentViewLayout f82647k;

    /* renamed from: l */
    public RelativeLayout f82648l;

    /* renamed from: m */
    public TextView f82649m;

    /* renamed from: n */
    public RelativeLayout f82650n;

    /* renamed from: o */
    public TextView f82651o;

    /* renamed from: p */
    public RelativeLayout f82652p;

    /* renamed from: q */
    public ImageView f82653q;

    /* renamed from: r */
    public TextView f82654r;

    /* renamed from: s */
    public View f82655s;

    /* renamed from: l */
    public static String m89374l(int count) {
        if (count <= 0) {
            return "";
        }
        if (count < 10000) {
            return count + "";
        }
        if (count > 100000) {
            return "10万+";
        }
        return new BigDecimal(count / 10000.0d).setScale(1, 4).doubleValue() + "万";
    }

    /* renamed from: m */
    public static String m89375m(long time) {
        return time > 0 ? new SimpleDateFormat("MM-dd HH:mm").format(Long.valueOf(time)) : "";
    }

    /* renamed from: o */
    private void m89376o() {
        this.f82637a = this.itemView.findViewById(C8207R.id.group_container);
        this.f82638b = (ImageView) this.itemView.findViewById(C8207R.id.iv_group_avatar);
        this.f82639c = (TextView) this.itemView.findViewById(C8207R.id.tv_group_title);
        this.f82640d = (TextView) this.itemView.findViewById(C8207R.id.tv_topic_num);
        this.f82641e = (TextView) this.itemView.findViewById(C8207R.id.tv_person_num);
        this.f82642f = (ImageView) this.itemView.findViewById(C8207R.id.iv_join);
        this.f82643g = this.itemView.findViewById(C8207R.id.topic_container);
        this.f82644h = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f82645i = (TextView) this.itemView.findViewById(C8207R.id.tv_content);
        this.f82646j = (HotImageLayout) this.itemView.findViewById(C8207R.id.image_container);
        this.f82647k = (AttachmentViewLayout) this.itemView.findViewById(C8207R.id.view_attachments);
        this.f82648l = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn1);
        this.f82649m = (TextView) this.itemView.findViewById(C8207R.id.tv_btn1);
        this.f82650n = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn2);
        this.f82651o = (TextView) this.itemView.findViewById(C8207R.id.tv_btn2);
        this.f82652p = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn3);
        this.f82653q = (ImageView) this.itemView.findViewById(C8207R.id.iv_btn3);
        this.f82654r = (TextView) this.itemView.findViewById(C8207R.id.tv_btn3);
        this.f82655s = this.itemView.findViewById(C8207R.id.view_divider);
    }

    /* renamed from: k */
    public final void m89379k(MainHotGroup hotGroup, int position) throws Resources.NotFoundException {
        this.f82655s.setVisibility(position == 0 ? 8 : 0);
        m89382r(hotGroup);
        m89383s(hotGroup);
    }

    /* renamed from: q */
    public final void m89381q() {
        this.f82644h.setVisibility(8);
        this.f82645i.setVisibility(8);
        this.f82646j.setVisibility(8);
        this.f82647k.setVisibility(8);
        this.f82655s.setVisibility(8);
        this.f82637a.setVisibility(8);
        this.f82643g.setVisibility(8);
        this.f82653q.setImageResource(C8207R.drawable.dynamic_prise);
        this.f82642f.setVisibility(8);
    }

    /* renamed from: r */
    public final void m89382r(MainHotGroup hotGroup) {
        this.f82638b.setImageResource(C25727R.drawable.ic_group_head_item);
        C26119y.m106942q(this.f82638b.getContext(), ImageUrlBuilder.m98169l(m89380n(hotGroup)).m98180k(120).m98171b(), this.f82638b, C25727R.drawable.ic_group_head_item);
        this.f82639c.setText(hotGroup.getName());
        if (hotGroup.isShowMemberCount()) {
            this.f82641e.setText(hotGroup.getS_memCount2() + "人");
        }
        if (hotGroup.isShowTopicCount()) {
            this.f82640d.setText(hotGroup.getS_topicCount2() + "话题");
        }
        this.f82637a.setVisibility(0);
        this.f82642f.setImageResource(hotGroup.getJoinState() == 1 ? C8207R.drawable.ic_main_hot_group_joined : C8207R.drawable.ic_main_hot_group_join);
        this.f82642f.setEnabled(hotGroup.getJoinState() != 1);
        this.f82642f.setVisibility(0);
    }

    /* renamed from: u */
    public final void m89385u(List<TopicImage> imageList) {
        ArrayList arrayList = new ArrayList();
        Iterator<TopicImage> it = imageList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getLitimg());
        }
        this.f82646j.m89284e(arrayList, "");
        this.f82646j.setVisibility(0);
    }

    public MainPageHotTopicViewHolder(@NonNull View itemView) {
        super(itemView);
        m89376o();
    }

    /* renamed from: p */
    public static String m89377p(String str) {
        if (C33960f.m137127c(str)) {
            return "";
        }
        try {
            String strTrim = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n").trim();
            if (C26117w.m106867s(strTrim)) {
                return "";
            }
            if (!C26117w.m106867s(strTrim) && strTrim.charAt(0) == '\n') {
                strTrim = strTrim.substring(1);
            }
            if (!C26117w.m106867s(strTrim) && strTrim.charAt(strTrim.length() - 1) == '\n') {
                return strTrim.substring(0, strTrim.length() - 1);
            }
            return strTrim;
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    /* renamed from: j */
    public void m89378j(Resource resource, int position) throws Resources.NotFoundException {
        m89381q();
        Object contents = resource.getContents();
        if (contents instanceof MainHotGroup) {
            m89379k((MainHotGroup) contents, position);
        }
    }

    /* renamed from: n */
    public final String m89380n(MainHotGroup group) {
        String logo;
        if (group.getLogo_img() != null) {
            logo = group.getLogo_img().getImgUrl();
        } else if (group.getLogo() != null) {
            logo = group.getLogo();
        } else {
            logo = null;
        }
        if (logo == null) {
            return "";
        }
        return logo;
    }

    /* renamed from: s */
    public final void m89383s(MainHotGroup hotGroup) throws Resources.NotFoundException {
        int i11;
        String strM89374l;
        int i12;
        String strM89374l2;
        Topic showHotTopic = hotGroup.getShowHotTopic();
        if (showHotTopic != null) {
            int i13 = 8;
            if (C33960f.m137137m(showHotTopic.getTitle())) {
                this.f82644h.setText(showHotTopic.getTitle().replaceAll("\n", ""));
                this.f82644h.setVisibility(0);
            } else {
                this.f82644h.setVisibility(8);
            }
            String strM89377p = m89377p(showHotTopic.getContent());
            this.f82645i.setText(strM89377p);
            TextView textView = this.f82645i;
            if (C33960f.m137137m(strM89377p)) {
                i13 = 0;
            }
            textView.setVisibility(i13);
            TextView textView2 = this.f82644h;
            if (this.f82645i.getVisibility() == 0) {
                i11 = 2;
            } else {
                i11 = 3;
            }
            textView2.setMaxLines(i11);
            if (showHotTopic.getContent_imgs() != null && !showHotTopic.getContent_imgs().isEmpty()) {
                m89385u(showHotTopic.getContent_imgs());
            }
            if (showHotTopic.getAttachment() != null) {
                m89384t(showHotTopic.getAttachment());
            }
            TextView textView3 = this.f82651o;
            if (showHotTopic.getReply_count() > 0) {
                strM89374l = m89374l(showHotTopic.getReply_count());
            } else {
                strM89374l = "评论";
            }
            textView3.setText(strM89374l);
            ImageView imageView = this.f82653q;
            if (showHotTopic.getIsPraise() == 1) {
                i12 = C8207R.drawable.dynamic_prised;
            } else {
                i12 = C8207R.drawable.dynamic_prise;
            }
            imageView.setImageResource(i12);
            TextView textView4 = this.f82654r;
            if (showHotTopic.getPraise_count() > 0) {
                strM89374l2 = m89374l(showHotTopic.getPraise_count());
            } else {
                strM89374l2 = "赞";
            }
            textView4.setText(strM89374l2);
        }
        this.f82643g.setVisibility(0);
    }

    /* renamed from: t */
    public final void m89384t(List<Attachment> attList) throws Resources.NotFoundException {
        if (!attList.isEmpty()) {
            this.f82647k.setAttachmentList(attList.subList(0, 1));
            this.f82647k.setVisibility(0);
        }
    }
}
