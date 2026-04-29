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
import com.chaoxing.mobile.study.home.mainpage2.recommend.ZhiVideoView;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.ImageItem;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote;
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
public class MainRecordRecommendNoteHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public View f82871a;

    /* renamed from: b */
    public ImageView f82872b;

    /* renamed from: c */
    public TextView f82873c;

    /* renamed from: d */
    public View f82874d;

    /* renamed from: e */
    public TextView f82875e;

    /* renamed from: f */
    public View f82876f;

    /* renamed from: g */
    public TextView f82877g;

    /* renamed from: h */
    public ImageView f82878h;

    /* renamed from: i */
    public ImageView f82879i;

    /* renamed from: j */
    public ImageView f82880j;

    /* renamed from: k */
    public View f82881k;

    /* renamed from: l */
    public TextView f82882l;

    /* renamed from: m */
    public TextView f82883m;

    /* renamed from: n */
    public MainRecommendImageLayout f82884n;

    /* renamed from: o */
    public AttViewContainer f82885o;

    /* renamed from: p */
    public ZhiVideoView f82886p;

    /* renamed from: q */
    public View f82887q;

    /* renamed from: r */
    public RelativeLayout f82888r;

    /* renamed from: s */
    public TextView f82889s;

    /* renamed from: t */
    public RelativeLayout f82890t;

    /* renamed from: u */
    public TextView f82891u;

    /* renamed from: v */
    public RelativeLayout f82892v;

    /* renamed from: w */
    public ImageView f82893w;

    /* renamed from: x */
    public TextView f82894x;

    /* renamed from: y */
    public View f82895y;

    /* renamed from: q */
    public final void m89690q(RecommendNote recommendNote, String logo, int sourceType) {
        if (sourceType == 1) {
            this.f82872b.setImageResource(C8207R.drawable.ic_main_recommend_micro_read);
            this.f82873c.setText(C8207R.string.string_home_tab_micro_read);
            C26119y.m106942q(this.f82872b.getContext(), ImageUrlBuilder.m98169l(logo).m98180k(120).m98171b(), this.f82872b, C8207R.drawable.ic_main_recommend_micro_read);
            this.f82875e.setText(m89683k(recommendNote.getwCardNumber()) + "帖子");
            this.f82875e.setVisibility(0);
            this.f82877g.setText(m89683k(recommendNote.getwContributorNumber()) + "人投稿");
            this.f82877g.setVisibility(0);
            this.f82874d.setVisibility((recommendNote.getwCardNumber() > 0 || recommendNote.getwContributorNumber() > 0) ? 0 : 8);
        } else if (sourceType == 2) {
            this.f82872b.setImageResource(C8207R.drawable.ic_main_recommend_zhi_video);
            this.f82873c.setText(C8207R.string.string_home_tab_zhi_video);
            C26119y.m106942q(this.f82872b.getContext(), ImageUrlBuilder.m98169l(logo).m98180k(120).m98171b(), this.f82872b, C8207R.drawable.ic_main_recommend_zhi_video);
            this.f82875e.setText(m89683k(recommendNote.getzCardNumber()) + "帖子");
            this.f82875e.setVisibility(0);
            this.f82877g.setText(m89683k(recommendNote.getzContributorNumber()) + "人投稿");
            this.f82877g.setVisibility(0);
            this.f82874d.setVisibility((recommendNote.getzCardNumber() > 0 || recommendNote.getzContributorNumber() > 0) ? 0 : 8);
        }
        this.f82876f.setVisibility(0);
        this.f82880j.setVisibility(8);
        this.f82871a.setVisibility(0);
    }

    /* renamed from: u */
    public final void m89694u(List<ImageItem> imageItems, int sourceType) {
        if (sourceType == 2 && imageItems != null && !imageItems.isEmpty()) {
            ImageItem imageItem = imageItems.get(0);
            if (imageItem.isVideo()) {
                this.f82886p.setData(imageItem);
                this.f82886p.setVisibility(0);
                return;
            }
        }
        this.f82884n.setImages(imageItems);
        this.f82884n.setVisibility(0);
    }

    /* renamed from: k */
    public static String m89683k(int count) {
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
    public static String m89684l(long time) {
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

    /* renamed from: n */
    private void m89685n() {
        this.f82871a = this.itemView.findViewById(C8207R.id.top_container);
        this.f82872b = (ImageView) this.itemView.findViewById(C8207R.id.iv_avatar);
        this.f82873c = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
        this.f82874d = this.itemView.findViewById(C8207R.id.ll_tag_container);
        this.f82875e = (TextView) this.itemView.findViewById(C8207R.id.tv_note_tag);
        this.f82876f = this.itemView.findViewById(C8207R.id.tag_divider);
        this.f82877g = (TextView) this.itemView.findViewById(C8207R.id.tv_note_time);
        this.f82878h = (ImageView) this.itemView.findViewById(C8207R.id.iv_follow);
        this.f82879i = (ImageView) this.itemView.findViewById(C8207R.id.iv_start);
        this.f82880j = (ImageView) this.itemView.findViewById(C8207R.id.iv_micro_start);
        this.f82881k = this.itemView.findViewById(C8207R.id.content_container);
        this.f82882l = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f82883m = (TextView) this.itemView.findViewById(C8207R.id.tv_content);
        this.f82884n = (MainRecommendImageLayout) this.itemView.findViewById(C8207R.id.image_container);
        this.f82886p = (ZhiVideoView) this.itemView.findViewById(C8207R.id.image_zhi_video);
        this.f82885o = (AttViewContainer) this.itemView.findViewById(C8207R.id.view_att_container);
        this.f82887q = this.itemView.findViewById(C8207R.id.view_bottom_buttons);
        this.f82888r = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn1);
        this.f82889s = (TextView) this.itemView.findViewById(C8207R.id.tv_btn1);
        this.f82890t = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn2);
        this.f82891u = (TextView) this.itemView.findViewById(C8207R.id.tv_btn2);
        this.f82892v = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_btn3);
        this.f82893w = (ImageView) this.itemView.findViewById(C8207R.id.iv_btn3);
        this.f82894x = (TextView) this.itemView.findViewById(C8207R.id.tv_btn3);
        this.f82895y = this.itemView.findViewById(C8207R.id.view_divider);
    }

    /* renamed from: p */
    private void m89687p() {
        this.f82871a.setVisibility(8);
        this.f82882l.setVisibility(8);
        this.f82883m.setVisibility(8);
        this.f82875e.setVisibility(8);
        this.f82876f.setVisibility(8);
        this.f82884n.setVisibility(8);
        this.f82885o.setVisibility(8);
        this.f82886p.setVisibility(8);
        this.f82895y.setVisibility(8);
        this.f82881k.setVisibility(8);
        this.f82893w.setImageResource(C8207R.drawable.dynamic_prise);
        this.f82878h.setVisibility(8);
        this.f82879i.setVisibility(8);
        this.f82880j.setVisibility(8);
        this.f82887q.setVisibility(8);
    }

    /* renamed from: m */
    public final SpannableString m89689m(String title) {
        SpannableString spannableString = new SpannableString("  " + title);
        spannableString.setSpan(new C22467a(this.itemView.getContext(), C8207R.drawable.ic_main_recommed_hot_tag), 0, 1, 17);
        return spannableString;
    }

    /* renamed from: r */
    public final void m89691r(RecommendNote recommendNote) {
        this.f82872b.setImageResource(C25727R.drawable.ic_group_head_item);
        C26119y.m106942q(this.f82872b.getContext(), ImageUrlBuilder.m98169l(recommendNote.getCoverImg()).m98180k(120).m98171b(), this.f82872b, C25727R.drawable.ic_group_head_item);
        this.f82873c.setText(recommendNote.getCreaterName());
        this.f82877g.setText(m89684l(recommendNote.getUpdateTime()));
        this.f82878h.setVisibility(8);
        this.f82871a.setVisibility(0);
    }

    /* renamed from: s */
    public final void m89692s(RecommendNote recommendNote) {
        this.f82872b.setImageResource(C25727R.drawable.ic_group_head_item);
        C26119y.m106942q(this.f82872b.getContext(), ImageUrlBuilder.m98169l(C33960f.m137137m(recommendNote.getLogo()) ? recommendNote.getLogo() : recommendNote.getCoverImg()).m98180k(120).m98171b(), this.f82872b, C25727R.drawable.ic_group_head_item);
        this.f82873c.setText(C33960f.m137137m(recommendNote.getMicroName()) ? recommendNote.getMicroName() : recommendNote.getCreaterName());
        this.f82874d.setVisibility(8);
        this.f82880j.setVisibility(8);
        this.f82871a.setVisibility(0);
    }

    public MainRecordRecommendNoteHolder(@NonNull View itemView) {
        super(itemView);
        m89685n();
    }

    /* renamed from: o */
    public static String m89686o(String str) {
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
    public void m89688j(ResourceLog resourceLog, int position) throws Resources.NotFoundException {
        int i11;
        m89687p();
        if (resourceLog != null && resourceLog.getResource() != null) {
            Resource resource = resourceLog.getResource();
            Object contents = resource.getContents();
            if (contents instanceof RecommendNote) {
                RecommendNote recommendNote = (RecommendNote) contents;
                View view = this.f82895y;
                boolean z11 = false;
                if (position == 0) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
                view.setVisibility(i11);
                m89691r(recommendNote);
                int sourceType = resource.getSourceType();
                if (resource.getTop() == 1) {
                    z11 = true;
                }
                m89693t(recommendNote, sourceType, z11);
            }
        }
    }

    /* renamed from: t */
    public final void m89693t(RecommendNote recommendNote, int i11, boolean z11) throws Resources.NotFoundException {
        int i12;
        String s_replycount;
        int i13;
        String showSpraisecount;
        int i14 = 8;
        if (C33960f.m137137m(recommendNote.getTitle())) {
            String strReplaceAll = recommendNote.getTitle().replaceAll("\n", "");
            TextView textView = this.f82882l;
            SpannableString spannableStringM89689m = strReplaceAll;
            if (z11) {
                spannableStringM89689m = m89689m(strReplaceAll);
            }
            textView.setText(spannableStringM89689m);
            this.f82882l.setVisibility(0);
        } else {
            this.f82882l.setVisibility(8);
        }
        String strM89686o = m89686o(recommendNote.getContent());
        this.f82883m.setText(strM89686o);
        TextView textView2 = this.f82883m;
        if (C33960f.m137137m(strM89686o)) {
            i14 = 0;
        }
        textView2.setVisibility(i14);
        TextView textView3 = this.f82882l;
        if (this.f82883m.getVisibility() == 0) {
            i12 = 2;
        } else {
            i12 = 3;
        }
        textView3.setMaxLines(i12);
        if (recommendNote.getImageItems() != null && !recommendNote.getImageItems().isEmpty()) {
            m89694u(recommendNote.getImageItems(), i11);
        }
        this.f82885o.setAttachments(recommendNote.getAttachment());
        TextView textView4 = this.f82891u;
        if (recommendNote.isShowReplyCount()) {
            s_replycount = recommendNote.getS_replycount();
        } else {
            s_replycount = "评论";
        }
        textView4.setText(s_replycount);
        ImageView imageView = this.f82893w;
        if (recommendNote.getIsPraise() == 1) {
            i13 = C8207R.drawable.ic_main_recommend_prised;
        } else {
            i13 = C8207R.drawable.ic_main_recommend_prise;
        }
        imageView.setImageResource(i13);
        TextView textView5 = this.f82894x;
        if (recommendNote.isShowPraiseCount()) {
            showSpraisecount = recommendNote.getShowSpraisecount();
        } else {
            showSpraisecount = "赞";
        }
        textView5.setText(showSpraisecount);
        this.f82887q.setVisibility(0);
        int iM23592a = (int) C6514d.m23592a(this.f82887q.getContext(), 12.0f);
        this.f82887q.setPadding(0, iM23592a, 0, iM23592a);
        this.f82881k.setVisibility(0);
    }
}
