package a;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hr implements Parcelable {
    public static final Parcelable.Creator<hr> CREATOR = new lf(4);
    public final int[] c;
    public final ArrayList d;
    public final int[] e;
    public final int[] f;
    public final int g;
    public final String h;
    public final int i;
    public final int j;
    public final CharSequence k;
    public final int l;
    public final CharSequence m;
    public final ArrayList n;
    public final ArrayList o;
    public final boolean p;

    public hr(gr grVar) {
        int size = grVar.f194a.size();
        this.c = new int[size * 5];
        if (!grVar.g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.d = new ArrayList(size);
        this.e = new int[size];
        this.f = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            sp0 sp0Var = (sp0) grVar.f194a.get(i2);
            int i3 = i + 1;
            this.c[i] = sp0Var.f555a;
            ArrayList arrayList = this.d;
            tm0 tm0Var = sp0Var.b;
            arrayList.add(tm0Var != null ? tm0Var.h : null);
            int[] iArr = this.c;
            iArr[i3] = sp0Var.c;
            iArr[i + 2] = sp0Var.d;
            int i4 = i + 4;
            iArr[i + 3] = sp0Var.e;
            i += 5;
            iArr[i4] = sp0Var.f;
            this.e[i2] = sp0Var.g.ordinal();
            this.f[i2] = sp0Var.h.ordinal();
        }
        this.g = grVar.f;
        this.h = grVar.h;
        this.i = grVar.r;
        this.j = grVar.i;
        this.k = grVar.j;
        this.l = grVar.k;
        this.m = grVar.l;
        this.n = grVar.m;
        this.o = grVar.n;
        this.p = grVar.o;
    }

    public hr(Parcel parcel) {
        this.c = parcel.createIntArray();
        this.d = parcel.createStringArrayList();
        this.e = parcel.createIntArray();
        this.f = parcel.createIntArray();
        this.g = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.k = (CharSequence) creator.createFromParcel(parcel);
        this.l = parcel.readInt();
        this.m = (CharSequence) creator.createFromParcel(parcel);
        this.n = parcel.createStringArrayList();
        this.o = parcel.createStringArrayList();
        this.p = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.c);
        parcel.writeStringList(this.d);
        parcel.writeIntArray(this.e);
        parcel.writeIntArray(this.f);
        parcel.writeInt(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeInt(this.l);
        TextUtils.writeToParcel(this.m, parcel, 0);
        parcel.writeStringList(this.n);
        parcel.writeStringList(this.o);
        parcel.writeInt(this.p ? 1 : 0);
    }
}
