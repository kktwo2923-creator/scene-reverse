package a;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class ms1 {

    /* renamed from: a, reason: collision with root package name */
    public final nq f387a;
    public final nq b;
    public final nq c;

    public ms1(nq nqVar, nq nqVar2, nq nqVar3) {
        this.f387a = nqVar;
        this.b = nqVar2;
        this.c = nqVar3;
    }

    public abstract ns1 a();

    public final Class b(Class cls) {
        String name = cls.getName();
        nq nqVar = this.c;
        Class cls2 = (Class) nqVar.getOrDefault(name, null);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        nqVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        nq nqVar = this.f387a;
        Method method = (Method) nqVar.getOrDefault(str, null);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ms1.class.getClassLoader()).getDeclaredMethod("read", ms1.class);
        nqVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        nq nqVar = this.b;
        Method method = (Method) nqVar.getOrDefault(name, null);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, ms1.class);
        nqVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((ns1) this).e.readParcelable(ns1.class.getClassLoader());
    }

    public final os1 g() {
        String readString = ((ns1) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (os1) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void h(int i);

    public final void i(os1 os1Var) {
        if (os1Var == null) {
            ((ns1) this).e.writeString(null);
            return;
        }
        try {
            ((ns1) this).e.writeString(b(os1Var.getClass()).getName());
            ns1 a2 = a();
            try {
                d(os1Var.getClass()).invoke(null, os1Var, a2);
                int i = a2.i;
                if (i >= 0) {
                    int i2 = a2.d.get(i);
                    Parcel parcel = a2.e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(os1Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
