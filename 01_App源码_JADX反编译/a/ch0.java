package a;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class ch0 extends fc1 implements wg0 {
    public static final Parcelable.Creator<ch0> CREATOR = new lf(13);
    public float g;
    public float h;
    public int i;
    public float j;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;

    @Override // a.wg0
    public final int a() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // a.wg0
    public final int b() {
        return this.l;
    }

    @Override // a.wg0
    public final int c() {
        return this.k;
    }

    @Override // a.wg0
    public final void d(int i) {
        this.l = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // a.wg0
    public final boolean e() {
        return this.o;
    }

    @Override // a.wg0
    public final float f() {
        return this.g;
    }

    @Override // a.wg0
    public final int g() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // a.wg0
    public final int getOrder() {
        return 1;
    }

    @Override // a.wg0
    public final int h() {
        return ((ViewGroup.MarginLayoutParams) this).height;
    }

    @Override // a.wg0
    public final int i() {
        return this.n;
    }

    @Override // a.wg0
    public final void j(int i) {
        this.k = i;
    }

    @Override // a.wg0
    public final int k() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // a.wg0
    public final float l() {
        return this.j;
    }

    @Override // a.wg0
    public final int m() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // a.wg0
    public final int n() {
        return this.i;
    }

    @Override // a.wg0
    public final float o() {
        return this.h;
    }

    @Override // a.wg0
    public final int p() {
        return this.m;
    }

    @Override // a.wg0
    public final int q() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.h);
        parcel.writeInt(this.i);
        parcel.writeFloat(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
