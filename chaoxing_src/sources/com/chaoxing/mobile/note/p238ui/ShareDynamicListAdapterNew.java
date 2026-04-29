package com.chaoxing.mobile.note.p238ui;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicRecommendList;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.p238ui.C18564t1;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView;
import com.chaychan.adapter.MultipleItemRvAdapter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicListAdapterNew extends MultipleItemRvAdapter<Parcelable, BaseViewHolder> {

    /* renamed from: C0 */
    public static int f65317C0 = 200;

    /* renamed from: P0 */
    public static int f65318P0 = 300;

    /* renamed from: V0 */
    public static int f65319V0 = 400;

    /* renamed from: W0 */
    public static int f65320W0 = 500;

    /* renamed from: X0 */
    public static int f65321X0 = 600;

    /* renamed from: Y0 */
    public static int f65322Y0 = 700;

    /* renamed from: X */
    public C18561s1 f65323X;

    /* renamed from: Y */
    public C18570v1 f65324Y;

    /* renamed from: Z */
    public C18542n1 f65325Z;

    /* renamed from: a0 */
    public C18567u1 f65326a0;

    /* renamed from: b0 */
    public C18564t1 f65327b0;

    /* renamed from: c0 */
    public C18558r1 f65328c0;

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: Z1 */
    public void mo60377Z1() {
        C18561s1 c18561s1 = new C18561s1();
        this.f65323X = c18561s1;
        this.f95652W.m167900b(c18561s1);
        C18570v1 c18570v1 = new C18570v1();
        this.f65324Y = c18570v1;
        this.f95652W.m167900b(c18570v1);
        C18542n1 c18542n1 = new C18542n1();
        this.f65325Z = c18542n1;
        this.f95652W.m167900b(c18542n1);
        C18567u1 c18567u1 = new C18567u1();
        this.f65326a0 = c18567u1;
        this.f95652W.m167900b(c18567u1);
        C18564t1 c18564t1 = new C18564t1();
        this.f65327b0 = c18564t1;
        this.f95652W.m167900b(c18564t1);
        C18558r1 c18558r1 = new C18558r1();
        this.f65328c0 = c18558r1;
        this.f95652W.m167900b(c18558r1);
    }

    @Override // com.chaychan.adapter.MultipleItemRvAdapter
    /* renamed from: a2, reason: merged with bridge method [inline-methods] */
    public int mo60376Y1(Parcelable parcelable) {
        if (parcelable instanceof DynamicRecommendList) {
            return f65317C0;
        }
        if (parcelable instanceof DynamicDataInfo) {
            int type = ((DynamicDataInfo) parcelable).getType();
            if (type == 1) {
                return f65319V0;
            }
            if (type == 2) {
                return f65318P0;
            }
            if (type == 3) {
                return f65320W0;
            }
            if (type == 4) {
                return f65321X0;
            }
            if (type == 5) {
                return f65322Y0;
            }
        }
        return f65318P0;
    }

    /* renamed from: b2 */
    public void m71086b2(boolean choiceModel) {
        this.f65323X.m72926p(choiceModel);
        this.f65324Y.m73002n(choiceModel);
        this.f65325Z.m72803g(choiceModel);
        this.f65326a0.m72980h(choiceModel);
        this.f65328c0.m72852p(choiceModel);
    }

    /* renamed from: c2 */
    public void m71087c2(C17328d contentItemListener) {
        this.f65323X.m72927q(contentItemListener);
        this.f65324Y.m73003o(contentItemListener);
        this.f65328c0.m72853q(contentItemListener);
    }

    /* renamed from: d2 */
    public void m71088d2(boolean fromNoteBook) {
        this.f65324Y.m73004p(fromNoteBook);
    }

    /* renamed from: e2 */
    public void m71089e2(boolean hasMoreData) {
        this.f65327b0.m72957l(hasMoreData);
        notifyDataSetChanged();
    }

    /* renamed from: f2 */
    public void m71090f2(ShareDynamicRecommendItemView.InterfaceC18916a joinGroupListener) {
        this.f65327b0.m72958m(joinGroupListener);
    }

    /* renamed from: g2 */
    public void m71091g2(ArrayList<DynamicDataInfo> listSelected) {
        this.f65323X.m72931u(listSelected);
        this.f65324Y.m73005r(listSelected);
        this.f65328c0.m72855s(listSelected);
    }

    /* renamed from: h2 */
    public void m71092h2(C18564t1.c onLoadMoreDataListener) {
        this.f65327b0.m72959n(onLoadMoreDataListener);
    }

    /* renamed from: i2 */
    public void m71093i2(boolean searchMode) {
        this.f65323X.m72933x(searchMode);
        this.f65324Y.m73006u(searchMode);
    }

    /* renamed from: j2 */
    public void m71094j2(boolean showAddFocus) {
        this.f65323X.m72934y(showAddFocus);
    }

    /* renamed from: k2 */
    public void m71095k2(boolean showFocus) {
        this.f65323X.m72935z(showFocus);
    }

    /* renamed from: l2 */
    public void m71096l2(String tag) {
        this.f65323X.m72918B(tag);
        this.f65324Y.m73007v(tag);
    }

    /* renamed from: m2 */
    public void m71097m2(String title_type) {
        this.f65323X.m72919C(title_type);
        this.f65324Y.m73008w(title_type);
        this.f65325Z.m72805i(title_type);
        this.f65326a0.m72982j(title_type);
        this.f65328c0.m72861y(title_type);
    }

    public ShareDynamicListAdapterNew(@Nullable List<Parcelable> data) {
        super(data);
        m102893X1();
    }
}
