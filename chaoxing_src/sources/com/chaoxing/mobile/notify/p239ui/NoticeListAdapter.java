package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem;
import com.chaoxing.mobile.notify.widget.ViewNoticeItem;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeListAdapter extends BaseAdapter {

    /* renamed from: a */
    public Context f70509a;

    /* renamed from: c */
    public int f70511c;

    /* renamed from: d */
    public String f70512d;

    /* renamed from: e */
    public ViewNoticeItem.InterfaceC19711h f70513e;

    /* renamed from: f */
    public ViewNoticeFolderItem.InterfaceC19703e f70514f;

    /* renamed from: g */
    public List<Parcelable> f70515g;

    /* renamed from: j */
    public int f70518j;

    /* renamed from: k */
    public int f70519k;

    /* renamed from: b */
    public boolean f70510b = false;

    /* renamed from: h */
    public List<Folders> f70516h = new ArrayList();

    /* renamed from: i */
    public List<NoticeInfo> f70517i = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_FOLDER,
        TYPE_NOTICE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListAdapter$a */
    public static class C19272a {

        /* renamed from: a */
        public ViewNoticeItem f70520a;

        /* renamed from: b */
        public ViewNoticeFolderItem f70521b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public final boolean m75913a(NoticeInfo noticeInfo) {
        if (C33960f.m137131g(this.f70517i)) {
            return false;
        }
        Iterator<NoticeInfo> it = this.f70517i.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().getUu_id(), noticeInfo.getUu_id())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m75914b(NoticeInfo noticeInfo) {
        return this.f70517i.contains(noticeInfo);
    }

    /* renamed from: c */
    public final boolean m75915c(Folders folders) {
        return this.f70516h.contains(folders);
    }

    /* renamed from: d */
    public void m75916d(boolean choiceModel) {
        this.f70510b = choiceModel;
    }

    /* renamed from: e */
    public void m75917e(List<Parcelable> mListData) {
        this.f70515g = mListData;
    }

    /* renamed from: f */
    public void m75918f(ViewNoticeItem.InterfaceC19711h deleteItemListener) {
        this.f70513e = deleteItemListener;
    }

    /* renamed from: g */
    public void m75919g(int from) {
        this.f70511c = from;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f70515g.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f70515g.get(position);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View view2;
        C19272a c19272a;
        ViewNoticeItem viewNoticeItem;
        if (view == null) {
            c19272a = new C19272a();
            if (getItemViewType(i11) == ItemType.TYPE_FOLDER.ordinal()) {
                ViewNoticeFolderItem viewNoticeFolderItem = new ViewNoticeFolderItem(this.f70509a);
                c19272a.f70521b = viewNoticeFolderItem;
                viewNoticeItem = viewNoticeFolderItem;
            } else {
                ViewNoticeItem viewNoticeItem2 = new ViewNoticeItem(this.f70509a);
                c19272a.f70520a = viewNoticeItem2;
                viewNoticeItem = viewNoticeItem2;
            }
            viewNoticeItem.setTag(c19272a);
            view2 = viewNoticeItem;
        } else {
            view2 = view;
            c19272a = (C19272a) view.getTag();
        }
        if (getItemViewType(i11) == ItemType.TYPE_FOLDER.ordinal()) {
            m75926n(c19272a.f70521b, (Folders) getItem(i11));
            return view2;
        }
        m75927o(c19272a.f70520a, (NoticeInfo) getItem(i11));
        return view2;
    }

    /* renamed from: h */
    public void m75920h(int isShow) {
        this.f70519k = isShow;
    }

    /* renamed from: i */
    public void m75921i(String keyword) {
        this.f70512d = keyword;
    }

    /* renamed from: j */
    public void m75922j(List<Folders> listSelectedFolders) {
        if (listSelectedFolders == null) {
            return;
        }
        this.f70516h = listSelectedFolders;
    }

    /* renamed from: k */
    public void m75923k(List<NoticeInfo> listSelectedNoticeInfo) {
        if (listSelectedNoticeInfo == null) {
            return;
        }
        this.f70517i = listSelectedNoticeInfo;
    }

    /* renamed from: l */
    public void m75924l(ViewNoticeFolderItem.InterfaceC19703e noticeFolderItemListener) {
        this.f70514f = noticeFolderItemListener;
    }

    /* renamed from: m */
    public void m75925m(int notice_fold_mode_show) {
        this.f70518j = notice_fold_mode_show;
    }

    /* renamed from: n */
    public final void m75926n(ViewNoticeFolderItem viewNoticeFolderItem, Folders folders) {
        if (!this.f70510b || this.f70511c == C10883e.f36826J) {
            viewNoticeFolderItem.f72323k.setVisibility(8);
        } else {
            viewNoticeFolderItem.f72323k.setVisibility(0);
            viewNoticeFolderItem.f72323k.setChecked(m75915c(folders));
        }
        viewNoticeFolderItem.m77625e(folders, this.f70510b);
        viewNoticeFolderItem.setNoticeFolderItemListener(this.f70514f);
    }

    /* renamed from: o */
    public final void m75927o(ViewNoticeItem viewNoticeItem, NoticeInfo noticeInfo) {
        viewNoticeItem.setChoiceModel(this.f70510b);
        viewNoticeItem.setFrom(this.f70511c);
        viewNoticeItem.setNotice_fold_mode_show(this.f70518j);
        viewNoticeItem.setIsShow(this.f70519k);
        viewNoticeItem.setKeyword(this.f70512d);
        viewNoticeItem.setNoticeInfo(noticeInfo);
        viewNoticeItem.setDeleteItemListener(this.f70513e);
        if (this.f70510b) {
            if (C26117w.m106867s(noticeInfo.getUu_id())) {
                viewNoticeItem.f72340A.setChecked(m75914b(noticeInfo));
            } else {
                viewNoticeItem.f72340A.setChecked(m75913a(noticeInfo));
            }
        }
    }

    public NoticeListAdapter(Context context, List<Parcelable> objList) {
        this.f70515g = new ArrayList();
        this.f70509a = context;
        this.f70515g = objList;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Object item = getItem(position);
        if (item instanceof NoticeInfo) {
            return ItemType.TYPE_NOTICE.ordinal();
        }
        if (item instanceof Folders) {
            return ItemType.TYPE_FOLDER.ordinal();
        }
        return -1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        C6335d.m22919d().mo22905d("notifyDataSetChanged", "-------------notifyDataSetChanged");
        super.notifyDataSetChanged();
    }
}
