package com.baidu.location.indoor;

import java.util.ArrayList;

/* renamed from: com.baidu.location.indoor.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4811e<T> extends ArrayList<T> {

    /* renamed from: a */
    private int f12021a;

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t11) {
        synchronized (this) {
            try {
                if (size() == this.f12021a) {
                    remove(0);
                }
                add(size(), t11);
            } catch (Throwable th2) {
                throw th2;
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
                        int i11 = size - 1;
                        if (size <= 0) {
                            break;
                        }
                        remove(0);
                        size = i11;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C4811e(int i11) {
        this.f12021a = i11;
    }
}
