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
import com.fanzhou.util.C26117w;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicChapterView extends LinearLayout {

    /* renamed from: a */
    public View f69028a;

    /* renamed from: b */
    public View f69029b;

    /* renamed from: c */
    public Context f69030c;

    /* renamed from: d */
    public View f69031d;

    /* renamed from: e */
    public TextView f69032e;

    /* renamed from: f */
    public TextView f69033f;

    /* renamed from: g */
    public TextView f69034g;

    /* renamed from: h */
    public TextView f69035h;

    /* renamed from: i */
    public TextView f69036i;

    /* renamed from: j */
    public DynamicItemImageAndVideoLayout f69037j;

    /* renamed from: k */
    public String f69038k;

    /* renamed from: l */
    public DynamicDataInfo f69039l;

    public ShareDynamicChapterView(Context context) {
        super(context);
        this.f69038k = "";
        m74482a(context);
    }

    /* renamed from: a */
    public final void m74482a(Context context) {
        this.f69030c = context;
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_chapter_new, this);
        this.f69028a = findViewById(C8207R.id.container);
        this.f69029b = findViewById(C8207R.id.content_view);
        this.f69031d = findViewById(C8207R.id.ll_top);
        this.f69032e = (TextView) findViewById(C8207R.id.tv_creator);
        this.f69033f = (TextView) findViewById(C8207R.id.tvRecommend);
        this.f69034g = (TextView) findViewById(C8207R.id.tv_chapter);
        this.f69035h = (TextView) findViewById(C8207R.id.tv_note_title);
        this.f69036i = (TextView) findViewById(C8207R.id.tv_note_content);
        this.f69037j = (DynamicItemImageAndVideoLayout) findViewById(C8207R.id.vg_images);
    }

    public void setPaddingLeft(int paddingLeft) {
        View view = this.f69029b;
        view.setPadding(paddingLeft, view.getPaddingTop(), this.f69029b.getPaddingRight(), this.f69029b.getPaddingBottom());
    }

    public void setPaddingRight(int paddingRight) {
        View view = this.f69029b;
        view.setPadding(view.getPaddingLeft(), this.f69029b.getPaddingTop(), paddingRight, this.f69029b.getPaddingBottom());
    }

    public void setTitle_type(String title_type) {
        this.f69038k = title_type;
    }

    public void setDynamicRecommendInfo(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        this.f69039l = dynamicDataInfo;
        DynamicSubject data = dynamicDataInfo.getData();
        List<TopicImage> imgs = data.getImgs();
        if (imgs != null && !imgs.isEmpty()) {
            this.f69037j.setVisibility(0);
            this.f69037j.m74132m(imgs, imgs.size(), null, false);
            this.f69035h.setMaxLines(2);
            this.f69036i.setMaxLines(3);
        } else {
            this.f69037j.setVisibility(8);
            this.f69035h.setMaxLines(3);
            this.f69036i.setMaxLines(5);
        }
        if (type == 3) {
            this.f69034g.setVisibility(8);
        } else {
            this.f69034g.setVisibility(0);
            this.f69034g.setText(data.getSummary());
        }
        if (type == 3) {
            this.f69032e.setText(data.getMagname());
        } else {
            this.f69032e.setText(data.getResTitle());
        }
        this.f69032e.setVisibility(0);
        this.f69032e.setCompoundDrawables(null, null, null, null);
        String summary = data.getSummary();
        if (type == 3) {
            String resTitle = data.getResTitle();
            if (C26117w.m106865q(resTitle)) {
                this.f69035h.setVisibility(8);
            } else {
                this.f69035h.setVisibility(0);
                C22796u.m91479f(this.f69035h, resTitle);
            }
        } else {
            this.f69035h.setVisibility(8);
        }
        if (type != 3 || TextUtils.isEmpty(summary)) {
            this.f69036i.setVisibility(8);
        } else {
            this.f69036i.setVisibility(0);
            C22796u.m91479f(this.f69036i, summary);
        }
        if (C26117w.m106852d(this.f69038k, "1") && dynamicDataInfo.getIsActivity() == 1) {
            this.f69033f.setVisibility(0);
            this.f69033f.setText("活动");
        }
        if (C26117w.m106852d(this.f69038k, "12")) {
            this.f69033f.setVisibility(8);
        }
    }

    public ShareDynamicChapterView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69038k = "";
        m74482a(context);
    }
}
