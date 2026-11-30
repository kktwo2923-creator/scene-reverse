package a;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1;
import androidx.lifecycle.SavedStateHandleController;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.omarea.Scene;
import com.omarea.common.ui.AdapterLinearLayout;
import com.omarea.model.ProcessInfo;
import com.omarea.scene_mode.ReceiverShortcut;
import com.omarea.vtools.activities.ActivityQuickStart;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public abstract class xk1 {
    public static String A = "/data/adb/modules";
    public static int B = -1;
    public static boolean C;
    public static boolean D;

    /* renamed from: a, reason: collision with root package name */
    public static final up1 f718a = new up1("NO_DECISION");
    public static final up1 b = new up1("RESUME_TOKEN");
    public static final int[] c = new int[0];
    public static final Object[] d = new Object[0];
    public static final up1 e = new up1("UNDEFINED");
    public static final up1 f = new up1("REUSABLE_CLAIMED");
    public static final up1 g = new up1("REMOVED_TASK");
    public static final up1 h = new up1("CLOSED_EMPTY");
    public static final up1 i = new up1("COMPLETING_ALREADY");
    public static final up1 j = new up1("COMPLETING_WAITING_CHILDREN");
    public static final up1 k = new up1("COMPLETING_RETRY");
    public static final up1 l = new up1("TOO_LATE_TO_CANCEL");
    public static final up1 m = new up1("SEALED");
    public static final qd0 n = new qd0(false);
    public static final qd0 o = new qd0(true);
    public static final int[] p = {R.attr.theme, com.omarea.vtools.R.attr.theme};
    public static final int[] q = {com.omarea.vtools.R.attr.materialThemeOverlay};
    public static final boolean[] r = new boolean[3];
    public static final byte[] s = {112, 114, 111, 0};
    public static final byte[] t = {112, 114, 109, 0};
    public static final mz u = new mz();
    public static final mz v = new mz();
    public static final mz w = new mz();
    public static final up1 x = new up1("NO_THREAD_ELEMENTS");
    public static final int[] y = {R.attr.stateListAnimator};
    public static int z;

    public static void A(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = xk1.class.getName();
            int i2 = 0;
            while (!stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            while (stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            n1(xk1.class.getName(), nullPointerException);
            throw nullPointerException;
        }
    }

    public static kz A0(kz kzVar) {
        A(kzVar, "<this>");
        lz lzVar = kzVar instanceof lz ? (lz) kzVar : null;
        if (lzVar == null) {
            return kzVar;
        }
        kz kzVar2 = lzVar.e;
        if (kzVar2 != null) {
            return kzVar2;
        }
        c00 c00Var = lzVar.d;
        x(c00Var);
        nz nzVar = (nz) c00Var.g(mz.c);
        kz wa0Var = nzVar != null ? new wa0((g00) nzVar, lzVar) : lzVar;
        lzVar.e = wa0Var;
        return wa0Var;
    }

    public static void A1() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static void B(int i2) {
        qv0 qv0Var = new qv0(2, 36, 1);
        if (2 > i2 || i2 > qv0Var.d) {
            throw new IllegalArgumentException("radix " + i2 + " was not in valid range " + new qv0(2, 36, 1));
        }
    }

    public static final boolean B0(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static final void B1(Object obj) {
        if (obj instanceof se1) {
            throw ((se1) obj).c;
        }
    }

    public static final void C(t81 t81Var) {
        A(t81Var, "<this>");
        try {
            Field declaredField = t81.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(t81Var);
            y(obj, "null cannot be cast to non-null type androidx.appcompat.view.menu.MenuPopupHelper");
            d31 a2 = ((g31) obj).a();
            z(a2, "helper.popup");
            Object invoke = a2.getClass().getMethod("getListView", new Class[0]).invoke(a2, new Object[0]);
            y(invoke, "null cannot be cast to non-null type android.widget.ListView");
            ListView listView = (ListView) invoke;
            listView.setBackgroundResource(com.omarea.vtools.R.drawable.popup_menu_bg);
            listView.setClipToOutline(true);
        } catch (Exception unused) {
        }
    }

    public static final au1 C0(Object[] objArr) {
        A(objArr, "array");
        return new au1(objArr);
    }

    public static void C1(String str) {
        sm0 sm0Var = new sm0(dl1.i("lateinit property ", str, " has not been initialized"));
        n1(xk1.class.getName(), sm0Var);
        throw sm0Var;
    }

    public static final void D(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                b(th, th2);
            }
        }
    }

    public static List D0(Object obj) {
        List singletonList = Collections.singletonList(obj);
        z(singletonList, "singletonList(element)");
        return singletonList;
    }

    public static Boolean D1(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if ("true".equalsIgnoreCase(str)) {
            return Boolean.TRUE;
        }
        if ("false".equalsIgnoreCase(str)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static float E(float f2, float f3, float f4) {
        if (f3 <= f4) {
            return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static List E0(Object... objArr) {
        return objArr.length > 0 ? sq.X1(objArr) : ud0.c;
    }

    public static Double E1(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            return null;
        }
        try {
            return Double.valueOf((String) obj);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static int F(int i2, int i3, int i4) {
        if (i3 <= i4) {
            return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static an0 F0(Context context, tm0 tm0Var, boolean z2, boolean z3) {
        int i2;
        rm0 rm0Var = tm0Var.K;
        int i3 = rm0Var == null ? 0 : rm0Var.h;
        if (z3) {
            if (z2) {
                if (rm0Var != null) {
                    i2 = rm0Var.f;
                }
                i2 = 0;
            } else {
                if (rm0Var != null) {
                    i2 = rm0Var.g;
                }
                i2 = 0;
            }
        } else if (z2) {
            if (rm0Var != null) {
                i2 = rm0Var.d;
            }
            i2 = 0;
        } else {
            if (rm0Var != null) {
                i2 = rm0Var.e;
            }
            i2 = 0;
        }
        tm0Var.P(0, 0, 0, 0);
        ViewGroup viewGroup = tm0Var.G;
        if (viewGroup != null && viewGroup.getTag(com.omarea.vtools.R.id.visible_removing_fragment_view_tag) != null) {
            tm0Var.G.setTag(com.omarea.vtools.R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = tm0Var.G;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        if (i2 == 0 && i3 != 0) {
            i2 = i3 != 4097 ? i3 != 4099 ? i3 != 8194 ? -1 : z2 ? com.omarea.vtools.R.animator.fragment_close_enter : com.omarea.vtools.R.animator.fragment_close_exit : z2 ? com.omarea.vtools.R.animator.fragment_fade_enter : com.omarea.vtools.R.animator.fragment_fade_exit : z2 ? com.omarea.vtools.R.animator.fragment_open_enter : com.omarea.vtools.R.animator.fragment_open_exit;
        }
        if (i2 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(i2));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, i2);
                    if (loadAnimation != null) {
                        return new an0(loadAnimation);
                    }
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            }
            try {
                Animator loadAnimator = AnimatorInflater.loadAnimator(context, i2);
                if (loadAnimator != null) {
                    return new an0(loadAnimator);
                }
            } catch (RuntimeException e3) {
                if (equals) {
                    throw e3;
                }
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i2);
                if (loadAnimation2 != null) {
                    return new an0(loadAnimation2);
                }
            }
        }
        return null;
    }

    public static Integer F1(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String)) {
            return null;
        }
        try {
            return Integer.valueOf((int) Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static List G(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null) {
            return arrayList2;
        }
        if (arrayList2 == null) {
            return arrayList;
        }
        qq qqVar = new qq(arrayList2.size() + arrayList.size());
        qqVar.addAll(arrayList);
        qqVar.addAll(arrayList2);
        return new ArrayList(qqVar);
    }

    public static int G0(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Long G1(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            return null;
        }
        try {
            return Long.valueOf((long) Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static int H(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    public static Typeface H0(Configuration configuration, Typeface typeface) {
        int i2;
        int i3;
        int weight;
        int i4;
        Typeface create;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i2 = configuration.fontWeightAdjustment;
        if (i2 == Integer.MAX_VALUE) {
            return null;
        }
        i3 = configuration.fontWeightAdjustment;
        if (i3 == 0 || typeface == null) {
            return null;
        }
        weight = typeface.getWeight();
        i4 = configuration.fontWeightAdjustment;
        create = Typeface.create(typeface, q30.t(i4 + weight, 1, 1000), typeface.isItalic());
        return create;
    }

    public static final Map H1(LinkedHashMap linkedHashMap) {
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        z(singletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return singletonMap;
    }

    public static int I(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static int I0(int i2, int i3, int i4) {
        if (i2 == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        }
        if (i2 == 2) {
            return i3;
        }
        if (i2 == 4) {
            return i3 + i4;
        }
        throw new IllegalStateException(wk1.d("Unexpected flag: ", i2));
    }

    public static String I1(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return null;
    }

    public static Bitmap J(Bitmap bitmap, int i2, int i3) {
        float width = bitmap.getWidth() / bitmap.getHeight();
        float f2 = i2;
        float f3 = i3;
        if (f2 / f3 > 1.0f) {
            i3 = (int) (f2 / width);
        } else {
            i2 = (int) (f3 * width);
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i2, i3, true);
        z(createScaledBitmap, "createScaledBitmap(bitma…Width, finalHeight, true)");
        return createScaledBitmap;
    }

    public static c00 J0(a00 a00Var, b00 b00Var) {
        A(b00Var, "key");
        return g(a00Var.getKey(), b00Var) ? sd0.c : a00Var;
    }

    public static boolean J1(Activity activity, String str, String str2, String str3, String str4, String str5, int i2) {
        String str6;
        A(activity, "context");
        A(str, "toPath");
        A(str2, "newFile");
        A(str3, "packageName");
        if (!L0() || !mz.J(str2)) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", str3);
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("name", str4);
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("version", str5);
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        linkedHashMap.put("versionCode", sb.toString());
        linkedHashMap.put("author", "嘟嘟ski(SCENE)");
        linkedHashMap.put("description", "用于将第三方应用转换成系统应用的模块，由Scene创建并添加");
        String U0 = U0(linkedHashMap);
        mz.j("/data/adb/modules/".concat(str3));
        if (C) {
            if (!K0()) {
                x0(activity);
            }
            str6 = "/dev/scene/modules_tmp";
            if (g(A, "/dev/scene/modules_tmp")) {
                mz.j("/dev/scene/modules_tmp/".concat(str3));
                mz.Y("/data/adb/modules/" + str3 + "/module.prop", U0);
                mz.Y("/data/adb/modules/" + str3 + "/update", "");
                mz.Y(str6 + "/" + str3 + "/module.prop", U0);
                if (!am1.z2(str, "/vendor") || am1.z2(str, "/product")) {
                    str = "/system".concat(str);
                }
                String str7 = str6 + "/" + str3 + str;
                String str8 = "mkdir -p '" + new File(str7).getParent() + "'\ncp -pdrf '" + str2 + "' '" + str7 + "'\nchmod -R 777 '" + str7 + "'";
                A(str8, "shell");
                f30 f30Var = f30.f142a;
                f30.m(str8);
                mz.j(str7 + "/oat/arm/base.odex");
                mz.j(str7 + "/oat/arm64/base.odex");
                mz.j(str7 + "/oat/arm/base.art");
                mz.j(str7 + "/oat/arm64/base.art");
                return true;
            }
        }
        str6 = "/data/adb/modules";
        mz.Y(str6 + "/" + str3 + "/module.prop", U0);
        if (!am1.z2(str, "/vendor")) {
        }
        str = "/system".concat(str);
        String str72 = str6 + "/" + str3 + str;
        String str82 = "mkdir -p '" + new File(str72).getParent() + "'\ncp -pdrf '" + str2 + "' '" + str72 + "'\nchmod -R 777 '" + str72 + "'";
        A(str82, "shell");
        f30 f30Var2 = f30.f142a;
        f30.m(str82);
        mz.j(str72 + "/oat/arm/base.odex");
        mz.j(str72 + "/oat/arm64/base.odex");
        mz.j(str72 + "/oat/arm/base.art");
        mz.j(str72 + "/oat/arm64/base.art");
        return true;
    }

    public static Drawable K(Drawable drawable, int i2, int i3) {
        if (drawable.getIntrinsicWidth() <= i2 && drawable.getIntrinsicHeight() <= i3) {
            return drawable;
        }
        Bitmap X = X(drawable);
        Bitmap J = X != null ? J(X, i2, i3) : null;
        return J != null ? new BitmapDrawable(J) : drawable;
    }

    public static final boolean K0() {
        if (!L0()) {
            return false;
        }
        if (g(j0(), "magisk") && mz.p("/data/adb/modules_update/scene_systemless/module.prop")) {
            A = "/data/adb/modules_update";
            return true;
        }
        if (mz.p("/dev/scene/modules_tmp/scene_systemless/module.prop")) {
            A = "/dev/scene/modules_tmp";
            return true;
        }
        String n0 = n0();
        StringBuilder sb = new StringBuilder();
        sb.append(n0);
        sb.append("module.prop");
        return mz.p(sb.toString());
    }

    /* JADX WARN: Finally extract failed */
    public static boolean K1(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, f50[] f50VarArr) {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = q30.u;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = q30.v;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] N = N(f50VarArr, bArr3);
                q30.P1(byteArrayOutputStream, f50VarArr.length, 1);
                q30.P1(byteArrayOutputStream, N.length, 4);
                byte[] w2 = q30.w(N);
                q30.P1(byteArrayOutputStream, w2.length, 4);
                byteArrayOutputStream.write(w2);
                return true;
            }
            byte[] bArr4 = q30.x;
            if (Arrays.equals(bArr, bArr4)) {
                q30.P1(byteArrayOutputStream, f50VarArr.length, 1);
                for (f50 f50Var : f50VarArr) {
                    int size = f50Var.i.size() * 4;
                    String b0 = b0(f50Var.f145a, f50Var.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    q30.Q1(byteArrayOutputStream, b0.getBytes(charset).length);
                    q30.Q1(byteArrayOutputStream, f50Var.h.length);
                    q30.P1(byteArrayOutputStream, size, 4);
                    q30.P1(byteArrayOutputStream, f50Var.c, 4);
                    byteArrayOutputStream.write(b0.getBytes(charset));
                    Iterator it = f50Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        q30.Q1(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        q30.Q1(byteArrayOutputStream, 0);
                    }
                    for (int i3 : f50Var.h) {
                        q30.Q1(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = q30.w;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] N2 = N(f50VarArr, bArr5);
                q30.P1(byteArrayOutputStream, f50VarArr.length, 1);
                q30.P1(byteArrayOutputStream, N2.length, 4);
                byte[] w3 = q30.w(N2);
                q30.P1(byteArrayOutputStream, w3.length, 4);
                byteArrayOutputStream.write(w3);
                return true;
            }
            byte[] bArr6 = q30.y;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            q30.Q1(byteArrayOutputStream, f50VarArr.length);
            for (f50 f50Var2 : f50VarArr) {
                String b02 = b0(f50Var2.f145a, f50Var2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                q30.Q1(byteArrayOutputStream, b02.getBytes(charset2).length);
                TreeMap treeMap = f50Var2.i;
                q30.Q1(byteArrayOutputStream, treeMap.size());
                q30.Q1(byteArrayOutputStream, f50Var2.h.length);
                q30.P1(byteArrayOutputStream, f50Var2.c, 4);
                byteArrayOutputStream.write(b02.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    q30.Q1(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : f50Var2.h) {
                    q30.Q1(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            q30.Q1(byteArrayOutputStream2, f50VarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (f50 f50Var3 : f50VarArr) {
                q30.P1(byteArrayOutputStream2, f50Var3.c, 4);
                q30.P1(byteArrayOutputStream2, f50Var3.d, 4);
                q30.P1(byteArrayOutputStream2, f50Var3.g, 4);
                String b03 = b0(f50Var3.f145a, f50Var3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = b03.getBytes(charset3).length;
                q30.Q1(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(b03.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            vx1 vx1Var = new vx1(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(vx1Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            for (int i8 = 0; i8 < f50VarArr.length; i8++) {
                try {
                    f50 f50Var4 = f50VarArr[i8];
                    q30.Q1(byteArrayOutputStream3, i8);
                    q30.Q1(byteArrayOutputStream3, f50Var4.e);
                    i7 = i7 + 4 + (f50Var4.e * 2);
                    S1(byteArrayOutputStream3, f50Var4);
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            vx1 vx1Var2 = new vx1(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(vx1Var2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i9 = 0;
            int i10 = 0;
            while (i9 < f50VarArr.length) {
                try {
                    f50 f50Var5 = f50VarArr[i9];
                    Iterator it3 = f50Var5.i.entrySet().iterator();
                    int i11 = i2;
                    while (it3.hasNext()) {
                        i11 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        U1(byteArrayOutputStream4, f50Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            V1(byteArrayOutputStream4, f50Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            q30.Q1(byteArrayOutputStream3, i9);
                            int length3 = byteArray3.length + i5 + byteArray4.length;
                            int i12 = i10 + 6;
                            ArrayList arrayList4 = arrayList3;
                            q30.P1(byteArrayOutputStream3, length3, 4);
                            q30.Q1(byteArrayOutputStream3, i11);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i10 = i12 + length3;
                            i9++;
                            arrayList3 = arrayList4;
                            i2 = 0;
                            i5 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i10 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
            }
            vx1 vx1Var3 = new vx1(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(vx1Var3);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + (arrayList2.size() * 16);
            q30.P1(byteArrayOutputStream, arrayList2.size(), 4);
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                vx1 vx1Var4 = (vx1) arrayList2.get(i13);
                q30.P1(byteArrayOutputStream, dl1.a(vx1Var4.f666a), 4);
                q30.P1(byteArrayOutputStream, size2, 4);
                boolean z2 = vx1Var4.c;
                byte[] bArr7 = vx1Var4.b;
                if (z2) {
                    long length4 = bArr7.length;
                    byte[] w4 = q30.w(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(w4);
                    q30.P1(byteArrayOutputStream, w4.length, 4);
                    q30.P1(byteArrayOutputStream, length4, 4);
                    length = w4.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    q30.P1(byteArrayOutputStream, bArr7.length, 4);
                    q30.P1(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i13++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i14 = 0; i14 < arrayList6.size(); i14++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i14));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static ImageView.ScaleType L(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 5 ? i2 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static boolean L0() {
        if (B == -1) {
            String l0 = q30.l0();
            if (l0 != null) {
                int hashCode = l0.hashCode();
                if (hashCode != -2028305842) {
                    if (hashCode != 96789) {
                        if (hashCode == 378773375 && l0.equals("KernelSU")) {
                            C = true;
                            B = 1;
                        }
                    } else if (l0.equals("apd")) {
                        D = true;
                        B = 1;
                    }
                } else if (l0.equals("MAGISK")) {
                    f30 f30Var = f30.f142a;
                    try {
                        B = Integer.parseInt(f30.l(2000L, "magisk -V")) / 1000 >= 19 ? 1 : 0;
                    } catch (Exception unused) {
                    }
                }
            }
            B = 0;
        }
        return B == 1;
    }

    public static String L1(String str) {
        A(str, "<this>");
        if (!(!am1.l2("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List Y1 = uj1.Y1(new ct0(am1.q2(str, new String[]{"\r\n", "\n", "\r"}, false, 0), new p20(18, str)));
        int length = str.length();
        Y1.size();
        int m0 = m0(Y1);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : Y1) {
            int i3 = i2 + 1;
            String str2 = null;
            if (i2 < 0) {
                A1();
                throw null;
            }
            String str3 = (String) obj;
            if ((i2 != 0 && i2 != m0) || !am1.l2(str3)) {
                int length2 = str3.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i4 = -1;
                        break;
                    }
                    if (!B0(str3.charAt(i4))) {
                        break;
                    }
                    i4++;
                }
                if (i4 != -1 && str3.startsWith("|", i4)) {
                    str2 = str3.substring("|".length() + i4);
                    z(str2, "this as java.lang.String).substring(startIndex)");
                }
                if (str2 == null) {
                    str2 = str3;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        ww.A2(arrayList, sb, "\n", "", "", -1, "...", null);
        String sb2 = sb.toString();
        z(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb2;
    }

    public static void M(InputStream inputStream, OutputStream outputStream) {
        A(outputStream, "out");
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            read = inputStream.read(bArr);
        }
    }

    public static ArrayList M0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new iq(objArr, true));
    }

    public static void M1(Object obj, Object obj2, String str) {
        throw new iw0("Value " + obj2 + " at " + obj + " of type " + obj2.getClass().getName() + " cannot be converted to " + str);
    }

    public static byte[] N(f50[] f50VarArr, byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        for (f50 f50Var : f50VarArr) {
            i3 += ((((f50Var.g * 2) + 7) & (-8)) / 8) + (f50Var.e * 2) + b0(f50Var.f145a, f50Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + f50Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        if (Arrays.equals(bArr, q30.w)) {
            int length = f50VarArr.length;
            while (i2 < length) {
                f50 f50Var2 = f50VarArr[i2];
                T1(byteArrayOutputStream, f50Var2, b0(f50Var2.f145a, f50Var2.b, bArr));
                V1(byteArrayOutputStream, f50Var2);
                S1(byteArrayOutputStream, f50Var2);
                U1(byteArrayOutputStream, f50Var2);
                i2++;
            }
        } else {
            for (f50 f50Var3 : f50VarArr) {
                T1(byteArrayOutputStream, f50Var3, b0(f50Var3.f145a, f50Var3.b, bArr));
            }
            int length2 = f50VarArr.length;
            while (i2 < length2) {
                f50 f50Var4 = f50VarArr[i2];
                V1(byteArrayOutputStream, f50Var4);
                S1(byteArrayOutputStream, f50Var4);
                U1(byteArrayOutputStream, f50Var4);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == i3) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i3);
    }

    public static void N1(Object obj, String str) {
        if (obj == null) {
            throw new iw0("Value is null.");
        }
        throw new iw0("Value " + obj + " of type " + obj.getClass().getName() + " cannot be converted to " + str);
    }

    public static xk1 O(int i2) {
        if (i2 != 0 && i2 == 1) {
            return new n10();
        }
        return new jf1();
    }

    public static final Object O1(Object obj) {
        yu0 yu0Var;
        zu0 zu0Var = obj instanceof zu0 ? (zu0) obj : null;
        return (zu0Var == null || (yu0Var = zu0Var.f778a) == null) ? obj : yu0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kz P(Object obj, kz kzVar, as0 as0Var) {
        A(as0Var, "<this>");
        A(kzVar, "completion");
        if (as0Var instanceof nr) {
            return ((nr) as0Var).a(obj, kzVar);
        }
        c00 h2 = kzVar.h();
        return h2 == sd0.c ? new tv0(obj, kzVar, as0Var) : new uv0(kzVar, h2, as0Var, obj);
    }

    public static final Object P1(c00 c00Var, Object obj) {
        if (obj == null) {
            obj = c00Var.k(0, ap1.e);
            x(obj);
        }
        if (obj == 0) {
            return x;
        }
        if (obj instanceof Integer) {
            return c00Var.k(new dp1(c00Var, ((Number) obj).intValue()), ap1.g);
        }
        dl1.t(obj);
        throw null;
    }

    public static fc0 Q() {
        return new fc0(0, (Object) null);
    }

    public static Context Q1(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q, i2, i3);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        boolean z2 = (context instanceof jz) && ((jz) context).f298a == resourceId;
        if (resourceId == 0 || z2) {
            return context;
        }
        jz jzVar = new jz(context, resourceId);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p);
        int resourceId2 = obtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = obtainStyledAttributes2.getResourceId(1, 0);
        obtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            jzVar.getTheme().applyStyle(resourceId2, true);
        }
        return jzVar;
    }

    public static final se1 R(Throwable th) {
        A(th, "exception");
        return new se1(th);
    }

    public static void R1(File file, byte[] bArr) {
        A(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            D(fileOutputStream, null);
        } finally {
        }
    }

    public static final uf1 S(q41 q41Var) {
        mz mzVar = u;
        LinkedHashMap linkedHashMap = q41Var.f170a;
        eg1 eg1Var = (eg1) linkedHashMap.get(mzVar);
        if (eg1Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        nu1 nu1Var = (nu1) linkedHashMap.get(v);
        if (nu1Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(w);
        String str = (String) linkedHashMap.get(mz.k);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        bg1 b2 = eg1Var.getSavedStateRegistry().b();
        xf1 xf1Var = b2 instanceof xf1 ? (xf1) b2 : null;
        if (xf1Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = t0(nu1Var).d;
        uf1 uf1Var = (uf1) linkedHashMap2.get(str);
        if (uf1Var != null) {
            return uf1Var;
        }
        Class[] clsArr = uf1.f;
        xf1Var.b();
        Bundle bundle2 = xf1Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = xf1Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = xf1Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            xf1Var.c = null;
        }
        uf1 c2 = fc0.c(bundle3, bundle);
        linkedHashMap2.put(str, c2);
        return c2;
    }

    public static List S0(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : D0(list.get(0)) : ud0.c;
    }

    public static void S1(ByteArrayOutputStream byteArrayOutputStream, f50 f50Var) {
        int i2 = 0;
        for (int i3 : f50Var.h) {
            Integer valueOf = Integer.valueOf(i3);
            q30.Q1(byteArrayOutputStream, valueOf.intValue() - i2);
            i2 = valueOf.intValue();
        }
    }

    public static boolean T(Context context, String str) {
        Bitmap bitmap;
        try {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService("shortcut");
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(str, 0).applicationInfo;
            PackageManager packageManager = context.getPackageManager();
            if (shortcutManager.isRequestPinShortcutSupported()) {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.setClassName(context.getApplicationContext(), ActivityQuickStart.class.getName());
                intent.putExtra("packageName", str);
                Drawable loadIcon = applicationInfo.loadIcon(packageManager);
                if (loadIcon instanceof BitmapDrawable) {
                    bitmap = ((BitmapDrawable) loadIcon).getBitmap();
                } else if (loadIcon instanceof AdaptiveIconDrawable) {
                    AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) loadIcon;
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{adaptiveIconDrawable.getBackground(), adaptiveIconDrawable.getForeground()});
                    Bitmap createBitmap = Bitmap.createBitmap(layerDrawable.getIntrinsicWidth(), layerDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    layerDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    layerDrawable.draw(canvas);
                    bitmap = createBitmap;
                } else {
                    bitmap = null;
                }
                ShortcutInfo build = new ShortcutInfo.Builder(context, str).setIcon(Icon.createWithBitmap(bitmap)).setShortLabel("*" + ((Object) applicationInfo.loadLabel(packageManager))).setIntent(intent).setActivity(new ComponentName(context, (Class<?>) ActivityQuickStart.class)).build();
                Intent intent2 = new Intent(context, (Class<?>) ReceiverShortcut.class);
                intent2.setAction(context.getString(com.omarea.vtools.R.string.scene_create_shortcut_action));
                intent2.putExtra("packageName", str);
                int i2 = z + 1;
                z = i2;
                PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent2, 335544320);
                if (!shortcutManager.isRequestPinShortcutSupported()) {
                    return false;
                }
                Iterator<ShortcutInfo> it = shortcutManager.getPinnedShortcuts().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        shortcutManager.requestPinShortcut(build, broadcast.getIntentSender());
                        break;
                    }
                    if (it.next().getId().equals(build.getId())) {
                        shortcutManager.updateShortcuts(new kr0(build));
                        break;
                    }
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static c00 T0(c00 c00Var, c00 c00Var2) {
        A(c00Var2, "context");
        return c00Var2 == sd0.c ? c00Var : (c00) c00Var2.k(c00Var, zw.f);
    }

    public static void T1(ByteArrayOutputStream byteArrayOutputStream, f50 f50Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        q30.Q1(byteArrayOutputStream, str.getBytes(charset).length);
        q30.Q1(byteArrayOutputStream, f50Var.e);
        q30.P1(byteArrayOutputStream, f50Var.f, 4);
        q30.P1(byteArrayOutputStream, f50Var.c, 4);
        q30.P1(byteArrayOutputStream, f50Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static String U() {
        int i2;
        RandomAccessFile randomAccessFile = new RandomAccessFile("/odm/etc/default_cloud.json", "r");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) randomAccessFile.length());
        byte[] bArr = new byte[8192];
        while (true) {
            int read = randomAccessFile.read(bArr);
            if (read == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        randomAccessFile.close();
        byte[] bArr2 = {72, 75, 73, 71, 73, 74, 72, 77, 73, 27, 73, 78, 73, 28, 73, 25, 72, 79, 73, 74, 73, 26, 72, 76, 72, 76, 73, 28, 77, 26, 73, 71};
        for (i2 = 0; i2 < 32; i2++) {
            bArr2[i2] = (byte) (bArr2[i2] ^ Byte.MAX_VALUE);
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(new String(bArr2).getBytes("ASCII"), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(2, secretKeySpec);
        return new String(cipher.doFinal(byteArray));
    }

    public static String U0(LinkedHashMap linkedHashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb.append(str);
            sb.append("=");
            sb.append(str2);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        z(sb2, "stringBuilder.toString()");
        return sb2;
    }

    public static void U1(ByteArrayOutputStream byteArrayOutputStream, f50 f50Var) {
        byte[] bArr = new byte[(((f50Var.g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : f50Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i2 = intValue2 & 2;
            int i3 = f50Var.g;
            if (i2 != 0) {
                int I0 = I0(2, intValue, i3);
                int i4 = I0 / 8;
                bArr[i4] = (byte) ((1 << (I0 % 8)) | bArr[i4]);
            }
            if ((intValue2 & 4) != 0) {
                int I02 = I0(4, intValue, i3);
                int i5 = I02 / 8;
                bArr[i5] = (byte) ((1 << (I02 % 8)) | bArr[i5]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final int V(Context context, float f2) {
        A(context, "<this>");
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void V1(ByteArrayOutputStream byteArrayOutputStream, f50 f50Var) {
        int i2 = 0;
        for (Map.Entry entry : f50Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                q30.Q1(byteArrayOutputStream, intValue - i2);
                q30.Q1(byteArrayOutputStream, 0);
                i2 = intValue;
            }
        }
    }

    public static final int W(View view, float f2) {
        A(view, "<this>");
        Context context = view.getContext();
        z(context, "context");
        return V(context, f2);
    }

    public static void W1(String str, String str2) {
        if (!am1.z2(str2, "/")) {
            str2 = wk1.e(n0(), str2);
        }
        mz.Y(str2, str);
    }

    public static Bitmap X(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (!(drawable instanceof AdaptiveIconDrawable)) {
            return null;
        }
        AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
        Bitmap createBitmap = Bitmap.createBitmap(adaptiveIconDrawable.getMinimumWidth(), adaptiveIconDrawable.getMinimumHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    public static byte[] X0(File file) {
        A(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i2 = (int) length;
            byte[] bArr = new byte[i2];
            int i3 = i2;
            int i4 = 0;
            while (i3 > 0) {
                int read = fileInputStream.read(bArr, i4, i3);
                if (read < 0) {
                    break;
                }
                i3 -= read;
                i4 += read;
            }
            if (i3 > 0) {
                bArr = Arrays.copyOf(bArr, i4);
                z(bArr, "copyOf(this, newSize)");
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    ue0 ue0Var = new ue0(8193);
                    ue0Var.write(read2);
                    M(fileInputStream, ue0Var);
                    int size = ue0Var.size() + i2;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] a2 = ue0Var.a();
                    bArr = Arrays.copyOf(bArr, size);
                    z(bArr, "copyOf(this, newSize)");
                    System.arraycopy(a2, 0, bArr, i2, ue0Var.size());
                }
            }
            D(fileInputStream, null);
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                D(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final boolean Y(char c2, char c3, boolean z2) {
        if (c2 == c3) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final byte[] Y0(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        M(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        z(byteArray, "buffer.toByteArray()");
        return byteArray;
    }

    public static Bitmap Z(Bitmap bitmap, int i2, boolean z2) {
        int[] iArr;
        int i3 = i2;
        Bitmap copy = z2 ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i3 < 1) {
            return null;
        }
        int width = copy.getWidth();
        int height = copy.getHeight();
        int i4 = width * height;
        int[] iArr2 = new int[i4];
        copy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i5 = width - 1;
        int i6 = height - 1;
        int i7 = i3 + i3;
        int i8 = i7 + 1;
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[i4];
        int[] iArr6 = new int[Math.max(width, height)];
        int i9 = (i7 + 2) >> 1;
        int i10 = i9 * i9;
        int i11 = i10 * 256;
        int[] iArr7 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr7[i12] = i12 / i10;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i8, 3);
        int i13 = i3 + 1;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < height) {
            Bitmap bitmap2 = copy;
            int i17 = height;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = -i3;
            int i27 = 0;
            while (i26 <= i3) {
                int i28 = i6;
                int[] iArr9 = iArr6;
                int i29 = iArr2[Math.min(i5, Math.max(i26, 0)) + i15];
                int[] iArr10 = iArr8[i26 + i3];
                iArr10[0] = (i29 & 16711680) >> 16;
                iArr10[1] = (i29 & 65280) >> 8;
                iArr10[2] = i29 & 255;
                int abs = i13 - Math.abs(i26);
                int i30 = iArr10[0];
                i27 += i30 * abs;
                int i31 = iArr10[1];
                i18 = (i31 * abs) + i18;
                int i32 = iArr10[2];
                i19 = (abs * i32) + i19;
                if (i26 > 0) {
                    i23 += i30;
                    i24 += i31;
                    i25 += i32;
                } else {
                    i20 += i30;
                    i21 += i31;
                    i22 += i32;
                }
                i26++;
                i6 = i28;
                iArr6 = iArr9;
            }
            int i33 = i6;
            int[] iArr11 = iArr6;
            int i34 = i3;
            int i35 = i27;
            int i36 = 0;
            while (i36 < width) {
                iArr3[i15] = iArr7[i35];
                iArr4[i15] = iArr7[i18];
                iArr5[i15] = iArr7[i19];
                int i37 = i35 - i20;
                int i38 = i18 - i21;
                int i39 = i19 - i22;
                int[] iArr12 = iArr8[((i34 - i3) + i8) % i8];
                int i40 = i20 - iArr12[0];
                int i41 = i21 - iArr12[1];
                int i42 = i22 - iArr12[2];
                if (i14 == 0) {
                    iArr = iArr7;
                    iArr11[i36] = Math.min(i36 + i3 + 1, i5);
                } else {
                    iArr = iArr7;
                }
                int i43 = iArr2[i16 + iArr11[i36]];
                int i44 = (i43 & 16711680) >> 16;
                iArr12[0] = i44;
                int i45 = (i43 & 65280) >> 8;
                iArr12[1] = i45;
                int i46 = i43 & 255;
                iArr12[2] = i46;
                int i47 = i23 + i44;
                int i48 = i24 + i45;
                int i49 = i25 + i46;
                i35 = i37 + i47;
                i18 = i38 + i48;
                i19 = i39 + i49;
                i34 = (i34 + 1) % i8;
                int[] iArr13 = iArr8[i34 % i8];
                int i50 = iArr13[0];
                i20 = i40 + i50;
                int i51 = iArr13[1];
                i21 = i41 + i51;
                int i52 = iArr13[2];
                i22 = i42 + i52;
                i23 = i47 - i50;
                i24 = i48 - i51;
                i25 = i49 - i52;
                i15++;
                i36++;
                iArr7 = iArr;
            }
            i16 += width;
            i14++;
            copy = bitmap2;
            height = i17;
            i6 = i33;
            iArr6 = iArr11;
        }
        Bitmap bitmap3 = copy;
        int i53 = i6;
        int[] iArr14 = iArr6;
        int i54 = height;
        int[] iArr15 = iArr7;
        int i55 = 0;
        while (i55 < width) {
            int i56 = -i3;
            int i57 = i8;
            int[] iArr16 = iArr2;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = 0;
            int i64 = 0;
            int i65 = i56;
            int i66 = i56 * width;
            int i67 = 0;
            int i68 = 0;
            while (i65 <= i3) {
                int i69 = width;
                int max = Math.max(0, i66) + i55;
                int[] iArr17 = iArr8[i65 + i3];
                iArr17[0] = iArr3[max];
                iArr17[1] = iArr4[max];
                iArr17[2] = iArr5[max];
                int abs2 = i13 - Math.abs(i65);
                i67 = (iArr3[max] * abs2) + i67;
                i68 = (iArr4[max] * abs2) + i68;
                i58 = (iArr5[max] * abs2) + i58;
                if (i65 > 0) {
                    i62 += iArr17[0];
                    i63 += iArr17[1];
                    i64 += iArr17[2];
                } else {
                    i59 += iArr17[0];
                    i60 += iArr17[1];
                    i61 += iArr17[2];
                }
                int i70 = i53;
                if (i65 < i70) {
                    i66 += i69;
                }
                i65++;
                i53 = i70;
                width = i69;
            }
            int i71 = width;
            int i72 = i53;
            int i73 = i3;
            int i74 = i55;
            int i75 = i54;
            int i76 = 0;
            while (i76 < i75) {
                iArr16[i74] = (iArr16[i74] & (-16777216)) | (iArr15[i67] << 16) | (iArr15[i68] << 8) | iArr15[i58];
                int i77 = i67 - i59;
                int i78 = i68 - i60;
                int i79 = i58 - i61;
                int[] iArr18 = iArr8[((i73 - i3) + i57) % i57];
                int i80 = i59 - iArr18[0];
                int i81 = i60 - iArr18[1];
                int i82 = i61 - iArr18[2];
                if (i55 == 0) {
                    iArr14[i76] = Math.min(i76 + i13, i72) * i71;
                }
                int i83 = iArr14[i76] + i55;
                int i84 = iArr3[i83];
                iArr18[0] = i84;
                int i85 = iArr4[i83];
                iArr18[1] = i85;
                int i86 = iArr5[i83];
                iArr18[2] = i86;
                int i87 = i62 + i84;
                int i88 = i63 + i85;
                int i89 = i64 + i86;
                i67 = i77 + i87;
                i68 = i78 + i88;
                i58 = i79 + i89;
                i73 = (i73 + 1) % i57;
                int[] iArr19 = iArr8[i73];
                int i90 = iArr19[0];
                i59 = i80 + i90;
                int i91 = iArr19[1];
                i60 = i81 + i91;
                int i92 = iArr19[2];
                i61 = i82 + i92;
                i62 = i87 - i90;
                i63 = i88 - i91;
                i64 = i89 - i92;
                i74 += i71;
                i76++;
                i3 = i2;
            }
            i55++;
            i3 = i2;
            i53 = i72;
            i54 = i75;
            i8 = i57;
            iArr2 = iArr16;
            width = i71;
        }
        int i93 = width;
        bitmap3.setPixels(iArr2, 0, i93, 0, 0, i93, i54);
        return bitmap3;
    }

    public static int[] Z0(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += (int) q30.j1(byteArrayInputStream, 2);
            iArr[i4] = i3;
        }
        return iArr;
    }

    public static final void a(TextView textView, String str, lr0 lr0Var) {
        A(textView, "<this>");
        A(str, "text");
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = textView.getText();
        if (text != null && text.length() != 0) {
            CharSequence text2 = textView.getText();
            z(text2, "this.text");
            if (!(text2 instanceof String ? am1.e2((String) text2, "\n", false) : am1.s2(text2, text2.length() - "\n".length(), "\n", 0, "\n".length(), false))) {
                textView.append("  ");
            }
        }
        int length = str.length();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), 0, length, 33);
        spannableString.setSpan(new ho1(lr0Var), 0, length, 33);
        textView.append(spannableString);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (a.am1.d2(r11, r1) != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0037 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList a0(ArrayList arrayList, HashSet hashSet, String str) {
        boolean z2;
        ArrayList arrayList2;
        Iterator it;
        boolean z3;
        float f2;
        long j2;
        A(arrayList, "groups");
        A(hashSet, "expanded");
        A(str, "keywords");
        ArrayList arrayList3 = new ArrayList(arrayList.size() * 2);
        Locale locale = Locale.ENGLISH;
        String l2 = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        boolean z4 = l2.length() > 0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ja1 ja1Var = (ja1) it2.next();
            if (z4) {
                String str2 = ja1Var.f275a;
                Locale locale2 = Locale.ENGLISH;
                if (!am1.d2(dl1.l(locale2, "ENGLISH", str2, locale2, "this as java.lang.String).toLowerCase(locale)"), l2)) {
                    String lowerCase = ja1Var.e.toLowerCase(locale2);
                    z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (!am1.d2(lowerCase, l2)) {
                        String str3 = ja1Var.f;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String lowerCase2 = str3.toLowerCase(locale2);
                        z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                    }
                }
                z2 = true;
                if (z4 || z2) {
                    arrayList2 = ja1Var.b;
                } else {
                    arrayList2 = new ArrayList(ja1Var.b.size());
                    Iterator it3 = ja1Var.b.iterator();
                    while (it3.hasNext()) {
                        ProcessInfo processInfo = (ProcessInfo) it3.next();
                        z(processInfo, "process");
                        String str4 = processInfo.friendlyName;
                        if (str4 == null) {
                            str4 = "";
                        }
                        Locale locale3 = Locale.ENGLISH;
                        if (!am1.d2(dl1.l(locale3, "ENGLISH", str4, locale3, "this as java.lang.String).toLowerCase(locale)"), l2)) {
                            String str5 = processInfo.name;
                            if (str5 == null) {
                                str5 = "";
                            }
                            String lowerCase3 = str5.toLowerCase(locale3);
                            z(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                            if (!am1.d2(lowerCase3, l2)) {
                                String str6 = processInfo.user;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                String lowerCase4 = str6.toLowerCase(locale3);
                                z(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                                if (!am1.d2(lowerCase4, l2)) {
                                    String str7 = processInfo.command;
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    String lowerCase5 = str7.toLowerCase(locale3);
                                    z(lowerCase5, "this as java.lang.String).toLowerCase(locale)");
                                    if (!am1.d2(lowerCase5, l2)) {
                                        String str8 = processInfo.cmdline;
                                        if (str8 == null) {
                                            str8 = "";
                                        }
                                        String lowerCase6 = str8.toLowerCase(locale3);
                                        z(lowerCase6, "this as java.lang.String).toLowerCase(locale)");
                                        if (!am1.d2(lowerCase6, l2) && !am1.d2(String.valueOf(processInfo.pid), l2)) {
                                        }
                                    }
                                }
                            }
                        }
                        arrayList2.add(processInfo);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    if (!z4 || z2) {
                        it = it2;
                        z3 = z4;
                        f2 = ja1Var.c;
                        j2 = ja1Var.d;
                    } else {
                        Iterator it4 = arrayList2.iterator();
                        f2 = 0.0f;
                        j2 = 0;
                        while (it4.hasNext()) {
                            ProcessInfo processInfo2 = (ProcessInfo) it4.next();
                            f2 = processInfo2.getCpu() + f2;
                            j2 += processInfo2.res;
                            it2 = it2;
                            z4 = z4;
                        }
                        it = it2;
                        z3 = z4;
                    }
                    float f3 = f2;
                    long j3 = j2;
                    boolean contains = hashSet.contains(ja1Var.f275a);
                    String str9 = ja1Var.e;
                    String str10 = ja1Var.f;
                    int size = arrayList2.size();
                    String str11 = ja1Var.f275a;
                    A(str11, "user");
                    A(str9, "displayName");
                    arrayList3.add(new q91(true, str11, str9, str10, null, size, f3, j3, contains));
                    if (contains) {
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            ProcessInfo processInfo3 = (ProcessInfo) it5.next();
                            z(processInfo3, "process");
                            String str12 = processInfo3.user;
                            arrayList3.add(new q91(false, str12 == null ? "" : str12, str12 == null ? "" : str12, null, processInfo3, 1, processInfo3.getCpu(), processInfo3.res, false));
                        }
                    }
                    it2 = it;
                    z4 = z3;
                }
            }
            z2 = false;
            if (z4) {
            }
            arrayList2 = ja1Var.b;
            if (!arrayList2.isEmpty()) {
            }
        }
        return arrayList3;
    }

    public static f50[] a1(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, f50[] f50VarArr) {
        byte[] bArr3 = q30.z;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, q30.A)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int j1 = (int) q30.j1(fileInputStream, 2);
            byte[] h1 = q30.h1(fileInputStream, (int) q30.j1(fileInputStream, 4), (int) q30.j1(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h1);
            try {
                f50[] c1 = c1(byteArrayInputStream, bArr2, j1, f50VarArr);
                byteArrayInputStream.close();
                return c1;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(q30.u, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int j12 = (int) q30.j1(fileInputStream, 1);
        byte[] h12 = q30.h1(fileInputStream, (int) q30.j1(fileInputStream, 4), (int) q30.j1(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(h12);
        try {
            f50[] b1 = b1(byteArrayInputStream2, j12, f50VarArr);
            byteArrayInputStream2.close();
            return b1;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static void b(Throwable th, Throwable th2) {
        A(th, "<this>");
        A(th2, "exception");
        if (th != th2) {
            m81.f369a.a(th, th2);
        }
    }

    public static String b0(String str, String str2, byte[] bArr) {
        byte[] bArr2 = q30.y;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = q30.x;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return dl1.k(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static f50[] b1(ByteArrayInputStream byteArrayInputStream, int i2, f50[] f50VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new f50[0];
        }
        if (i2 != f50VarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int j1 = (int) q30.j1(byteArrayInputStream, 2);
            iArr[i3] = (int) q30.j1(byteArrayInputStream, 2);
            strArr[i3] = new String(q30.f1(byteArrayInputStream, j1), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            f50 f50Var = f50VarArr[i4];
            if (!f50Var.b.equals(strArr[i4])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i5 = iArr[i4];
            f50Var.e = i5;
            f50Var.h = Z0(byteArrayInputStream, i5);
        }
        return f50VarArr;
    }

    public static void c(StringBuilder sb, Object obj, wr0 wr0Var) {
        if (wr0Var != null) {
            sb.append((CharSequence) wr0Var.i(obj));
            return;
        }
        if (obj == null || (obj instanceof CharSequence)) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static a00 c0(a00 a00Var, b00 b00Var) {
        A(b00Var, "key");
        if (g(a00Var.getKey(), b00Var)) {
            return a00Var;
        }
        return null;
    }

    public static f50[] c1(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, f50[] f50VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new f50[0];
        }
        if (i2 != f50VarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i3 = 0; i3 < i2; i3++) {
            q30.j1(byteArrayInputStream, 2);
            String str = new String(q30.f1(byteArrayInputStream, (int) q30.j1(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long j1 = q30.j1(byteArrayInputStream, 4);
            int j12 = (int) q30.j1(byteArrayInputStream, 2);
            f50 f50Var = null;
            if (f50VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i4 = 0;
                while (true) {
                    if (i4 >= f50VarArr.length) {
                        break;
                    }
                    if (f50VarArr[i4].b.equals(substring)) {
                        f50Var = f50VarArr[i4];
                        break;
                    }
                    i4++;
                }
            }
            if (f50Var == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            f50Var.d = j1;
            int[] Z0 = Z0(byteArrayInputStream, j12);
            if (Arrays.equals(bArr, q30.y)) {
                f50Var.e = j12;
                f50Var.h = Z0;
            }
        }
        return f50VarArr;
    }

    public static final void d(TextView textView, String str) {
        A(textView, "<this>");
        A(str, "text");
        textView.post(new ve0(textView, str, 0));
    }

    public static Bitmap d0(Bitmap bitmap, Float f2) {
        Rect rect;
        float width = bitmap.getWidth() / bitmap.getHeight();
        int width2 = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > f2.floatValue()) {
            width2 = (int) (f2.floatValue() * height);
        } else {
            height = (int) (width2 / f2.floatValue());
        }
        Bitmap createBitmap = Bitmap.createBitmap(width2, height, Bitmap.Config.ARGB_8888);
        float floatValue = f2.floatValue();
        if (width > floatValue) {
            float height2 = bitmap.getHeight() * floatValue;
            int round = Math.round((bitmap.getWidth() - height2) / 2.0f);
            rect = new Rect(round, 0, Math.round(height2) + round, bitmap.getHeight());
        } else {
            float width3 = bitmap.getWidth() / floatValue;
            int round2 = Math.round((bitmap.getHeight() - width3) / 2.0f);
            rect = new Rect(0, round2, bitmap.getWidth(), Math.round(width3) + round2);
        }
        new Canvas(createBitmap).drawBitmap(bitmap, rect, new Rect(0, 0, width2, height), (Paint) null);
        return createBitmap;
    }

    public static f50[] d1(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, q30.v)) {
            throw new IllegalStateException("Unsupported version");
        }
        int j1 = (int) q30.j1(fileInputStream, 1);
        byte[] h1 = q30.h1(fileInputStream, (int) q30.j1(fileInputStream, 4), (int) q30.j1(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h1);
        try {
            f50[] g1 = g1(byteArrayInputStream, str, j1);
            byteArrayInputStream.close();
            return g1;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void e(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                ib0.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                ib0.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                ib0.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static boolean e0(String str, boolean z2) {
        fq fqVar = Scene.e;
        return nv1.E().getBoolean(str, z2);
    }

    public static String e1(File file, Charset charset) {
        A(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String f1 = f1(inputStreamReader);
            D(inputStreamReader, null);
            return f1;
        } finally {
        }
    }

    public static boolean f(Float f2, Float f3) {
        if (f2 == null) {
            if (f3 != null) {
                return false;
            }
        } else if (f3 == null || f2.floatValue() != f3.floatValue()) {
            return false;
        }
        return true;
    }

    public static final ListAdapter f0(View view) {
        if (view instanceof AdapterLinearLayout) {
            return ((AdapterLinearLayout) view).getAdapter();
        }
        if (view instanceof AbsListView) {
            return (ListAdapter) ((AbsListView) view).getAdapter();
        }
        return null;
    }

    public static final String f1(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = reader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = reader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        z(stringWriter2, "buffer.toString()");
        return stringWriter2;
    }

    public static boolean g(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static f50[] g1(ByteArrayInputStream byteArrayInputStream, String str, int i2) {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new f50[0];
        }
        f50[] f50VarArr = new f50[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int j1 = (int) q30.j1(byteArrayInputStream, 2);
            int j12 = (int) q30.j1(byteArrayInputStream, 2);
            f50VarArr[i3] = new f50(str, new String(q30.f1(byteArrayInputStream, j1), StandardCharsets.UTF_8), q30.j1(byteArrayInputStream, 4), j12, (int) q30.j1(byteArrayInputStream, 4), (int) q30.j1(byteArrayInputStream, 4), new int[j12], new TreeMap());
        }
        for (int i4 = 0; i4 < i2; i4++) {
            f50 f50Var = f50VarArr[i4];
            int available = byteArrayInputStream.available() - f50Var.f;
            int i5 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = f50Var.i;
                if (available2 <= available) {
                    break;
                }
                i5 += (int) q30.j1(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i5), 1);
                for (int j13 = (int) q30.j1(byteArrayInputStream, 2); j13 > 0; j13--) {
                    q30.j1(byteArrayInputStream, 2);
                    int j14 = (int) q30.j1(byteArrayInputStream, 1);
                    if (j14 != 6 && j14 != 7) {
                        while (j14 > 0) {
                            q30.j1(byteArrayInputStream, 1);
                            for (int j15 = (int) q30.j1(byteArrayInputStream, 1); j15 > 0; j15--) {
                                q30.j1(byteArrayInputStream, 2);
                            }
                            j14--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != available) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            f50Var.h = Z0(byteArrayInputStream, f50Var.e);
            int i6 = f50Var.g;
            BitSet valueOf = BitSet.valueOf(q30.f1(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = valueOf.get(I0(2, i7, i6)) ? 2 : 0;
                if (valueOf.get(I0(4, i7, i6))) {
                    i8 |= 4;
                }
                if (i8 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i7));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i7), Integer.valueOf(i8 | num.intValue()));
                }
            }
        }
        return f50VarArr;
    }

    public static ArrayList h(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new iq(objArr, true));
    }

    public static Bitmap h0(Bitmap bitmap) {
        Float valueOf = Float.valueOf(0.9f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{valueOf.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, valueOf.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, valueOf.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void h1(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
        Drawable mutate = drawable.mutate();
        ib0.h(mutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    public static Collection i(ArrayList arrayList) {
        if (!(arrayList instanceof bx0) || (arrayList instanceof cx0)) {
            return arrayList;
        }
        z1(arrayList, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static final Double[] i0(jw0 jw0Var) {
        hw0 l2 = jw0Var.l("cpu_load");
        if (l2 == null) {
            return new Double[0];
        }
        List list = l2.f227a;
        int size = list.size();
        Double[] dArr = new Double[size];
        for (int i2 = 0; i2 < size; i2++) {
            dArr[i2] = Double.valueOf(0.0d);
        }
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            Object a2 = l2.a(i3);
            Double E1 = E1(a2);
            if (E1 == null) {
                M1(Integer.valueOf(i3), a2, "double");
                throw null;
            }
            dArr[i3] = Double.valueOf(E1.doubleValue());
        }
        return dArr;
    }

    public static void i1(Context context, String str) {
        try {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService("shortcut");
            shortcutManager.removeDynamicShortcuts(new kr0(str, 0));
            shortcutManager.disableShortcuts(new kr0(str, 1));
        } catch (Exception unused) {
        }
    }

    public static final void j(hu1 hu1Var, cg1 cg1Var, fy0 fy0Var) {
        Object obj;
        A(cg1Var, "registry");
        A(fy0Var, "lifecycle");
        HashMap hashMap = hu1Var.f222a;
        if (hashMap == null) {
            obj = null;
        } else {
            synchronized (hashMap) {
                obj = hu1Var.f222a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || savedStateHandleController.e) {
            return;
        }
        savedStateHandleController.b(fy0Var, cg1Var);
        ey0 ey0Var = ((androidx.lifecycle.a) fy0Var).d;
        if (ey0Var == ey0.d || ey0Var.compareTo(ey0.f) >= 0) {
            cg1Var.d();
        } else {
            fy0Var.a(new LegacySavedStateHandleController$tryToAddRecreator$1(fy0Var, cg1Var));
        }
    }

    public static String j0() {
        return C ? "ksud" : D ? "apd" : "magisk";
    }

    public static boolean j1(String str, String str2) {
        A(str, "orginPath");
        A(str2, "newfile");
        if (!new File(str2).exists()) {
            f30 f30Var = f30.f142a;
            String M = f30.M("path-basic-info", str2, 10000L);
            if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                return false;
            }
        }
        String o0 = o0(str);
        String str3 = "mkdir -p \"" + new File(o0).getParent() + "\"\ncp \"" + str2 + "\" \"" + o0 + "\"\nchmod 777 \"" + o0 + "\"";
        A(str3, "shell");
        f30 f30Var2 = f30.f142a;
        f30.m(str3);
        return true;
    }

    public static void k(Object obj) {
        if (obj != null) {
            if (obj instanceof is0) {
                if (obj instanceof js0) {
                    if (((js0) obj).d() == 2) {
                        return;
                    }
                } else if (!(obj instanceof lr0) && !(obj instanceof wr0) && (obj instanceof as0)) {
                    return;
                }
            }
            z1(obj, "kotlin.jvm.functions.Function2");
            throw null;
        }
    }

    public static final Integer[] k0(jw0 jw0Var, String str) {
        hw0 l2 = jw0Var.l(str);
        if (l2 == null) {
            return new Integer[0];
        }
        List list = l2.f227a;
        int size = list.size();
        Integer[] numArr = new Integer[size];
        for (int i2 = 0; i2 < size; i2++) {
            numArr[i2] = 0;
        }
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            numArr[i3] = Integer.valueOf(l2.b(i3));
        }
        return numArr;
    }

    public static final void k1(c00 c00Var, Object obj) {
        if (obj == x) {
            return;
        }
        if (!(obj instanceof dp1)) {
            Object k2 = c00Var.k(null, ap1.f);
            y(k2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            dl1.t(k2);
            throw null;
        }
        dp1 dp1Var = (dp1) obj;
        zo1[] zo1VarArr = dp1Var.b;
        int length = zo1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        zo1 zo1Var = zo1VarArr[length];
        x(null);
        Object obj2 = dp1Var.f113a[length];
        throw null;
    }

    public static int l(int i2, int i3, int[] iArr) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class l0(zw0 zw0Var) {
        A(zw0Var, "<this>");
        Class a2 = ((gw) zw0Var).a();
        if (!a2.isPrimitive()) {
            return a2;
        }
        String name = a2.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return a2;
    }

    public static final void l1(kz kzVar, Object obj, wr0 wr0Var) {
        if (!(kzVar instanceof wa0)) {
            kzVar.j(obj);
            return;
        }
        wa0 wa0Var = (wa0) kzVar;
        Throwable a2 = te1.a(obj);
        Object jxVar = a2 == null ? wr0Var != null ? new jx(obj, wr0Var) : obj : new ix(a2, false);
        kz kzVar2 = wa0Var.g;
        kzVar2.h();
        g00 g00Var = wa0Var.f;
        if (g00Var.j()) {
            wa0Var.h = jxVar;
            wa0Var.e = 1;
            g00Var.h(kzVar2.h(), wa0Var);
            return;
        }
        me0 a3 = bp1.a();
        if (a3.e >= 4294967296L) {
            wa0Var.h = jxVar;
            wa0Var.e = 1;
            kq kqVar = a3.g;
            if (kqVar == null) {
                kqVar = new kq();
                a3.g = kqVar;
            }
            kqVar.addLast(wa0Var);
            return;
        }
        a3.n(true);
        try {
            lw0 lw0Var = (lw0) kzVar2.h().g(mz.f);
            if (lw0Var == null || lw0Var.a()) {
                Object obj2 = wa0Var.i;
                c00 h2 = kzVar2.h();
                Object P1 = P1(h2, obj2);
                sr1 K1 = P1 != x ? q30.K1(kzVar2, h2, P1) : null;
                try {
                    kzVar2.j(obj);
                } finally {
                    if (K1 == null || K1.T()) {
                        k1(h2, P1);
                    }
                }
            } else {
                CancellationException w2 = ((uw0) lw0Var).w();
                wa0Var.a(jxVar, w2);
                wa0Var.j(R(w2));
            }
            while (a3.p()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static int m(long[] jArr, int i2, long j2) {
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static int m0(List list) {
        A(list, "<this>");
        return list.size() - 1;
    }

    public static int m1(float f2) {
        if (Float.isNaN(f2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f2);
    }

    public static final gu1 n(int i2, tm0 tm0Var) {
        A(tm0Var, "<this>");
        return new gu1(new qs1(i2, 1, tm0Var));
    }

    public static String n0() {
        return A.concat("/scene_systemless/");
    }

    public static void n1(String str, RuntimeException runtimeException) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    public static final gu1 o(Activity activity, int i2) {
        A(activity, "<this>");
        return new gu1(new qs1(i2, 0, activity));
    }

    public static String o0(String str) {
        A(str, "systemPath");
        String substring = n0().substring(0, n0().length() - 1);
        z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        if (am1.z2(str, "/vendor") || am1.z2(str, "/product")) {
            str = "/system".concat(str);
        }
        return wk1.e(substring, str);
    }

    public static void o1(String str) {
        v1("random_id2", str);
    }

    public static final gu1 p(View view, int i2) {
        A(view, "<this>");
        return new gu1(new qs1(i2, 2, view));
    }

    public static ArrayList p0(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            for (ShortcutInfo shortcutInfo : ((ShortcutManager) context.getSystemService("shortcut")).getPinnedShortcuts()) {
                CharSequence shortLabel = shortcutInfo.getShortLabel();
                if (shortLabel != null && shortLabel.toString().startsWith("*")) {
                    arrayList.add(shortcutInfo.getId());
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static void p1(String str) {
        v1("activate_v2_type", str);
    }

    public static final void q(View view) {
        A(view, "<this>");
        Iterator it = new yt1(3, new fu1(view, null)).iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            p81 p81Var = (p81) view2.getTag(com.omarea.vtools.R.id.pooling_container_listener_holder_tag);
            if (p81Var == null) {
                p81Var = new p81();
                view2.setTag(com.omarea.vtools.R.id.pooling_container_listener_holder_tag, p81Var);
            }
            ArrayList arrayList = p81Var.f455a;
            int m0 = m0(arrayList);
            if (-1 < m0) {
                dl1.t(arrayList.get(m0));
                throw null;
            }
        }
    }

    public static final int q0(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 >= i3) {
                return i3;
            }
            int i5 = i3 % i4;
            if (i5 < 0) {
                i5 += i4;
            }
            int i6 = i2 % i4;
            if (i6 < 0) {
                i6 += i4;
            }
            int i7 = (i5 - i6) % i4;
            if (i7 < 0) {
                i7 += i4;
            }
            return i3 - i7;
        }
        if (i4 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i2 <= i3) {
            return i3;
        }
        int i8 = -i4;
        int i9 = i2 % i8;
        if (i9 < 0) {
            i9 += i8;
        }
        int i10 = i3 % i8;
        if (i10 < 0) {
            i10 += i8;
        }
        int i11 = (i9 - i10) % i8;
        if (i11 < 0) {
            i11 += i8;
        }
        return i3 + i11;
    }

    public static final void q1(View view, BaseAdapter baseAdapter) {
        if (view instanceof AdapterLinearLayout) {
            ((AdapterLinearLayout) view).setAdapter(baseAdapter);
        } else {
            if (!(view instanceof AbsListView)) {
                throw new IllegalArgumentException("不支持的列表容器: ".concat(view.getClass().getName()));
            }
            ((AbsListView) view).setAdapter((ListAdapter) baseAdapter);
        }
    }

    public static byte[] r0(Context context, int i2) {
        A(context, "context");
        InputStream openRawResource = context.getResources().openRawResource(i2);
        z(openRawResource, "context.resources.openRawResource(id)");
        return Y0(openRawResource);
    }

    public static void r1(View view, float f2) {
        int integer = view.getResources().getInteger(com.omarea.vtools.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j2 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.omarea.vtools.R.attr.state_liftable, -2130969556}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j2));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f2).setDuration(j2));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    public static String s0(Context context, int i2) {
        A(context, "context");
        try {
            byte[] r0 = r0(context, i2);
            Charset defaultCharset = Charset.defaultCharset();
            z(defaultCharset, "defaultCharset()");
            String str = new String(r0, defaultCharset);
            Pattern compile = Pattern.compile("\r\n");
            z(compile, "compile(pattern)");
            String replaceAll = compile.matcher(str).replaceAll("\n");
            z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
            Pattern compile2 = Pattern.compile("\r\t");
            z(compile2, "compile(pattern)");
            String replaceAll2 = compile2.matcher(replaceAll).replaceAll("\t");
            z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
            Pattern compile3 = Pattern.compile("\r");
            z(compile3, "compile(pattern)");
            String replaceAll3 = compile3.matcher(replaceAll2).replaceAll("\n");
            z(replaceAll3, "nativePattern.matcher(in…).replaceAll(replacement)");
            return replaceAll3;
        } catch (Exception unused) {
            return "";
        }
    }

    public static void s1(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = qt1.f501a;
        boolean a2 = xs1.a(checkableImageButton);
        boolean z2 = onLongClickListener != null;
        boolean z3 = a2 || z2;
        checkableImageButton.setFocusable(z3);
        checkableImageButton.setClickable(a2);
        checkableImageButton.setPressable(a2);
        checkableImageButton.setLongClickable(z2);
        ys1.s(checkableImageButton, z3 ? 1 : 2);
    }

    public static final yf1 t0(nu1 nu1Var) {
        A(nu1Var, "<this>");
        ArrayList arrayList = new ArrayList();
        fd1.f150a.getClass();
        Class a2 = new hw(yf1.class).a();
        y(a2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        arrayList.add(new iu1(a2));
        iu1[] iu1VarArr = (iu1[]) arrayList.toArray(new iu1[0]);
        return (yf1) new ql(nu1Var, new gv0((iu1[]) Arrays.copyOf(iu1VarArr, iu1VarArr.length))).f(yf1.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static Set t1(Object... objArr) {
        int length;
        int length2 = objArr.length;
        wd0 wd0Var = wd0.c;
        if (length2 <= 0 || (length = objArr.length) == 0) {
            return wd0Var;
        }
        if (length != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(G0(objArr.length));
            sq.m2(linkedHashSet, objArr);
            return linkedHashSet;
        }
        Set singleton = Collections.singleton(objArr[0]);
        z(singleton, "singleton(element)");
        return singleton;
    }

    public static IBinder u0(String str) {
        return (IBinder) Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, str);
    }

    public static void u1(View view, f21 f21Var) {
        qc0 qc0Var = f21Var.c.b;
        if (qc0Var == null || !qc0Var.f485a) {
            return;
        }
        float f2 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = qt1.f501a;
            f2 += et1.i((View) parent);
        }
        e21 e21Var = f21Var.c;
        if (e21Var.m != f2) {
            e21Var.m = f2;
            f21Var.o();
        }
    }

    public static final String v0(Cursor cursor, String str) {
        String string = cursor.getString(cursor.getColumnIndexOrThrow(str));
        return string == null ? "" : string;
    }

    public static void v1(String str, String str2) {
        if (str2 == null) {
            fq fqVar = Scene.e;
            nv1.E().edit().remove(str).apply();
        } else {
            fq fqVar2 = Scene.e;
            nv1.E().edit().putString(str, str2).apply();
        }
    }

    public static void w(double d2) {
        if (Double.isInfinite(d2) || Double.isNaN(d2)) {
            throw new iw0("Forbidden numeric value: " + d2);
        }
    }

    public static HashSet w0(Object... objArr) {
        HashSet hashSet = new HashSet(G0(objArr.length));
        sq.m2(hashSet, objArr);
        return hashSet;
    }

    public static void w1(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    public static void x(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        n1(xk1.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static boolean x0(Context context) {
        InputStream open;
        A(context, "context");
        String str = sg0.f545a;
        if (am1.z2("ksu.zip", "file:///android_asset/")) {
            AssetManager assets = context.getAssets();
            String substring = "ksu.zip".substring(22);
            z(substring, "this as java.lang.String).substring(startIndex)");
            open = assets.open(substring);
        } else {
            open = context.getAssets().open("ksu.zip");
        }
        z(open, "if (file.startsWith(\"fil…sets.open(file)\n        }");
        String k2 = sg0.k(context, "ksu.zip", Y0(open));
        if (k2 == null || !y0(k2)) {
            return false;
        }
        A = "/data/adb/modules_update";
        boolean z2 = C;
        if (!z2 && !D) {
            return true;
        }
        String i2 = dl1.i("/data/adb/", z2 ? "ksu" : D ? "ap" : "magisk", "/modules_update.img");
        if (!mz.p(i2)) {
            return true;
        }
        W1("", "update");
        String str2 = "mkdir -p /dev/scene/modules_tmp\nmount -t ext4 --loop " + i2 + " /dev/scene/modules_tmp";
        A(str2, "shell");
        f30 f30Var = f30.f142a;
        f30.m(str2);
        A = "/dev/scene/modules_tmp";
        return true;
    }

    public static void x1(String str, String str2) {
        List list;
        A(str, "prop");
        String str3 = n0() + "system.prop";
        A(str3, "path");
        lx0 lx0Var = lx0.f363a;
        String d2 = lx0.d(str3);
        int length = d2.length() - 1;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        while (i3 <= length) {
            boolean z3 = H(d2.charAt(!z2 ? i3 : length), 32) <= 0;
            if (z2) {
                if (!z3) {
                    break;
                } else {
                    length--;
                }
            } else if (z3) {
                i3++;
            } else {
                z2 = true;
            }
        }
        String obj = d2.subSequence(i3, length + 1).toString();
        Pattern compile = Pattern.compile("\n");
        z(compile, "compile(pattern)");
        A(obj, "input");
        am1.u2(0);
        Matcher matcher = compile.matcher(obj);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i4 = 0;
            do {
                arrayList.add(obj.subSequence(i4, matcher.start()).toString());
                i4 = matcher.end();
            } while (matcher.find());
            arrayList.add(obj.subSequence(i4, obj.length()).toString());
            list = arrayList;
        } else {
            list = D0(obj.toString());
        }
        String[] strArr = (String[]) list.toArray(new String[0]);
        ArrayList arrayList2 = new ArrayList();
        String concat = str.concat("=");
        if (str2 != null) {
            int length2 = strArr.length;
            boolean z4 = false;
            while (i2 < length2) {
                String str4 = strArr[i2];
                if (am1.z2(str4, concat)) {
                    arrayList2.add(concat.concat(str2));
                    z4 = true;
                } else {
                    arrayList2.add(str4);
                }
                i2++;
            }
            if (!z4) {
                arrayList2.add(str + "=" + str2);
            }
        } else {
            int length3 = strArr.length;
            boolean z5 = false;
            while (i2 < length3) {
                String str5 = strArr[i2];
                if (am1.z2(str5, concat)) {
                    arrayList2.add(str + "=" + str2);
                    z5 = true;
                } else {
                    arrayList2.add(str5);
                }
                i2++;
            }
            if (!z5) {
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\n");
        }
        String e2 = wk1.e(n0(), "system.prop");
        String sb2 = sb.toString();
        z(sb2, "stringBuilder.toString()");
        mz.Y(e2, sb2);
    }

    public static void y(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        n1(xk1.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static boolean y0(String str) {
        String str2;
        A(str, "path");
        String j0 = j0();
        int hashCode = j0.hashCode();
        if (hashCode != -1081635250) {
            if (hashCode != 96789) {
                if (hashCode != 3301879 || !j0.equals("ksud")) {
                    return false;
                }
            } else if (!j0.equals("apd")) {
                return false;
            }
            str2 = "module install";
        } else {
            if (!j0.equals("magisk")) {
                return false;
            }
            str2 = "--install-module";
        }
        A(j0() + " " + str2 + " '" + str + "' || echo error", "shell");
        f30 f30Var = f30.f142a;
        return !g(f30.m(r3), "error");
    }

    public static final void y1(p5 p5Var, View view, int i2, wr0 wr0Var) {
        A(view, "view");
        t81 t81Var = new t81(p5Var, view, 0);
        t81Var.d = new kf1(0, wr0Var);
        t81Var.a(i2);
        t81Var.b();
        C(t81Var);
    }

    public static void z(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        n1(xk1.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static byte[] z0(int i2) {
        return new byte[]{(byte) ((i2 >> 24) & 255), (byte) ((i2 >> 16) & 255), (byte) ((i2 >> 8) & 255), (byte) (i2 & 255)};
    }

    public static void z1(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(wk1.f(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        n1(xk1.class.getName(), classCastException);
        throw classCastException;
    }

    public abstract void N0(Throwable th);

    public abstract void O0(int i2);

    public abstract void P0(Typeface typeface);

    public abstract void Q0(Typeface typeface, boolean z2);

    public abstract void R0(hm1 hm1Var);

    public abstract void V0(r rVar, r rVar2);

    public abstract void W0(r rVar, Thread thread);

    public abstract void g0(float f2, float f3, hk1 hk1Var);

    public void r(int i2) {
        new Handler(Looper.getMainLooper()).post(new le1(i2, 0, this));
    }

    public void s(Typeface typeface) {
        new Handler(Looper.getMainLooper()).post(new vp(this, 1, typeface));
    }

    public abstract boolean t(s sVar, o oVar);

    public abstract boolean u(s sVar, Object obj, Object obj2);

    public abstract boolean v(s sVar, r rVar, r rVar2);
}
