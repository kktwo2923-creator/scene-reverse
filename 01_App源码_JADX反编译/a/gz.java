package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class gz {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f201a = new Object();

    public static int a(Context context, String str) {
        if (str != null) {
            return (kt.a() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : t51.a(new u51(context).f607a) ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        je1 je1Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ke1 ke1Var = new ke1(resources, theme);
        synchronized (oe1.c) {
            try {
                SparseArray sparseArray = (SparseArray) oe1.b.get(ke1Var);
                colorStateList = null;
                if (sparseArray != null && sparseArray.size() > 0 && (je1Var = (je1) sparseArray.get(i)) != null) {
                    if (je1Var.b.equals(resources.getConfiguration())) {
                        if (theme == null) {
                            if (je1Var.c != 0) {
                            }
                            colorStateList2 = je1Var.f279a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i);
                }
                colorStateList2 = null;
            } finally {
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = oe1.f435a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateList = xw.a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateList == null) {
            return ie1.b(resources, i, theme);
        }
        synchronized (oe1.c) {
            try {
                WeakHashMap weakHashMap = oe1.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(ke1Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(ke1Var, sparseArray2);
                }
                sparseArray2.append(i, new je1(colorStateList, ke1Var.f311a.getConfiguration(), theme));
            } finally {
            }
        }
        return colorStateList;
    }
}
