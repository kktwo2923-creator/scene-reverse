package a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class vt implements Parcelable {
    public static final Parcelable.Creator<vt> CREATOR = new lf(17);
    public final m41 c;
    public final m41 d;
    public final ut e;
    public final m41 f;
    public final int g;
    public final int h;
    public final int i;

    public vt(m41 m41Var, m41 m41Var2, ut utVar, m41 m41Var3, int i) {
        Objects.requireNonNull(m41Var, "start cannot be null");
        Objects.requireNonNull(m41Var2, "end cannot be null");
        Objects.requireNonNull(utVar, "validator cannot be null");
        this.c = m41Var;
        this.d = m41Var2;
        this.f = m41Var3;
        this.g = i;
        this.e = utVar;
        if (m41Var3 != null && m41Var.c.compareTo(m41Var3.c) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (m41Var3 != null && m41Var3.c.compareTo(m41Var2.c) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > zr1.d(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.i = m41Var.u(m41Var2) + 1;
        this.h = (m41Var2.e - m41Var.e) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt)) {
            return false;
        }
        vt vtVar = (vt) obj;
        return this.c.equals(vtVar.c) && this.d.equals(vtVar.d) && x51.a(this.f, vtVar.f) && this.g == vtVar.g && this.e.equals(vtVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.d, this.f, Integer.valueOf(this.g), this.e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeParcelable(this.f, 0);
        parcel.writeParcelable(this.e, 0);
        parcel.writeInt(this.g);
    }
}
