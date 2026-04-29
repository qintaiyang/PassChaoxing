package com.chaoxing.mobile.note.p238ui;

import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.widget.GroupFolder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18508f implements Comparable<C18508f> {

    /* renamed from: a */
    public int f66733a;

    /* renamed from: b */
    public Group f66734b;

    /* renamed from: c */
    public GroupFolder f66735c;

    public C18508f() {
    }

    public C18508f(int position, Group group, GroupFolder groupFolder) {
        this.f66733a = position;
        this.f66734b = group;
        this.f66735c = groupFolder;
    }

    /* renamed from: b */
    public Group m72640b() {
        return this.f66734b;
    }

    /* renamed from: c */
    public GroupFolder m72641c() {
        return this.f66735c;
    }

    /* renamed from: d */
    public Integer m72642d() {
        return Integer.valueOf(this.f66733a);
    }

    /* renamed from: e */
    public void m72643e(Group group) {
        this.f66734b = group;
    }

    /* renamed from: h */
    public void m72644h(GroupFolder groupFolder) {
        this.f66735c = groupFolder;
    }

    /* renamed from: i */
    public void m72645i(int position) {
        this.f66733a = position;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C18508f another) {
        return m72642d().compareTo(another.m72642d());
    }
}
