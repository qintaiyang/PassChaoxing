package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.android.flexbox.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC26195d {

    /* renamed from: q0 */
    public static final int f100920q0 = -1;

    /* renamed from: a */
    void mo107405a(View view, int index, int indexInFlexLine, C26197f flexLine);

    void addView(View view);

    void addView(View view, int index);

    /* renamed from: b */
    View mo107406b(int index);

    /* renamed from: c */
    int mo107407c(int heightSpec, int padding, int childDimension);

    /* renamed from: d */
    int mo107408d(View view);

    /* renamed from: f */
    View mo107410f(int index);

    /* renamed from: g */
    int mo107411g(View view, int index, int indexInFlexLine);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<C26197f> getFlexLines();

    List<C26197f> getFlexLinesInternal();

    int getFlexWrap();

    int getJustifyContent();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    /* renamed from: h */
    int mo107412h(int widthSpec, int padding, int childDimension);

    /* renamed from: j */
    void mo107414j(C26197f flexLine);

    /* renamed from: k */
    void mo107415k(int position, View view);

    /* renamed from: m */
    boolean mo107417m();

    void removeAllViews();

    void removeViewAt(int index);

    void setAlignContent(int alignContent);

    void setAlignItems(int alignItems);

    void setFlexDirection(int flexDirection);

    void setFlexLines(List<C26197f> flexLines);

    void setFlexWrap(int flexWrap);

    void setJustifyContent(int justifyContent);

    void setMaxLine(int maxLine);
}
