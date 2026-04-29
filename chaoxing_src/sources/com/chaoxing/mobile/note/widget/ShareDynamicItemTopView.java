package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicGroup;
import com.chaoxing.mobile.group.DynamicNote;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicSubject;
import com.chaoxing.mobile.group.DynamicTopic;
import com.chaoxing.mobile.group.TopicImage;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicItemTopView extends LinearLayout {

    /* renamed from: a */
    public View f69040a;

    /* renamed from: b */
    public TextView f69041b;

    /* renamed from: c */
    public TextView f69042c;

    /* renamed from: d */
    public ImageView f69043d;

    /* renamed from: e */
    public View f69044e;

    /* renamed from: f */
    public Context f69045f;

    /* renamed from: g */
    public DynamicRecommend f69046g;

    public ShareDynamicItemTopView(Context context) {
        super(context);
        m74483a(context);
    }

    /* renamed from: a */
    public final void m74483a(Context context) {
        this.f69045f = context;
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_top_view, this);
        this.f69040a = findViewById(C8207R.id.container);
        this.f69041b = (TextView) findViewById(C8207R.id.tvTag);
        this.f69042c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f69043d = (ImageView) findViewById(C8207R.id.iv_note_img);
        this.f69044e = findViewById(C8207R.id.viewline1);
    }

    public void setDynamicRecommendInfo(final DynamicRecommend recommendInfo) {
        DynamicSubject dynamicSubject;
        this.f69042c.setText(recommendInfo.getTitle());
        this.f69046g = recommendInfo;
        int type = recommendInfo.getType();
        if (type == 1) {
            DynamicTopic dynamicTopic = recommendInfo.getDynamicTopic();
            if (dynamicTopic != null) {
                List<String> imgs = dynamicTopic.getImgs();
                if (imgs.isEmpty()) {
                    return;
                }
                imgs.get(0);
                return;
            }
            return;
        }
        if (type == 4) {
            DynamicNote dynamicNote = recommendInfo.getDynamicNote();
            if (dynamicNote != null) {
                List<String> imgs2 = dynamicNote.getImgs();
                if (imgs2.isEmpty()) {
                    return;
                }
                imgs2.get(0);
                return;
            }
            return;
        }
        if (type == 5) {
            DynamicGroup dynamicGroup = recommendInfo.getDynamicGroup();
            if (dynamicGroup != null) {
                dynamicGroup.getLogo().isEmpty();
                return;
            }
            return;
        }
        if (type == 100000001) {
            DynamicSubject dynamicSubject2 = recommendInfo.getDynamicSubject();
            if (dynamicSubject2 != null) {
                List<TopicImage> imgs3 = dynamicSubject2.getImgs();
                if (imgs3.isEmpty()) {
                    return;
                }
                imgs3.get(0).getLitimg();
                return;
            }
            return;
        }
        if (type != 100000006 || (dynamicSubject = recommendInfo.getDynamicSubject()) == null) {
            return;
        }
        List<TopicImage> imgs4 = dynamicSubject.getImgs();
        if (imgs4.isEmpty()) {
            return;
        }
        imgs4.get(0).getLitimg();
    }

    public ShareDynamicItemTopView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74483a(context);
    }

    /* renamed from: b */
    public final void m74484b(String imageUrl) {
        if (C26117w.m106867s(imageUrl)) {
            this.f69043d.setVisibility(8);
        } else {
            this.f69043d.setVisibility(0);
            C26119y.m106942q(getContext(), imageUrl, this.f69043d, C8207R.drawable.bg_img_default);
        }
    }
}
