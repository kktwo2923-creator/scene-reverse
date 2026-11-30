package a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class we0 extends c {
    public static final Parcelable.Creator<we0> CREATOR = new ij1(11);
    public final sk1 e;

    public we0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.e = new sk1(readInt);
        for (int i = 0; i < readInt; i++) {
            this.e.put(strArr[i], bundleArr[i]);
        }
    }

    public we0(Parcelable parcelable) {
        super(parcelable);
        this.e = new sk1();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.e + "}";
    }

    @Override // a.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c, i);
        sk1 sk1Var = this.e;
        int i2 = sk1Var.e;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = (String) sk1Var.h(i3);
            bundleArr[i3] = (Bundle) sk1Var.j(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
