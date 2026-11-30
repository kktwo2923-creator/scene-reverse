package a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.versionedparcelable.ParcelImpl;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class lf implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f345a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f345a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new mf(parcel);
            case 1:
                return new sv0(parcel);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                lo loVar = new lo(parcel);
                loVar.c = parcel.readByte() != 0;
                return loVar;
            case 3:
                x41 x41Var = new x41(parcel);
                x41Var.c = parcel.readInt();
                return x41Var;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return new hr(parcel);
            case 5:
                lo0 lo0Var = new lo0();
                lo0Var.c = parcel.readString();
                lo0Var.d = parcel.readInt();
                return lo0Var;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                qo0 qo0Var = new qo0();
                qo0Var.g = null;
                qo0Var.h = new ArrayList();
                qo0Var.i = new ArrayList();
                qo0Var.c = parcel.createTypedArrayList(qp0.CREATOR);
                qo0Var.d = parcel.createStringArrayList();
                qo0Var.e = (hr[]) parcel.createTypedArray(hr.CREATOR);
                qo0Var.f = parcel.readInt();
                qo0Var.g = parcel.readString();
                qo0Var.h = parcel.createStringArrayList();
                qo0Var.i = parcel.createTypedArrayList(Bundle.CREATOR);
                qo0Var.j = parcel.createTypedArrayList(lo0.CREATOR);
                return qo0Var;
            case 7:
                return new qp0(parcel);
            case 8:
                uy0 uy0Var = new uy0();
                uy0Var.c = parcel.readInt();
                uy0Var.d = parcel.readInt();
                uy0Var.e = parcel.readInt() == 1;
                return uy0Var;
            case 9:
                ol1 ol1Var = new ol1();
                ol1Var.c = parcel.readInt();
                ol1Var.d = parcel.readInt();
                ol1Var.f = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    ol1Var.e = iArr;
                    parcel.readIntArray(iArr);
                }
                return ol1Var;
            case 10:
                pl1 pl1Var = new pl1();
                pl1Var.c = parcel.readInt();
                pl1Var.d = parcel.readInt();
                int readInt2 = parcel.readInt();
                pl1Var.e = readInt2;
                if (readInt2 > 0) {
                    int[] iArr2 = new int[readInt2];
                    pl1Var.f = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt3 = parcel.readInt();
                pl1Var.g = readInt3;
                if (readInt3 > 0) {
                    int[] iArr3 = new int[readInt3];
                    pl1Var.h = iArr3;
                    parcel.readIntArray(iArr3);
                }
                pl1Var.j = parcel.readInt() == 1;
                pl1Var.k = parcel.readInt() == 1;
                pl1Var.l = parcel.readInt() == 1;
                pl1Var.i = parcel.readArrayList(ol1.class.getClassLoader());
                return pl1Var;
            case 11:
                return new ParcelImpl(parcel);
            case 12:
                ah0 ah0Var = new ah0(0, 0);
                ah0Var.c = 1;
                ah0Var.d = 0.0f;
                ah0Var.e = 1.0f;
                ah0Var.f = -1;
                ah0Var.g = -1.0f;
                ah0Var.h = -1;
                ah0Var.i = -1;
                ah0Var.j = 16777215;
                ah0Var.k = 16777215;
                ah0Var.c = parcel.readInt();
                ah0Var.d = parcel.readFloat();
                ah0Var.e = parcel.readFloat();
                ah0Var.f = parcel.readInt();
                ah0Var.g = parcel.readFloat();
                ah0Var.h = parcel.readInt();
                ah0Var.i = parcel.readInt();
                ah0Var.j = parcel.readInt();
                ah0Var.k = parcel.readInt();
                ah0Var.l = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) ah0Var).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ah0Var).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ah0Var).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ah0Var).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ah0Var).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ah0Var).width = parcel.readInt();
                return ah0Var;
            case 13:
                ch0 ch0Var = new ch0(-2, -2);
                ch0Var.g = 0.0f;
                ch0Var.h = 1.0f;
                ch0Var.i = -1;
                ch0Var.j = -1.0f;
                ch0Var.m = 16777215;
                ch0Var.n = 16777215;
                ch0Var.g = parcel.readFloat();
                ch0Var.h = parcel.readFloat();
                ch0Var.i = parcel.readInt();
                ch0Var.j = parcel.readFloat();
                ch0Var.k = parcel.readInt();
                ch0Var.l = parcel.readInt();
                ch0Var.m = parcel.readInt();
                ch0Var.n = parcel.readInt();
                ch0Var.o = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) ch0Var).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ch0Var).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ch0Var).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ch0Var).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ch0Var).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ch0Var).width = parcel.readInt();
                return ch0Var;
            case 14:
                eh0 eh0Var = new eh0();
                eh0Var.c = parcel.readInt();
                eh0Var.d = parcel.readInt();
                return eh0Var;
            case 15:
                kr krVar = new kr();
                krVar.k = 255;
                krVar.l = -2;
                krVar.m = -2;
                krVar.s = Boolean.TRUE;
                krVar.c = parcel.readInt();
                krVar.d = (Integer) parcel.readSerializable();
                krVar.e = (Integer) parcel.readSerializable();
                krVar.f = (Integer) parcel.readSerializable();
                krVar.g = (Integer) parcel.readSerializable();
                krVar.h = (Integer) parcel.readSerializable();
                krVar.i = (Integer) parcel.readSerializable();
                krVar.j = (Integer) parcel.readSerializable();
                krVar.k = parcel.readInt();
                krVar.l = parcel.readInt();
                krVar.m = parcel.readInt();
                krVar.o = parcel.readString();
                krVar.p = parcel.readInt();
                krVar.r = (Integer) parcel.readSerializable();
                krVar.t = (Integer) parcel.readSerializable();
                krVar.u = (Integer) parcel.readSerializable();
                krVar.v = (Integer) parcel.readSerializable();
                krVar.w = (Integer) parcel.readSerializable();
                krVar.x = (Integer) parcel.readSerializable();
                krVar.y = (Integer) parcel.readSerializable();
                krVar.s = (Boolean) parcel.readSerializable();
                krVar.n = (Locale) parcel.readSerializable();
                return krVar;
            case 16:
                y11 y11Var = new y11(parcel);
                y11Var.c = ((Integer) parcel.readValue(y11.class.getClassLoader())).intValue();
                return y11Var;
            case 17:
                return new vt((m41) parcel.readParcelable(m41.class.getClassLoader()), (m41) parcel.readParcelable(m41.class.getClassLoader()), (ut) parcel.readParcelable(ut.class.getClassLoader()), (m41) parcel.readParcelable(m41.class.getClassLoader()), parcel.readInt());
            case 18:
                return new n30(parcel.readLong());
            case 19:
                return m41.r(parcel.readInt(), parcel.readInt());
            default:
                return new jp1(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f345a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new mf[i];
            case 1:
                return new sv0[i];
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return new lo[i];
            case 3:
                return new x41[i];
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return new hr[i];
            case 5:
                return new lo0[i];
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return new qo0[i];
            case 7:
                return new qp0[i];
            case 8:
                return new uy0[i];
            case 9:
                return new ol1[i];
            case 10:
                return new pl1[i];
            case 11:
                return new ParcelImpl[i];
            case 12:
                return new ah0[i];
            case 13:
                return new ch0[i];
            case 14:
                return new eh0[i];
            case 15:
                return new kr[i];
            case 16:
                return new y11[i];
            case 17:
                return new vt[i];
            case 18:
                return new n30[i];
            case 19:
                return new m41[i];
            default:
                return new jp1[i];
        }
    }
}
