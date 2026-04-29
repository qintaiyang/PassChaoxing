package com.chaoxing.mobile.note.p238ui;

import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicSubject;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18567u1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public String f67275c = "";

    /* renamed from: d */
    public boolean f67276d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.u1$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_share_dynamic_subject_new;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return ShareDynamicListAdapterNew.f65320W0;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        if (parcelable instanceof DynamicDataInfo) {
            m72981i(baseViewHolder, parcelable);
        }
    }

    /* renamed from: g */
    public final void m72979g(String logo, ImageView imageView) {
        C26119y.m106942q(this.f150820a, logo, imageView, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: h */
    public void m72980h(boolean choiceModel) {
        this.f67276d = choiceModel;
    }

    /* renamed from: i */
    public void m72981i(BaseViewHolder baseViewHolder, Parcelable parcelable) {
        DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
        DynamicSubject data = dynamicDataInfo.getData();
        if (data == null) {
            return;
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvRecommend);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_note_title);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_note_content);
        TextView textView4 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_creator);
        if (this.f67276d) {
            baseViewHolder.m18655C(C8207R.id.cb_selected, true);
        } else {
            baseViewHolder.m18655C(C8207R.id.cb_selected, false);
        }
        ((CheckBox) baseViewHolder.m18688t(C8207R.id.cb_selected)).setButtonDrawable(C25727R.drawable.group_member_mr_checked);
        DynamicItemImageAndVideoLayout dynamicItemImageAndVideoLayout = (DynamicItemImageAndVideoLayout) baseViewHolder.m18688t(C8207R.id.vg_images);
        textView.setText("推荐");
        int type = dynamicDataInfo.getType();
        CircleImageView circleImageView = (CircleImageView) baseViewHolder.m18688t(C8207R.id.ga_avatar);
        if (type == 4) {
            circleImageView.setVisibility(8);
        } else {
            circleImageView.setVisibility(0);
        }
        List<TopicImage> imgs = data.getImgs();
        dynamicItemImageAndVideoLayout.m74133n(imgs, null);
        if (imgs == null || imgs.isEmpty()) {
            textView2.setMaxLines(3);
            textView3.setMaxLines(5);
        } else {
            textView2.setMaxLines(2);
            textView3.setMaxLines(3);
        }
        if (type == 3) {
            textView4.setText(data.getMagname());
        } else {
            textView4.setText(data.getResTitle());
        }
        textView4.setVisibility(0);
        if (type == 3) {
            m72979g(data.getResLogo(), circleImageView);
        }
        String summary = data.getSummary();
        if (type == 3) {
            String resTitle = data.getResTitle();
            if (C26117w.m106865q(resTitle)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                C22796u.m91479f(textView2, resTitle);
            }
        } else {
            textView2.setVisibility(8);
        }
        baseViewHolder.m18688t(C8207R.id.cb_selected).setOnClickListener(new a());
        if (type != 3 || TextUtils.isEmpty(summary)) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            C22796u.m91479f(textView3, summary);
        }
        if (C26117w.m106852d(this.f67275c, "1") && dynamicDataInfo.getIsActivity() == 1) {
            textView.setVisibility(0);
            textView.setText("活动");
        }
        if (C26117w.m106852d(this.f67275c, "12")) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: j */
    public void m72982j(String title_type) {
        this.f67275c = title_type;
    }
}
