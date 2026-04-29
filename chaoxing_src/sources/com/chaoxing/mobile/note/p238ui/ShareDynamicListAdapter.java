package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicRecommendList;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.widget.ShareDynamicChapterView;
import com.chaoxing.mobile.note.widget.ShareDynamicItemTopView;
import com.chaoxing.mobile.note.widget.ShareDynamicItemView;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendListView;
import com.chaoxing.mobile.note.widget.ShareDynamicSubjectView;
import com.chaoxing.study.account.AccountManager;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicListAdapter extends BaseAdapter {

    /* renamed from: a */
    public List<Parcelable> f65306a;

    /* renamed from: b */
    public C17328d f65307b;

    /* renamed from: h */
    public ShareDynamicRecommendItemView.InterfaceC18916a f65313h;

    /* renamed from: i */
    public boolean f65314i;

    /* renamed from: j */
    public ShareDynamicRecommendListView.InterfaceC18919c f65315j;

    /* renamed from: c */
    public boolean f65308c = false;

    /* renamed from: d */
    public boolean f65309d = true;

    /* renamed from: f */
    public String f65311f = "";

    /* renamed from: g */
    public String f65312g = "";

    /* renamed from: k */
    public int f65316k = 200000001;

    /* renamed from: e */
    public String f65310e = AccountManager.m97946E().m97969F().getUid();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        DYNAMIC_RECOMMEND_TOP,
        DYNAMIC_RECOMMEND_LIST,
        DYNAMIC_NOTE,
        DYNAMIC_TOPIC,
        DYNAMIC_SUBJECT,
        DYNAMIC_CHAPTER
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Parcelable getItem(int position) {
        return this.f65306a.get(position);
    }

    /* renamed from: c */
    public void m71076c(C17328d contentItemListener) {
        this.f65307b = contentItemListener;
    }

    /* renamed from: d */
    public void m71077d(boolean fromHomeDynamic) {
        this.f65309d = fromHomeDynamic;
    }

    /* renamed from: e */
    public void m71078e(boolean fromNoteBook) {
        this.f65308c = fromNoteBook;
    }

    /* renamed from: f */
    public void m71079f(boolean hasMoreData) {
        this.f65314i = hasMoreData;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m71080g(ShareDynamicRecommendItemView.InterfaceC18916a joinGroupListener) {
        this.f65313h = joinGroupListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Parcelable> list = this.f65306a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void m71081h(List<Parcelable> list) {
        this.f65306a = list;
    }

    /* renamed from: i */
    public void m71082i(ShareDynamicRecommendListView.InterfaceC18919c onLoadMoreDataListener) {
        this.f65315j = onLoadMoreDataListener;
    }

    /* renamed from: j */
    public void m71083j(String tag) {
        this.f65311f = tag;
    }

    /* renamed from: k */
    public void m71084k(String title_type) {
        this.f65312g = title_type;
    }

    public ShareDynamicListAdapter(Context context) {
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Parcelable item = getItem(position);
        if (item instanceof DynamicRecommend) {
            return ViewType.DYNAMIC_RECOMMEND_TOP.ordinal();
        }
        if (item instanceof DynamicRecommendList) {
            return ViewType.DYNAMIC_RECOMMEND_LIST.ordinal();
        }
        if (item instanceof DynamicDataInfo) {
            int type = ((DynamicDataInfo) item).getType();
            if (type == 1) {
                return ViewType.DYNAMIC_TOPIC.ordinal();
            }
            if (type == 2) {
                return ViewType.DYNAMIC_NOTE.ordinal();
            }
            if (type == 3) {
                return ViewType.DYNAMIC_SUBJECT.ordinal();
            }
            if (type == 4) {
                return ViewType.DYNAMIC_CHAPTER.ordinal();
            }
        }
        return ViewType.DYNAMIC_NOTE.ordinal();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i11, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        View shareDynamicItemTopView;
        View shareDynamicItemView;
        View shareDynamicItemView2;
        View shareDynamicChapterView;
        View shareDynamicSubjectView;
        int itemViewType = getItemViewType(i11);
        if (itemViewType == ViewType.DYNAMIC_SUBJECT.ordinal()) {
            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) getItem(i11);
            if (view != null) {
                boolean z11 = view instanceof ShareDynamicSubjectView;
                shareDynamicSubjectView = view;
                if (!z11) {
                    shareDynamicSubjectView = new ShareDynamicSubjectView(viewGroup.getContext());
                }
            }
            ShareDynamicSubjectView shareDynamicSubjectView2 = (ShareDynamicSubjectView) shareDynamicSubjectView;
            shareDynamicSubjectView2.setTag(this.f65311f);
            shareDynamicSubjectView2.setTitle_type(this.f65312g);
            shareDynamicSubjectView2.setDynamicRecommendInfo(dynamicDataInfo);
            return shareDynamicSubjectView2;
        }
        if (itemViewType == ViewType.DYNAMIC_CHAPTER.ordinal()) {
            DynamicDataInfo dynamicDataInfo2 = (DynamicDataInfo) getItem(i11);
            if (view != null) {
                boolean z12 = view instanceof ShareDynamicChapterView;
                shareDynamicChapterView = view;
                if (!z12) {
                    shareDynamicChapterView = new ShareDynamicChapterView(viewGroup.getContext());
                }
            }
            ShareDynamicChapterView shareDynamicChapterView2 = (ShareDynamicChapterView) shareDynamicChapterView;
            shareDynamicChapterView2.setTag(this.f65311f);
            shareDynamicChapterView2.setTitle_type(this.f65312g);
            shareDynamicChapterView2.setDynamicRecommendInfo(dynamicDataInfo2);
            return shareDynamicChapterView2;
        }
        if (itemViewType == ViewType.DYNAMIC_NOTE.ordinal()) {
            DynamicDataInfo dynamicDataInfo3 = (DynamicDataInfo) getItem(i11);
            if (view != null) {
                boolean z13 = view instanceof ShareDynamicItemView;
                shareDynamicItemView2 = view;
                if (!z13) {
                    shareDynamicItemView2 = new ShareDynamicItemView(viewGroup.getContext());
                }
            }
            ShareDynamicItemView shareDynamicItemView3 = (ShareDynamicItemView) shareDynamicItemView2;
            shareDynamicItemView3.setFromNoteBook(this.f65308c);
            shareDynamicItemView3.setFromHomeDynamic(this.f65309d);
            shareDynamicItemView3.setTag(this.f65311f);
            shareDynamicItemView3.setTitle_type(this.f65312g);
            shareDynamicItemView3.setDynamicDataInfo(dynamicDataInfo3);
            shareDynamicItemView3.setContentItemListener(this.f65307b);
            shareDynamicItemView3.m74494i();
            return shareDynamicItemView3;
        }
        if (itemViewType == ViewType.DYNAMIC_TOPIC.ordinal()) {
            DynamicDataInfo dynamicDataInfo4 = (DynamicDataInfo) getItem(i11);
            if (view != null) {
                boolean z14 = view instanceof ShareDynamicItemView;
                shareDynamicItemView = view;
                if (!z14) {
                    shareDynamicItemView = new ShareDynamicItemView(viewGroup.getContext());
                }
            }
            ShareDynamicItemView shareDynamicItemView4 = (ShareDynamicItemView) shareDynamicItemView;
            shareDynamicItemView4.setFromNoteBook(this.f65308c);
            shareDynamicItemView4.setFromHomeDynamic(this.f65309d);
            shareDynamicItemView4.setTag(this.f65311f);
            shareDynamicItemView4.setTitle_type(this.f65312g);
            shareDynamicItemView4.setDynamicDataInfo(dynamicDataInfo4);
            shareDynamicItemView4.setContentItemListener(this.f65307b);
            shareDynamicItemView4.m74494i();
            return shareDynamicItemView4;
        }
        if (itemViewType == ViewType.DYNAMIC_RECOMMEND_TOP.ordinal()) {
            if (view != null) {
                boolean z15 = view instanceof ShareDynamicItemTopView;
                shareDynamicItemTopView = view;
                if (!z15) {
                    shareDynamicItemTopView = new ShareDynamicItemTopView(viewGroup.getContext());
                }
            }
            ShareDynamicItemTopView shareDynamicItemTopView2 = (ShareDynamicItemTopView) shareDynamicItemTopView;
            shareDynamicItemTopView2.setDynamicRecommendInfo((DynamicRecommend) getItem(i11));
            return shareDynamicItemTopView2;
        }
        View view2 = view;
        if (itemViewType == ViewType.DYNAMIC_RECOMMEND_LIST.ordinal()) {
            if (view != null) {
                boolean z16 = view instanceof ShareDynamicRecommendListView;
                View shareDynamicRecommendListView = view;
                if (!z16) {
                    shareDynamicRecommendListView = new ShareDynamicRecommendListView(viewGroup.getContext());
                }
                ShareDynamicRecommendListView shareDynamicRecommendListView2 = (ShareDynamicRecommendListView) shareDynamicRecommendListView;
                DynamicRecommendList dynamicRecommendList = (DynamicRecommendList) getItem(i11);
                shareDynamicRecommendListView2.setDynamicRecommendInfo(dynamicRecommendList);
                if (this.f65316k != dynamicRecommendList.getType()) {
                    this.f65316k = dynamicRecommendList.getType();
                    shareDynamicRecommendListView2.m74517g();
                }
                shareDynamicRecommendListView2.setJoinGroupListener(this.f65313h);
                shareDynamicRecommendListView2.setOnLoadMoreDataListener(this.f65315j);
                shareDynamicRecommendListView2.setHasMoreData(this.f65314i);
                view2 = shareDynamicRecommendListView2;
            }
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ViewType.values().length;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
