package a;

import android.os.Parcel;
import android.os.Parcelable;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ij1 implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f246a;

    public /* synthetic */ ij1(int i) {
        this.f246a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f246a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new jj1(parcel, null);
            case 1:
                return new bq1(parcel, null);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return new uz(parcel, null);
            case 3:
                if (parcel.readParcelable(null) == null) {
                    return c.d;
                }
                throw new IllegalStateException("superState must be null");
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return new rb0(parcel, null);
            case 5:
                return new oc1(parcel, null);
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return new vu1(parcel, null);
            case 7:
                return new gt(parcel, (ClassLoader) null);
            case 8:
                return new m11(parcel, null);
            case 9:
                return new sv(parcel, null);
            case 10:
                return new rk1(parcel, (ClassLoader) null);
            case 11:
                return new we0(parcel, null);
            default:
                return new go1(parcel, null);
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f246a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new jj1(parcel, classLoader);
            case 1:
                return new bq1(parcel, classLoader);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return new uz(parcel, classLoader);
            case 3:
                if (parcel.readParcelable(classLoader) == null) {
                    return c.d;
                }
                throw new IllegalStateException("superState must be null");
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return new rb0(parcel, classLoader);
            case 5:
                return new oc1(parcel, classLoader);
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return new vu1(parcel, classLoader);
            case 7:
                return new gt(parcel, classLoader);
            case 8:
                return new m11(parcel, classLoader);
            case 9:
                return new sv(parcel, classLoader);
            case 10:
                return new rk1(parcel, classLoader);
            case 11:
                return new we0(parcel, classLoader);
            default:
                return new go1(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f246a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new jj1[i];
            case 1:
                return new bq1[i];
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return new uz[i];
            case 3:
                return new c[i];
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return new rb0[i];
            case 5:
                return new oc1[i];
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return new vu1[i];
            case 7:
                return new gt[i];
            case 8:
                return new m11[i];
            case 9:
                return new sv[i];
            case 10:
                return new rk1[i];
            case 11:
                return new we0[i];
            default:
                return new go1[i];
        }
    }
}
