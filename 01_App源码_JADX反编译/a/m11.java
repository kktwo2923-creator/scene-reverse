package a;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class m11 extends c {
    public static final Parcelable.Creator<m11> CREATOR = new ij1(8);
    public boolean e;

    public m11(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            m11.class.getClassLoader();
        }
        this.e = parcel.readInt() == 1;
    }

    @Override // a.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c, i);
        parcel.writeInt(this.e ? 1 : 0);
    }
}
