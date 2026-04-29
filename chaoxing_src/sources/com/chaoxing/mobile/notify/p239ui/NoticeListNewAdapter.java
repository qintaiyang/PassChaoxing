package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.widget.ViewNoticeFolderItem;
import com.chaoxing.mobile.notify.widget.ViewNoticeItem;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeListNewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final Context f70743a;

    /* renamed from: c */
    public int f70745c;

    /* renamed from: d */
    public String f70746d;

    /* renamed from: f */
    public ViewNoticeItem.InterfaceC19711h f70748f;

    /* renamed from: g */
    public ViewNoticeFolderItem.InterfaceC19703e f70749g;

    /* renamed from: h */
    public List<Parcelable> f70750h;

    /* renamed from: k */
    public int f70753k;

    /* renamed from: l */
    public int f70754l;

    /* renamed from: b */
    public boolean f70744b = false;

    /* renamed from: e */
    public int f70747e = 0;

    /* renamed from: i */
    public List<Folders> f70751i = new ArrayList();

    /* renamed from: j */
    public List<NoticeInfo> f70752j = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_FOLDER,
        TYPE_NOTICE
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListNewAdapter$a */
    public static class C19348a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ViewNoticeFolderItem f70755a;

        public C19348a(@NonNull View itemView) {
            super(itemView);
            this.f70755a = (ViewNoticeFolderItem) itemView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeListNewAdapter$b */
    public static class C19349b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ViewNoticeItem f70756a;

        public C19349b(@NonNull View itemView) {
            super(itemView);
            this.f70756a = (ViewNoticeItem) itemView;
        }
    }

    /* renamed from: A */
    public final void m76179A(ViewNoticeItem viewNoticeItem, NoticeInfo noticeInfo) {
        viewNoticeItem.setChoiceModel(this.f70744b);
        viewNoticeItem.setFrom(this.f70745c);
        viewNoticeItem.setNotice_fold_mode_show(this.f70753k);
        viewNoticeItem.setIsShow(this.f70754l);
        viewNoticeItem.setKeyword(this.f70746d);
        viewNoticeItem.setNotice_session_mode(this.f70747e);
        viewNoticeItem.setNoticeInfo(noticeInfo);
        viewNoticeItem.setDeleteItemListener(this.f70748f);
        if (this.f70744b) {
            if (C26117w.m106867s(noticeInfo.getUu_id())) {
                viewNoticeItem.f72340A.setChecked(m76181o(noticeInfo));
            } else {
                viewNoticeItem.f72340A.setChecked(m76180n(noticeInfo));
            }
        }
    }

    public Object getItem(int position) {
        List<Parcelable> list = this.f70750h;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Parcelable> list = this.f70750h;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public final boolean m76180n(NoticeInfo noticeInfo) {
        if (C33960f.m137131g(this.f70752j)) {
            return false;
        }
        Iterator<NoticeInfo> it = this.f70752j.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().getUu_id(), noticeInfo.getUu_id())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public final boolean m76181o(NoticeInfo noticeInfo) {
        return this.f70752j.contains(noticeInfo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == ItemType.TYPE_FOLDER.ordinal()) {
            return new C19348a(new ViewNoticeFolderItem(this.f70743a));
        }
        if (viewType == ItemType.TYPE_NOTICE.ordinal()) {
            return new C19349b(new ViewNoticeItem(this.f70743a));
        }
        return null;
    }

    /* renamed from: p */
    public final boolean m76182p(Folders folders) {
        return this.f70751i.contains(folders);
    }

    /* renamed from: q */
    public void m76183q(boolean choiceModel) {
        this.f70744b = choiceModel;
    }

    /* renamed from: r */
    public void m76184r(List<Parcelable> mListData) {
        this.f70750h = mListData;
    }

    /* renamed from: s */
    public void m76185s(ViewNoticeItem.InterfaceC19711h deleteItemListener) {
        this.f70748f = deleteItemListener;
    }

    /* renamed from: t */
    public void m76186t(int from) {
        this.f70745c = from;
    }

    /* renamed from: u */
    public void m76187u(int isShow) {
        this.f70754l = isShow;
    }

    /* renamed from: v */
    public void m76188v(String keyword) {
        this.f70746d = keyword;
    }

    /* renamed from: w */
    public void m76189w(ViewNoticeFolderItem.InterfaceC19703e noticeFolderItemListener) {
        this.f70749g = noticeFolderItemListener;
    }

    /* renamed from: x */
    public void m76190x(int notice_fold_mode_show) {
        this.f70753k = notice_fold_mode_show;
    }

    /* renamed from: y */
    public void m76191y(int notice_session_mode) {
        this.f70747e = notice_session_mode;
    }

    /* renamed from: z */
    public final void m76192z(ViewNoticeFolderItem viewNoticeFolderItem, Folders folders) {
        if (!this.f70744b || this.f70745c == C10883e.f36826J) {
            viewNoticeFolderItem.f72323k.setVisibility(8);
        } else {
            viewNoticeFolderItem.f72323k.setVisibility(0);
            viewNoticeFolderItem.f72323k.setChecked(m76182p(folders));
        }
        viewNoticeFolderItem.m77625e(folders, this.f70744b);
        viewNoticeFolderItem.setNoticeFolderItemListener(this.f70749g);
    }

    public NoticeListNewAdapter(Context context, List<Parcelable> objList) {
        this.f70750h = new ArrayList();
        this.f70743a = context;
        this.f70750h = objList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19348a) {
            m76192z(((C19348a) holder).f70755a, (Folders) getItem(position));
        } else if (holder instanceof C19349b) {
            m76179A(((C19349b) holder).f70756a, (NoticeInfo) getItem(position));
        }
    }
}
