package com.baidu.location.indoor;

import java.util.ArrayList;

/* renamed from: com.baidu.location.indoor.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4285e<T> extends ArrayList<T> {

    /* renamed from: a */
    private int f10294a;

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t9) {
        synchronized (this) {
            try {
                if (size() == this.f10294a) {
                    remove(0);
                }
                add(size(), t9);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        synchronized (this) {
            try {
                if (size() > 3) {
                    int size = size() / 2;
                    while (true) {
                        int i9 = size - 1;
                        if (size <= 0) {
                            break;
                        }
                        remove(0);
                        size = i9;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C4285e(int i9) {
        this.f10294a = i9;
    }
}
