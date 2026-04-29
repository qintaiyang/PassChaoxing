package com.android.common;

import android.content.Context;
import android.widget.BaseAdapter;
import com.chaoxing.fanya.common.model.BaseGearBean;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BaseListAdapter<T extends BaseGearBean> extends BaseAdapter {
    protected List<T> list;
    protected Context mContext;

    @Override // android.widget.Adapter
    public int getCount() {
        List<T> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int position) {
        return this.list.get(position);
    }

    public List<T> getList() {
        return this.list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public BaseListAdapter(Context mContext) {
        this.mContext = mContext;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return Long.parseLong(getItem(position).f23564id);
    }
}
