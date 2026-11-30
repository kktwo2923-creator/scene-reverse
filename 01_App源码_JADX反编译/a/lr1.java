package a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class lr1 extends ux0 {
    public static Class e = null;
    public static Constructor f = null;
    public static Method g = null;
    public static Method h = null;
    public static boolean i = false;

    public static boolean E(Object obj, String str, int i2, boolean z) {
        F();
        try {
            return ((Boolean) g.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void F() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (i) {
            return;
        }
        i = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f = constructor;
        e = cls;
        g = method2;
        h = method;
    }

    @Override // a.ux0
    public Typeface v(Context context, ml0 ml0Var, Resources resources, int i2) {
        F();
        try {
            Object newInstance = f.newInstance(new Object[0]);
            for (nl0 nl0Var : ml0Var.f380a) {
                File n0 = q30.n0(context);
                if (n0 == null) {
                    return null;
                }
                try {
                    if (!q30.B(n0, resources, nl0Var.f)) {
                        return null;
                    }
                    if (!E(newInstance, n0.getPath(), nl0Var.b, nl0Var.c)) {
                        return null;
                    }
                    n0.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    n0.delete();
                }
            }
            F();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) e, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) h.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }
}
