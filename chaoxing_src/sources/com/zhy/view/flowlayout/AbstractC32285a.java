package com.zhy.view.flowlayout;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.zhy.view.flowlayout.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32285a<T> {

    /* renamed from: a */
    public List<T> f124566a;

    /* renamed from: b */
    public a f124567b;

    /* renamed from: c */
    @Deprecated
    public HashSet<Integer> f124568c = new HashSet<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.zhy.view.flowlayout.a$a */
    public interface a {
        void onChanged();
    }

    public AbstractC32285a(List<T> list) {
        this.f124566a = list;
    }

    /* renamed from: d */
    public abstract View mo53768d(FlowLayout flowLayout, int i11, T t11);

    /* renamed from: h */
    public boolean m131607h(int i11, T t11) {
        return false;
    }

    /* renamed from: a */
    public int m131601a() {
        List<T> list = this.f124566a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: b */
    public T m131602b(int i11) {
        return this.f124566a.get(i11);
    }

    @Deprecated
    /* renamed from: c */
    public HashSet<Integer> m131603c() {
        return this.f124568c;
    }

    /* renamed from: e */
    public void m131604e() {
        a aVar = this.f124567b;
        if (aVar != null) {
            aVar.onChanged();
        }
    }

    /* renamed from: f */
    public void m131605f(int i11, View view) {
        Log.d("zhy", "onSelected " + i11);
    }

    /* renamed from: g */
    public void m131606g(a aVar) {
        this.f124567b = aVar;
    }

    @Deprecated
    /* renamed from: i */
    public void m131608i(Set<Integer> set) {
        this.f124568c.clear();
        if (set != null) {
            this.f124568c.addAll(set);
        }
        m131604e();
    }

    @Deprecated
    /* renamed from: j */
    public void m131609j(int... iArr) {
        HashSet hashSet = new HashSet();
        for (int i11 : iArr) {
            hashSet.add(Integer.valueOf(i11));
        }
        m131608i(hashSet);
    }

    /* renamed from: k */
    public void m131610k(int i11, View view) {
        Log.d("zhy", "unSelected " + i11);
    }

    @Deprecated
    public AbstractC32285a(T[] tArr) {
        this.f124566a = new ArrayList(Arrays.asList(tArr));
    }
}
