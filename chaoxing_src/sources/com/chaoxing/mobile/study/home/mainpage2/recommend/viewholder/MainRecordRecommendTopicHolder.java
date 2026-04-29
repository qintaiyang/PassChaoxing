package com.chaoxing.mobile.study.home.mainpage2.recommend.viewholder;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage2.recommend.AttViewContainer;
import com.chaoxing.mobile.study.home.mainpage2.recommend.C22467a;
import com.chaoxing.mobile.study.home.mainpage2.recommend.MainRecommendImageLayout;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.ImageItem;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import ie.C33960f;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainRecordRecommendTopicHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public View f82896a;

    /* renamed from: b */
    public ImageView f82897b;

    /* renamed from: c */
    public TextView f82898c;

    /* renamed from: d */
    public TextView f82899d;

    /* renamed from: e */
    public View f82900e;

    /* renamed from: f */
    public TextView f82901f;

    /* renamed from: g */
    public ImageView f82902g;

    /* renamed from: h */
    public ImageView f82903h;

    /* renamed from: i */
    public View f82904i;

    /* renamed from: j */
    public TextView f82905j;

    /* renamed from: k */
    public TextView f82906k;

    /* renamed from: l */
    public MainRecommendImageLayout f82907l;

    /* renamed from: m */
    public AttViewContainer f82908m;

    /* renamed from: n */
    public View f82909n;

    /* renamed from: o */
    public RelativeLayout f82910o;

    /* renamed from: p */
    public TextView f82911p;

    /* renamed from: q */
    public RelativeLayout f82912q;

    /* renamed from: r */
    public TextView f82913r;

    /* renamed from: s */
    public RelativeLayout f82914s;

    /* renamed from: t */
    public ImageView f82915t;

    /* renamed from: u */
    public TextView f82916u;

    /* renamed from: v */
    public View f82917v;

    /* renamed from: k */
    public static String m89695k(int count) {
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

    /* renamed from: l */
    public static String m89696l(long time) {
        if (time <= 0) {
            return "";
        }
        try {
            return (new Date(time).getYear() == new Date().getYear() ? new SimpleDateFormat(C17202j.f61500e) : new SimpleDateFormat(C37317b.f137893b)).format(Long.valueOf(time));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: m */
    private SpannableString m89697m(String title) {
        SpannableString spannableString = new SpannableString("  " + title);
        spannableString.setSpan(new C22467a(this.itemView.getContext(), C8207R.drawable.ic_main_recommed_hot_tag), 0, 1, 17);
        return spannableString;
    }

    /* renamed from: n */
    private void m89698n() {
        this.f82896a = this.itemView.findViewById(C8207R.id.top_container);
        this.f82897b = (ImageView) this.itemView.findViewById(C8207R.id.iv_group_avatar);
        this.f82898c = (TextView) this.itemView.findViewById(C8207R.id.tv_group_title);
        this.f82899d = (TextView) this.itemView.findViewById(C8207R.id.tv_topic_num);
        this.f82900e = this.itemView.findViewById(C8207R.id.tag_divider);
        this.f82901f = (TextView) this.itemView.findViewById(C8207R.id.tv_person_num);
        this.f82902g = (ImageView) this.itemView.findViewById(C8207R.id.iv_join);
        this.f82903h = (ImageView) this.itemView.findViewById(C8207R.id.iv_micro_start);
        this.f82904i = this.itemView.findViewById(C8207R.id.content_container);
        this.f82905j = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f82906k = (TextView) this.itemView.findViewById(C8207R.id.tv_content);
        this.f82907l = (MainRecommendImageLayout) this.itemView.findViewById(C8207R.id.image_container);
        this.f82908m = (AttViewContainer) this.itemView.findViewById(C8207R.id.view_att_container);
        this.f82909n = this.itemView.findViewById(C8207R.id.view_bottom_buttons);
        this.f82910o = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn1);
        this.f82911p = (TextView) this.itemView.findViewById(C8207R.id.tv_btn1);
        this.f82912q = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn2);
        this.f82913r = (TextView) this.itemView.findViewById(C8207R.id.tv_btn2);
        this.f82914s = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn3);
        this.f82915t = (ImageView) this.itemView.findViewById(C8207R.id.iv_btn3);
        this.f82916u = (TextView) this.itemView.findViewById(C8207R.id.tv_btn3);
        this.f82917v = this.itemView.findViewById(C8207R.id.view_divider);
    }

    /* renamed from: p */
    private void m89700p() {
        this.f82905j.setVisibility(8);
        this.f82906k.setVisibility(8);
        this.f82907l.setVisibility(8);
        this.f82908m.setVisibility(8);
        this.f82917v.setVisibility(8);
        this.f82896a.setVisibility(8);
        this.f82904i.setVisibility(8);
        this.f82915t.setImageResource(C8207R.drawable.dynamic_prise);
        this.f82902g.setVisibility(8);
        this.f82903h.setVisibility(8);
        this.f82909n.setVisibility(8);
        this.f82900e.setVisibility(8);
    }

    /* renamed from: s */
    private void m89701s(List<ImageItem> imageItems) {
        this.f82907l.setImages(imageItems);
        this.f82907l.setVisibility(0);
    }

    /* renamed from: q */
    public final void m89703q(RecommendTopic recommendTopic) {
        this.f82897b.setImageResource(C25727R.drawable.ic_group_head_item);
        C26119y.m106942q(this.f82897b.getContext(), ImageUrlBuilder.m98169l(recommendTopic.getCreaterPic()).m98180k(120).m98171b(), this.f82897b, C25727R.drawable.ic_group_head_item);
        this.f82898c.setText(recommendTopic.getCreaterName());
        this.f82899d.setText(m89696l(recommendTopic.getUpdateTime()));
        this.f82901f.setVisibility(8);
        this.f82896a.setVisibility(0);
        this.f82903h.setVisibility(8);
    }

    public MainRecordRecommendTopicHolder(@NonNull View itemView) {
        super(itemView);
        m89698n();
    }

    /* renamed from: o */
    public static String m89699o(String str) {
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
    public void m89702j(ResourceLog resourceLog, int position) throws Resources.NotFoundException {
        int i11;
        m89700p();
        if (resourceLog != null && resourceLog.getResource() != null) {
            Resource resource = resourceLog.getResource();
            Object contents = resource.getContents();
            if (contents instanceof RecommendTopic) {
                RecommendTopic recommendTopic = (RecommendTopic) contents;
                View view = this.f82917v;
                boolean z11 = false;
                if (position == 0) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
                view.setVisibility(i11);
                m89703q(recommendTopic);
                if (resource.getTop() == 1) {
                    z11 = true;
                }
                m89704r(recommendTopic, z11);
            }
        }
    }

    /* renamed from: r */
    public final void m89704r(RecommendTopic recommendTopic, boolean z11) throws Resources.NotFoundException {
        int i11;
        String s_replycount;
        int i12;
        String showSpraisecount;
        int i13 = 8;
        if (C33960f.m137137m(recommendTopic.getTitle())) {
            String strReplaceAll = recommendTopic.getTitle().replaceAll("\n", "");
            TextView textView = this.f82905j;
            SpannableString spannableStringM89697m = strReplaceAll;
            if (z11) {
                spannableStringM89697m = m89697m(strReplaceAll);
            }
            textView.setText(spannableStringM89697m);
            this.f82905j.setVisibility(0);
        } else {
            this.f82905j.setVisibility(8);
        }
        String strM89699o = m89699o(recommendTopic.getContent());
        this.f82906k.setText(strM89699o);
        TextView textView2 = this.f82906k;
        if (C33960f.m137137m(strM89699o)) {
            i13 = 0;
        }
        textView2.setVisibility(i13);
        TextView textView3 = this.f82905j;
        if (this.f82906k.getVisibility() == 0) {
            i11 = 2;
        } else {
            i11 = 3;
        }
        textView3.setMaxLines(i11);
        if (recommendTopic.getImageItems() != null && !recommendTopic.getImageItems().isEmpty()) {
            m89701s(recommendTopic.getImageItems());
        }
        this.f82908m.setAttachments(recommendTopic.getAttachment());
        TextView textView4 = this.f82913r;
        if (recommendTopic.isShowReplyCount()) {
            s_replycount = recommendTopic.getS_replycount();
        } else {
            s_replycount = "评论";
        }
        textView4.setText(s_replycount);
        ImageView imageView = this.f82915t;
        if (recommendTopic.getIsPraise() == 1) {
            i12 = C8207R.drawable.ic_main_recommend_prised;
        } else {
            i12 = C8207R.drawable.ic_main_recommend_prise;
        }
        imageView.setImageResource(i12);
        TextView textView5 = this.f82916u;
        if (recommendTopic.isShowPraiseCount()) {
            showSpraisecount = recommendTopic.getShowSpraisecount();
        } else {
            showSpraisecount = "赞";
        }
        textView5.setText(showSpraisecount);
        this.f82909n.setVisibility(0);
        int iM23592a = (int) C6514d.m23592a(this.f82909n.getContext(), 12.0f);
        this.f82909n.setPadding(0, iM23592a, 0, iM23592a);
        this.f82904i.setVisibility(0);
    }
}
