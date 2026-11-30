package a;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class ah0 extends ViewGroup.MarginLayoutParams implements wg0 {
    public static final Parcelable.Creator<ah0> CREATOR = new lf(12);
    public int c;
    public float d;
    public float e;
    public int f;
    public float g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;

    @Override // a.wg0
    public final int a() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // a.wg0
    public final int b() {
        return this.i;
    }

    @Override // a.wg0
    public final int c() {
        return this.h;
    }

    @Override // a.wg0
    public final void d(int i) {
        this.i = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // a.wg0
    public final boolean e() {
        return this.l;
    }

    @Override // a.wg0
    public final float f() {
        return this.d;
    }

    @Override // a.wg0
    public final int g() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // a.wg0
    public final int getOrder() {
        return this.c;
    }

    @Override // a.wg0
    public final int h() {
        return ((ViewGroup.MarginLayoutParams) this).height;
    }

    @Override // a.wg0
    public final int i() {
        return this.k;
    }

    @Override // a.wg0
    public final void j(int i) {
        this.h = i;
    }

    @Override // a.wg0
    public final int k() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // a.wg0
    public final float l() {
        return this.g;
    }

    @Override // a.wg0
    public final int m() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // a.wg0
    public final int n() {
        return this.f;
    }

    @Override // a.wg0
    public final float o() {
        return this.e;
    }

    @Override // a.wg0
    public final int p() {
        return this.j;
    }

    @Override // a.wg0
    public final int q() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.c);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeInt(this.f);
        parcel.writeFloat(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
