package a;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class mr1 extends lr1 {
    public final Class j;
    public final Constructor k;
    public final Method l;
    public final Method m;
    public final Method n;
    public final Method o;
    public final Method p;

    public mr1() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = M(cls);
            method3 = N(cls);
            method4 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            method5 = O(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.j = cls;
        this.k = constructor;
        this.l = method2;
        this.m = method3;
        this.n = method4;
        this.o = method;
        this.p = method5;
    }

    public static Method M(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method N(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public final void G(Object obj) {
        try {
            this.o.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean H(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.l.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface I(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.j, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.p.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean J(Object obj) {
        try {
            return ((Boolean) this.n.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean K() {
        Method method = this.l;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object L() {
        try {
            return this.k.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method O(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // a.lr1, a.ux0
    public final Typeface v(Context context, ml0 ml0Var, Resources resources, int i) {
        if (!K()) {
            return super.v(context, ml0Var, resources, i);
        }
        Object L = L();
        if (L == null) {
            return null;
        }
        for (nl0 nl0Var : ml0Var.f380a) {
            if (!H(context, L, nl0Var.f414a, nl0Var.e, nl0Var.b, nl0Var.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(nl0Var.d))) {
                G(L);
                return null;
            }
        }
        if (J(L)) {
            return I(L);
        }
        return null;
    }

    @Override // a.ux0
    public final Typeface w(Context context, pl0[] pl0VarArr, int i) {
        Typeface I;
        if (pl0VarArr.length < 1) {
            return null;
        }
        if (!K()) {
            pl0 A = A(i, pl0VarArr);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(A.f466a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(A.c).setItalic(A.d).build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap hashMap = new HashMap();
        for (pl0 pl0Var : pl0VarArr) {
            if (pl0Var.e == 0) {
                Uri uri = pl0Var.f466a;
                if (!hashMap.containsKey(uri)) {
                    hashMap.put(uri, q30.P0(context, uri));
                }
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
        Object L = L();
        if (L == null) {
            return null;
        }
        int length = pl0VarArr.length;
        int i2 = 0;
        boolean z = false;
        while (i2 < length) {
            pl0 pl0Var2 = pl0VarArr[i2];
            ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(pl0Var2.f466a);
            if (byteBuffer != null) {
                if (!((Boolean) this.m.invoke(L, byteBuffer, Integer.valueOf(pl0Var2.b), null, Integer.valueOf(pl0Var2.c), Integer.valueOf(pl0Var2.d ? 1 : 0))).booleanValue()) {
                    G(L);
                    return null;
                }
                z = true;
            }
            i2++;
            z = z;
        }
        if (!z) {
            G(L);
            return null;
        }
        if (J(L) && (I = I(L)) != null) {
            return Typeface.create(I, i);
        }
        return null;
    }

    @Override // a.ux0
    public final Typeface y(Context context, Resources resources, int i, String str, int i2) {
        if (!K()) {
            return super.y(context, resources, i, str, i2);
        }
        Object L = L();
        if (L == null) {
            return null;
        }
        if (!H(context, L, str, 0, -1, -1, null)) {
            G(L);
            return null;
        }
        if (J(L)) {
            return I(L);
        }
        return null;
    }
}
