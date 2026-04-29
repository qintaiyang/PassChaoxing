package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC24529a<T> extends BaseAdapter {

    /* renamed from: a */
    public final int f93343a;

    /* renamed from: b */
    public List<T> f93344b;

    /* renamed from: c */
    public Context f93345c;

    /* renamed from: d */
    public AbstractC24529a<T>.a f93346d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.a$a */
    public class a {

        /* renamed from: a */
        public View f93347a;

        /* renamed from: b */
        public Map<Integer, View> f93348b = new HashMap();

        public a(View layoutView) {
            this.f93347a = layoutView;
        }

        /* renamed from: a */
        public View m100313a(int id2) {
            if (this.f93348b.containsKey(Integer.valueOf(id2))) {
                return this.f93348b.get(Integer.valueOf(id2));
            }
            View viewFindViewById = this.f93347a.findViewById(id2);
            this.f93348b.put(Integer.valueOf(id2), viewFindViewById);
            return viewFindViewById;
        }
    }

    public AbstractC24529a(Context context, int resId) {
        this.f93345c = context;
        this.f93344b = new ArrayList();
        this.f93343a = resId;
    }

    /* renamed from: b */
    public abstract void m100309b(T data, int i11, AbstractC24529a<T>.a viewHolder);

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    /* renamed from: a */
    public void m100308a(T data) {
        if (this.f93344b.contains(data)) {
            return;
        }
        this.f93344b.add(data);
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m100310c() {
        this.f93344b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public void m100311d(int poaition) {
        this.f93344b.remove(poaition);
        notifyDataSetChanged();
    }

    /* renamed from: e */
    public void m100312e(List<T> list) {
        this.f93344b = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f93344b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f93344b.get(i11);
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View convertView, ViewGroup viewGroup) {
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f93345c).inflate(this.f93343a, viewGroup, false);
            AbstractC24529a<T>.a aVar = new a(convertView);
            this.f93346d = aVar;
            convertView.setTag(aVar);
        } else {
            this.f93346d = (a) convertView.getTag();
        }
        m100309b(this.f93344b.get(i11), i11, this.f93346d);
        return convertView;
    }

    public AbstractC24529a(Context context, int resId, List<T> lists) {
        this.f93345c = context;
        this.f93344b = lists;
        this.f93343a = resId;
    }
}
