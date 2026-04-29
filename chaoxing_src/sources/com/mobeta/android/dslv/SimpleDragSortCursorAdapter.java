package com.mobeta.android.dslv;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SimpleDragSortCursorAdapter extends ResourceDragSortCursorAdapter {

    /* renamed from: g */
    public int[] f109510g;

    /* renamed from: h */
    public int[] f109511h;

    /* renamed from: i */
    public int f109512i;

    /* renamed from: j */
    public InterfaceC29078a f109513j;

    /* renamed from: k */
    public InterfaceC29079b f109514k;

    /* renamed from: l */
    public String[] f109515l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.SimpleDragSortCursorAdapter$a */
    public interface InterfaceC29078a {
        CharSequence convertToString(Cursor cursor);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.SimpleDragSortCursorAdapter$b */
    public interface InterfaceC29079b {
        boolean setViewValue(View view, Cursor cursor, int columnIndex);
    }

    @Deprecated
    public SimpleDragSortCursorAdapter(Context context, int layout, Cursor c11, String[] from, int[] to2) {
        super(context, layout, c11);
        this.f109512i = -1;
        this.f109511h = to2;
        this.f109515l = from;
        findColumns(c11, from);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        InterfaceC29079b interfaceC29079b = this.f109514k;
        int[] iArr = this.f109511h;
        int length = iArr.length;
        int[] iArr2 = this.f109510g;
        for (int i11 = 0; i11 < length; i11++) {
            View viewFindViewById = view.findViewById(iArr[i11]);
            if (viewFindViewById != null) {
                if (interfaceC29079b != null ? interfaceC29079b.setViewValue(viewFindViewById, cursor, iArr2[i11]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i11]);
                    if (string == null) {
                        string = "";
                    }
                    if (viewFindViewById instanceof TextView) {
                        setViewText((TextView) viewFindViewById, string);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                        }
                        setViewImage((ImageView) viewFindViewById, string);
                    }
                }
            }
        }
    }

    public void changeCursorAndColumns(Cursor c11, String[] from, int[] to2) {
        this.f109515l = from;
        this.f109511h = to2;
        findColumns(c11, from);
        super.changeCursor(c11);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public CharSequence convertToString(Cursor cursor) {
        InterfaceC29078a interfaceC29078a = this.f109513j;
        if (interfaceC29078a != null) {
            return interfaceC29078a.convertToString(cursor);
        }
        int i11 = this.f109512i;
        return i11 > -1 ? cursor.getString(i11) : super.convertToString(cursor);
    }

    public final void findColumns(Cursor c11, String[] from) {
        if (c11 == null) {
            this.f109510g = null;
            return;
        }
        int length = from.length;
        int[] iArr = this.f109510g;
        if (iArr == null || iArr.length != length) {
            this.f109510g = new int[length];
        }
        for (int i11 = 0; i11 < length; i11++) {
            this.f109510g[i11] = c11.getColumnIndexOrThrow(from[i11]);
        }
    }

    public int getStringConversionColumn() {
        return this.f109512i;
    }

    /* renamed from: s */
    public InterfaceC29078a m116623s() {
        return this.f109513j;
    }

    public void setStringConversionColumn(int stringConversionColumn) {
        this.f109512i = stringConversionColumn;
    }

    @Override // com.mobeta.android.dslv.DragSortCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public Cursor swapCursor(Cursor c11) {
        findColumns(c11, this.f109515l);
        return super.swapCursor(c11);
    }

    /* renamed from: t */
    public InterfaceC29079b m116624t() {
        return this.f109514k;
    }

    /* renamed from: u */
    public void m116625u(InterfaceC29078a cursorToStringConverter) {
        this.f109513j = cursorToStringConverter;
    }

    /* renamed from: v */
    public void m116626v(InterfaceC29079b viewBinder) {
        this.f109514k = viewBinder;
    }

    public void setViewImage(ImageView v11, String value) {
        try {
            v11.setImageResource(Integer.parseInt(value));
        } catch (NumberFormatException unused) {
            v11.setImageURI(Uri.parse(value));
        }
    }

    public void setViewText(TextView v11, String text) {
        v11.setText(text);
    }

    public SimpleDragSortCursorAdapter(Context context, int layout, Cursor c11, String[] from, int[] to2, int flags) {
        super(context, layout, c11, flags);
        this.f109512i = -1;
        this.f109511h = to2;
        this.f109515l = from;
        findColumns(c11, from);
    }
}
