package com.prolificinteractive.materialcalendarview;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.mipush.sdk.Constants;
import org.threeten.p836bp.LocalDate;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class CalendarDay implements Parcelable {
    public static final Parcelable.Creator<CalendarDay> CREATOR = new C29876a();

    @NonNull
    private final LocalDate date;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.CalendarDay$a */
    public class C29876a implements Parcelable.Creator<CalendarDay> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarDay createFromParcel(Parcel parcel) {
            return new CalendarDay(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarDay[] newArray(int i11) {
            return new CalendarDay[i11];
        }
    }

    private CalendarDay(int i11, int i12, int i13) {
        this.date = LocalDate.m158322of(i11, i12, i13);
    }

    @NonNull
    public static CalendarDay from(int i11, int i12, int i13) {
        return new CalendarDay(i11, i12, i13);
    }

    private static int hashCode(int i11, int i12, int i13) {
        return (i11 * 10000) + (i12 * 100) + i13;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static CalendarDay from(@Nullable LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return new CalendarDay(localDate);
    }

    public boolean equals(Object obj) {
        return (obj instanceof CalendarDay) && this.date.equals(((CalendarDay) obj).getDate());
    }

    @NonNull
    public LocalDate getDate() {
        return this.date;
    }

    public int getDay() {
        return this.date.getDayOfMonth();
    }

    public int getMonth() {
        return this.date.getMonthValue();
    }

    public int getYear() {
        return this.date.getYear();
    }

    public int hashCode() {
        return hashCode(this.date.getYear(), this.date.getMonthValue(), this.date.getDayOfMonth());
    }

    public boolean isAfter(@NonNull CalendarDay calendarDay) {
        return this.date.isAfter(calendarDay.getDate());
    }

    public boolean isBefore(@NonNull CalendarDay calendarDay) {
        return this.date.isBefore(calendarDay.getDate());
    }

    public boolean isInRange(@Nullable CalendarDay calendarDay, @Nullable CalendarDay calendarDay2) {
        if (calendarDay == null || !calendarDay.isAfter(this)) {
            return calendarDay2 == null || !calendarDay2.isBefore(this);
        }
        return false;
    }

    public String toString() {
        return "CalendarDay{" + this.date.getYear() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.date.getMonthValue() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.date.getDayOfMonth() + C37850f.f139769d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.date.getYear());
        parcel.writeInt(this.date.getMonthValue());
        parcel.writeInt(this.date.getDayOfMonth());
    }

    private CalendarDay(@NonNull LocalDate localDate) {
        this.date = localDate;
    }

    @NonNull
    public static CalendarDay today() {
        return from(LocalDate.now());
    }

    public CalendarDay(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
