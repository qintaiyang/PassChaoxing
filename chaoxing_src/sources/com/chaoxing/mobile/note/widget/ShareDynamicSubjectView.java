package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicSubject;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicSubjectView extends LinearLayout {

    /* renamed from: a */
    public View f69178a;

    /* renamed from: b */
    public View f69179b;

    /* renamed from: c */
    public Context f69180c;

    /* renamed from: d */
    public CircleImageView f69181d;

    /* renamed from: e */
    public View f69182e;

    /* renamed from: f */
    public TextView f69183f;

    /* renamed from: g */
    public TextView f69184g;

    /* renamed from: h */
    public TextView f69185h;

    /* renamed from: i */
    public TextView f69186i;

    /* renamed from: j */
    public DynamicItemImageAndVideoLayout f69187j;

    /* renamed from: k */
    public String f69188k;

    /* renamed from: l */
    public DynamicDataInfo f69189l;

    public ShareDynamicSubjectView(Context context) {
        super(context);
        this.f69188k = "";
        m74519a(context);
    }

    /* renamed from: a */
    public final void m74519a(Context context) {
        this.f69180c = context;
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_subject_new, this);
        this.f69178a = findViewById(C8207R.id.container);
        this.f69179b = findViewById(C8207R.id.content_view);
        this.f69181d = (CircleImageView) findViewById(C8207R.id.ga_avatar);
        this.f69182e = findViewById(C8207R.id.ll_top);
        this.f69183f = (TextView) findViewById(C8207R.id.tv_creator);
        this.f69184g = (TextView) findViewById(C8207R.id.tvRecommend);
        this.f69185h = (TextView) findViewById(C8207R.id.tv_note_title);
        this.f69186i = (TextView) findViewById(C8207R.id.tv_note_content);
        this.f69187j = (DynamicItemImageAndVideoLayout) findViewById(C8207R.id.vg_images);
    }

    public void setPaddingLeft(int paddingLeft) {
        View view = this.f69179b;
        view.setPadding(paddingLeft, view.getPaddingTop(), this.f69179b.getPaddingRight(), this.f69179b.getPaddingBottom());
    }

    public void setPaddingRight(int paddingRight) {
        View view = this.f69179b;
        view.setPadding(view.getPaddingLeft(), this.f69179b.getPaddingTop(), paddingRight, this.f69179b.getPaddingBottom());
    }

    public void setTitle_type(String title_type) {
        this.f69188k = title_type;
    }

    /* renamed from: b */
    public final void m74520b(String logo) {
        C26119y.m106942q(getContext(), logo, this.f69181d, C25727R.drawable.icon_user_head_portrait);
    }

    public void setDynamicRecommendInfo(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        this.f69189l = dynamicDataInfo;
        DynamicSubject data = dynamicDataInfo.getData();
        this.f69184g.setText("推荐");
        if (type == 4) {
            this.f69181d.setVisibility(8);
        } else {
            this.f69181d.setVisibility(0);
        }
        List<TopicImage> imgs = data.getImgs();
        if (imgs != null && !imgs.isEmpty()) {
            this.f69187j.setVisibility(0);
            this.f69187j.m74132m(imgs, imgs.size(), null, false);
            this.f69185h.setMaxLines(2);
            this.f69186i.setMaxLines(3);
        } else {
            this.f69187j.setVisibility(8);
            this.f69185h.setMaxLines(3);
            this.f69186i.setMaxLines(5);
        }
        if (type == 3) {
            this.f69183f.setText(data.getMagname());
        } else {
            this.f69183f.setText(data.getResTitle());
        }
        this.f69183f.setVisibility(0);
        if (type == 3) {
            m74520b(data.getResLogo());
        }
        String summary = data.getSummary();
        if (type == 3) {
            String resTitle = data.getResTitle();
            if (C26117w.m106865q(resTitle)) {
                this.f69185h.setVisibility(8);
            } else {
                this.f69185h.setVisibility(0);
                C22796u.m91479f(this.f69185h, resTitle);
            }
        } else {
            this.f69185h.setVisibility(8);
        }
        if (type != 3 || TextUtils.isEmpty(summary)) {
            this.f69186i.setVisibility(8);
        } else {
            this.f69186i.setVisibility(0);
            C22796u.m91479f(this.f69186i, summary);
        }
        if (C26117w.m106852d(this.f69188k, "1") && dynamicDataInfo.getIsActivity() == 1) {
            this.f69184g.setVisibility(0);
            this.f69184g.setText("活动");
        }
        if (C26117w.m106852d(this.f69188k, "12")) {
            this.f69184g.setVisibility(8);
        }
    }

    public ShareDynamicSubjectView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69188k = "";
        m74519a(context);
    }
}
