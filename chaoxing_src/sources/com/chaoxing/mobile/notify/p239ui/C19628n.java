package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.widget.NoticeBaseItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.ui.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19628n extends BaseAdapter {

    /* renamed from: a */
    public List<NoticeInfo> f71991a;

    /* renamed from: b */
    public Context f71992b;

    /* renamed from: a */
    public View m77415a(int position, View convertView) throws Resources.NotFoundException {
        if (convertView == null) {
            convertView = new NoticeBaseItem(this.f71992b);
        }
        NoticeBaseItem noticeBaseItem = (NoticeBaseItem) convertView;
        NoticeInfo noticeInfo = (NoticeInfo) getItem(position);
        if (noticeInfo != null) {
            noticeBaseItem.setData(noticeInfo);
        }
        return noticeBaseItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<NoticeInfo> list = this.f71991a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<NoticeInfo> list = this.f71991a;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    public C19628n(List<NoticeInfo> list, Context mContext) {
        this.f71991a = list;
        this.f71992b = mContext;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return m77415a(position, convertView);
    }
}
