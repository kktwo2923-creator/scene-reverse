package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C0013n;
import defpackage.P;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* loaded from: res/8L.dex */
public class ParcelImpl implements Parcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new P(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0013n(), new C0013n(), new C0013n()).h(null);
    }
}
