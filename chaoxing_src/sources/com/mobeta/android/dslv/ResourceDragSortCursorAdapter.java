package com.mobeta.android.dslv;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ResourceDragSortCursorAdapter extends DragSortCursorAdapter {

    /* renamed from: d */
    public int f109507d;

    /* renamed from: e */
    public int f109508e;

    /* renamed from: f */
    public LayoutInflater f109509f;

    @Deprecated
    public ResourceDragSortCursorAdapter(Context context, int layout, Cursor c11) {
        super(context, c11);
        this.f109508e = layout;
        this.f109507d = layout;
        this.f109509f = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public View newDropDownView(Context context, Cursor cursor, ViewGroup parent) {
        return this.f109509f.inflate(this.f109508e, parent, false);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        return this.f109509f.inflate(this.f109507d, parent, false);
    }

    public void setDropDownViewResource(int dropDownLayout) {
        this.f109508e = dropDownLayout;
    }

    public void setViewResource(int layout) {
        this.f109507d = layout;
    }

    public ResourceDragSortCursorAdapter(Context context, int layout, Cursor c11, boolean autoRequery) {
        super(context, c11, autoRequery);
        this.f109508e = layout;
        this.f109507d = layout;
        this.f109509f = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public ResourceDragSortCursorAdapter(Context context, int layout, Cursor c11, int flags) {
        super(context, c11, flags);
        this.f109508e = layout;
        this.f109507d = layout;
        this.f109509f = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
