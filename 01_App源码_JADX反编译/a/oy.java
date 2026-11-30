package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class oy {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f451a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        sparseIntArray.append(76, 25);
        sparseIntArray.append(77, 26);
        sparseIntArray.append(79, 29);
        sparseIntArray.append(80, 30);
        sparseIntArray.append(86, 36);
        sparseIntArray.append(85, 35);
        sparseIntArray.append(58, 4);
        sparseIntArray.append(57, 3);
        sparseIntArray.append(55, 1);
        sparseIntArray.append(94, 6);
        sparseIntArray.append(95, 7);
        sparseIntArray.append(65, 17);
        sparseIntArray.append(66, 18);
        sparseIntArray.append(67, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(81, 32);
        sparseIntArray.append(82, 33);
        sparseIntArray.append(64, 10);
        sparseIntArray.append(63, 9);
        sparseIntArray.append(98, 13);
        sparseIntArray.append(101, 16);
        sparseIntArray.append(99, 14);
        sparseIntArray.append(96, 11);
        sparseIntArray.append(100, 15);
        sparseIntArray.append(97, 12);
        sparseIntArray.append(89, 40);
        sparseIntArray.append(74, 39);
        sparseIntArray.append(73, 41);
        sparseIntArray.append(88, 42);
        sparseIntArray.append(72, 20);
        sparseIntArray.append(87, 37);
        sparseIntArray.append(62, 5);
        sparseIntArray.append(75, 82);
        sparseIntArray.append(84, 82);
        sparseIntArray.append(78, 82);
        sparseIntArray.append(56, 82);
        sparseIntArray.append(54, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(90, 54);
        sparseIntArray.append(68, 55);
        sparseIntArray.append(91, 56);
        sparseIntArray.append(69, 57);
        sparseIntArray.append(92, 58);
        sparseIntArray.append(70, 59);
        sparseIntArray.append(59, 61);
        sparseIntArray.append(61, 62);
        sparseIntArray.append(60, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(106, 65);
        sparseIntArray.append(33, 66);
        sparseIntArray.append(107, 67);
        sparseIntArray.append(103, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(102, 68);
        sparseIntArray.append(93, 69);
        sparseIntArray.append(71, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(104, 76);
        sparseIntArray.append(83, 77);
        sparseIntArray.append(108, 78);
        sparseIntArray.append(53, 80);
        sparseIntArray.append(52, 81);
    }

    public static int[] c(Barrier barrier, String str) {
        int i;
        HashMap hashMap;
        String[] split = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < split.length) {
            String trim = split[i2].trim();
            Object obj = null;
            try {
                i = za1.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((trim instanceof String) && (hashMap = constraintLayout.o) != null && hashMap.containsKey(trim)) {
                    obj = constraintLayout.o.get(trim);
                }
                if (obj != null && (obj instanceof Integer)) {
                    i = ((Integer) obj).intValue();
                }
            }
            iArr[i3] = i;
            i2++;
            i3++;
        }
        return i3 != split.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    public static jy d(Context context, AttributeSet attributeSet) {
        jy jyVar = new jy();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, eb1.f128a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            my myVar = jyVar.b;
            ly lyVar = jyVar.c;
            ny nyVar = jyVar.e;
            ky kyVar = jyVar.d;
            if (index != 1 && 23 != index && 24 != index) {
                lyVar.getClass();
                kyVar.getClass();
                myVar.getClass();
                nyVar.getClass();
            }
            SparseIntArray sparseIntArray = e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    kyVar.o = f(obtainStyledAttributes, index, kyVar.o);
                    break;
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                    kyVar.F = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.F);
                    break;
                case 3:
                    kyVar.n = f(obtainStyledAttributes, index, kyVar.n);
                    break;
                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    kyVar.m = f(obtainStyledAttributes, index, kyVar.m);
                    break;
                case 5:
                    kyVar.v = obtainStyledAttributes.getString(index);
                    break;
                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                    kyVar.z = obtainStyledAttributes.getDimensionPixelOffset(index, kyVar.z);
                    break;
                case 7:
                    kyVar.A = obtainStyledAttributes.getDimensionPixelOffset(index, kyVar.A);
                    break;
                case 8:
                    kyVar.G = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.G);
                    break;
                case 9:
                    kyVar.s = f(obtainStyledAttributes, index, kyVar.s);
                    break;
                case 10:
                    kyVar.r = f(obtainStyledAttributes, index, kyVar.r);
                    break;
                case 11:
                    kyVar.L = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.L);
                    break;
                case 12:
                    kyVar.M = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.M);
                    break;
                case 13:
                    kyVar.I = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.I);
                    break;
                case 14:
                    kyVar.K = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.K);
                    break;
                case 15:
                    kyVar.N = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.N);
                    break;
                case 16:
                    kyVar.J = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.J);
                    break;
                case 17:
                    kyVar.d = obtainStyledAttributes.getDimensionPixelOffset(index, kyVar.d);
                    break;
                case 18:
                    kyVar.e = obtainStyledAttributes.getDimensionPixelOffset(index, kyVar.e);
                    break;
                case 19:
                    kyVar.f = obtainStyledAttributes.getFloat(index, kyVar.f);
                    break;
                case 20:
                    kyVar.t = obtainStyledAttributes.getFloat(index, kyVar.t);
                    break;
                case 21:
                    kyVar.c = obtainStyledAttributes.getLayoutDimension(index, kyVar.c);
                    break;
                case 22:
                    myVar.f393a = d[obtainStyledAttributes.getInt(index, myVar.f393a)];
                    break;
                case 23:
                    kyVar.b = obtainStyledAttributes.getLayoutDimension(index, kyVar.b);
                    break;
                case 24:
                    kyVar.C = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.C);
                    break;
                case 25:
                    kyVar.g = f(obtainStyledAttributes, index, kyVar.g);
                    break;
                case 26:
                    kyVar.h = f(obtainStyledAttributes, index, kyVar.h);
                    break;
                case 27:
                    kyVar.B = obtainStyledAttributes.getInt(index, kyVar.B);
                    break;
                case 28:
                    kyVar.D = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.D);
                    break;
                case 29:
                    kyVar.i = f(obtainStyledAttributes, index, kyVar.i);
                    break;
                case 30:
                    kyVar.j = f(obtainStyledAttributes, index, kyVar.j);
                    break;
                case 31:
                    kyVar.H = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.H);
                    break;
                case 32:
                    kyVar.p = f(obtainStyledAttributes, index, kyVar.p);
                    break;
                case 33:
                    kyVar.q = f(obtainStyledAttributes, index, kyVar.q);
                    break;
                case 34:
                    kyVar.E = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.E);
                    break;
                case 35:
                    kyVar.l = f(obtainStyledAttributes, index, kyVar.l);
                    break;
                case 36:
                    kyVar.k = f(obtainStyledAttributes, index, kyVar.k);
                    break;
                case 37:
                    kyVar.u = obtainStyledAttributes.getFloat(index, kyVar.u);
                    break;
                case 38:
                    jyVar.f297a = obtainStyledAttributes.getResourceId(index, jyVar.f297a);
                    break;
                case 39:
                    kyVar.P = obtainStyledAttributes.getFloat(index, kyVar.P);
                    break;
                case 40:
                    kyVar.O = obtainStyledAttributes.getFloat(index, kyVar.O);
                    break;
                case 41:
                    kyVar.Q = obtainStyledAttributes.getInt(index, kyVar.Q);
                    break;
                case 42:
                    kyVar.R = obtainStyledAttributes.getInt(index, kyVar.R);
                    break;
                case 43:
                    myVar.c = obtainStyledAttributes.getFloat(index, myVar.c);
                    break;
                case 44:
                    nyVar.k = true;
                    nyVar.l = obtainStyledAttributes.getDimension(index, nyVar.l);
                    break;
                case 45:
                    nyVar.b = obtainStyledAttributes.getFloat(index, nyVar.b);
                    break;
                case 46:
                    nyVar.c = obtainStyledAttributes.getFloat(index, nyVar.c);
                    break;
                case 47:
                    nyVar.d = obtainStyledAttributes.getFloat(index, nyVar.d);
                    break;
                case 48:
                    nyVar.e = obtainStyledAttributes.getFloat(index, nyVar.e);
                    break;
                case 49:
                    nyVar.f = obtainStyledAttributes.getDimension(index, nyVar.f);
                    break;
                case 50:
                    nyVar.g = obtainStyledAttributes.getDimension(index, nyVar.g);
                    break;
                case 51:
                    nyVar.h = obtainStyledAttributes.getDimension(index, nyVar.h);
                    break;
                case 52:
                    nyVar.i = obtainStyledAttributes.getDimension(index, nyVar.i);
                    break;
                case 53:
                    nyVar.j = obtainStyledAttributes.getDimension(index, nyVar.j);
                    break;
                case 54:
                    kyVar.S = obtainStyledAttributes.getInt(index, kyVar.S);
                    break;
                case 55:
                    kyVar.T = obtainStyledAttributes.getInt(index, kyVar.T);
                    break;
                case 56:
                    kyVar.U = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.U);
                    break;
                case 57:
                    kyVar.V = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.V);
                    break;
                case 58:
                    kyVar.W = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.W);
                    break;
                case 59:
                    kyVar.X = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.X);
                    break;
                case 60:
                    nyVar.f425a = obtainStyledAttributes.getFloat(index, nyVar.f425a);
                    break;
                case 61:
                    kyVar.w = f(obtainStyledAttributes, index, kyVar.w);
                    break;
                case 62:
                    kyVar.x = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.x);
                    break;
                case 63:
                    kyVar.y = obtainStyledAttributes.getFloat(index, kyVar.y);
                    break;
                case 64:
                    lyVar.f365a = f(obtainStyledAttributes, index, lyVar.f365a);
                    break;
                case 65:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        lyVar.getClass();
                        break;
                    } else {
                        String str = q30.o[obtainStyledAttributes.getInteger(index, 0)];
                        lyVar.getClass();
                        break;
                    }
                case 66:
                    obtainStyledAttributes.getInt(index, 0);
                    lyVar.getClass();
                    break;
                case 67:
                    lyVar.d = obtainStyledAttributes.getFloat(index, lyVar.d);
                    break;
                case 68:
                    myVar.d = obtainStyledAttributes.getFloat(index, myVar.d);
                    break;
                case 69:
                    kyVar.Y = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    kyVar.Z = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    kyVar.a0 = obtainStyledAttributes.getInt(index, kyVar.a0);
                    break;
                case 73:
                    kyVar.b0 = obtainStyledAttributes.getDimensionPixelSize(index, kyVar.b0);
                    break;
                case 74:
                    kyVar.e0 = obtainStyledAttributes.getString(index);
                    break;
                case 75:
                    kyVar.i0 = obtainStyledAttributes.getBoolean(index, kyVar.i0);
                    break;
                case 76:
                    lyVar.b = obtainStyledAttributes.getInt(index, lyVar.b);
                    break;
                case 77:
                    kyVar.f0 = obtainStyledAttributes.getString(index);
                    break;
                case 78:
                    myVar.b = obtainStyledAttributes.getInt(index, myVar.b);
                    break;
                case 79:
                    lyVar.c = obtainStyledAttributes.getFloat(index, lyVar.c);
                    break;
                case 80:
                    kyVar.g0 = obtainStyledAttributes.getBoolean(index, kyVar.g0);
                    break;
                case 81:
                    kyVar.h0 = obtainStyledAttributes.getBoolean(index, kyVar.h0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
        obtainStyledAttributes.recycle();
        return jyVar;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    public final void a(ConstraintLayout constraintLayout) {
        ViewGroup viewGroup;
        int i;
        HashMap hashMap;
        String str;
        oy oyVar = this;
        ConstraintLayout constraintLayout2 = constraintLayout;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = oyVar.c;
        HashSet hashSet = new HashSet(hashMap2.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout2.getChildAt(i2);
            int id = childAt.getId();
            if (!hashMap2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = "UNKNOWN";
                }
                sb.append(str);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (oyVar.b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (hashMap2.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        jy jyVar = (jy) hashMap2.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            jyVar.d.c0 = 1;
                        }
                        int i3 = jyVar.d.c0;
                        if (i3 != -1 && i3 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            ky kyVar = jyVar.d;
                            barrier.setType(kyVar.a0);
                            barrier.setMargin(kyVar.b0);
                            barrier.setAllowsGoneWidget(kyVar.i0);
                            int[] iArr = kyVar.d0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str2 = kyVar.e0;
                                if (str2 != null) {
                                    int[] c = c(barrier, str2);
                                    kyVar.d0 = c;
                                    barrier.setReferencedIds(c);
                                }
                            }
                        }
                        fy fyVar = (fy) childAt.getLayoutParams();
                        fyVar.a();
                        jyVar.a(fyVar);
                        HashMap hashMap3 = jyVar.f;
                        Class<?> cls = childAt.getClass();
                        for (String str3 : hashMap3.keySet()) {
                            cy cyVar = (cy) hashMap3.get(str3);
                            String h = dl1.h("set", str3);
                            int i4 = childCount;
                            try {
                                switch (dl1.C(cyVar.f92a)) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        hashMap = hashMap3;
                                        Class<?>[] clsArr = new Class[1];
                                        try {
                                            clsArr[0] = Integer.TYPE;
                                            cls.getMethod(h, clsArr).invoke(childAt, Integer.valueOf(cyVar.b));
                                        } catch (IllegalAccessException e2) {
                                            e = e2;
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                            e.printStackTrace();
                                            childCount = i4;
                                            hashMap3 = hashMap;
                                        } catch (NoSuchMethodException e3) {
                                            e = e3;
                                            Log.e("TransitionLayout", e.getMessage());
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + h);
                                            childCount = i4;
                                            hashMap3 = hashMap;
                                        } catch (InvocationTargetException e4) {
                                            e = e4;
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                            e.printStackTrace();
                                            childCount = i4;
                                            hashMap3 = hashMap;
                                        }
                                    case 1:
                                        hashMap = hashMap3;
                                        cls.getMethod(h, Float.TYPE).invoke(childAt, Float.valueOf(cyVar.c));
                                        break;
                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                        hashMap = hashMap3;
                                        cls.getMethod(h, Integer.TYPE).invoke(childAt, Integer.valueOf(cyVar.f));
                                        break;
                                    case 3:
                                        hashMap = hashMap3;
                                        Method method = cls.getMethod(h, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(cyVar.f);
                                        method.invoke(childAt, colorDrawable);
                                        break;
                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                        hashMap = hashMap3;
                                        cls.getMethod(h, CharSequence.class).invoke(childAt, cyVar.d);
                                        break;
                                    case 5:
                                        hashMap = hashMap3;
                                        cls.getMethod(h, Boolean.TYPE).invoke(childAt, Boolean.valueOf(cyVar.e));
                                        break;
                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                        hashMap = hashMap3;
                                        try {
                                            cls.getMethod(h, Float.TYPE).invoke(childAt, Float.valueOf(cyVar.c));
                                        } catch (IllegalAccessException e5) {
                                            e = e5;
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                            e.printStackTrace();
                                            childCount = i4;
                                            hashMap3 = hashMap;
                                        } catch (NoSuchMethodException e6) {
                                            e = e6;
                                            Log.e("TransitionLayout", e.getMessage());
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + h);
                                            childCount = i4;
                                            hashMap3 = hashMap;
                                        } catch (InvocationTargetException e7) {
                                            e = e7;
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                            e.printStackTrace();
                                            childCount = i4;
                                            hashMap3 = hashMap;
                                        }
                                    default:
                                        hashMap = hashMap3;
                                        break;
                                }
                            } catch (IllegalAccessException e8) {
                                e = e8;
                                hashMap = hashMap3;
                            } catch (NoSuchMethodException e9) {
                                e = e9;
                                hashMap = hashMap3;
                            } catch (InvocationTargetException e10) {
                                e = e10;
                                hashMap = hashMap3;
                            }
                            childCount = i4;
                            hashMap3 = hashMap;
                        }
                        i = childCount;
                        childAt.setLayoutParams(fyVar);
                        my myVar = jyVar.b;
                        if (myVar.b == 0) {
                            childAt.setVisibility(myVar.f393a);
                        }
                        childAt.setAlpha(myVar.c);
                        ny nyVar = jyVar.e;
                        childAt.setRotation(nyVar.f425a);
                        childAt.setRotationX(nyVar.b);
                        childAt.setRotationY(nyVar.c);
                        childAt.setScaleX(nyVar.d);
                        childAt.setScaleY(nyVar.e);
                        if (!Float.isNaN(nyVar.f)) {
                            childAt.setPivotX(nyVar.f);
                        }
                        if (!Float.isNaN(nyVar.g)) {
                            childAt.setPivotY(nyVar.g);
                        }
                        childAt.setTranslationX(nyVar.h);
                        childAt.setTranslationY(nyVar.i);
                        childAt.setTranslationZ(nyVar.j);
                        if (nyVar.k) {
                            childAt.setElevation(nyVar.l);
                        }
                    } else {
                        i = childCount;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                    i2++;
                    oyVar = this;
                    constraintLayout2 = constraintLayout;
                    childCount = i;
                }
            }
            i = childCount;
            i2++;
            oyVar = this;
            constraintLayout2 = constraintLayout;
            childCount = i;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            jy jyVar2 = (jy) hashMap2.get(num);
            ky kyVar2 = jyVar2.d;
            int i5 = kyVar2.c0;
            if (i5 == -1) {
                viewGroup = constraintLayout;
            } else if (i5 != 1) {
                viewGroup = constraintLayout;
            } else {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = kyVar2.d0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str4 = kyVar2.e0;
                    if (str4 != null) {
                        int[] c2 = c(barrier2, str4);
                        kyVar2.d0 = c2;
                        barrier2.setReferencedIds(c2);
                    }
                }
                barrier2.setType(kyVar2.a0);
                barrier2.setMargin(kyVar2.b0);
                fy a2 = ConstraintLayout.a();
                barrier2.g();
                jyVar2.a(a2);
                viewGroup = constraintLayout;
                viewGroup.addView(barrier2, a2);
            }
            if (kyVar2.f335a) {
                vt0 vt0Var = new vt0(constraintLayout.getContext());
                vt0Var.setId(num.intValue());
                fy a3 = ConstraintLayout.a();
                jyVar2.a(a3);
                viewGroup.addView(vt0Var, a3);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        oy oyVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = oyVar.c;
        hashMap.clear();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            fy fyVar = (fy) childAt.getLayoutParams();
            int id = childAt.getId();
            if (oyVar.b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                hashMap.put(Integer.valueOf(id), new jy());
            }
            jy jyVar = (jy) hashMap.get(Integer.valueOf(id));
            HashMap hashMap2 = oyVar.f451a;
            HashMap hashMap3 = new HashMap();
            Class<?> cls = childAt.getClass();
            for (String str : hashMap2.keySet()) {
                cy cyVar = (cy) hashMap2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        hashMap3.put(str, new cy(cyVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        i = childCount;
                    } else {
                        i = childCount;
                        try {
                            hashMap3.put(str, new cy(cyVar, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                        } catch (IllegalAccessException e2) {
                            e = e2;
                            e.printStackTrace();
                            childCount = i;
                        } catch (NoSuchMethodException e3) {
                            e = e3;
                            e.printStackTrace();
                            childCount = i;
                        } catch (InvocationTargetException e4) {
                            e = e4;
                            e.printStackTrace();
                            childCount = i;
                        }
                    }
                } catch (IllegalAccessException e5) {
                    e = e5;
                    i = childCount;
                } catch (NoSuchMethodException e6) {
                    e = e6;
                    i = childCount;
                } catch (InvocationTargetException e7) {
                    e = e7;
                    i = childCount;
                }
                childCount = i;
            }
            int i3 = childCount;
            jyVar.f = hashMap3;
            jyVar.f297a = id;
            int i4 = fyVar.d;
            ky kyVar = jyVar.d;
            kyVar.g = i4;
            kyVar.h = fyVar.e;
            kyVar.i = fyVar.f;
            kyVar.j = fyVar.g;
            kyVar.k = fyVar.h;
            kyVar.l = fyVar.i;
            kyVar.m = fyVar.j;
            kyVar.n = fyVar.k;
            kyVar.o = fyVar.l;
            kyVar.p = fyVar.p;
            kyVar.q = fyVar.q;
            kyVar.r = fyVar.r;
            kyVar.s = fyVar.s;
            kyVar.t = fyVar.z;
            kyVar.u = fyVar.A;
            kyVar.v = fyVar.B;
            kyVar.w = fyVar.m;
            kyVar.x = fyVar.n;
            kyVar.y = fyVar.o;
            kyVar.z = fyVar.P;
            kyVar.A = fyVar.Q;
            kyVar.B = fyVar.R;
            kyVar.f = fyVar.c;
            kyVar.d = fyVar.f165a;
            kyVar.e = fyVar.b;
            kyVar.b = ((ViewGroup.MarginLayoutParams) fyVar).width;
            kyVar.c = ((ViewGroup.MarginLayoutParams) fyVar).height;
            kyVar.C = ((ViewGroup.MarginLayoutParams) fyVar).leftMargin;
            kyVar.D = ((ViewGroup.MarginLayoutParams) fyVar).rightMargin;
            kyVar.E = ((ViewGroup.MarginLayoutParams) fyVar).topMargin;
            kyVar.F = ((ViewGroup.MarginLayoutParams) fyVar).bottomMargin;
            kyVar.O = fyVar.E;
            kyVar.P = fyVar.D;
            kyVar.R = fyVar.G;
            kyVar.Q = fyVar.F;
            kyVar.g0 = fyVar.S;
            kyVar.h0 = fyVar.T;
            kyVar.S = fyVar.H;
            kyVar.T = fyVar.I;
            kyVar.U = fyVar.L;
            kyVar.V = fyVar.M;
            kyVar.W = fyVar.J;
            kyVar.X = fyVar.K;
            kyVar.Y = fyVar.N;
            kyVar.Z = fyVar.O;
            kyVar.f0 = fyVar.U;
            kyVar.J = fyVar.u;
            kyVar.L = fyVar.w;
            kyVar.I = fyVar.t;
            kyVar.K = fyVar.v;
            kyVar.N = fyVar.x;
            kyVar.M = fyVar.y;
            kyVar.G = fyVar.getMarginEnd();
            kyVar.H = fyVar.getMarginStart();
            int visibility = childAt.getVisibility();
            my myVar = jyVar.b;
            myVar.f393a = visibility;
            myVar.c = childAt.getAlpha();
            float rotation = childAt.getRotation();
            ny nyVar = jyVar.e;
            nyVar.f425a = rotation;
            nyVar.b = childAt.getRotationX();
            nyVar.c = childAt.getRotationY();
            nyVar.d = childAt.getScaleX();
            nyVar.e = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                nyVar.f = pivotX;
                nyVar.g = pivotY;
            }
            nyVar.h = childAt.getTranslationX();
            nyVar.i = childAt.getTranslationY();
            nyVar.j = childAt.getTranslationZ();
            if (nyVar.k) {
                nyVar.l = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                kyVar.i0 = barrier.k.g0;
                kyVar.d0 = barrier.getReferencedIds();
                kyVar.a0 = barrier.getType();
                kyVar.b0 = barrier.getMargin();
            }
            i2++;
            oyVar = this;
            childCount = i3;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    jy d2 = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        d2.d.f335a = true;
                    }
                    this.c.put(Integer.valueOf(d2.f297a), d2);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }
}
