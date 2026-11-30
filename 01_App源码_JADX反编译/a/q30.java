package a;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.ActionBar;
import android.app.Activity;
import android.app.AppOpsManager;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.os.Trace;
import android.os.UserManager;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckBox;
import android.widget.EdgeEffect;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import com.omarea.krscript.model.NodeInfoBase;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
public abstract class q30 {
    public static long E = 0;
    public static Method F = null;
    public static boolean G = false;
    public static Method H = null;
    public static boolean I = false;
    public static Field J = null;
    public static String K = null;
    public static String L = null;
    public static String M = null;
    public static sn N = null;
    public static boolean O = false;
    public static String P = "";
    public static String Q = "";
    public static String R = "";
    public static String S = "";
    public static String T = "";
    public static String U = "";
    public static hj1 s;
    public static final int[] c = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] d = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] e = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] f = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] g = {R.attr.drawable};
    public static final int[] h = {R.attr.name, R.attr.animation};
    public static final float[][] i = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] j = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] k = {95.047f, 100.0f, 108.883f};
    public static final float[][] l = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final Object[] m = new Object[0];
    public static final vz n = new vz(1);
    public static final String[] o = {"standard", "accelerate", "decelerate", "linear"};
    public static final bl0 p = new bl0(0);
    public static final up1 q = new up1("CONDITION_FALSE");
    public static final hj1 r = new hj1(null, null, null);
    public static final fc0 t = new fc0(23, (Object) null);
    public static final byte[] u = {48, 49, 53, 0};
    public static final byte[] v = {48, 49, 48, 0};
    public static final byte[] w = {48, 48, 57, 0};
    public static final byte[] x = {48, 48, 53, 0};
    public static final byte[] y = {48, 48, 49, 0};
    public static final byte[] z = {48, 48, 49, 0};
    public static final byte[] A = {48, 48, 50, 0};
    public static final int[] B = {com.omarea.vtools.R.attr.colorPrimary};
    public static final int[] C = {com.omarea.vtools.R.attr.colorPrimaryVariant};
    public static final vz D = new vz(5);

    public static float[] A(float[] fArr, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    public static final boolean A0(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public static final Object A1(op1 op1Var, as0 as0Var) {
        Object ixVar;
        Object I2;
        op1Var.G(false, true, new eb0(0, T(op1Var.f.h()).b(op1Var.g, op1Var, op1Var.e)));
        try {
            xk1.k(as0Var);
            ixVar = as0Var.g(op1Var, op1Var);
        } catch (Throwable th) {
            ixVar = new ix(th, false);
        }
        m00 m00Var = m00.c;
        if (ixVar == m00Var || (I2 = op1Var.I(ixVar)) == xk1.j) {
            return m00Var;
        }
        if (I2 instanceof ix) {
            Throwable th2 = ((ix) I2).f263a;
            if (!(th2 instanceof np1)) {
                throw th2;
            }
            if (((np1) th2).c != op1Var) {
                throw th2;
            }
            if (ixVar instanceof ix) {
                throw ((ix) ixVar).f263a;
            }
        } else {
            ixVar = xk1.O1(I2);
        }
        return ixVar;
    }

    public static boolean B(File file, Resources resources, int i2) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i2);
            try {
                boolean C2 = C(file, inputStream);
                v(inputStream);
                return C2;
            } catch (Throwable th) {
                th = th;
                v(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    public static boolean B0(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            return (i3 > i4 || rect.left >= i4) && rect.left > rect2.left;
        }
        if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            return (i5 > i6 || rect.top >= i6) && rect.top > rect2.top;
        }
        if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            return (i7 < i8 || rect.right <= i8) && rect.right < rect2.right;
        }
        if (i2 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        return (i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom;
    }

    public static void B1(XmlResourceParser xmlResourceParser) {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static boolean C(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    v(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            v(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            v(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    public static boolean C0(int i2) {
        boolean z2;
        if (i2 != 0) {
            ThreadLocal threadLocal = yw.f754a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i2);
            int green = Color.green(i2);
            int blue = Color.blue(i2);
            if (dArr.length != 3) {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
            double d2 = red / 255.0d;
            double pow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
            double d3 = green / 255.0d;
            double pow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
            double d4 = blue / 255.0d;
            double pow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
            z2 = false;
            dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
            double d5 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
            dArr[1] = d5;
            dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
            if (d5 / 100.0d > 0.5d) {
                return true;
            }
        } else {
            z2 = false;
        }
        return z2;
    }

    public static void C1(as0 as0Var, f fVar, f fVar2) {
        try {
            xk1.l1(xk1.A0(xk1.P(fVar, fVar2, as0Var)), ur1.f627a, null);
        } catch (Throwable th) {
            fVar2.j(xk1.R(th));
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fl0 D(Context context) {
        ProviderInfo providerInfo;
        rm rmVar;
        ApplicationInfo applicationInfo;
        fc0 v30Var = Build.VERSION.SDK_INT >= 28 ? new v30() : new u30();
        PackageManager packageManager = context.getPackageManager();
        o(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] l2 = v30Var.l(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : l2) {
                    arrayList.add(signature.toByteArray());
                }
                rmVar = new rm(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
            }
            if (rmVar != null) {
                return null;
            }
            return new fl0(new el0(context, rmVar));
        }
        rmVar = null;
        if (rmVar != null) {
        }
    }

    public static boolean D0() {
        boolean isEnabled;
        try {
            if (F == null) {
                isEnabled = Trace.isEnabled();
                return isEnabled;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (F == null) {
                E = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                F = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) F.invoke(null, Long.valueOf(E))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final Object D1(li1 li1Var, li1 li1Var2, as0 as0Var) {
        Object ixVar;
        Object I2;
        try {
            xk1.k(as0Var);
            ixVar = as0Var.g(li1Var2, li1Var);
        } catch (Throwable th) {
            ixVar = new ix(th, false);
        }
        m00 m00Var = m00.c;
        if (ixVar == m00Var || (I2 = li1Var.I(ixVar)) == xk1.j) {
            return m00Var;
        }
        if (I2 instanceof ix) {
            throw ((ix) I2).f263a;
        }
        return xk1.O1(I2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b A[Catch: NumberFormatException -> 0x00af, LOOP:3: B:29:0x006d->B:39:0x009b, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00af, blocks: (B:26:0x0059, B:29:0x006d, B:31:0x0073, B:35:0x007f, B:39:0x009b, B:43:0x00a1, B:48:0x00b6, B:60:0x00b9), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1 A[Catch: NumberFormatException -> 0x00af, TryCatch #0 {NumberFormatException -> 0x00af, blocks: (B:26:0x0059, B:29:0x006d, B:31:0x0073, B:35:0x007f, B:39:0x009b, B:43:0x00a1, B:48:0x00b6, B:60:0x00b9), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6 A[Catch: NumberFormatException -> 0x00af, TryCatch #0 {NumberFormatException -> 0x00af, blocks: (B:26:0x0059, B:29:0x006d, B:31:0x0073, B:35:0x007f, B:39:0x009b, B:43:0x00a1, B:48:0x00b6, B:60:0x00b9), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s71[] E(String str) {
        String trim;
        int i2;
        float[] fArr;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char charAt = str.charAt(i5);
                if ((charAt - 'Z') * (charAt - 'A') > 0) {
                    if ((charAt - 'z') * (charAt - 'a') > 0) {
                        continue;
                        i5++;
                    }
                }
                if (charAt != 'e' && charAt != 'E') {
                    trim = str.substring(i4, i5).trim();
                    if (trim.length() > 0) {
                        if (trim.charAt(i3) == 'z' || trim.charAt(i3) == 'Z') {
                            i2 = i3;
                            fArr = new float[i2];
                        } else {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i6 = i3;
                                int i7 = 1;
                                while (i7 < length) {
                                    int i8 = i3;
                                    int i9 = i8;
                                    int i10 = i9;
                                    int i11 = i10;
                                    for (int i12 = i7; i12 < trim.length(); i12++) {
                                        char charAt2 = trim.charAt(i12);
                                        if (charAt2 != ' ') {
                                            if (charAt2 != 'E' && charAt2 != 'e') {
                                                switch (charAt2) {
                                                    case ',':
                                                        break;
                                                    case '-':
                                                        if (i12 != i7 && i8 == 0) {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                            break;
                                                        }
                                                        i8 = 0;
                                                        break;
                                                    case '.':
                                                        if (i9 == 0) {
                                                            i8 = 0;
                                                            i9 = 1;
                                                            break;
                                                        }
                                                        i8 = 0;
                                                        i10 = 1;
                                                        i11 = 1;
                                                        break;
                                                    default:
                                                        i8 = 0;
                                                        break;
                                                }
                                            } else {
                                                i8 = 1;
                                            }
                                            if (i10 == 0) {
                                                if (i7 < i12) {
                                                    fArr2[i6] = Float.parseFloat(trim.substring(i7, i12));
                                                    i6++;
                                                }
                                                i7 = i11 == 0 ? i12 : i12 + 1;
                                                i3 = 0;
                                            }
                                        }
                                        i8 = 0;
                                        i10 = 1;
                                        if (i10 == 0) {
                                        }
                                    }
                                    if (i7 < i12) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    i3 = 0;
                                }
                                fArr = A(fArr2, i6);
                                i2 = 0;
                            } catch (NumberFormatException e2) {
                                throw new RuntimeException(dl1.i("error in parsing \"", trim, "\""), e2);
                            }
                        }
                        char charAt3 = trim.charAt(i2);
                        s71 s71Var = new s71();
                        s71Var.f540a = charAt3;
                        s71Var.b = fArr;
                        arrayList.add(s71Var);
                    }
                    i4 = i5;
                    i3 = 0;
                    i5++;
                }
                i5++;
            }
            trim = str.substring(i4, i5).trim();
            if (trim.length() > 0) {
            }
            i4 = i5;
            i3 = 0;
            i5++;
        }
        if (i5 - i4 == 1 && i4 < str.length()) {
            char charAt4 = str.charAt(i4);
            s71 s71Var2 = new s71();
            s71Var2.f540a = charAt4;
            s71Var2.b = new float[0];
            arrayList.add(s71Var2);
        }
        return (s71[]) arrayList.toArray(new s71[arrayList.size()]);
    }

    public static boolean E0(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean E1(Context context) {
        xk1.A(context, "context");
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("ProcessNameCache", 0);
        xk1.z(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        Map<String, ?> all = sharedPreferences.getAll();
        ArrayList d2 = new sp(context, false).d(null, false);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        HashSet hashSet = new HashSet(d2.size());
        Iterator it = d2.iterator();
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            hashSet.add(appInfo.getPackageName());
            if (!xk1.g(all.get(appInfo.getPackageName()), appInfo.getAppName())) {
                edit.putString(appInfo.getPackageName(), appInfo.getAppName());
                z2 = true;
            }
        }
        for (String str : all.keySet()) {
            xk1.z(str, "key");
            if (!am1.c2(str, ':') && am1.c2(str, '.') && !hashSet.contains(str)) {
                edit.remove(str);
                z2 = true;
            }
        }
        if (z2) {
            edit.apply();
        }
        return z2;
    }

    public static Path F(String str) {
        Path path = new Path();
        s71[] E2 = E(str);
        if (E2 == null) {
            return null;
        }
        try {
            s71.b(E2, path);
            return path;
        } catch (RuntimeException e2) {
            throw new RuntimeException(dl1.h("Error in parsing ", str), e2);
        }
    }

    public static boolean F0(Context context) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        xk1.A(context, "context");
        try {
            packageInfo = context.getPackageManager().getPackageInfo("com.omarea.editor", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || !applicationInfo.enabled || packageInfo.versionCode < 1) {
            return false;
        }
        String D2 = nv1.D(context, context.getApplicationInfo().packageName);
        return D2 != null && D2.length() > 0 && xk1.g(D2, nv1.D(context, "com.omarea.editor"));
    }

    public static final long F1(String str, long j2, long j3, long j4) {
        String str2;
        int i2 = zm1.f773a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j2;
        }
        Long a2 = yl1.a2(str2);
        if (a2 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = a2.longValue();
        if (j3 <= longValue && longValue <= j4) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + longValue + '\'').toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String G(Context context, String str) {
        String sb;
        if (!str.isEmpty()) {
            try {
                byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
                StringBuilder sb2 = new StringBuilder();
                for (byte b : digest) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() == 1) {
                        hexString = "0" + hexString;
                    }
                    sb2.append(hexString);
                }
                sb = sb2.toString();
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
            }
            String i2 = dl1.i("kr-script/cache/", sb, ".sh");
            return !dl1.w(i2) ? i2 : sg0.i(context, i2, "#!/system/bin/sh\n\n".concat(str).replaceAll("\r\n", "\n").replaceAll("\r\t", "\t").replaceAll("\r", "\n").getBytes()) ? sg0.d(context, i2) : "";
        }
        sb = "";
        String i22 = dl1.i("kr-script/cache/", sb, ".sh");
        if (!dl1.w(i22)) {
        }
    }

    public static boolean G0(View view) {
        WeakHashMap weakHashMap = qt1.f501a;
        return zs1.d(view) == 1;
    }

    public static int G1(String str, int i2, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return (int) F1(str, i2, i3, i4);
    }

    public static s71[] H(s71[] s71VarArr) {
        if (s71VarArr == null) {
            return null;
        }
        s71[] s71VarArr2 = new s71[s71VarArr.length];
        for (int i2 = 0; i2 < s71VarArr.length; i2++) {
            s71 s71Var = s71VarArr[i2];
            s71 s71Var2 = new s71();
            s71Var2.f540a = s71Var.f540a;
            float[] fArr = s71Var.b;
            s71Var2.b = A(fArr, fArr.length);
            s71VarArr2[i2] = s71Var2;
        }
        return s71VarArr2;
    }

    public static boolean H0(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static final Object[] H1(Collection collection) {
        xk1.A(collection, "collection");
        int size = collection.size();
        Object[] objArr = m;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArr2 = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArr2[i2] = it.next();
            if (i3 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i4);
                xk1.z(objArr2, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                Object[] copyOf = Arrays.copyOf(objArr2, i3);
                xk1.z(copyOf, "copyOf(result, size)");
                return copyOf;
            }
            i2 = i3;
        }
    }

    public static final Object I(long j2, kz kzVar) {
        ur1 ur1Var = ur1.f627a;
        if (j2 <= 0) {
            return ur1Var;
        }
        gu guVar = new gu(xk1.A0(kzVar));
        guVar.p();
        if (j2 < Long.MAX_VALUE) {
            T(guVar.g).f(j2, guVar);
        }
        Object o2 = guVar.o();
        return o2 == m00.c ? o2 : ur1Var;
    }

    public static boolean I0(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static final Object[] I1(Collection collection, Object[] objArr) {
        Object[] objArr2;
        xk1.A(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArr2 = objArr;
        } else {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            xk1.y(newInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr2 = (Object[]) newInstance;
        }
        while (true) {
            int i3 = i2 + 1;
            objArr2[i2] = it.next();
            if (i3 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i4);
                xk1.z(objArr2, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                if (objArr2 == objArr) {
                    objArr[i3] = null;
                    return objArr;
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i3);
                xk1.z(copyOf, "copyOf(result, size)");
                return copyOf;
            }
            i2 = i3;
        }
    }

    public static boolean J(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z2 = true;
        for (File file2 : listFiles) {
            z2 = J(file2) && z2;
        }
        return z2;
    }

    public static boolean J0(Activity activity, String str, boolean z2) {
        xk1.A(activity, "activity");
        xk1.A(str, "file");
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.omarea.editor", "com.omarea.editor.EditorActivity"));
            intent.putExtra("file", str);
            intent.putExtra("readonly", z2);
            intent.addFlags(268435456);
            activity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    public static final String J1(kz kzVar) {
        Object R2;
        if (kzVar instanceof wa0) {
            return kzVar.toString();
        }
        try {
            R2 = kzVar + '@' + a0(kzVar);
        } catch (Throwable th) {
            R2 = xk1.R(th);
        }
        if (te1.a(R2) != null) {
            R2 = kzVar.getClass().getName() + '@' + a0(kzVar);
        }
        return (String) R2;
    }

    public static boolean K(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = qt1.f501a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = pt1.d;
        pt1 pt1Var = (pt1) view.getTag(com.omarea.vtools.R.id.tag_unhandled_key_event_manager);
        if (pt1Var == null) {
            pt1Var = new pt1();
            pt1Var.f472a = null;
            pt1Var.b = null;
            pt1Var.c = null;
            view.setTag(com.omarea.vtools.R.id.tag_unhandled_key_event_manager, pt1Var);
        }
        WeakReference weakReference2 = pt1Var.c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        pt1Var.c = new WeakReference(keyEvent);
        if (pt1Var.b == null) {
            pt1Var.b = new SparseArray();
        }
        SparseArray sparseArray = pt1Var.b;
        if (keyEvent.getAction() != 1 || (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !bt1.b(view2) || (arrayList = (ArrayList) view2.getTag(com.omarea.vtools.R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        dl1.t(arrayList.get(size));
        throw null;
    }

    public static sl1 K0(l00 l00Var, g00 g00Var, as0 as0Var, int i2) {
        c00 c00Var = g00Var;
        if ((i2 & 1) != 0) {
            c00Var = sd0.c;
        }
        int i3 = (i2 & 2) != 0 ? 1 : 0;
        c00 O2 = O(l00Var.b(), c00Var, true);
        j40 j40Var = za0.f763a;
        if (O2 != j40Var && O2.g(mz.c) == null) {
            O2 = O2.c(j40Var);
        }
        sl1 zx0Var = i3 == 2 ? new zx0(O2, as0Var) : new sl1(O2, true);
        zx0Var.S(i3, zx0Var, as0Var);
        return zx0Var;
    }

    public static final sr1 K1(kz kzVar, c00 c00Var, Object obj) {
        sr1 sr1Var = null;
        if (!(kzVar instanceof n00)) {
            return null;
        }
        if (c00Var.g(tr1.c) != null) {
            n00 n00Var = (n00) kzVar;
            while (true) {
                if ((n00Var instanceof xa0) || (n00Var = n00Var.f()) == null) {
                    break;
                }
                if (n00Var instanceof sr1) {
                    sr1Var = (sr1) n00Var;
                    break;
                }
            }
            if (sr1Var != null) {
                sr1Var.U(c00Var, obj);
            }
        }
        return sr1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean L(mx0 mx0Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        Window window;
        if (mx0Var == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return mx0Var.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            Activity activity = (Activity) callback;
            activity.onUserInteraction();
            Window window2 = activity.getWindow();
            if (window2.hasFeature(8)) {
                ActionBar actionBar = activity.getActionBar();
                if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                    if (!G) {
                        try {
                            H = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                        } catch (NoSuchMethodException unused) {
                        }
                        G = true;
                    }
                    Method method = H;
                    if (method != null) {
                        try {
                            Object invoke = method.invoke(actionBar, keyEvent);
                            if (invoke != null) {
                                if (((Boolean) invoke).booleanValue()) {
                                    return true;
                                }
                            }
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                }
            }
            if (window2.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window2.getDecorView();
            if (qt1.c(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
        }
        if (!(callback instanceof Dialog)) {
            return (view != null && qt1.c(view, keyEvent)) || mx0Var.superDispatchKeyEvent(keyEvent);
        }
        Dialog dialog = (Dialog) callback;
        if (!I) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                J = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            I = true;
        }
        Field field = J;
        if (field != null) {
            try {
                onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
            } catch (IllegalAccessException unused4) {
            }
            if (onKeyListener == null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            window = dialog.getWindow();
            if (!window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView2 = window.getDecorView();
            if (qt1.c(decorView2, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
        }
        onKeyListener = null;
        if (onKeyListener == null) {
        }
        window = dialog.getWindow();
        if (!window.superDispatchKeyEvent(keyEvent)) {
        }
    }

    public static int L0(float f2, int i2, int i3) {
        return yw.b(yw.d(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    public static final Object L1(g00 g00Var, as0 as0Var, kz kzVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        c00 h2 = kzVar.h();
        Boolean bool = Boolean.FALSE;
        g00Var.getClass();
        c00 c2 = !Boolean.valueOf(bool.booleanValue()).booleanValue() ? h2.c(g00Var) : O(h2, g00Var, false);
        lw0 lw0Var = (lw0) c2.g(mz.f);
        if (lw0Var != null && !lw0Var.a()) {
            throw ((uw0) lw0Var).w();
        }
        if (c2 == h2) {
            li1 li1Var = new li1(kzVar, c2);
            return D1(li1Var, li1Var, as0Var);
        }
        mz mzVar = mz.c;
        if (xk1.g(c2.g(mzVar), h2.g(mzVar))) {
            sr1 sr1Var = new sr1(kzVar, c2);
            c00 c00Var = sr1Var.e;
            Object P1 = xk1.P1(c00Var, null);
            try {
                return D1(sr1Var, sr1Var, as0Var);
            } finally {
                xk1.k1(c00Var, P1);
            }
        }
        xa0 xa0Var = new xa0(kzVar, c2);
        C1(as0Var, xa0Var, xa0Var);
        do {
            atomicIntegerFieldUpdater = xa0.g;
            int i2 = atomicIntegerFieldUpdater.get(xa0Var);
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                Object O1 = xk1.O1(xa0Var.C());
                if (O1 instanceof ix) {
                    throw ((ix) O1).f263a;
                }
                return O1;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(xa0Var, 0, 1));
        return m00.c;
    }

    public static float M(Context context, int i2) {
        return TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static float M0(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object M1(long j2, as0 as0Var, kz kzVar) {
        pp1 pp1Var;
        int i2;
        ed1 ed1Var;
        if (kzVar instanceof pp1) {
            pp1Var = (pp1) kzVar;
            int i3 = pp1Var.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pp1Var.h = i3 - Integer.MIN_VALUE;
                Object obj = pp1Var.g;
                m00 m00Var = m00.c;
                i2 = pp1Var.h;
                if (i2 != 0) {
                    xk1.B1(obj);
                    if (j2 <= 0) {
                        return null;
                    }
                    ed1 ed1Var2 = new ed1();
                    try {
                        pp1Var.getClass();
                        pp1Var.f = ed1Var2;
                        pp1Var.h = 1;
                        op1 op1Var = new op1(j2, pp1Var);
                        ed1Var2.c = op1Var;
                        obj = A1(op1Var, as0Var);
                        if (obj == m00Var) {
                            return m00Var;
                        }
                    } catch (np1 e2) {
                        e = e2;
                        ed1Var = ed1Var2;
                        if (e.c != ed1Var.c) {
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ed1Var = pp1Var.f;
                    try {
                        xk1.B1(obj);
                    } catch (np1 e3) {
                        e = e3;
                        if (e.c != ed1Var.c) {
                            return null;
                        }
                        throw e;
                    }
                }
                return obj;
            }
        }
        pp1Var = new pp1(kzVar);
        Object obj2 = pp1Var.g;
        m00 m00Var2 = m00.c;
        i2 = pp1Var.h;
        if (i2 != 0) {
        }
        return obj2;
    }

    public static String N(Context context, String str, NodeInfoBase nodeInfoBase) {
        String G2;
        if (!O) {
            v0(context);
        }
        if (str == null || str.isEmpty()) {
            return "";
        }
        String trim = str.trim();
        if (trim.startsWith("file:///android_asset/")) {
            if (trim.startsWith("file:///android_asset/")) {
                trim = trim.substring(22);
            }
            G2 = sg0.j(context, trim, trim);
        } else {
            G2 = G(context, str);
        }
        if (!O) {
            v0(context);
        }
        StringBuilder sb = new StringBuilder("\n");
        if (nodeInfoBase == null || nodeInfoBase.getCurrentPageConfigPath().isEmpty()) {
            sb.append("export PAGE_CONFIG_DIR=''\nexport PAGE_CONFIG_FILE=''\nexport PAGE_WORK_DIR=''\nexport PAGE_WORK_DIR=''\n");
        } else {
            String pageConfigDir = nodeInfoBase.getPageConfigDir();
            String currentPageConfigPath = nodeInfoBase.getCurrentPageConfigPath();
            sb.append("export PAGE_CONFIG_DIR='");
            sb.append(pageConfigDir);
            sb.append("'\nexport PAGE_CONFIG_FILE='");
            sb.append(currentPageConfigPath);
            sb.append("'\n");
            if (currentPageConfigPath.startsWith("file:///android_asset/")) {
                sb.append("export PAGE_WORK_DIR='");
                sb.append(new ye0(context).d(pageConfigDir));
                sb.append("'\nexport PAGE_WORK_FILE='");
                sb.append(new ye0(context).d(currentPageConfigPath));
                sb.append("'\n");
            } else {
                sb.append("export PAGE_WORK_DIR='");
                sb.append(pageConfigDir);
                sb.append("'\nexport PAGE_WORK_FILE='");
                sb.append(currentPageConfigPath);
                sb.append("'\n");
            }
        }
        sb.append("\n\n");
        sb.append(P + " \"" + G2 + "\"");
        String sb2 = sb.toString();
        xk1.A(sb2, "shell");
        f30 f30Var = f30.f142a;
        return f30.m(sb2);
    }

    public static int N0(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    public static ActionMode.Callback N1(ActionMode.Callback callback, TextView textView) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof po1) || callback == null) ? callback : new po1(callback, textView);
    }

    public static final c00 O(c00 c00Var, c00 c00Var2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        d00 d00Var = d00.f;
        boolean booleanValue = ((Boolean) c00Var.k(bool, d00Var)).booleanValue();
        boolean booleanValue2 = ((Boolean) c00Var2.k(bool, d00Var)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return c00Var.c(c00Var2);
        }
        ed1 ed1Var = new ed1();
        ed1Var.c = c00Var2;
        sd0 sd0Var = sd0.c;
        c00 c00Var3 = (c00) c00Var.k(sd0Var, new zl1(ed1Var, z2, 2));
        if (booleanValue2) {
            ed1Var.c = ((c00) ed1Var.c).k(sd0Var, d00.e);
        }
        return c00Var3.c((c00) ed1Var.c);
    }

    public static int O0(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b2, code lost:
    
        if (r5 == null) goto L121;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0287 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0212  */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v22, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void O1(Context context, gq gqVar, ka1 ka1Var, boolean z2) {
        ?? r6;
        IOException iOException;
        int i2;
        f50[] f50VarArr;
        f50[] f50VarArr2;
        c50 c50Var;
        f50[] f50VarArr3;
        byte[] bArr;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ?? byteArrayOutputStream;
        FileInputStream a2;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z2) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            boolean z7 = readLong == packageInfo.lastUpdateTime;
                            if (z7) {
                                ka1Var.k(2, null);
                            }
                            if (z7) {
                                Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                                sa1.c(context, false);
                                return;
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i3 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            c50 c50Var2 = new c50(assets, gqVar, ka1Var, name, file2);
            byte[] bArr2 = c50Var2.c;
            if (bArr2 == null) {
                c50Var2.b(3, Integer.valueOf(i3));
            } else if (file2.canWrite()) {
                c50Var2.f = true;
                byte[] bArr3 = xk1.s;
                try {
                    try {
                        r6 = c50Var2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e2) {
                        ka1Var.k(6, e2);
                        r6 = 0;
                        if (r6 != 0) {
                        }
                        f50VarArr2 = c50Var2.g;
                        if (f50VarArr2 != null) {
                        }
                        c50Var = c50Var2;
                        ka1 ka1Var2 = c50Var.b;
                        f50VarArr3 = c50Var.g;
                        boolean z8 = r6;
                        if (f50VarArr3 != null) {
                        }
                        bArr = c50Var.h;
                        if (bArr != null) {
                        }
                        if (z4) {
                        }
                        if (z4) {
                        }
                        z6 = false;
                        sa1.c(context, z6);
                    } catch (IOException e3) {
                        ka1Var.k(7, e3);
                        r6 = 0;
                        if (r6 != 0) {
                        }
                        f50VarArr2 = c50Var2.g;
                        if (f50VarArr2 != null) {
                        }
                        c50Var = c50Var2;
                        ka1 ka1Var22 = c50Var.b;
                        f50VarArr3 = c50Var.g;
                        boolean z82 = r6;
                        if (f50VarArr3 != null) {
                        }
                        bArr = c50Var.h;
                        if (bArr != null) {
                        }
                        if (z4) {
                        }
                        if (z4) {
                        }
                        z6 = false;
                        sa1.c(context, z6);
                    }
                    if (r6 != 0) {
                        try {
                        } catch (IOException e4) {
                            i2 = 7;
                            ka1Var.k(7, e4);
                            try {
                                r6.close();
                            } catch (IOException e5) {
                                iOException = e5;
                                ka1Var.k(i2, iOException);
                                f50VarArr = null;
                                r6 = r6;
                                c50Var2.g = f50VarArr;
                                f50VarArr2 = c50Var2.g;
                                if (f50VarArr2 != null) {
                                }
                                c50Var = c50Var2;
                                ka1 ka1Var222 = c50Var.b;
                                f50VarArr3 = c50Var.g;
                                boolean z822 = r6;
                                if (f50VarArr3 != null) {
                                }
                                bArr = c50Var.h;
                                if (bArr != null) {
                                }
                                if (z4) {
                                }
                                if (z4) {
                                }
                                z6 = false;
                                sa1.c(context, z6);
                            }
                            f50VarArr = null;
                            r6 = r6;
                            c50Var2.g = f50VarArr;
                            f50VarArr2 = c50Var2.g;
                            if (f50VarArr2 != null) {
                            }
                            c50Var = c50Var2;
                            ka1 ka1Var2222 = c50Var.b;
                            f50VarArr3 = c50Var.g;
                            boolean z8222 = r6;
                            if (f50VarArr3 != null) {
                            }
                            bArr = c50Var.h;
                            if (bArr != null) {
                            }
                            if (z4) {
                            }
                            if (z4) {
                            }
                            z6 = false;
                            sa1.c(context, z6);
                        } catch (IllegalStateException e6) {
                            try {
                                ka1Var.k(8, e6);
                                try {
                                    r6.close();
                                } catch (IOException e7) {
                                    iOException = e7;
                                    i2 = 7;
                                    ka1Var.k(i2, iOException);
                                    f50VarArr = null;
                                    r6 = r6;
                                    c50Var2.g = f50VarArr;
                                    f50VarArr2 = c50Var2.g;
                                    if (f50VarArr2 != null) {
                                    }
                                    c50Var = c50Var2;
                                    ka1 ka1Var22222 = c50Var.b;
                                    f50VarArr3 = c50Var.g;
                                    boolean z82222 = r6;
                                    if (f50VarArr3 != null) {
                                    }
                                    bArr = c50Var.h;
                                    if (bArr != null) {
                                    }
                                    if (z4) {
                                    }
                                    if (z4) {
                                    }
                                    z6 = false;
                                    sa1.c(context, z6);
                                }
                                f50VarArr = null;
                                r6 = r6;
                                c50Var2.g = f50VarArr;
                                f50VarArr2 = c50Var2.g;
                                if (f50VarArr2 != null) {
                                }
                                c50Var = c50Var2;
                                ka1 ka1Var222222 = c50Var.b;
                                f50VarArr3 = c50Var.g;
                                boolean z822222 = r6;
                                if (f50VarArr3 != null) {
                                }
                                bArr = c50Var.h;
                                if (bArr != null) {
                                }
                                if (z4) {
                                }
                                if (z4) {
                                }
                                z6 = false;
                                sa1.c(context, z6);
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    r6.close();
                                    throw th2;
                                } catch (IOException e8) {
                                    ka1Var.k(7, e8);
                                    throw th2;
                                }
                            }
                        }
                        if (!Arrays.equals(bArr3, f1(r6, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        f50VarArr = xk1.d1(r6, f1(r6, 4), c50Var2.e);
                        try {
                            r6.close();
                            r6 = r6;
                        } catch (IOException e9) {
                            IOException iOException2 = e9;
                            ka1Var.k(7, iOException2);
                            r6 = iOException2;
                        }
                        c50Var2.g = f50VarArr;
                    }
                    f50VarArr2 = c50Var2.g;
                    if (f50VarArr2 != null) {
                        int i4 = Build.VERSION.SDK_INT;
                        r6 = 33;
                        r6 = 33;
                        r6 = 33;
                        if (i4 <= 33) {
                            switch (i4) {
                                case 31:
                                case 32:
                                case 33:
                                    try {
                                        a2 = c50Var2.a(assets, "dexopt/baseline.profm");
                                    } catch (FileNotFoundException e10) {
                                        ka1Var.k(9, e10);
                                    } catch (IOException e11) {
                                        ka1Var.k(7, e11);
                                    } catch (IllegalStateException e12) {
                                        c50Var2.g = null;
                                        ka1Var.k(8, e12);
                                    }
                                    if (a2 == null) {
                                        if (a2 != null) {
                                            a2.close();
                                        }
                                        c50Var = null;
                                        break;
                                    } else {
                                        try {
                                            boolean equals = Arrays.equals(xk1.t, f1(a2, 4));
                                            if (!equals) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            c50Var2.g = xk1.a1(a2, f1(a2, 4), bArr2, f50VarArr2);
                                            a2.close();
                                            c50Var = c50Var2;
                                            r6 = equals;
                                            break;
                                        } finally {
                                        }
                                    }
                                default:
                                    c50Var = c50Var2;
                                    ka1 ka1Var2222222 = c50Var.b;
                                    f50VarArr3 = c50Var.g;
                                    boolean z8222222 = r6;
                                    if (f50VarArr3 != null) {
                                        ?? r62 = c50Var.c;
                                        z8222222 = r62;
                                        if (r62 != 0) {
                                            if (!c50Var.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    byteArrayOutputStream.write(bArr3);
                                                    byteArrayOutputStream.write(r62);
                                                } finally {
                                                }
                                            } catch (IOException e13) {
                                                ka1Var2222222.k(7, e13);
                                            } catch (IllegalStateException e14) {
                                                ka1Var2222222.k(8, e14);
                                            }
                                            if (xk1.K1(byteArrayOutputStream, r62, f50VarArr3)) {
                                                c50Var.h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                c50Var.g = null;
                                                z8222222 = r62;
                                            } else {
                                                ka1Var2222222.k(5, null);
                                                c50Var.g = null;
                                                byteArrayOutputStream.close();
                                                z8222222 = r62;
                                            }
                                        }
                                    }
                                    bArr = c50Var.h;
                                    if (bArr != null) {
                                        z4 = false;
                                        z5 = true;
                                    } else {
                                        try {
                                            if (!c50Var.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                try {
                                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(c50Var.d);
                                                        try {
                                                            try {
                                                                byte[] bArr4 = new byte[512];
                                                                while (true) {
                                                                    int read = byteArrayInputStream.read(bArr4);
                                                                    if (read > 0) {
                                                                        fileOutputStream.write(bArr4, 0, read);
                                                                    } else {
                                                                        z5 = true;
                                                                        try {
                                                                            c50Var.b(1, null);
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            c50Var.h = null;
                                                                            c50Var.g = null;
                                                                            z4 = true;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            Throwable th4 = th;
                                                                            try {
                                                                                fileOutputStream.close();
                                                                                throw th4;
                                                                            } catch (Throwable th5) {
                                                                                th4.addSuppressed(th5);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                Throwable th7 = th;
                                                                try {
                                                                    byteArrayInputStream.close();
                                                                    throw th7;
                                                                } catch (Throwable th8) {
                                                                    th7.addSuppressed(th8);
                                                                    throw th7;
                                                                }
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                    }
                                                } catch (FileNotFoundException e15) {
                                                    e = e15;
                                                    z8222222 = true;
                                                    c50Var.b(6, e);
                                                    z3 = z8222222;
                                                    z4 = false;
                                                    z5 = z3;
                                                    if (z4) {
                                                    }
                                                    if (z4) {
                                                    }
                                                    z6 = false;
                                                    sa1.c(context, z6);
                                                } catch (IOException e16) {
                                                    e = e16;
                                                    z8222222 = true;
                                                    c50Var.b(7, e);
                                                    z3 = z8222222;
                                                    z4 = false;
                                                    z5 = z3;
                                                    if (z4) {
                                                    }
                                                    if (z4) {
                                                    }
                                                    z6 = false;
                                                    sa1.c(context, z6);
                                                }
                                            } catch (FileNotFoundException e17) {
                                                e = e17;
                                                c50Var.b(6, e);
                                                z3 = z8222222;
                                                z4 = false;
                                                z5 = z3;
                                                if (z4) {
                                                }
                                                if (z4) {
                                                }
                                                z6 = false;
                                                sa1.c(context, z6);
                                            } catch (IOException e18) {
                                                e = e18;
                                                c50Var.b(7, e);
                                                z3 = z8222222;
                                                z4 = false;
                                                z5 = z3;
                                                if (z4) {
                                                }
                                                if (z4) {
                                                }
                                                z6 = false;
                                                sa1.c(context, z6);
                                            }
                                        } finally {
                                            c50Var.h = null;
                                            c50Var.g = null;
                                        }
                                    }
                                    if (z4) {
                                        R0(packageInfo, filesDir);
                                    }
                                    if (z4 && z2) {
                                        z6 = z5;
                                        sa1.c(context, z6);
                                    }
                            }
                        }
                    }
                    c50Var = c50Var2;
                    ka1 ka1Var22222222 = c50Var.b;
                    f50VarArr3 = c50Var.g;
                    boolean z82222222 = r6;
                    if (f50VarArr3 != null) {
                    }
                    bArr = c50Var.h;
                    if (bArr != null) {
                    }
                    if (z4) {
                    }
                    if (z4) {
                        z6 = z5;
                        sa1.c(context, z6);
                    }
                } catch (Throwable th11) {
                    th = th11;
                }
            } else {
                c50Var2.b(4, null);
            }
            z6 = false;
            sa1.c(context, z6);
        } catch (PackageManager.NameNotFoundException e19) {
            ka1Var.k(7, e19);
            sa1.c(context, false);
        }
    }

    public static int P(Context context, int i2, int i3) {
        TypedValue l1 = l1(context, i2);
        if (l1 == null) {
            return i3;
        }
        int i4 = l1.resourceId;
        if (i4 == 0) {
            return l1.data;
        }
        Object obj = gz.f201a;
        return fz.a(context, i4);
    }

    public static MappedByteBuffer P0(Context context, Uri uri) {
        try {
            ParcelFileDescriptor a2 = pr1.a(context.getContentResolver(), uri, "r", null);
            if (a2 == null) {
                if (a2 != null) {
                    a2.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(a2.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    a2.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static void P1(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static int Q(View view, int i2) {
        Context context = view.getContext();
        TypedValue p1 = p1(i2, view.getContext(), view.getClass().getCanonicalName());
        int i3 = p1.resourceId;
        if (i3 == 0) {
            return p1.data;
        }
        Object obj = gz.f201a;
        return fz.a(context, i3);
    }

    public static Process Q0(String str) {
        Process h0 = h0("sh");
        String format = String.format(new String(Base64.decode("c2VydmljZSBjYWxsIG1pdWkubXFzYXMuSU1RU05hdGl2ZSAyMSBpMzIgMSBzMTYgJ3NoJyBpMzIgMSBzMTYgJyVzJyBzMTYgJy9kYXRhL21xc2FzL2NhbGwubG9nJyBpMzIgNjAKc2xlZXAgMS41CmV4aXQgMApleGl0IDAK", 0)), str);
        OutputStream outputStream = h0.getOutputStream();
        outputStream.write("\n".getBytes());
        outputStream.write(format.getBytes());
        outputStream.write("\n".getBytes());
        outputStream.flush();
        return h0;
    }

    public static void Q1(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        P1(byteArrayOutputStream, i2, 2);
    }

    public static ColorStateList R(Context context, ql qlVar, int i2) {
        int x2;
        ColorStateList b;
        return (!qlVar.C(i2) || (x2 = qlVar.x(i2, 0)) == 0 || (b = gz.b(context, x2)) == null) ? qlVar.i(i2) : b;
    }

    public static void R0(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static float R1() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public static ColorStateList S(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList b;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (b = gz.b(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : b;
    }

    public static TypedArray S0(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static final u40 T(c00 c00Var) {
        a00 g2 = c00Var.g(mz.c);
        u40 u40Var = g2 instanceof u40 ? (u40) g2 : null;
        return u40Var == null ? x30.f699a : u40Var;
    }

    public static TypedArray T0(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        n(context, attributeSet, i2, i3);
        r(context, attributeSet, iArr, i2, i3, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
    }

    public static float U(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ec0.b(edgeEffect);
        }
        return 0.0f;
    }

    public static void U0(View view, EditorInfo editorInfo, InputConnection inputConnection) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static Drawable V(Context context, int i2) {
        return de1.c().f(context, i2);
    }

    public static Drawable W(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable V;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (V = V(context, resourceId)) == null) ? typedArray.getDrawable(i2) : V;
    }

    public static HashMap X(Context context) {
        int i2;
        long longVersionCode;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put("TOOLKIT", Q);
        if (xk1.K0()) {
            String concat = xk1.A.concat("/scene_systemless/");
            if (concat.endsWith("/")) {
                concat = concat.substring(0, concat.length() - 1);
            }
            hashMap.put("MAGISK_PATH", concat);
        } else {
            hashMap.put("MAGISK_PATH", "");
        }
        String c2 = sg0.c(context);
        if (c2.endsWith("/")) {
            c2 = c2.substring(0, c2.length() - 1);
        }
        hashMap.put("START_DIR", c2);
        if (xk1.C) {
            hashMap.put("KSU", "true");
        }
        hashMap.put("TEMP_DIR", context.getCacheDir().getAbsolutePath());
        try {
            i2 = (int) ((UserManager) context.getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
        } catch (Exception unused) {
            i2 = 0;
        }
        hashMap.put("ANDROID_UID", "" + i2);
        try {
            try {
                i3 = (int) ((UserManager) context.getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
            } catch (Exception unused2) {
                i3 = 0;
            }
            StringBuilder sb = new StringBuilder("u");
            sb.append(i3);
            sb.append("_a");
            sb.append((Process.myUid() % 100000) - 10000);
            hashMap.put("APP_USER_ID", sb.toString());
        } catch (Exception unused3) {
        }
        StringBuilder sb2 = new StringBuilder("");
        int i4 = Build.VERSION.SDK_INT;
        sb2.append(i4);
        hashMap.put("ANDROID_SDK", sb2.toString());
        f30 f30Var = f30.f142a;
        hashMap.put("ROOT_PERMISSION", f30.u().equals("root") ? "true" : "false");
        hashMap.put("SDCARD_PATH", Environment.getExternalStorageDirectory().getAbsolutePath());
        String d2 = sg0.d(context, "busybox");
        if (new File(sg0.d(context, "busybox")).exists()) {
            hashMap.put("BUSYBOX", d2);
        } else {
            hashMap.put("BUSYBOX", "busybox");
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            hashMap.put("PACKAGE_NAME", context.getPackageName());
            hashMap.put("PACKAGE_VERSION_NAME", packageInfo.versionName);
            if (i4 >= 28) {
                StringBuilder sb3 = new StringBuilder("");
                longVersionCode = packageInfo.getLongVersionCode();
                sb3.append(longVersionCode);
                hashMap.put("PACKAGE_VERSION_CODE", sb3.toString());
            } else {
                hashMap.put("PACKAGE_VERSION_CODE", "" + packageInfo.versionCode);
            }
        } catch (Exception unused4) {
        }
        return hashMap;
    }

    public static float X0(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ec0.c(edgeEffect, f2, f3);
        }
        dc0.a(edgeEffect, f2, f3);
        return f2;
    }

    public static String Y(Context context, String str, String str2) {
        if (!O) {
            v0(context);
        }
        if (str == null || str.isEmpty()) {
            return "";
        }
        String trim = str.trim();
        if (trim.startsWith("file:///android_asset/")) {
            if (trim.startsWith("file:///android_asset/")) {
                trim = trim.substring(22);
            }
            String j2 = sg0.j(context, trim, trim);
            if (j2 != null) {
                str = j2;
            }
        } else {
            str = G(context, str);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(P);
        sb.append(" \"");
        sb.append(str);
        sb.append("\" \"");
        return dl1.k(sb, str2, "\"");
    }

    public static ll0 Y0(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (xmlResourceParser.getName().equals("font-family")) {
            TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), gb1.b);
            String string = obtainAttributes.getString(0);
            String string2 = obtainAttributes.getString(4);
            String string3 = obtainAttributes.getString(5);
            int resourceId = obtainAttributes.getResourceId(1, 0);
            int integer = obtainAttributes.getInteger(2, 1);
            int integer2 = obtainAttributes.getInteger(3, 500);
            String string4 = obtainAttributes.getString(6);
            obtainAttributes.recycle();
            if (string != null && string2 != null && string3 != null) {
                while (xmlResourceParser.next() != 3) {
                    B1(xmlResourceParser);
                }
                return new ol0(new rm(string, string2, string3, g1(resources, resourceId)), integer, integer2, string4);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), gb1.c);
                        int i2 = obtainAttributes2.getInt(obtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z2 = 1 == obtainAttributes2.getInt(obtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i3 = obtainAttributes2.hasValue(9) ? 9 : 3;
                        String string5 = obtainAttributes2.getString(obtainAttributes2.hasValue(7) ? 7 : 4);
                        int i4 = obtainAttributes2.getInt(i3, 0);
                        int i5 = obtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = obtainAttributes2.getResourceId(i5, 0);
                        String string6 = obtainAttributes2.getString(i5);
                        obtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            B1(xmlResourceParser);
                        }
                        arrayList.add(new nl0(i2, i4, resourceId2, string6, string5, z2));
                    } else {
                        B1(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new ml0((nl0[]) arrayList.toArray(new nl0[0]));
            }
        } else {
            B1(xmlResourceParser);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wl Z(Context context, rm rmVar) {
        Cursor cursor;
        ArrayList arrayList;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) rmVar.c;
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(dl1.h("No package found for authority: ", str));
        }
        String str2 = resolveContentProvider.packageName;
        String str3 = (String) rmVar.d;
        if (!str2.equals(str3)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str3);
        }
        Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList2 = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList2.add(signature.toByteArray());
        }
        bl0 bl0Var = p;
        Collections.sort(arrayList2, bl0Var);
        List list = (List) rmVar.f;
        if (list == null) {
            list = g1(resources, rmVar.b);
        }
        int i2 = 0;
        loop1: while (true) {
            if (i2 >= list.size()) {
                resolveContentProvider = null;
                break;
            }
            ArrayList arrayList3 = new ArrayList((Collection) list.get(i2));
            Collections.sort(arrayList3, bl0Var);
            if (arrayList2.size() == arrayList3.size()) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (!Arrays.equals((byte[]) arrayList2.get(i3), (byte[]) arrayList3.get(i3))) {
                        break;
                    }
                }
                break loop1;
            }
            i2++;
        }
        if (resolveContentProvider == null) {
            return new wl(1, (pl0[]) null);
        }
        String str4 = resolveContentProvider.authority;
        ArrayList arrayList4 = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str4).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
        try {
            Cursor a2 = cl0.a(context.getContentResolver(), build, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{(String) rmVar.e}, null, null);
            if (a2 != null) {
                try {
                    if (a2.getCount() > 0) {
                        int columnIndex = a2.getColumnIndex("result_code");
                        arrayList = new ArrayList();
                        int columnIndex2 = a2.getColumnIndex("_id");
                        int columnIndex3 = a2.getColumnIndex("file_id");
                        int columnIndex4 = a2.getColumnIndex("font_ttc_index");
                        int columnIndex5 = a2.getColumnIndex("font_weight");
                        int columnIndex6 = a2.getColumnIndex("font_italic");
                        while (a2.moveToNext()) {
                            arrayList.add(new pl0(columnIndex3 == -1 ? ContentUris.withAppendedId(build, a2.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, a2.getLong(columnIndex3)), columnIndex4 != -1 ? a2.getInt(columnIndex4) : 0, columnIndex5 != -1 ? a2.getInt(columnIndex5) : 400, columnIndex6 != -1 && a2.getInt(columnIndex6) == 1, columnIndex != -1 ? a2.getInt(columnIndex) : 0));
                        }
                        if (a2 != null) {
                            a2.close();
                        }
                        return new wl(0, (pl0[]) arrayList.toArray(new pl0[0]));
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = a2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            arrayList = arrayList4;
            if (a2 != null) {
            }
            return new wl(0, (pl0[]) arrayList.toArray(new pl0[0]));
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }

    public static PorterDuff.Mode Z0(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static final String a0(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static void a1(Context context, String str) {
        if (str.equals("")) {
            context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return;
        }
        try {
            FileOutputStream openFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
            XmlSerializer newSerializer = Xml.newSerializer();
            try {
                try {
                    newSerializer.setOutput(openFileOutput, null);
                    newSerializer.startDocument("UTF-8", Boolean.TRUE);
                    newSerializer.startTag(null, "locales");
                    newSerializer.attribute(null, "application_locales", str);
                    newSerializer.endTag(null, "locales");
                    newSerializer.endDocument();
                    Log.d("AppLocalesStorageHelper", "Storing App Locales : app-locales: " + str + " persisted successfully.");
                    if (openFileOutput == null) {
                        return;
                    }
                } catch (Throwable th) {
                    if (openFileOutput != null) {
                        try {
                            openFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales: ".concat(str), e2);
                if (openFileOutput == null) {
                    return;
                }
            }
            try {
                openFileOutput.close();
            } catch (IOException unused2) {
            }
        } catch (FileNotFoundException unused3) {
            Log.w("AppLocalesStorageHelper", String.format("Storing App Locales : FileNotFoundException: Cannot open file %s for writing ", "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"));
        }
    }

    public static final hz b(c00 c00Var) {
        if (c00Var.g(mz.f) == null) {
            c00Var = c00Var.c(new ow0(null));
        }
        return new hz(c00Var);
    }

    public static float b0(String[] strArr, int i2) {
        float parseFloat = Float.parseFloat(strArr[i2]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static void b1(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Animator animator = (Animator) arrayList.get(i2);
            j2 = Math.max(j2, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j2);
        arrayList.add(0, ofInt);
        animatorSet.playTogether(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0262, code lost:
    
        if (r2.b == r7) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0105, code lost:
    
        if (r4.b == r12) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0492 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0716 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0593 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x06ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(qy qyVar, yy0 yy0Var, int i2) {
        int i3;
        qu[] quVarArr;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        float f2;
        py pyVar;
        boolean z4;
        boolean z5;
        ay[] ayVarArr;
        int i6;
        ArrayList arrayList;
        py pyVar2;
        int i7;
        py pyVar3;
        py pyVar4;
        int i8;
        ay ayVar;
        int i9;
        ay ayVar2;
        el1 el1Var;
        el1 el1Var2;
        py pyVar5;
        py pyVar6;
        ay ayVar3;
        ay ayVar4;
        int i10;
        py pyVar7;
        int i11;
        int i12;
        py pyVar8;
        el1 el1Var3;
        el1 el1Var4;
        ay ayVar5;
        py pyVar9;
        ay ayVar6;
        el1 el1Var5;
        el1 el1Var6;
        py pyVar10;
        py pyVar11;
        py pyVar12;
        int size;
        int i13;
        ArrayList arrayList2;
        int i14;
        float f3;
        py pyVar13;
        boolean z6;
        py pyVar14;
        qu quVar;
        py pyVar15;
        py pyVar16;
        int i15;
        int i16;
        py pyVar17;
        ay ayVar7;
        py pyVar18;
        qy qyVar2 = qyVar;
        int i17 = 2;
        if (i2 == 0) {
            i3 = qyVar2.l0;
            quVarArr = qyVar2.o0;
            i4 = 0;
        } else {
            i3 = qyVar2.m0;
            quVarArr = qyVar2.n0;
            i4 = 2;
        }
        int i18 = 0;
        while (i18 < i3) {
            qu quVar2 = quVarArr[i18];
            boolean z7 = quVar2.q;
            py pyVar19 = quVar2.f502a;
            int i19 = 3;
            int i20 = 1;
            int i21 = 8;
            if (z7) {
                i5 = i18;
                z2 = true;
            } else {
                int i22 = quVar2.l;
                int i23 = i22 * 2;
                py pyVar20 = pyVar19;
                py pyVar21 = pyVar20;
                boolean z8 = false;
                while (!z8) {
                    quVar2.i += i20;
                    pyVar20.b0[i22] = null;
                    pyVar20.a0[i22] = null;
                    int i24 = pyVar20.V;
                    ay[] ayVarArr2 = pyVar20.F;
                    if (i24 != i21) {
                        pyVar20.i(i22);
                        ayVarArr2[i23].c();
                        int i25 = i23 + 1;
                        ayVarArr2[i25].c();
                        ayVarArr2[i23].c();
                        ayVarArr2[i25].c();
                        if (quVar2.b == null) {
                            quVar2.b = pyVar20;
                        }
                        quVar2.d = pyVar20;
                        int i26 = pyVar20.c0[i22];
                        if (i26 == i19) {
                            int i27 = pyVar20.l[i22];
                            if (i27 == 0 || i27 == i19 || i27 == i17) {
                                quVar2.j++;
                                float f4 = pyVar20.Z[i22];
                                if (f4 > 0.0f) {
                                    quVar2.k += f4;
                                }
                                i16 = i18;
                                if (pyVar20.V != 8 && i26 == 3 && (i27 == 0 || i27 == 3)) {
                                    if (f4 < 0.0f) {
                                        quVar2.n = true;
                                    } else {
                                        quVar2.o = true;
                                    }
                                    if (quVar2.h == null) {
                                        quVar2.h = new ArrayList();
                                    }
                                    quVar2.h.add(pyVar20);
                                }
                                if (quVar2.f == null) {
                                    quVar2.f = pyVar20;
                                }
                                py pyVar22 = quVar2.g;
                                if (pyVar22 != null) {
                                    pyVar22.a0[i22] = pyVar20;
                                }
                                quVar2.g = pyVar20;
                            } else {
                                i16 = i18;
                            }
                            if (i22 == 0) {
                                if (pyVar20.j == 0 && pyVar20.m == 0) {
                                    int i28 = pyVar20.n;
                                }
                            } else if (pyVar20.k == 0 && pyVar20.p == 0) {
                                int i29 = pyVar20.q;
                            }
                            pyVar17 = pyVar21;
                            if (pyVar17 != pyVar20) {
                                pyVar17.b0[i22] = pyVar20;
                            }
                            ayVar7 = ayVarArr2[i23 + 1].d;
                            if (ayVar7 != null) {
                                pyVar18 = ayVar7.b;
                                ay ayVar8 = pyVar18.F[i23].d;
                                if (ayVar8 != null) {
                                }
                            }
                            pyVar18 = null;
                            if (pyVar18 != null) {
                                pyVar18 = pyVar20;
                                z8 = true;
                            }
                            pyVar21 = pyVar20;
                            i18 = i16;
                            i20 = 1;
                            i21 = 8;
                            i17 = 2;
                            pyVar20 = pyVar18;
                            i19 = 3;
                        }
                    }
                    i16 = i18;
                    pyVar17 = pyVar21;
                    if (pyVar17 != pyVar20) {
                    }
                    ayVar7 = ayVarArr2[i23 + 1].d;
                    if (ayVar7 != null) {
                    }
                    pyVar18 = null;
                    if (pyVar18 != null) {
                    }
                    pyVar21 = pyVar20;
                    i18 = i16;
                    i20 = 1;
                    i21 = 8;
                    i17 = 2;
                    pyVar20 = pyVar18;
                    i19 = 3;
                }
                i5 = i18;
                py pyVar23 = quVar2.b;
                if (pyVar23 != null) {
                    pyVar23.F[i23].c();
                }
                py pyVar24 = quVar2.d;
                if (pyVar24 != null) {
                    pyVar24.F[i23 + 1].c();
                }
                quVar2.c = pyVar20;
                if (i22 == 0 && quVar2.m) {
                    quVar2.e = pyVar20;
                } else {
                    quVar2.e = pyVar19;
                }
                quVar2.p = quVar2.o && quVar2.n;
                z2 = true;
            }
            quVar2.q = z2;
            py pyVar25 = quVar2.c;
            py pyVar26 = quVar2.b;
            py pyVar27 = quVar2.d;
            py pyVar28 = quVar2.e;
            float f5 = quVar2.k;
            boolean z9 = qyVar2.c0[i2] == 2;
            if (i2 == 0) {
                int i30 = pyVar28.X;
                boolean z10 = i30 == 0;
                z5 = i30 == 1;
                z3 = i30 == 2;
                f2 = f5;
                pyVar = pyVar19;
                z4 = z10;
            } else {
                int i31 = pyVar28.Y;
                boolean z11 = i31 == 0;
                boolean z12 = i31 == 1;
                z3 = i31 == 2;
                f2 = f5;
                pyVar = pyVar19;
                z4 = z11;
                z5 = z12;
            }
            boolean z13 = false;
            while (true) {
                ayVarArr = qyVar2.F;
                i6 = i3;
                if (z13) {
                    break;
                }
                ay ayVar9 = pyVar.F[i4];
                int i32 = z3 ? 1 : 4;
                int c2 = ayVar9.c();
                boolean z14 = z13;
                int[] iArr = pyVar.c0;
                qu[] quVarArr2 = quVarArr;
                py pyVar29 = pyVar28;
                boolean z15 = iArr[i2] == 3 && pyVar.l[i2] == 0;
                ay ayVar10 = ayVar9.d;
                if (ayVar10 != null && pyVar != pyVar19) {
                    c2 = ayVar10.c() + c2;
                }
                int i33 = c2;
                if (!z3 || pyVar == pyVar19 || pyVar == pyVar26) {
                    pyVar14 = pyVar19;
                } else {
                    pyVar14 = pyVar19;
                    i32 = 5;
                }
                ay ayVar11 = ayVar9.d;
                if (ayVar11 != null) {
                    if (pyVar == pyVar26) {
                        pyVar15 = pyVar26;
                        quVar = quVar2;
                        yy0Var.f(ayVar9.g, ayVar11.g, i33, 6);
                    } else {
                        quVar = quVar2;
                        pyVar15 = pyVar26;
                        yy0Var.f(ayVar9.g, ayVar11.g, i33, 8);
                    }
                    yy0Var.e(ayVar9.g, ayVar9.d.g, i33, (!z15 || z3) ? i32 : 5);
                } else {
                    quVar = quVar2;
                    pyVar15 = pyVar26;
                }
                ay[] ayVarArr3 = pyVar.F;
                if (z9) {
                    if (pyVar.V == 8 || iArr[i2] != 3) {
                        i15 = 0;
                    } else {
                        i15 = 0;
                        yy0Var.f(ayVarArr3[i4 + 1].g, ayVarArr3[i4].g, 0, 5);
                    }
                    yy0Var.f(ayVarArr3[i4].g, ayVarArr[i4].g, i15, 8);
                }
                ay ayVar12 = ayVarArr3[i4 + 1].d;
                if (ayVar12 != null) {
                    pyVar16 = ayVar12.b;
                    ay ayVar13 = pyVar16.F[i4].d;
                    if (ayVar13 != null) {
                    }
                }
                pyVar16 = null;
                if (pyVar16 != null) {
                    pyVar = pyVar16;
                    z13 = z14;
                } else {
                    z13 = true;
                }
                i3 = i6;
                pyVar19 = pyVar14;
                quVarArr = quVarArr2;
                pyVar28 = pyVar29;
                pyVar26 = pyVar15;
                quVar2 = quVar;
            }
            qu quVar3 = quVar2;
            py pyVar30 = pyVar28;
            py pyVar31 = pyVar19;
            py pyVar32 = pyVar26;
            qu[] quVarArr3 = quVarArr;
            if (pyVar27 != null) {
                int i34 = i4 + 1;
                if (pyVar25.F[i34].d != null) {
                    ay ayVar14 = pyVar27.F[i34];
                    if (pyVar27.c0[i2] == 3 && pyVar27.l[i2] == 0 && !z3) {
                        ay ayVar15 = ayVar14.d;
                        if (ayVar15.b == qyVar2) {
                            yy0Var.e(ayVar14.g, ayVar15.g, -ayVar14.c(), 5);
                            yy0Var.g(ayVar14.g, pyVar25.F[i34].d.g, -ayVar14.c(), 6);
                            if (z9) {
                                int i35 = i4 + 1;
                                el1 el1Var7 = ayVarArr[i35].g;
                                ay ayVar16 = pyVar25.F[i35];
                                yy0Var.f(el1Var7, ayVar16.g, ayVar16.c(), 8);
                            }
                            arrayList = quVar3.h;
                            if (arrayList != null && (size = arrayList.size()) > 1) {
                                float f6 = (quVar3.n || quVar3.p) ? f2 : quVar3.j;
                                py pyVar33 = null;
                                float f7 = 0.0f;
                                i13 = 0;
                                while (i13 < size) {
                                    py pyVar34 = (py) arrayList.get(i13);
                                    float f8 = pyVar34.Z[i2];
                                    ay[] ayVarArr4 = pyVar34.F;
                                    if (f8 < 0.0f) {
                                        if (quVar3.p) {
                                            el1 el1Var8 = ayVarArr4[i4 + 1].g;
                                            el1 el1Var9 = ayVarArr4[i4].g;
                                            z6 = false;
                                            yy0Var.e(el1Var8, el1Var9, 0, 4);
                                            arrayList2 = arrayList;
                                            i14 = size;
                                            i13++;
                                            size = i14;
                                            arrayList = arrayList2;
                                        } else {
                                            f8 = 1.0f;
                                        }
                                    }
                                    if (f8 == 0.0f) {
                                        el1 el1Var10 = ayVarArr4[i4 + 1].g;
                                        el1 el1Var11 = ayVarArr4[i4].g;
                                        z6 = false;
                                        yy0Var.e(el1Var10, el1Var11, 0, 8);
                                        arrayList2 = arrayList;
                                        i14 = size;
                                        i13++;
                                        size = i14;
                                        arrayList = arrayList2;
                                    } else {
                                        if (pyVar33 != null) {
                                            ay[] ayVarArr5 = pyVar33.F;
                                            el1 el1Var12 = ayVarArr5[i4].g;
                                            int i36 = i4 + 1;
                                            el1 el1Var13 = ayVarArr5[i36].g;
                                            arrayList2 = arrayList;
                                            el1 el1Var14 = ayVarArr4[i4].g;
                                            el1 el1Var15 = ayVarArr4[i36].g;
                                            i14 = size;
                                            pq k2 = yy0Var.k();
                                            pyVar13 = pyVar34;
                                            k2.b = 0.0f;
                                            if (f6 == 0.0f || f7 == f8) {
                                                f3 = f8;
                                                k2.d.c(el1Var12, 1.0f);
                                                k2.d.c(el1Var13, -1.0f);
                                                k2.d.c(el1Var15, 1.0f);
                                                k2.d.c(el1Var14, -1.0f);
                                            } else {
                                                if (f7 == 0.0f) {
                                                    k2.d.c(el1Var12, 1.0f);
                                                    k2.d.c(el1Var13, -1.0f);
                                                } else if (f8 == 0.0f) {
                                                    k2.d.c(el1Var14, 1.0f);
                                                    k2.d.c(el1Var15, -1.0f);
                                                } else {
                                                    float f9 = (f7 / f6) / (f8 / f6);
                                                    f3 = f8;
                                                    k2.d.c(el1Var12, 1.0f);
                                                    k2.d.c(el1Var13, -1.0f);
                                                    k2.d.c(el1Var15, f9);
                                                    k2.d.c(el1Var14, -f9);
                                                }
                                                f3 = f8;
                                            }
                                            yy0Var.c(k2);
                                        } else {
                                            arrayList2 = arrayList;
                                            i14 = size;
                                            f3 = f8;
                                            pyVar13 = pyVar34;
                                        }
                                        f7 = f3;
                                        pyVar33 = pyVar13;
                                        i13++;
                                        size = i14;
                                        arrayList = arrayList2;
                                    }
                                }
                            }
                            if (pyVar32 != null) {
                                pyVar4 = pyVar32;
                                if (pyVar4 == pyVar27 || z3) {
                                    ay ayVar17 = pyVar31.F[i4];
                                    int i37 = i4 + 1;
                                    ay ayVar18 = pyVar25.F[i37];
                                    ay ayVar19 = ayVar17.d;
                                    el1 el1Var16 = ayVar19 != null ? ayVar19.g : null;
                                    ay ayVar20 = ayVar18.d;
                                    el1 el1Var17 = ayVar20 != null ? ayVar20.g : null;
                                    ay ayVar21 = pyVar4.F[i4];
                                    ay ayVar22 = pyVar27.F[i37];
                                    if (el1Var16 == null || el1Var17 == null) {
                                        pyVar2 = pyVar27;
                                        i7 = i5;
                                    } else {
                                        pyVar2 = pyVar27;
                                        i7 = i5;
                                        yy0Var.b(ayVar21.g, el1Var16, ayVar21.c(), i2 == 0 ? pyVar30.S : pyVar30.T, el1Var17, ayVar22.g, ayVar22.c(), 7);
                                    }
                                    i8 = i7;
                                    if ((!z4 || z5) && pyVar4 != null && pyVar4 != pyVar2) {
                                        ay[] ayVarArr6 = pyVar4.F;
                                        ayVar = ayVarArr6[i4];
                                        i9 = i4 + 1;
                                        ayVar2 = pyVar2.F[i9];
                                        ay ayVar23 = ayVar.d;
                                        el1Var = ayVar23 != null ? ayVar23.g : null;
                                        ay ayVar24 = ayVar2.d;
                                        el1Var2 = ayVar24 != null ? ayVar24.g : null;
                                        if (pyVar25 != pyVar2) {
                                            ay ayVar25 = pyVar25.F[i9].d;
                                            el1Var2 = ayVar25 != null ? ayVar25.g : null;
                                        }
                                        if (pyVar4 == pyVar2) {
                                            ayVar2 = ayVarArr6[i9];
                                        }
                                        if (el1Var == null && el1Var2 != null) {
                                            yy0Var.b(ayVar.g, el1Var, ayVar.c(), 0.5f, el1Var2, ayVar2.g, pyVar2.F[i9].c(), 5);
                                        }
                                    }
                                    i18 = i8 + 1;
                                    i17 = 2;
                                    qyVar2 = qyVar;
                                    i3 = i6;
                                    quVarArr = quVarArr3;
                                } else {
                                    pyVar2 = pyVar27;
                                    i7 = i5;
                                    pyVar3 = pyVar31;
                                }
                            } else {
                                pyVar2 = pyVar27;
                                i7 = i5;
                                pyVar3 = pyVar31;
                                pyVar4 = pyVar32;
                            }
                            if (z4 || pyVar4 == null) {
                                pyVar5 = pyVar3;
                                int i38 = 8;
                                if (z5 && pyVar4 != null) {
                                    int i39 = quVar3.j;
                                    boolean z16 = i39 <= 0 && quVar3.i == i39;
                                    py pyVar35 = pyVar4;
                                    pyVar6 = pyVar35;
                                    while (pyVar6 != null) {
                                        py pyVar36 = pyVar6.b0[i2];
                                        while (pyVar36 != null && pyVar36.V == i38) {
                                            pyVar36 = pyVar36.b0[i2];
                                        }
                                        if (pyVar6 == pyVar4 || pyVar6 == pyVar2 || pyVar36 == null) {
                                            pyVar7 = pyVar35;
                                            i11 = i7;
                                            i12 = i38;
                                        } else {
                                            py pyVar37 = pyVar36 == pyVar2 ? null : pyVar36;
                                            ay[] ayVarArr7 = pyVar6.F;
                                            ay ayVar26 = ayVarArr7[i4];
                                            el1 el1Var18 = ayVar26.g;
                                            int i40 = i4 + 1;
                                            el1 el1Var19 = pyVar35.F[i40].g;
                                            int c3 = ayVar26.c();
                                            int c4 = ayVarArr7[i40].c();
                                            if (pyVar37 != null) {
                                                ayVar5 = pyVar37.F[i4];
                                                el1Var3 = ayVar5.g;
                                                pyVar8 = pyVar37;
                                                ay ayVar27 = ayVar5.d;
                                                el1Var4 = ayVar27 != null ? ayVar27.g : null;
                                            } else {
                                                pyVar8 = pyVar37;
                                                ay ayVar28 = pyVar2.F[i4];
                                                el1Var3 = ayVar28 != null ? ayVar28.g : null;
                                                el1Var4 = ayVarArr7[i40].g;
                                                ayVar5 = ayVar28;
                                            }
                                            int c5 = ayVar5 != null ? ayVar5.c() + c4 : c4;
                                            int c6 = pyVar35.F[i40].c() + c3;
                                            int i41 = z16 ? 8 : 4;
                                            if (el1Var18 == null || el1Var19 == null || el1Var3 == null || el1Var4 == null) {
                                                pyVar7 = pyVar35;
                                                i11 = i7;
                                                i12 = 8;
                                            } else {
                                                pyVar7 = pyVar35;
                                                int i42 = c5;
                                                i11 = i7;
                                                i12 = 8;
                                                yy0Var.b(el1Var18, el1Var19, c6, 0.5f, el1Var3, el1Var4, i42, i41);
                                            }
                                            pyVar36 = pyVar8;
                                        }
                                        pyVar35 = pyVar6.V != i12 ? pyVar6 : pyVar7;
                                        pyVar6 = pyVar36;
                                        i38 = i12;
                                        i7 = i11;
                                    }
                                    i8 = i7;
                                    ay ayVar29 = pyVar4.F[i4];
                                    ayVar3 = pyVar5.F[i4].d;
                                    int i43 = i4 + 1;
                                    ay ayVar30 = pyVar2.F[i43];
                                    ayVar4 = pyVar25.F[i43].d;
                                    if (ayVar3 != null) {
                                        if (pyVar4 != pyVar2) {
                                            yy0Var.e(ayVar29.g, ayVar3.g, ayVar29.c(), 5);
                                        } else if (ayVar4 != null) {
                                            i10 = 5;
                                            yy0Var.b(ayVar29.g, ayVar3.g, ayVar29.c(), 0.5f, ayVar30.g, ayVar4.g, ayVar30.c(), 5);
                                            if (ayVar4 != null && pyVar4 != pyVar2) {
                                                yy0Var.e(ayVar30.g, ayVar4.g, -ayVar30.c(), i10);
                                            }
                                            if (!z4) {
                                            }
                                            ay[] ayVarArr62 = pyVar4.F;
                                            ayVar = ayVarArr62[i4];
                                            i9 = i4 + 1;
                                            ayVar2 = pyVar2.F[i9];
                                            ay ayVar232 = ayVar.d;
                                            if (ayVar232 != null) {
                                            }
                                            ay ayVar242 = ayVar2.d;
                                            if (ayVar242 != null) {
                                            }
                                            if (pyVar25 != pyVar2) {
                                            }
                                            if (pyVar4 == pyVar2) {
                                            }
                                            if (el1Var == null) {
                                                yy0Var.b(ayVar.g, el1Var, ayVar.c(), 0.5f, el1Var2, ayVar2.g, pyVar2.F[i9].c(), 5);
                                            }
                                            i18 = i8 + 1;
                                            i17 = 2;
                                            qyVar2 = qyVar;
                                            i3 = i6;
                                            quVarArr = quVarArr3;
                                        }
                                    }
                                    i10 = 5;
                                    if (ayVar4 != null) {
                                        yy0Var.e(ayVar30.g, ayVar4.g, -ayVar30.c(), i10);
                                    }
                                    if (!z4) {
                                    }
                                    ay[] ayVarArr622 = pyVar4.F;
                                    ayVar = ayVarArr622[i4];
                                    i9 = i4 + 1;
                                    ayVar2 = pyVar2.F[i9];
                                    ay ayVar2322 = ayVar.d;
                                    if (ayVar2322 != null) {
                                    }
                                    ay ayVar2422 = ayVar2.d;
                                    if (ayVar2422 != null) {
                                    }
                                    if (pyVar25 != pyVar2) {
                                    }
                                    if (pyVar4 == pyVar2) {
                                    }
                                    if (el1Var == null) {
                                    }
                                    i18 = i8 + 1;
                                    i17 = 2;
                                    qyVar2 = qyVar;
                                    i3 = i6;
                                    quVarArr = quVarArr3;
                                }
                            } else {
                                int i44 = quVar3.j;
                                boolean z17 = i44 > 0 && quVar3.i == i44;
                                py pyVar38 = pyVar4;
                                py pyVar39 = pyVar38;
                                while (pyVar39 != null) {
                                    py pyVar40 = pyVar39.b0[i2];
                                    while (pyVar40 != null && pyVar40.V == 8) {
                                        pyVar40 = pyVar40.b0[i2];
                                    }
                                    if (pyVar40 != null || pyVar39 == pyVar2) {
                                        ay[] ayVarArr8 = pyVar39.F;
                                        ay ayVar31 = ayVarArr8[i4];
                                        el1 el1Var20 = ayVar31.g;
                                        ay ayVar32 = ayVar31.d;
                                        el1 el1Var21 = ayVar32 != null ? ayVar32.g : null;
                                        if (pyVar38 != pyVar39) {
                                            el1Var21 = pyVar38.F[i4 + 1].g;
                                        } else if (pyVar39 == pyVar4 && pyVar38 == pyVar39) {
                                            ay ayVar33 = pyVar3.F[i4].d;
                                            el1Var21 = ayVar33 != null ? ayVar33.g : null;
                                        }
                                        int c7 = ayVar31.c();
                                        int i45 = i4 + 1;
                                        int c8 = ayVarArr8[i45].c();
                                        if (pyVar40 != null) {
                                            ayVar6 = pyVar40.F[i4];
                                            pyVar9 = pyVar40;
                                            el1Var5 = ayVar6.g;
                                            el1Var6 = ayVarArr8[i45].g;
                                        } else {
                                            pyVar9 = pyVar40;
                                            ayVar6 = pyVar25.F[i45].d;
                                            el1Var5 = ayVar6 != null ? ayVar6.g : null;
                                            el1Var6 = ayVarArr8[i45].g;
                                        }
                                        el1 el1Var22 = el1Var6;
                                        if (ayVar6 != null) {
                                            c8 = ayVar6.c() + c8;
                                        }
                                        if (pyVar38 != null) {
                                            c7 += pyVar38.F[i45].c();
                                        }
                                        if (el1Var20 == null || el1Var21 == null || el1Var5 == null || el1Var22 == null) {
                                            pyVar10 = pyVar3;
                                            pyVar11 = pyVar38;
                                            pyVar12 = pyVar9;
                                        } else {
                                            int c9 = pyVar39 == pyVar4 ? pyVar4.F[i4].c() : c7;
                                            if (pyVar39 == pyVar2) {
                                                c8 = pyVar2.F[i45].c();
                                            }
                                            pyVar12 = pyVar9;
                                            pyVar10 = pyVar3;
                                            int i46 = c8;
                                            pyVar11 = pyVar38;
                                            yy0Var.b(el1Var20, el1Var21, c9, 0.5f, el1Var5, el1Var22, i46, z17 ? 8 : 5);
                                        }
                                    } else {
                                        pyVar12 = pyVar40;
                                        pyVar10 = pyVar3;
                                        pyVar11 = pyVar38;
                                    }
                                    if (pyVar39.V == 8) {
                                        pyVar39 = pyVar11;
                                    }
                                    pyVar38 = pyVar39;
                                    pyVar39 = pyVar12;
                                    pyVar3 = pyVar10;
                                }
                            }
                            i8 = i7;
                            if (!z4) {
                            }
                            ay[] ayVarArr6222 = pyVar4.F;
                            ayVar = ayVarArr6222[i4];
                            i9 = i4 + 1;
                            ayVar2 = pyVar2.F[i9];
                            ay ayVar23222 = ayVar.d;
                            if (ayVar23222 != null) {
                            }
                            ay ayVar24222 = ayVar2.d;
                            if (ayVar24222 != null) {
                            }
                            if (pyVar25 != pyVar2) {
                            }
                            if (pyVar4 == pyVar2) {
                            }
                            if (el1Var == null) {
                            }
                            i18 = i8 + 1;
                            i17 = 2;
                            qyVar2 = qyVar;
                            i3 = i6;
                            quVarArr = quVarArr3;
                        }
                    }
                    if (z3) {
                        ay ayVar34 = ayVar14.d;
                        if (ayVar34.b == qyVar2) {
                            yy0Var.e(ayVar14.g, ayVar34.g, -ayVar14.c(), 4);
                        }
                    }
                    yy0Var.g(ayVar14.g, pyVar25.F[i34].d.g, -ayVar14.c(), 6);
                    if (z9) {
                    }
                    arrayList = quVar3.h;
                    if (arrayList != null) {
                        if (quVar3.n) {
                        }
                        py pyVar332 = null;
                        float f72 = 0.0f;
                        i13 = 0;
                        while (i13 < size) {
                        }
                    }
                    if (pyVar32 != null) {
                    }
                    if (z4) {
                    }
                    pyVar5 = pyVar3;
                    int i382 = 8;
                    if (z5) {
                        int i392 = quVar3.j;
                        if (i392 <= 0) {
                        }
                        py pyVar352 = pyVar4;
                        pyVar6 = pyVar352;
                        while (pyVar6 != null) {
                        }
                        i8 = i7;
                        ay ayVar292 = pyVar4.F[i4];
                        ayVar3 = pyVar5.F[i4].d;
                        int i432 = i4 + 1;
                        ay ayVar302 = pyVar2.F[i432];
                        ayVar4 = pyVar25.F[i432].d;
                        if (ayVar3 != null) {
                        }
                        i10 = 5;
                        if (ayVar4 != null) {
                        }
                        if (!z4) {
                        }
                        ay[] ayVarArr62222 = pyVar4.F;
                        ayVar = ayVarArr62222[i4];
                        i9 = i4 + 1;
                        ayVar2 = pyVar2.F[i9];
                        ay ayVar232222 = ayVar.d;
                        if (ayVar232222 != null) {
                        }
                        ay ayVar242222 = ayVar2.d;
                        if (ayVar242222 != null) {
                        }
                        if (pyVar25 != pyVar2) {
                        }
                        if (pyVar4 == pyVar2) {
                        }
                        if (el1Var == null) {
                        }
                        i18 = i8 + 1;
                        i17 = 2;
                        qyVar2 = qyVar;
                        i3 = i6;
                        quVarArr = quVarArr3;
                    }
                    i8 = i7;
                    if (!z4) {
                    }
                    ay[] ayVarArr622222 = pyVar4.F;
                    ayVar = ayVarArr622222[i4];
                    i9 = i4 + 1;
                    ayVar2 = pyVar2.F[i9];
                    ay ayVar2322222 = ayVar.d;
                    if (ayVar2322222 != null) {
                    }
                    ay ayVar2422222 = ayVar2.d;
                    if (ayVar2422222 != null) {
                    }
                    if (pyVar25 != pyVar2) {
                    }
                    if (pyVar4 == pyVar2) {
                    }
                    if (el1Var == null) {
                    }
                    i18 = i8 + 1;
                    i17 = 2;
                    qyVar2 = qyVar;
                    i3 = i6;
                    quVarArr = quVarArr3;
                }
            }
            if (z9) {
            }
            arrayList = quVar3.h;
            if (arrayList != null) {
            }
            if (pyVar32 != null) {
            }
            if (z4) {
            }
            pyVar5 = pyVar3;
            int i3822 = 8;
            if (z5) {
            }
            i8 = i7;
            if (!z4) {
            }
            ay[] ayVarArr6222222 = pyVar4.F;
            ayVar = ayVarArr6222222[i4];
            i9 = i4 + 1;
            ayVar2 = pyVar2.F[i9];
            ay ayVar23222222 = ayVar.d;
            if (ayVar23222222 != null) {
            }
            ay ayVar24222222 = ayVar2.d;
            if (ayVar24222222 != null) {
            }
            if (pyVar25 != pyVar2) {
            }
            if (pyVar4 == pyVar2) {
            }
            if (el1Var == null) {
            }
            i18 = i8 + 1;
            i17 = 2;
            qyVar2 = qyVar;
            i3 = i6;
            quVarArr = quVarArr3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    /* JADX WARN: Type inference failed for: r1v3, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl, java.lang.Object] */
    public static final LifecycleCoroutineScopeImpl c0(ly0 ly0Var) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        xk1.A(ly0Var, "<this>");
        fy0 lifecycle = ly0Var.getLifecycle();
        xk1.A(lifecycle, "<this>");
        loop0: while (true) {
            AtomicReference atomicReference = lifecycle.f166a;
            lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) atomicReference.get();
            if (lifecycleCoroutineScopeImpl == 0) {
                gm1 gm1Var = new gm1(null);
                j40 j40Var = za0.f763a;
                lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(lifecycle, gm1Var.c(((zt0) a11.f10a).h));
                while (!atomicReference.compareAndSet(null, lifecycleCoroutineScopeImpl)) {
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                j40 j40Var2 = za0.f763a;
                K0(lifecycleCoroutineScopeImpl, ((zt0) a11.f10a).h, new gy0(lifecycleCoroutineScopeImpl, null), 2);
                break loop0;
            }
            break;
        }
        return lifecycleCoroutineScopeImpl;
    }

    public static void c1(Activity activity) {
        xk1.A(activity, "activity");
        int i2 = w80.f674a;
        String string = activity.getString(com.omarea.vtools.R.string.editor_plugin_miss);
        xk1.z(string, "activity.getString(R.string.editor_plugin_miss)");
        String string2 = activity.getString(com.omarea.vtools.R.string.editor_plugin_miss_desc);
        xk1.z(string2, "activity.getString(R.str….editor_plugin_miss_desc)");
        nv1.j(activity, string, string2, new f6(activity, 1), null);
    }

    public static t40 d(l00 l00Var, z30 z30Var, as0 as0Var, int i2) {
        c00 c00Var = z30Var;
        if ((i2 & 1) != 0) {
            c00Var = sd0.c;
        }
        int i3 = (i2 & 2) != 0 ? 1 : 0;
        c00 O2 = O(l00Var.b(), c00Var, true);
        j40 j40Var = za0.f763a;
        if (O2 != j40Var && O2.g(mz.c) == null) {
            O2 = O2.c(j40Var);
        }
        t40 yx0Var = i3 == 2 ? new yx0(O2, as0Var) : new t40(O2, true);
        yx0Var.S(i3, yx0Var, as0Var);
        return yx0Var;
    }

    public static kx d0(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        kx kxVar;
        if (t0(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return new kx((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                kxVar = kx.c(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                kxVar = null;
            }
            if (kxVar != null) {
                return kxVar;
            }
        }
        return new kx((Shader) null, (ColorStateList) null, 0);
    }

    public static String d1(Context context, Uri uri, String str) {
        Cursor cursor;
        Throwable th;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst() || cursor.isNull(0)) {
                        u(cursor);
                        return null;
                    }
                    String string = cursor.getString(0);
                    u(cursor);
                    return string;
                } catch (Exception e2) {
                    e = e2;
                    Log.w("DocumentFile", "Failed query: " + e);
                    u(cursor);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                u(cursor);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            cursor = null;
            th = th3;
            u(cursor);
            throw th;
        }
    }

    public static final void e(int i2, cd1 cd1Var, ListView listView, int i3, zc1 zc1Var, as0 as0Var, int i4) {
        int i5;
        int firstVisiblePosition;
        View childAt;
        CheckBox checkBox;
        if (i4 >= i2 && (i5 = i4 - i2) != cd1Var.c && (firstVisiblePosition = i4 - listView.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listView.getChildCount() && (childAt = listView.getChildAt(firstVisiblePosition)) != null && (checkBox = (CheckBox) childAt.findViewById(i3)) != null && checkBox.getVisibility() == 0) {
            boolean isChecked = checkBox.isChecked();
            boolean z2 = zc1Var.c;
            if (isChecked != z2) {
                checkBox.setChecked(z2);
                listView.performHapticFeedback(4);
            }
            as0Var.g(Integer.valueOf(i5), Boolean.valueOf(zc1Var.c));
            cd1Var.c = i5;
        }
    }

    public static Intent e0(Activity activity) {
        Intent a2 = t41.a(activity);
        if (a2 != null) {
            return a2;
        }
        try {
            String g0 = g0(activity, activity.getComponentName());
            if (g0 == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activity, g0);
            try {
                return g0(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + g0 + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static t31 e1(MappedByteBuffer mappedByteBuffer) {
        long j2;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        ux0 ux0Var = new ux0(duplicate);
        ux0Var.D(4);
        int i2 = ((ByteBuffer) ux0Var.d).getShort() & 65535;
        if (i2 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        ux0Var.D(6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = ((ByteBuffer) ux0Var.d).getInt();
            ux0Var.D(4);
            j2 = ux0Var.C();
            ux0Var.D(4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            ux0Var.D((int) (j2 - ((ByteBuffer) ux0Var.d).position()));
            ux0Var.D(12);
            long C2 = ux0Var.C();
            for (int i5 = 0; i5 < C2; i5++) {
                int i6 = ((ByteBuffer) ux0Var.d).getInt();
                long C3 = ux0Var.C();
                ux0Var.C();
                if (1164798569 == i6 || 1701669481 == i6) {
                    duplicate.position((int) (C3 + j2));
                    t31 t31Var = new t31();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    t31Var.b = duplicate;
                    t31Var.f416a = position;
                    int i7 = position - duplicate.getInt(position);
                    t31Var.c = i7;
                    t31Var.d = t31Var.b.getShort(i7);
                    return t31Var;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r10.bottom <= r12.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r9 == 17) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r9 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        r11 = N0(r9, r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r9 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r9 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r9 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r9 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r9 = r12.bottom;
        r10 = r10.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r11 >= java.lang.Math.max(1, r9 - r10)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        r9 = r12.right;
        r10 = r10.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        r9 = r10.top;
        r10 = r12.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        r9 = r10.left;
        r10 = r12.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0033, code lost:
    
        if (r10.right <= r12.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x003a, code lost:
    
        if (r10.top >= r12.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0041, code lost:
    
        if (r10.left >= r12.right) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f(int i2, Rect rect, Rect rect2, Rect rect3) {
        boolean g2 = g(i2, rect, rect2);
        if (g(i2, rect, rect3) || !g2) {
            return false;
        }
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
        }
        return true;
    }

    public static Intent f0(Context context, ComponentName componentName) {
        String g0 = g0(context, componentName);
        if (g0 == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), g0);
        return g0(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static byte[] f1(InputStream inputStream, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read < 0) {
                throw new IllegalStateException(wk1.d("Not enough bytes to read: ", i2));
            }
            i3 += read;
        }
        return bArr;
    }

    public static boolean g(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static String g0(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static List g1(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (kl0.a(obtainTypedArray, 0) == 1) {
                for (int i3 = 0; i3 < obtainTypedArray.length(); i3++) {
                    int resourceId = obtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static boolean h(s71[] s71VarArr, s71[] s71VarArr2) {
        if (s71VarArr == null || s71VarArr2 == null || s71VarArr.length != s71VarArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < s71VarArr.length; i2++) {
            s71 s71Var = s71VarArr[i2];
            char c2 = s71Var.f540a;
            s71 s71Var2 = s71VarArr2[i2];
            if (c2 != s71Var2.f540a || s71Var.b.length != s71Var2.b.length) {
                return false;
            }
        }
        return true;
    }

    public static Process h0(String str) {
        String str2;
        String str3 = R;
        if (str3 == null || str3.isEmpty()) {
            str2 = null;
        } else {
            if (S.isEmpty()) {
                try {
                    Process exec = Runtime.getRuntime().exec("sh");
                    OutputStream outputStream = exec.getOutputStream();
                    outputStream.write("echo $PATH".getBytes());
                    outputStream.flush();
                    outputStream.close();
                    InputStream inputStream = exec.getInputStream();
                    byte[] bArr = new byte[16384];
                    int read = inputStream.read(bArr);
                    inputStream.close();
                    exec.destroy();
                    String trim = new String(bArr, 0, read).trim();
                    if (trim.length() <= 0) {
                        throw new RuntimeException("未能获取到$PATH参数");
                    }
                    S = trim;
                } catch (Exception unused) {
                    S = "/sbin:/system/sbin:/system/bin:/system/xbin:/odm/bin:/vendor/bin:/vendor/xbin";
                }
            }
            String str4 = S;
            if (l0().equals("KernelSU") && !str4.contains(":/data/adb/ksu/bin")) {
                str4 = str4.concat(":/data/adb/ksu/bin");
            }
            str2 = "PATH=" + str4 + ":" + R;
        }
        Process exec2 = Runtime.getRuntime().exec(str);
        if (str2 != null) {
            OutputStream outputStream2 = exec2.getOutputStream();
            outputStream2.write("export ".getBytes());
            outputStream2.write(str2.getBytes());
            outputStream2.write("\n".getBytes());
            outputStream2.flush();
        }
        return exec2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] h1(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int i5 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i5 += inflater.inflate(bArr, i5, i3 - i5);
                    i4 += read;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } finally {
            inflater.end();
        }
    }

    public static boolean i(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String d1 = d1(context, uri, "mime_type");
        long j2 = 0;
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(uri, new String[]{"flags"}, null, null, null);
                if (cursor.moveToFirst() && !cursor.isNull(0)) {
                    j2 = cursor.getLong(0);
                }
            } catch (Exception e2) {
                Log.w("DocumentFile", "Failed query: " + e2);
            }
            int i2 = (int) j2;
            if (TextUtils.isEmpty(d1)) {
                return false;
            }
            if ((i2 & 4) != 0) {
                return true;
            }
            if (!"vnd.android.document/directory".equals(d1) || (i2 & 8) == 0) {
                return (TextUtils.isEmpty(d1) || (i2 & 2) == 0) ? false : true;
            }
            return true;
        } finally {
            u(cursor);
        }
    }

    public static String i0(String str) {
        try {
            String property = System.getProperty(str);
            if (property != null && property.length() != 0) {
                return am1.E2(property).toString();
            }
        } catch (Exception unused) {
        }
        f30 f30Var = f30.f142a;
        String M2 = f30.M("get-prop", str, null);
        return xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (r3 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002d, code lost:
    
        if (r6 != 4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003a, code lost:
    
        if (r4.getName().equals("locales") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x003c, code lost:
    
        r2 = r4.getAttributeValue(null, "application_locales");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004e, code lost:
    
        if (r3 == null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String i1(Context context) {
        String str = "";
        try {
            FileInputStream openFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            try {
                try {
                    XmlPullParser newPullParser = Xml.newPullParser();
                    newPullParser.setInput(openFileInput, "UTF-8");
                    int depth = newPullParser.getDepth();
                    while (true) {
                        int next = newPullParser.next();
                        if (next != 1) {
                            if (next == 3 && newPullParser.getDepth() <= depth) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                } catch (IOException | XmlPullParserException unused) {
                    Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                }
                if (str.isEmpty()) {
                    context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                } else {
                    Log.d("AppLocalesStorageHelper", "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: ".concat(str));
                }
                return str;
            } catch (Throwable th) {
                if (openFileInput != null) {
                    try {
                        openFileInput.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused3) {
            Log.w("AppLocalesStorageHelper", "Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return "";
        }
    }

    public static final void j(c00 c00Var, CancellationException cancellationException) {
        lw0 lw0Var = (lw0) c00Var.g(mz.f);
        if (lw0Var != null) {
            uw0 uw0Var = (uw0) lw0Var;
            if (cancellationException == null) {
                cancellationException = new mw0(uw0Var.r(), null, uw0Var);
            }
            uw0Var.p(cancellationException);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:5|(2:6|7)|(6:9|10|11|(1:13)|15|(4:17|(1:19)(1:22)|20|21)(2:23|(2:25|26)(2:27|(2:29|30)(2:31|(2:33|34)(2:35|36)))))|39|10|11|(0)|15|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:11:0x001f, B:13:0x0027), top: B:10:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sn j0() {
        String str;
        String str2;
        String str3;
        String str4 = "unknown";
        sn snVar = N;
        if (snVar != null) {
            return snVar;
        }
        N = new sn(28, (Object) null);
        try {
            str3 = Build.BRAND;
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(str3)) {
            str = str3.toLowerCase();
            str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2)) {
                str4 = str2.toLowerCase();
            }
            if (!I0(str, str4, "huawei")) {
                N.d = "huawei";
                String k0 = k0("ro.build.version.emui");
                String[] split = k0.split("_");
                if (split.length > 1) {
                    N.e = split[1];
                } else {
                    N.e = k0;
                }
                return N;
            }
            if (I0(str, str4, "vivo")) {
                sn snVar2 = N;
                snVar2.d = "vivo";
                snVar2.e = k0("ro.vivo.os.build.display.id");
                return N;
            }
            if (I0(str, str4, "xiaomi")) {
                sn snVar3 = N;
                snVar3.d = "xiaomi";
                snVar3.e = k0("ro.build.version.incremental");
                return N;
            }
            if (I0(str, str4, "oppo")) {
                sn snVar4 = N;
                snVar4.d = "oppo";
                snVar4.e = k0("ro.build.version.opporom");
                return N;
            }
            sn snVar5 = N;
            snVar5.d = str4;
            snVar5.e = k0("");
            return N;
        }
        str = "unknown";
        str2 = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str2)) {
        }
        if (!I0(str, str4, "huawei")) {
        }
    }

    public static long j1(InputStream inputStream, int i2) {
        byte[] f1 = f1(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += (f1[i3] & 255) << (i3 * 8);
        }
        return j2;
    }

    public static void k(lw0 lw0Var) {
        uw0 uw0Var = (uw0) lw0Var;
        uw0Var.getClass();
        uw0Var.p(new mw0(uw0Var.r(), null, uw0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #6 {all -> 0x00b6, blocks: (B:60:0x00aa, B:62:0x00b2), top: B:59:0x00aa }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String k0(String str) {
        String str2;
        String str3;
        BufferedReader bufferedReader;
        String str4 = "";
        if (!TextUtils.isEmpty(str)) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(str)).getInputStream()), 1024);
                } catch (IOException unused) {
                }
                try {
                    str3 = bufferedReader.readLine();
                } catch (IOException unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    str3 = "";
                    if (TextUtils.isEmpty(str3)) {
                    }
                    str4 = str3;
                    if (!TextUtils.isEmpty(str4)) {
                    }
                    try {
                        str2 = Build.DISPLAY;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } catch (Throwable unused3) {
                    }
                    if (!TextUtils.isEmpty(str4)) {
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (str3 != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused6) {
                }
                if (TextUtils.isEmpty(str3)) {
                    try {
                        Properties properties = new Properties();
                        properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
                        str3 = properties.getProperty(str, "");
                    } catch (Exception unused7) {
                        str3 = "";
                    }
                    if (TextUtils.isEmpty(str3) && Build.VERSION.SDK_INT < 28) {
                        try {
                            Class<?> cls = Class.forName("android.os.SystemProperties");
                            str4 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
                        } catch (Exception unused8) {
                        }
                    }
                }
                str4 = str3;
            } else {
                bufferedReader.close();
                str3 = "";
                if (TextUtils.isEmpty(str3)) {
                }
                str4 = str3;
            }
        }
        if (!TextUtils.isEmpty(str4) || str4.equals("unknown")) {
            str2 = Build.DISPLAY;
            if (!TextUtils.isEmpty(str2)) {
                str4 = str2.toLowerCase();
            }
        }
        return !TextUtils.isEmpty(str4) ? "unknown" : str4;
    }

    public static final Object k1(Object obj) {
        return obj instanceof ix ? xk1.R(((ix) obj).f263a) : obj;
    }

    public static void l(String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static String l0() {
        if (!T.isEmpty()) {
            return T;
        }
        if (U.equals("mqsas")) {
            T = "mqsas";
        } else if (U.equals("xsu")) {
            T = "xsu";
        } else {
            try {
                Process exec = Runtime.getRuntime().exec("su -v");
                OutputStream outputStream = exec.getOutputStream();
                outputStream.write("exit 0\nexit 0".getBytes());
                outputStream.flush();
                outputStream.close();
                InputStream inputStream = exec.getInputStream();
                byte[] bArr = new byte[1024];
                int read = inputStream.read(bArr);
                inputStream.close();
                exec.destroy();
                String upperCase = new String(bArr, 0, read).trim().toUpperCase();
                if (upperCase.contains("MAGISK")) {
                    T = "MAGISK";
                } else if (upperCase.contains("KERNELSU")) {
                    T = "KernelSU";
                } else if (upperCase.contains("APATCH")) {
                    T = "apd";
                }
            } catch (Exception unused) {
            }
            if (T.isEmpty()) {
                T = "KernelSU";
            }
        }
        return T;
    }

    public static TypedValue l1(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static void m(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static String m0(boolean z2) {
        if (U.isEmpty() || z2) {
            if (Build.VERSION.SDK_INT >= 30) {
                String l0 = l0();
                if (l0.equals("MAGISK")) {
                    U = "magisk su -mm";
                } else if (l0.equals("KernelSU")) {
                    U = "su -M";
                } else {
                    U = "su";
                }
            } else {
                U = "su";
            }
        }
        return U;
    }

    public static boolean m1(int i2, Context context, boolean z2) {
        TypedValue l1 = l1(context, i2);
        return (l1 == null || l1.type != 18) ? z2 : l1.data != 0;
    }

    public static void n(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.F, i2, i3);
        boolean z2 = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        if (z2) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(com.omarea.vtools.R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                s(context, C, "Theme.MaterialComponents");
            }
        }
        s(context, B, "Theme.AppCompat");
    }

    public static File n0(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static int n1(Context context, int i2, int i3) {
        TypedValue l1 = l1(context, i2);
        return (l1 == null || l1.type != 16) ? i3 : l1.data;
    }

    public static void o(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static j91 o0(TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new j91(oo1.b(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int a2 = mo1.a(textView);
        int d2 = mo1.d(textView);
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i2 < 28 || (textView.getInputType() & 15) != 3) {
                boolean z2 = lo1.b(textView) == 1;
                switch (lo1.c(textView)) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z2) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(oo1.a(no1.a(lo1.d(textView)))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new j91(textPaint, textDirectionHeuristic, a2, d2);
    }

    public static TimeInterpolator o1(Context context, int i2, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String valueOf = String.valueOf(typedValue.string);
        if (!H0(valueOf, "cubic-bezier") && !H0(valueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!H0(valueOf, "cubic-bezier")) {
            if (H0(valueOf, "path")) {
                return r71.c(F(valueOf.substring(5, valueOf.length() - 1)));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
        }
        String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
        if (split.length == 4) {
            return r71.b(b0(split, 0), b0(split, 1), b0(split, 2), b0(split, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
    }

    public static final void p(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException(wk1.d("Expected positive parallelism level, but got ", i2).toString());
        }
    }

    public static ArrayList p0(Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < toolbar.getChildCount(); i2++) {
            View childAt = toolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static TypedValue p1(int i2, Context context, String str) {
        TypedValue l1 = l1(context, i2);
        if (l1 != null) {
            return l1;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i2)));
    }

    public static int q(Context context, String str) {
        int c2;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String d2 = yp.d(str);
        if (d2 != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (myUid2 != myUid || !x51.a(packageName2, packageName)) {
                c2 = yp.c((AppOpsManager) yp.a(context, AppOpsManager.class), d2, packageName);
            } else if (Build.VERSION.SDK_INT >= 29) {
                AppOpsManager c3 = zp.c(context);
                c2 = zp.a(c3, d2, Binder.getCallingUid(), packageName);
                if (c2 == 0) {
                    c2 = zp.a(c3, d2, myUid, zp.b(context));
                }
            } else {
                c2 = yp.c((AppOpsManager) yp.a(context, AppOpsManager.class), d2, packageName);
            }
            if (c2 != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static ArrayList q0(HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (String str : hashMap.keySet()) {
            String str2 = (String) hashMap.get(str);
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(str + "='" + str2.replaceAll("'", "'\\\\''") + "'");
        }
        return arrayList;
    }

    public static final void q1(ya0 ya0Var, kz kzVar, boolean z2) {
        Object g2 = ya0Var.g();
        Throwable c2 = ya0Var.c(g2);
        Object R2 = c2 != null ? xk1.R(c2) : ya0Var.d(g2);
        if (!z2) {
            kzVar.j(R2);
            return;
        }
        xk1.y(kzVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        wa0 wa0Var = (wa0) kzVar;
        kz kzVar2 = wa0Var.g;
        c00 h2 = kzVar2.h();
        Object P1 = xk1.P1(h2, wa0Var.i);
        sr1 K1 = P1 != xk1.x ? K1(kzVar2, h2, P1) : null;
        try {
            kzVar2.j(R2);
        } finally {
            if (K1 == null || K1.T()) {
                xk1.k1(h2, P1);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.getResourceId(0, -1) != (-1)) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void r(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.F, i2, i3);
        boolean z2 = false;
        if (!obtainStyledAttributes.getBoolean(2, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            for (int i4 : iArr2) {
                if (obtainStyledAttributes2.getResourceId(i4, -1) == -1) {
                    obtainStyledAttributes2.recycle();
                    break;
                }
            }
            obtainStyledAttributes2.recycle();
            z2 = true;
            obtainStyledAttributes.recycle();
            if (!z2) {
                throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
            }
        }
    }

    public static final void r0(c00 c00Var, Throwable th) {
        try {
            h00 h00Var = (h00) c00Var.g(mz.d);
            if (h00Var != null) {
                ((bm) h00Var).h(c00Var, th);
            } else {
                s0(c00Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                xk1.b(runtimeException, th);
                th = runtimeException;
            }
            s0(c00Var, th);
        }
    }

    public static Object r1(as0 as0Var) {
        sd0 sd0Var = sd0.c;
        Thread currentThread = Thread.currentThread();
        mz mzVar = mz.c;
        me0 a2 = bp1.a();
        c00 O2 = O(sd0Var, a2, true);
        j40 j40Var = za0.f763a;
        if (O2 != j40Var && O2.g(mzVar) == null) {
            O2 = O2.c(j40Var);
        }
        ys ysVar = new ys(O2, currentThread, a2);
        ysVar.S(1, ysVar, as0Var);
        me0 me0Var = ysVar.g;
        if (me0Var != null) {
            int i2 = me0.h;
            me0Var.n(false);
        }
        while (!Thread.interrupted()) {
            try {
                long o2 = me0Var != null ? me0Var.o() : Long.MAX_VALUE;
                if (!(ysVar.C() instanceof yu0)) {
                    if (me0Var != null) {
                        int i3 = me0.h;
                        me0Var.l(false);
                    }
                    Object O1 = xk1.O1(ysVar.C());
                    ix ixVar = O1 instanceof ix ? (ix) O1 : null;
                    if (ixVar == null) {
                        return O1;
                    }
                    throw ixVar.f263a;
                }
                LockSupport.parkNanos(ysVar, o2);
            } catch (Throwable th) {
                if (me0Var != null) {
                    int i4 = me0.h;
                    me0Var.l(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        ysVar.p(interruptedException);
        throw interruptedException;
    }

    public static void s(Context context, int[] iArr, String str) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (!obtainStyledAttributes.hasValue(i2)) {
                obtainStyledAttributes.recycle();
                throw new IllegalArgumentException(dl1.i("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        obtainStyledAttributes.recycle();
    }

    public static final void s0(c00 c00Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = i00.f231a.iterator();
        while (it.hasNext()) {
            try {
                ((bm) ((h00) it.next())).h(c00Var, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    xk1.b(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            xk1.b(th, new g50(c00Var));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static String s1(int i2) {
        switch (i2) {
            case 21:
                return "Android 5.0";
            case 22:
                return "Android 5.1";
            case 23:
                return "Android 6.0";
            case 24:
                return "Android 7.0";
            case 25:
                return "Android 7.1";
            case 26:
                return "Android 8.0";
            case 27:
                return "Android 8.1";
            case 28:
                return "Android 9";
            case 29:
                return "Android 10";
            case 30:
                return "Android 11";
            case 31:
                return "Android 12";
            case 32:
                return "Android 12L";
            case 33:
                return "Android 13";
            case 34:
                return "Android 14";
            case 35:
                return "Android 15";
            case 36:
                return "Android 16";
            case 37:
                return "Android 17";
            default:
                return dl1.f("SDK(", i2, ")");
        }
    }

    public static int t(int i2, int i3, int i4) {
        return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
    }

    public static boolean t0(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static void t1(TextView textView, int i2) {
        m(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            oo1.c(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = ko1.a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void u(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static int u0(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(wk1.d("type needs to be >= FIRST and <= LAST, type=", i2));
    }

    public static void u1(TextView textView, int i2) {
        m(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = ko1.a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void v(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void v0(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("kr-script-config", 0);
        w0(context, sharedPreferences.getString("executor", "kr-script/executor.sh"), sharedPreferences.getString("toolkitDir", "kr-script/toolkit"));
    }

    public static void v1(Outline outline, Path path) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            outline.setPath(path);
            return;
        }
        if (i2 >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    public static byte[] w(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static boolean w0(Context context, String str, String str2) {
        if (O) {
            return true;
        }
        if (str2 != null) {
            try {
                if (!str2.isEmpty()) {
                    Q = new ye0(context).c(str2);
                }
            } catch (Exception unused) {
                return false;
            }
        }
        String substring = str.startsWith("file:///android_asset/") ? str.substring(22) : str;
        InputStream open = context.getAssets().open(substring);
        int available = open.available();
        byte[] bArr = new byte[available];
        open.read(bArr, 0, available);
        String replaceAll = new String(bArr, Charset.defaultCharset()).replaceAll("\r", "");
        HashMap X = X(context);
        for (String str3 : X.keySet()) {
            String str4 = (String) X.get(str3);
            if (str4 == null) {
                str4 = "";
            }
            replaceAll = replaceAll.replace("$({" + str3 + "})", str4);
        }
        String d2 = sg0.d(context, substring);
        boolean i2 = sg0.i(context, substring, replaceAll.replace("$({EXECUTOR_PATH})", d2).getBytes(Charset.defaultCharset()));
        O = i2;
        if (i2) {
            P = d2;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("kr-script-config", 0).edit();
        if (!str.equals("kr-script/executor.sh")) {
            edit.putString("executor", str);
        }
        if (str2 != null && !str2.equals("kr-script/toolkit")) {
            edit.putString("toolkitDir", str2);
        }
        edit.apply();
        return O;
    }

    public static void w1(String str, String str2) {
        xk1.A(str, "prop");
        f30 f30Var = f30.f142a;
        xk1.g(f30.M("set-prop", str + ":" + str2, null), "error");
    }

    public static int x(rc1 rc1Var, n61 n61Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z2) {
        if (aVar.G() == 0 || rc1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return Math.abs(androidx.recyclerview.widget.a.Q(view) - androidx.recyclerview.widget.a.Q(view2)) + 1;
        }
        return Math.min(n61Var.j(), n61Var.d(view2) - n61Var.f(view));
    }

    public static int x0(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z2 = f5 > 0.008856452f;
        float f6 = z2 ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z2) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = k;
        return yw.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static void x1(Drawable drawable, int i2) {
        ib0.g(drawable, i2);
    }

    public static int y(rc1 rc1Var, n61 n61Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z2, boolean z3) {
        if (aVar.G() == 0 || rc1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z3 ? Math.max(0, (rc1Var.b() - Math.max(androidx.recyclerview.widget.a.Q(view), androidx.recyclerview.widget.a.Q(view2))) - 1) : Math.max(0, Math.min(androidx.recyclerview.widget.a.Q(view), androidx.recyclerview.widget.a.Q(view2)));
        if (z2) {
            return Math.round((max * (Math.abs(n61Var.d(view2) - n61Var.f(view)) / (Math.abs(androidx.recyclerview.widget.a.Q(view) - androidx.recyclerview.widget.a.Q(view2)) + 1))) + (n61Var.i() - n61Var.f(view)));
        }
        return max;
    }

    public static /* synthetic */ cb0 y0(lw0 lw0Var, boolean z2, pw0 pw0Var, int i2) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return ((uw0) lw0Var).G(z2, (i2 & 2) != 0, pw0Var);
    }

    public static void y1(Drawable drawable, ColorStateList colorStateList) {
        ib0.h(drawable, colorStateList);
    }

    public static int z(rc1 rc1Var, n61 n61Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z2) {
        if (aVar.G() == 0 || rc1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return rc1Var.b();
        }
        return (int) (((n61Var.d(view2) - n61Var.f(view)) / (Math.abs(androidx.recyclerview.widget.a.Q(view) - androidx.recyclerview.widget.a.Q(view2)) + 1)) * rc1Var.b());
    }

    public static final boolean z0(l00 l00Var) {
        lw0 lw0Var = (lw0) l00Var.b().g(mz.f);
        if (lw0Var != null) {
            return lw0Var.a();
        }
        return true;
    }

    public static void z1(Drawable drawable, PorterDuff.Mode mode) {
        ib0.i(drawable, mode);
    }

    public abstract View V0(int i2);

    public abstract boolean W0();
}
