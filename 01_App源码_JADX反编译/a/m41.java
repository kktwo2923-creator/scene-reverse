package a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* loaded from: classes.dex */
public final class m41 implements Comparable, Parcelable {
    public static final Parcelable.Creator<m41> CREATOR = new lf(19);
    public final Calendar c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;
    public String i;

    public m41(Calendar calendar) {
        calendar.set(5, 1);
        Calendar b = zr1.b(calendar);
        this.c = b;
        this.d = b.get(2);
        this.e = b.get(1);
        this.f = b.getMaximum(7);
        this.g = b.getActualMaximum(5);
        this.h = b.getTimeInMillis();
    }

    public static m41 r(int i, int i2) {
        Calendar d = zr1.d(null);
        d.set(1, i);
        d.set(2, i2);
        return new m41(d);
    }

    public static m41 s(long j) {
        Calendar d = zr1.d(null);
        d.setTimeInMillis(j);
        return new m41(d);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.c.compareTo(((m41) obj).c);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m41)) {
            return false;
        }
        m41 m41Var = (m41) obj;
        return this.d == m41Var.d && this.e == m41Var.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.e)});
    }

    public final String t() {
        if (this.i == null) {
            this.i = zr1.a("yMMMM", Locale.getDefault()).format(new Date(this.c.getTimeInMillis()));
        }
        return this.i;
    }

    public final int u(m41 m41Var) {
        if (!(this.c instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (m41Var.d - this.d) + ((m41Var.e - this.e) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.e);
        parcel.writeInt(this.d);
    }
}
