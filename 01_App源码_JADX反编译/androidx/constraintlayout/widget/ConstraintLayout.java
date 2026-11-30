package androidx.constraintlayout.widget;

import a.dy;
import a.eb1;
import a.ew1;
import a.ey;
import a.fu0;
import a.fy;
import a.gy;
import a.hu0;
import a.hy;
import a.iy;
import a.ku0;
import a.oy;
import a.ps1;
import a.py;
import a.ql;
import a.qy;
import a.ru;
import a.rv0;
import a.ry;
import a.uk0;
import a.va0;
import a.vt0;
import a.wt0;
import a.xt0;
import a.y40;
import a.yy0;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public final SparseArray c;
    public final ArrayList d;
    public final qy e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public int k;
    public oy l;
    public iy m;
    public int n;
    public HashMap o;
    public final SparseArray p;
    public final gy q;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new SparseArray();
        this.d = new ArrayList(4);
        this.e = new qy();
        this.f = 0;
        this.g = 0;
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.j = true;
        this.k = 263;
        this.l = null;
        this.m = null;
        this.n = -1;
        this.o = new HashMap();
        this.p = new SparseArray();
        this.q = new gy(this);
        c(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new SparseArray();
        this.d = new ArrayList(4);
        this.e = new qy();
        this.f = 0;
        this.g = 0;
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.j = true;
        this.k = 263;
        this.l = null;
        this.m = null;
        this.n = -1;
        this.o = new HashMap();
        this.p = new SparseArray();
        this.q = new gy(this);
        c(attributeSet, i);
    }

    public static fy a() {
        fy fyVar = new fy(-2, -2);
        fyVar.f165a = -1;
        fyVar.b = -1;
        fyVar.c = -1.0f;
        fyVar.d = -1;
        fyVar.e = -1;
        fyVar.f = -1;
        fyVar.g = -1;
        fyVar.h = -1;
        fyVar.i = -1;
        fyVar.j = -1;
        fyVar.k = -1;
        fyVar.l = -1;
        fyVar.m = -1;
        fyVar.n = 0;
        fyVar.o = 0.0f;
        fyVar.p = -1;
        fyVar.q = -1;
        fyVar.r = -1;
        fyVar.s = -1;
        fyVar.t = -1;
        fyVar.u = -1;
        fyVar.v = -1;
        fyVar.w = -1;
        fyVar.x = -1;
        fyVar.y = -1;
        fyVar.z = 0.5f;
        fyVar.A = 0.5f;
        fyVar.B = null;
        fyVar.C = 1;
        fyVar.D = -1.0f;
        fyVar.E = -1.0f;
        fyVar.F = 0;
        fyVar.G = 0;
        fyVar.H = 0;
        fyVar.I = 0;
        fyVar.J = 0;
        fyVar.K = 0;
        fyVar.L = 0;
        fyVar.M = 0;
        fyVar.N = 1.0f;
        fyVar.O = 1.0f;
        fyVar.P = -1;
        fyVar.Q = -1;
        fyVar.R = -1;
        fyVar.S = false;
        fyVar.T = false;
        fyVar.U = null;
        fyVar.V = true;
        fyVar.W = true;
        fyVar.X = false;
        fyVar.Y = false;
        fyVar.Z = false;
        fyVar.a0 = -1;
        fyVar.b0 = -1;
        fyVar.c0 = -1;
        fyVar.d0 = -1;
        fyVar.e0 = -1;
        fyVar.f0 = -1;
        fyVar.g0 = 0.5f;
        fyVar.k0 = new py();
        return fyVar;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }

    public final py b(View view) {
        if (view == this) {
            return this.e;
        }
        if (view == null) {
            return null;
        }
        return ((fy) view.getLayoutParams()).k0;
    }

    public final void c(AttributeSet attributeSet, int i) {
        qy qyVar = this.e;
        qyVar.U = this;
        gy gyVar = this.q;
        qyVar.g0 = gyVar;
        qyVar.f0.f = gyVar;
        this.c.put(getId(), this);
        this.l = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, eb1.b, i, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 9) {
                    this.f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == 10) {
                    this.g = obtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 7) {
                    this.h = obtainStyledAttributes.getDimensionPixelOffset(index, this.h);
                } else if (index == 8) {
                    this.i = obtainStyledAttributes.getDimensionPixelOffset(index, this.i);
                } else if (index == 89) {
                    this.k = obtainStyledAttributes.getInt(index, this.k);
                } else if (index == 38) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            d(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.m = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        oy oyVar = new oy();
                        this.l = oyVar;
                        oyVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.l = null;
                    }
                    this.n = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        int i3 = this.k;
        qyVar.p0 = i3;
        yy0.p = (i3 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof fy;
    }

    public final void d(int i) {
        char c;
        Context context = getContext();
        iy iyVar = new iy();
        iyVar.f265a = new SparseArray();
        iyVar.b = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            rv0 rv0Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    if (c != 0 && c != 1) {
                        if (c == 2) {
                            rv0Var = new rv0(context, xml);
                            iyVar.f265a.put(rv0Var.c, rv0Var);
                        } else if (c == 3) {
                            hy hyVar = new hy(context, xml);
                            if (rv0Var != null) {
                                ((ArrayList) rv0Var.e).add(hyVar);
                            }
                        } else if (c != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            iyVar.a(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
        this.m = iyVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((dy) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i3;
                        float f2 = i4;
                        float f3 = i3 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i4 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public final void e(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        gy gyVar = this.q;
        int i5 = gyVar.e;
        int resolveSizeAndState = View.resolveSizeAndState(i3 + gyVar.d, i, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int min = Math.min(this.h, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.i, resolveSizeAndState2);
        if (z) {
            min |= 16777216;
        }
        if (z2) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
    }

    public final void f(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.o == null) {
                this.o = new HashMap();
            }
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.o.put(str, Integer.valueOf(num.intValue()));
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.j = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        int i;
        Context context = getContext();
        fy fyVar = new fy(context, attributeSet);
        fyVar.f165a = -1;
        fyVar.b = -1;
        fyVar.c = -1.0f;
        fyVar.d = -1;
        fyVar.e = -1;
        fyVar.f = -1;
        fyVar.g = -1;
        fyVar.h = -1;
        fyVar.i = -1;
        fyVar.j = -1;
        fyVar.k = -1;
        fyVar.l = -1;
        fyVar.m = -1;
        fyVar.n = 0;
        fyVar.o = 0.0f;
        fyVar.p = -1;
        fyVar.q = -1;
        fyVar.r = -1;
        fyVar.s = -1;
        fyVar.t = -1;
        fyVar.u = -1;
        fyVar.v = -1;
        fyVar.w = -1;
        fyVar.x = -1;
        fyVar.y = -1;
        fyVar.z = 0.5f;
        fyVar.A = 0.5f;
        fyVar.B = null;
        fyVar.C = 1;
        fyVar.D = -1.0f;
        fyVar.E = -1.0f;
        fyVar.F = 0;
        fyVar.G = 0;
        fyVar.H = 0;
        fyVar.I = 0;
        fyVar.J = 0;
        fyVar.K = 0;
        fyVar.L = 0;
        fyVar.M = 0;
        fyVar.N = 1.0f;
        fyVar.O = 1.0f;
        fyVar.P = -1;
        fyVar.Q = -1;
        fyVar.R = -1;
        fyVar.S = false;
        fyVar.T = false;
        fyVar.U = null;
        fyVar.V = true;
        fyVar.W = true;
        fyVar.X = false;
        fyVar.Y = false;
        fyVar.Z = false;
        fyVar.a0 = -1;
        fyVar.b0 = -1;
        fyVar.c0 = -1;
        fyVar.d0 = -1;
        fyVar.e0 = -1;
        fyVar.f0 = -1;
        fyVar.g0 = 0.5f;
        fyVar.k0 = new py();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, eb1.b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            int i3 = ey.f141a.get(index);
            switch (i3) {
                case 1:
                    fyVar.R = obtainStyledAttributes.getInt(index, fyVar.R);
                    break;
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                    int resourceId = obtainStyledAttributes.getResourceId(index, fyVar.m);
                    fyVar.m = resourceId;
                    if (resourceId == -1) {
                        fyVar.m = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    fyVar.n = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.n);
                    break;
                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    float f = obtainStyledAttributes.getFloat(index, fyVar.o) % 360.0f;
                    fyVar.o = f;
                    if (f < 0.0f) {
                        fyVar.o = (360.0f - f) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    fyVar.f165a = obtainStyledAttributes.getDimensionPixelOffset(index, fyVar.f165a);
                    break;
                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                    fyVar.b = obtainStyledAttributes.getDimensionPixelOffset(index, fyVar.b);
                    break;
                case 7:
                    fyVar.c = obtainStyledAttributes.getFloat(index, fyVar.c);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, fyVar.d);
                    fyVar.d = resourceId2;
                    if (resourceId2 == -1) {
                        fyVar.d = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, fyVar.e);
                    fyVar.e = resourceId3;
                    if (resourceId3 == -1) {
                        fyVar.e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, fyVar.f);
                    fyVar.f = resourceId4;
                    if (resourceId4 == -1) {
                        fyVar.f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, fyVar.g);
                    fyVar.g = resourceId5;
                    if (resourceId5 == -1) {
                        fyVar.g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, fyVar.h);
                    fyVar.h = resourceId6;
                    if (resourceId6 == -1) {
                        fyVar.h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, fyVar.i);
                    fyVar.i = resourceId7;
                    if (resourceId7 == -1) {
                        fyVar.i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, fyVar.j);
                    fyVar.j = resourceId8;
                    if (resourceId8 == -1) {
                        fyVar.j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, fyVar.k);
                    fyVar.k = resourceId9;
                    if (resourceId9 == -1) {
                        fyVar.k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, fyVar.l);
                    fyVar.l = resourceId10;
                    if (resourceId10 == -1) {
                        fyVar.l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, fyVar.p);
                    fyVar.p = resourceId11;
                    if (resourceId11 == -1) {
                        fyVar.p = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, fyVar.q);
                    fyVar.q = resourceId12;
                    if (resourceId12 == -1) {
                        fyVar.q = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, fyVar.r);
                    fyVar.r = resourceId13;
                    if (resourceId13 == -1) {
                        fyVar.r = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, fyVar.s);
                    fyVar.s = resourceId14;
                    if (resourceId14 == -1) {
                        fyVar.s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    fyVar.t = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.t);
                    break;
                case 22:
                    fyVar.u = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.u);
                    break;
                case 23:
                    fyVar.v = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.v);
                    break;
                case 24:
                    fyVar.w = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.w);
                    break;
                case 25:
                    fyVar.x = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.x);
                    break;
                case 26:
                    fyVar.y = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.y);
                    break;
                case 27:
                    fyVar.S = obtainStyledAttributes.getBoolean(index, fyVar.S);
                    break;
                case 28:
                    fyVar.T = obtainStyledAttributes.getBoolean(index, fyVar.T);
                    break;
                case 29:
                    fyVar.z = obtainStyledAttributes.getFloat(index, fyVar.z);
                    break;
                case 30:
                    fyVar.A = obtainStyledAttributes.getFloat(index, fyVar.A);
                    break;
                case 31:
                    int i4 = obtainStyledAttributes.getInt(index, 0);
                    fyVar.H = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 32:
                    int i5 = obtainStyledAttributes.getInt(index, 0);
                    fyVar.I = i5;
                    if (i5 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 33:
                    try {
                        fyVar.J = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.J);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, fyVar.J) == -2) {
                            fyVar.J = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        fyVar.L = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.L);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, fyVar.L) == -2) {
                            fyVar.L = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    fyVar.N = Math.max(0.0f, obtainStyledAttributes.getFloat(index, fyVar.N));
                    fyVar.H = 2;
                    break;
                case 36:
                    try {
                        fyVar.K = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.K);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, fyVar.K) == -2) {
                            fyVar.K = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        fyVar.M = obtainStyledAttributes.getDimensionPixelSize(index, fyVar.M);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, fyVar.M) == -2) {
                            fyVar.M = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    fyVar.O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, fyVar.O));
                    fyVar.I = 2;
                    break;
                default:
                    switch (i3) {
                        case 44:
                            String string = obtainStyledAttributes.getString(index);
                            fyVar.B = string;
                            fyVar.C = -1;
                            if (string != null) {
                                int length = string.length();
                                int indexOf = fyVar.B.indexOf(44);
                                if (indexOf <= 0 || indexOf >= length - 1) {
                                    i = 0;
                                } else {
                                    String substring = fyVar.B.substring(0, indexOf);
                                    if (substring.equalsIgnoreCase("W")) {
                                        fyVar.C = 0;
                                    } else if (substring.equalsIgnoreCase("H")) {
                                        fyVar.C = 1;
                                    }
                                    i = indexOf + 1;
                                }
                                int indexOf2 = fyVar.B.indexOf(58);
                                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                    String substring2 = fyVar.B.substring(i);
                                    if (substring2.length() > 0) {
                                        Float.parseFloat(substring2);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    String substring3 = fyVar.B.substring(i, indexOf2);
                                    String substring4 = fyVar.B.substring(indexOf2 + 1);
                                    if (substring3.length() > 0 && substring4.length() > 0) {
                                        try {
                                            float parseFloat = Float.parseFloat(substring3);
                                            float parseFloat2 = Float.parseFloat(substring4);
                                            if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                                if (fyVar.C == 1) {
                                                    Math.abs(parseFloat2 / parseFloat);
                                                    break;
                                                } else {
                                                    Math.abs(parseFloat / parseFloat2);
                                                    break;
                                                }
                                            }
                                        } catch (NumberFormatException unused5) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                break;
                            }
                            break;
                        case 45:
                            fyVar.D = obtainStyledAttributes.getFloat(index, fyVar.D);
                            break;
                        case 46:
                            fyVar.E = obtainStyledAttributes.getFloat(index, fyVar.E);
                            break;
                        case 47:
                            fyVar.F = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            fyVar.G = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            fyVar.P = obtainStyledAttributes.getDimensionPixelOffset(index, fyVar.P);
                            break;
                        case 50:
                            fyVar.Q = obtainStyledAttributes.getDimensionPixelOffset(index, fyVar.Q);
                            break;
                        case 51:
                            fyVar.U = obtainStyledAttributes.getString(index);
                            break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
        fyVar.a();
        return fyVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        fy fyVar = new fy(layoutParams);
        fyVar.f165a = -1;
        fyVar.b = -1;
        fyVar.c = -1.0f;
        fyVar.d = -1;
        fyVar.e = -1;
        fyVar.f = -1;
        fyVar.g = -1;
        fyVar.h = -1;
        fyVar.i = -1;
        fyVar.j = -1;
        fyVar.k = -1;
        fyVar.l = -1;
        fyVar.m = -1;
        fyVar.n = 0;
        fyVar.o = 0.0f;
        fyVar.p = -1;
        fyVar.q = -1;
        fyVar.r = -1;
        fyVar.s = -1;
        fyVar.t = -1;
        fyVar.u = -1;
        fyVar.v = -1;
        fyVar.w = -1;
        fyVar.x = -1;
        fyVar.y = -1;
        fyVar.z = 0.5f;
        fyVar.A = 0.5f;
        fyVar.B = null;
        fyVar.C = 1;
        fyVar.D = -1.0f;
        fyVar.E = -1.0f;
        fyVar.F = 0;
        fyVar.G = 0;
        fyVar.H = 0;
        fyVar.I = 0;
        fyVar.J = 0;
        fyVar.K = 0;
        fyVar.L = 0;
        fyVar.M = 0;
        fyVar.N = 1.0f;
        fyVar.O = 1.0f;
        fyVar.P = -1;
        fyVar.Q = -1;
        fyVar.R = -1;
        fyVar.S = false;
        fyVar.T = false;
        fyVar.U = null;
        fyVar.V = true;
        fyVar.W = true;
        fyVar.X = false;
        fyVar.Y = false;
        fyVar.Z = false;
        fyVar.a0 = -1;
        fyVar.b0 = -1;
        fyVar.c0 = -1;
        fyVar.d0 = -1;
        fyVar.e0 = -1;
        fyVar.f0 = -1;
        fyVar.g0 = 0.5f;
        fyVar.k0 = new py();
        return fyVar;
    }

    public int getMaxHeight() {
        return this.i;
    }

    public int getMaxWidth() {
        return this.h;
    }

    public int getMinHeight() {
        return this.g;
    }

    public int getMinWidth() {
        return this.f;
    }

    public int getOptimizationLevel() {
        return this.e.p0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            fy fyVar = (fy) childAt.getLayoutParams();
            py pyVar = fyVar.k0;
            if (childAt.getVisibility() != 8 || fyVar.Y || fyVar.Z || isInEditMode) {
                int n = pyVar.n();
                int o = pyVar.o();
                childAt.layout(n, o, pyVar.m() + n, pyVar.j() + o);
            }
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((dy) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:590:0x0c4e, code lost:
    
        if (r0 != false) goto L652;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0777 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0c5c  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0c5f  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0686  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int max;
        int i3;
        int max2;
        int i4;
        int m;
        y40 y40Var;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        boolean z3;
        int i7;
        ql qlVar;
        qy qyVar;
        gy gyVar;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        ql qlVar2;
        int size;
        boolean z5;
        int i12;
        int i13;
        gy gyVar2;
        int i14;
        gy gyVar3;
        ql qlVar3;
        int i15;
        int i16;
        int i17;
        boolean z6;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z7;
        Iterator it;
        Iterator it2;
        boolean z8;
        boolean z9;
        boolean z10;
        int i24;
        Object obj;
        int i25;
        int i26;
        SparseArray sparseArray;
        int i27;
        float f;
        py pyVar;
        int i28;
        int i29;
        py pyVar2;
        int i30;
        py pyVar3;
        int i31;
        py pyVar4;
        int i32;
        int i33;
        SparseArray sparseArray2;
        float f2;
        float f3;
        int i34;
        int i35;
        int i36;
        int i37;
        float parseFloat;
        int i38;
        int i39;
        String resourceName;
        int id;
        View view;
        py pyVar5;
        int i40 = 0;
        int i41 = 1;
        boolean z11 = (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
        qy qyVar2 = this.e;
        qyVar2.h0 = z11;
        if (this.j) {
            this.j = false;
            int childCount = getChildCount();
            int i42 = 0;
            while (true) {
                if (i42 >= childCount) {
                    z10 = false;
                    break;
                } else {
                    if (getChildAt(i42).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i42++;
                }
            }
            if (z10) {
                boolean isInEditMode = isInEditMode();
                int childCount2 = getChildCount();
                for (int i43 = 0; i43 < childCount2; i43++) {
                    py b = b(getChildAt(i43));
                    if (b != null) {
                        b.t();
                    }
                }
                SparseArray sparseArray3 = this.c;
                Object obj2 = null;
                if (isInEditMode) {
                    for (int i44 = 0; i44 < childCount2; i44++) {
                        View childAt = getChildAt(i44);
                        try {
                            resourceName = getResources().getResourceName(childAt.getId());
                            f(resourceName, Integer.valueOf(childAt.getId()));
                            int indexOf = resourceName.indexOf(47);
                            if (indexOf != -1) {
                                resourceName = resourceName.substring(indexOf + 1);
                            }
                            id = childAt.getId();
                        } catch (Resources.NotFoundException unused) {
                        }
                        if (id != 0) {
                            View view2 = (View) sparseArray3.get(id);
                            if (view2 == null) {
                                view = findViewById(id);
                                if (view != null && view != this && view.getParent() == this) {
                                    onViewAdded(view);
                                }
                            } else {
                                view = view2;
                            }
                            if (view != this) {
                                pyVar5 = view == null ? null : ((fy) view.getLayoutParams()).k0;
                                pyVar5.W = resourceName;
                            }
                        }
                        pyVar5 = qyVar2;
                        pyVar5.W = resourceName;
                    }
                }
                if (this.n != -1) {
                    for (int i45 = 0; i45 < childCount2; i45++) {
                        getChildAt(i45).getId();
                    }
                }
                oy oyVar = this.l;
                if (oyVar != null) {
                    oyVar.a(this);
                }
                qyVar2.d0.clear();
                ArrayList arrayList = this.d;
                int size2 = arrayList.size();
                if (size2 > 0) {
                    int i46 = 0;
                    while (i46 < size2) {
                        dy dyVar = (dy) arrayList.get(i46);
                        if (dyVar.isInEditMode()) {
                            dyVar.setIds(dyVar.g);
                        }
                        hu0 hu0Var = dyVar.f;
                        if (hu0Var != null) {
                            hu0Var.e0 = i40;
                            Arrays.fill(hu0Var.d0, obj2);
                            int i47 = i40;
                            while (i47 < dyVar.d) {
                                int i48 = dyVar.c[i47];
                                View view3 = (View) this.c.get(i48);
                                if (view3 == null) {
                                    Integer valueOf = Integer.valueOf(i48);
                                    HashMap hashMap = dyVar.h;
                                    String str = (String) hashMap.get(valueOf);
                                    int d = dyVar.d(this, str);
                                    if (d != 0) {
                                        dyVar.c[i47] = d;
                                        hashMap.put(Integer.valueOf(d), str);
                                        view3 = (View) this.c.get(d);
                                    }
                                }
                                if (view3 != null) {
                                    hu0 hu0Var2 = dyVar.f;
                                    py b2 = b(view3);
                                    hu0Var2.getClass();
                                    if (b2 != hu0Var2 && b2 != null) {
                                        int i49 = hu0Var2.e0 + i41;
                                        py[] pyVarArr = hu0Var2.d0;
                                        if (i49 > pyVarArr.length) {
                                            hu0Var2.d0 = (py[]) Arrays.copyOf(pyVarArr, pyVarArr.length * 2);
                                        }
                                        py[] pyVarArr2 = hu0Var2.d0;
                                        int i50 = hu0Var2.e0;
                                        pyVarArr2[i50] = b2;
                                        hu0Var2.e0 = i50 + 1;
                                    }
                                }
                                i47++;
                                i41 = 1;
                            }
                            dyVar.f.a();
                        }
                        i46++;
                        i40 = 0;
                        i41 = 1;
                        obj2 = null;
                    }
                }
                for (int i51 = 0; i51 < childCount2; i51++) {
                    getChildAt(i51);
                }
                SparseArray sparseArray4 = this.p;
                sparseArray4.clear();
                sparseArray4.put(0, qyVar2);
                sparseArray4.put(getId(), qyVar2);
                for (int i52 = 0; i52 < childCount2; i52++) {
                    View childAt2 = getChildAt(i52);
                    sparseArray4.put(childAt2.getId(), b(childAt2));
                }
                int i53 = 0;
                while (i53 < childCount2) {
                    View childAt3 = getChildAt(i53);
                    py b3 = b(childAt3);
                    if (b3 == null) {
                        sparseArray2 = sparseArray3;
                        i25 = childCount2;
                    } else {
                        fy fyVar = (fy) childAt3.getLayoutParams();
                        qyVar2.d0.add(b3);
                        py pyVar6 = b3.I;
                        if (pyVar6 != null) {
                            ((qy) pyVar6).d0.remove(b3);
                            obj = null;
                            b3.I = null;
                        } else {
                            obj = null;
                        }
                        b3.I = qyVar2;
                        fyVar.a();
                        b3.V = childAt3.getVisibility();
                        b3.U = childAt3;
                        if (childAt3 instanceof dy) {
                            ((dy) childAt3).f(b3, qyVar2.h0);
                        }
                        if (fyVar.Y) {
                            wt0 wt0Var = (wt0) b3;
                            int i54 = fyVar.h0;
                            int i55 = fyVar.i0;
                            float f4 = fyVar.j0;
                            if (f4 != -1.0f) {
                                if (f4 > -1.0f) {
                                    wt0Var.d0 = f4;
                                    wt0Var.e0 = -1;
                                    wt0Var.f0 = -1;
                                }
                            } else if (i54 != -1) {
                                if (i54 > -1) {
                                    wt0Var.d0 = -1.0f;
                                    wt0Var.e0 = i54;
                                    wt0Var.f0 = -1;
                                }
                            } else if (i55 != -1 && i55 > -1) {
                                wt0Var.d0 = -1.0f;
                                wt0Var.e0 = -1;
                                wt0Var.f0 = i55;
                            }
                            sparseArray2 = sparseArray3;
                            i25 = childCount2;
                        } else {
                            int i56 = fyVar.a0;
                            int i57 = fyVar.b0;
                            int i58 = fyVar.c0;
                            int i59 = fyVar.d0;
                            int i60 = fyVar.e0;
                            int i61 = fyVar.f0;
                            i25 = childCount2;
                            float f5 = fyVar.g0;
                            int i62 = fyVar.m;
                            if (i62 != -1) {
                                py pyVar7 = (py) sparseArray4.get(i62);
                                if (pyVar7 != null) {
                                    float f6 = fyVar.o;
                                    b3.p(7, pyVar7, 7, fyVar.n, 0);
                                    b3.v = f6;
                                }
                                sparseArray2 = sparseArray3;
                                i26 = -1;
                                i33 = 3;
                                i28 = 2;
                            } else {
                                if (i56 != -1) {
                                    py pyVar8 = (py) sparseArray4.get(i56);
                                    if (pyVar8 != null) {
                                        b3.p(2, pyVar8, 2, ((ViewGroup.MarginLayoutParams) fyVar).leftMargin, i60);
                                    }
                                    sparseArray = sparseArray3;
                                    i27 = i59;
                                    f = f5;
                                    i26 = -1;
                                } else {
                                    i26 = -1;
                                    if (i57 == -1 || (pyVar = (py) sparseArray4.get(i57)) == null) {
                                        sparseArray = sparseArray3;
                                        i27 = i59;
                                        f = f5;
                                    } else {
                                        sparseArray = sparseArray3;
                                        i28 = 2;
                                        f = f5;
                                        i29 = 3;
                                        i27 = i59;
                                        b3.p(2, pyVar, 4, ((ViewGroup.MarginLayoutParams) fyVar).leftMargin, i60);
                                        if (i58 == i26) {
                                            py pyVar9 = (py) sparseArray4.get(i58);
                                            if (pyVar9 != null) {
                                                b3.p(4, pyVar9, i28, ((ViewGroup.MarginLayoutParams) fyVar).rightMargin, i61);
                                            }
                                        } else {
                                            int i63 = i27;
                                            if (i63 != i26 && (pyVar2 = (py) sparseArray4.get(i63)) != null) {
                                                b3.p(4, pyVar2, 4, ((ViewGroup.MarginLayoutParams) fyVar).rightMargin, i61);
                                            }
                                        }
                                        i30 = fyVar.h;
                                        if (i30 == i26) {
                                            py pyVar10 = (py) sparseArray4.get(i30);
                                            if (pyVar10 != null) {
                                                b3.p(i29, pyVar10, i29, ((ViewGroup.MarginLayoutParams) fyVar).topMargin, fyVar.u);
                                            }
                                        } else {
                                            int i64 = fyVar.i;
                                            if (i64 != i26 && (pyVar3 = (py) sparseArray4.get(i64)) != null) {
                                                b3.p(i29, pyVar3, 5, ((ViewGroup.MarginLayoutParams) fyVar).topMargin, fyVar.u);
                                            }
                                        }
                                        i31 = fyVar.j;
                                        if (i31 == i26) {
                                            py pyVar11 = (py) sparseArray4.get(i31);
                                            if (pyVar11 != null) {
                                                b3.p(5, pyVar11, i29, ((ViewGroup.MarginLayoutParams) fyVar).bottomMargin, fyVar.w);
                                            }
                                        } else {
                                            int i65 = fyVar.k;
                                            if (i65 != i26 && (pyVar4 = (py) sparseArray4.get(i65)) != null) {
                                                b3.p(5, pyVar4, 5, ((ViewGroup.MarginLayoutParams) fyVar).bottomMargin, fyVar.w);
                                            }
                                        }
                                        i32 = fyVar.l;
                                        if (i32 == i26) {
                                            sparseArray2 = sparseArray;
                                            View view4 = (View) sparseArray2.get(i32);
                                            py pyVar12 = (py) sparseArray4.get(fyVar.l);
                                            if (pyVar12 == null || view4 == null || !(view4.getLayoutParams() instanceof fy)) {
                                                i33 = i29;
                                            } else {
                                                fy fyVar2 = (fy) view4.getLayoutParams();
                                                fyVar.X = true;
                                                fyVar2.X = true;
                                                b3.h(6).b(pyVar12.h(6), 0, i26, true);
                                                b3.w = true;
                                                fyVar2.k0.w = true;
                                                i33 = i29;
                                                b3.h(i33).h();
                                                b3.h(5).h();
                                            }
                                        } else {
                                            i33 = i29;
                                            sparseArray2 = sparseArray;
                                        }
                                        f2 = f;
                                        if (f2 >= 0.0f) {
                                            b3.S = f2;
                                        }
                                        f3 = fyVar.A;
                                        if (f3 >= 0.0f) {
                                            b3.T = f3;
                                        }
                                    }
                                }
                                i28 = 2;
                                i29 = 3;
                                if (i58 == i26) {
                                }
                                i30 = fyVar.h;
                                if (i30 == i26) {
                                }
                                i31 = fyVar.j;
                                if (i31 == i26) {
                                }
                                i32 = fyVar.l;
                                if (i32 == i26) {
                                }
                                f2 = f;
                                if (f2 >= 0.0f) {
                                }
                                f3 = fyVar.A;
                                if (f3 >= 0.0f) {
                                }
                            }
                            if (isInEditMode && ((i39 = fyVar.P) != i26 || fyVar.Q != i26)) {
                                int i66 = fyVar.Q;
                                b3.N = i39;
                                b3.O = i66;
                            }
                            if (fyVar.V) {
                                i34 = 3;
                                i35 = 4;
                                b3.x(1);
                                b3.z(((ViewGroup.MarginLayoutParams) fyVar).width);
                                if (((ViewGroup.MarginLayoutParams) fyVar).width == -2) {
                                    b3.x(2);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) fyVar).width == i26) {
                                if (fyVar.S) {
                                    i34 = 3;
                                    b3.x(3);
                                    i38 = i28;
                                    i35 = 4;
                                } else {
                                    i34 = 3;
                                    i35 = 4;
                                    b3.x(4);
                                    i38 = i28;
                                }
                                b3.h(i38).e = ((ViewGroup.MarginLayoutParams) fyVar).leftMargin;
                                b3.h(4).e = ((ViewGroup.MarginLayoutParams) fyVar).rightMargin;
                            } else {
                                i34 = 3;
                                i35 = 4;
                                b3.x(3);
                                b3.z(0);
                            }
                            if (fyVar.W) {
                                b3.y(1);
                                b3.w(((ViewGroup.MarginLayoutParams) fyVar).height);
                                if (((ViewGroup.MarginLayoutParams) fyVar).height == -2) {
                                    b3.y(2);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) fyVar).height == i26) {
                                if (fyVar.T) {
                                    b3.y(i34);
                                } else {
                                    b3.y(i35);
                                }
                                b3.h(i33).e = ((ViewGroup.MarginLayoutParams) fyVar).topMargin;
                                b3.h(5).e = ((ViewGroup.MarginLayoutParams) fyVar).bottomMargin;
                            } else {
                                b3.y(i34);
                                b3.w(0);
                            }
                            String str2 = fyVar.B;
                            if (str2 == null || str2.length() == 0) {
                                b3.L = 0.0f;
                            } else {
                                int length = str2.length();
                                int indexOf2 = str2.indexOf(44);
                                if (indexOf2 <= 0 || indexOf2 >= length - 1) {
                                    i36 = i26;
                                    i37 = 0;
                                } else {
                                    String substring = str2.substring(0, indexOf2);
                                    i36 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : i26;
                                    i37 = indexOf2 + 1;
                                }
                                int indexOf3 = str2.indexOf(58);
                                if (indexOf3 < 0 || indexOf3 >= length - 1) {
                                    String substring2 = str2.substring(i37);
                                    if (substring2.length() > 0) {
                                        parseFloat = Float.parseFloat(substring2);
                                    }
                                    parseFloat = 0.0f;
                                } else {
                                    String substring3 = str2.substring(i37, indexOf3);
                                    String substring4 = str2.substring(indexOf3 + 1);
                                    if (substring3.length() > 0 && substring4.length() > 0) {
                                        try {
                                            float parseFloat2 = Float.parseFloat(substring3);
                                            float parseFloat3 = Float.parseFloat(substring4);
                                            if (parseFloat2 > 0.0f && parseFloat3 > 0.0f) {
                                                parseFloat = i36 == 1 ? Math.abs(parseFloat3 / parseFloat2) : Math.abs(parseFloat2 / parseFloat3);
                                            }
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                    parseFloat = 0.0f;
                                }
                                if (parseFloat > 0.0f) {
                                    b3.L = parseFloat;
                                    b3.M = i36;
                                }
                            }
                            float f7 = fyVar.D;
                            float[] fArr = b3.Z;
                            fArr[0] = f7;
                            fArr[1] = fyVar.E;
                            b3.X = fyVar.F;
                            b3.Y = fyVar.G;
                            int i67 = fyVar.H;
                            int i68 = fyVar.J;
                            int i69 = fyVar.L;
                            float f8 = fyVar.N;
                            b3.j = i67;
                            b3.m = i68;
                            if (i69 == Integer.MAX_VALUE) {
                                i69 = 0;
                            }
                            b3.n = i69;
                            b3.o = f8;
                            if (f8 > 0.0f && f8 < 1.0f && i67 == 0) {
                                b3.j = 2;
                            }
                            int i70 = fyVar.I;
                            int i71 = fyVar.K;
                            int i72 = fyVar.M;
                            float f9 = fyVar.O;
                            b3.k = i70;
                            b3.p = i71;
                            if (i72 == Integer.MAX_VALUE) {
                                i72 = 0;
                            }
                            b3.q = i72;
                            b3.r = f9;
                            if (f9 > 0.0f && f9 < 1.0f && i70 == 0) {
                                b3.k = 2;
                            }
                        }
                    }
                    i53++;
                    sparseArray3 = sparseArray2;
                    childCount2 = i25;
                }
            }
            if (z10) {
                ql qlVar4 = qyVar2.e0;
                ((ArrayList) qlVar4.d).clear();
                int size3 = qyVar2.d0.size();
                for (int i73 = 0; i73 < size3; i73++) {
                    py pyVar13 = (py) qyVar2.d0.get(i73);
                    int[] iArr = pyVar13.c0;
                    int i74 = iArr[0];
                    if (i74 == 3 || i74 == 4 || (i24 = iArr[1]) == 3 || i24 == 4) {
                        ((ArrayList) qlVar4.d).add(pyVar13);
                    }
                }
                qyVar2.f0.b = true;
            }
        }
        int i75 = this.k;
        int mode = View.MeasureSpec.getMode(i);
        int size4 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size5 = View.MeasureSpec.getSize(i2);
        int max3 = Math.max(0, getPaddingTop());
        int max4 = Math.max(0, getPaddingBottom());
        int i76 = max3 + max4;
        int paddingWidth = getPaddingWidth();
        gy gyVar4 = this.q;
        gyVar4.b = max3;
        gyVar4.c = max4;
        gyVar4.d = paddingWidth;
        gyVar4.e = i76;
        gyVar4.f = i;
        gyVar4.g = i2;
        int max5 = Math.max(0, getPaddingStart());
        int max6 = Math.max(0, getPaddingEnd());
        if (max5 <= 0 && max6 <= 0) {
            max5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            max5 = max6;
        }
        int i77 = size4 - paddingWidth;
        int i78 = size5 - i76;
        int i79 = gyVar4.e;
        int i80 = gyVar4.d;
        int childCount3 = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            max = childCount3 == 0 ? Math.max(0, this.f) : i77;
        } else {
            if (mode != 0) {
                if (mode != 1073741824) {
                    i3 = 1;
                    max = 0;
                } else {
                    max = Math.min(this.h - i80, i77);
                    i3 = 1;
                }
                if (mode2 != Integer.MIN_VALUE) {
                    max2 = childCount3 == 0 ? Math.max(0, this.g) : i78;
                } else {
                    if (mode2 != 0) {
                        max2 = mode2 != 1073741824 ? 0 : Math.min(this.i - i79, i78);
                        i4 = 1;
                        m = qyVar2.m();
                        y40Var = qyVar2.f0;
                        if (max == m || max2 != qyVar2.j()) {
                            y40Var.c = true;
                        }
                        qyVar2.N = 0;
                        qyVar2.O = 0;
                        int i81 = this.h - i80;
                        int[] iArr2 = qyVar2.u;
                        iArr2[0] = i81;
                        iArr2[1] = this.i - i79;
                        qyVar2.Q = 0;
                        qyVar2.R = 0;
                        qyVar2.x(i3);
                        qyVar2.z(max);
                        qyVar2.y(i4);
                        qyVar2.w(max2);
                        i5 = this.f - i80;
                        if (i5 < 0) {
                            qyVar2.Q = 0;
                        } else {
                            qyVar2.Q = i5;
                        }
                        i6 = this.g - i79;
                        if (i6 < 0) {
                            qyVar2.R = 0;
                        } else {
                            qyVar2.R = i6;
                        }
                        qyVar2.j0 = max5;
                        qyVar2.k0 = max3;
                        ql qlVar5 = qyVar2.e0;
                        qlVar5.getClass();
                        gy gyVar5 = qyVar2.g0;
                        int size6 = qyVar2.d0.size();
                        int m2 = qyVar2.m();
                        int j = qyVar2.j();
                        z = (i75 & 128) == 128;
                        z2 = !z || (i75 & 64) == 64;
                        if (z2) {
                            int i82 = 0;
                            while (i82 < size6) {
                                py pyVar14 = (py) qyVar2.d0.get(i82);
                                int[] iArr3 = pyVar14.c0;
                                boolean z12 = z2;
                                boolean z13 = iArr3[0] == 3;
                                boolean z14 = iArr3[1] == 3;
                                if (z13 && z14) {
                                    if (pyVar14.L > 0.0f) {
                                        z9 = true;
                                        if ((!pyVar14.r() && z9) || ((pyVar14.s() && z9) || (pyVar14 instanceof uk0) || pyVar14.r() || pyVar14.s())) {
                                            i7 = 1073741824;
                                            z3 = false;
                                            break;
                                        } else {
                                            i82++;
                                            z2 = z12;
                                        }
                                    }
                                }
                                z9 = false;
                                if (!pyVar14.r()) {
                                }
                                i82++;
                                z2 = z12;
                            }
                        }
                        z3 = z2;
                        i7 = 1073741824;
                        if (z3 && ((mode != i7 && mode2 == i7) || z)) {
                            int min = Math.min(iArr2[0], i77);
                            int min2 = Math.min(iArr2[1], i78);
                            if (mode == 1073741824 && qyVar2.m() != min) {
                                qyVar2.z(min);
                                qyVar2.f0.b = true;
                            }
                            if (mode2 == 1073741824 && qyVar2.j() != min2) {
                                qyVar2.w(min2);
                                qyVar2.f0.b = true;
                            }
                            if (mode == 1073741824 && mode2 == 1073741824) {
                                boolean z15 = z & true;
                                boolean z16 = y40Var.b;
                                qy qyVar3 = y40Var.f737a;
                                if (z16 || y40Var.c) {
                                    Iterator it3 = qyVar3.d0.iterator();
                                    while (it3.hasNext()) {
                                        py pyVar15 = (py) it3.next();
                                        pyVar15.f477a = false;
                                        pyVar15.d.n();
                                        pyVar15.e.m();
                                    }
                                    i19 = 0;
                                    qyVar3.f477a = false;
                                    qyVar3.d.n();
                                    qyVar3.e.m();
                                    y40Var.c = false;
                                } else {
                                    i19 = 0;
                                }
                                y40Var.b(y40Var.d);
                                qyVar3.N = i19;
                                qyVar3.O = i19;
                                int i83 = qyVar3.i(i19);
                                int i84 = qyVar3.i(1);
                                if (y40Var.b) {
                                    y40Var.c();
                                }
                                int n = qyVar3.n();
                                int o = qyVar3.o();
                                ku0 ku0Var = qyVar3.d;
                                gyVar = gyVar5;
                                ku0Var.h.d(n);
                                ps1 ps1Var = qyVar3.e;
                                i9 = m2;
                                ps1Var.h.d(o);
                                y40Var.g();
                                ArrayList arrayList2 = y40Var.e;
                                i10 = j;
                                va0 va0Var = ku0Var.e;
                                qlVar = qlVar5;
                                va0 va0Var2 = ps1Var.e;
                                i8 = size6;
                                if (i83 == 2 || i84 == 2) {
                                    if (z15) {
                                        Iterator it4 = arrayList2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!((ew1) it4.next()).k()) {
                                                    z15 = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (z15 && i83 == 2) {
                                        qyVar3.x(1);
                                        i20 = mode2;
                                        qyVar3.z(y40Var.d(qyVar3, 0));
                                        va0Var.d(qyVar3.m());
                                    } else {
                                        i20 = mode2;
                                    }
                                    if (z15 && i84 == 2) {
                                        i21 = 1;
                                        qyVar3.y(1);
                                        qyVar3.w(y40Var.d(qyVar3, 1));
                                        va0Var2.d(qyVar3.j());
                                        int[] iArr4 = qyVar3.c0;
                                        i22 = iArr4[0];
                                        if (i22 != i21 || i22 == 4) {
                                            int m3 = qyVar3.m() + n;
                                            ku0Var.i.d(m3);
                                            va0Var.d(m3 - n);
                                            y40Var.g();
                                            i23 = iArr4[1];
                                            if (i23 != 1 || i23 == 4) {
                                                int j2 = qyVar3.j() + o;
                                                ps1Var.i.d(j2);
                                                va0Var2.d(j2 - o);
                                            }
                                            y40Var.g();
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            ew1 ew1Var = (ew1) it.next();
                                            if (ew1Var.b != qyVar3 || ew1Var.g) {
                                                ew1Var.e();
                                            }
                                        }
                                        it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            ew1 ew1Var2 = (ew1) it2.next();
                                            if (z7 || ew1Var2.b != qyVar3) {
                                                if (!ew1Var2.h.j || ((!ew1Var2.i.j && !(ew1Var2 instanceof xt0)) || (!ew1Var2.e.j && !(ew1Var2 instanceof ru) && !(ew1Var2 instanceof xt0)))) {
                                                    z8 = false;
                                                    break;
                                                }
                                            }
                                        }
                                        z8 = true;
                                        qyVar3.x(i83);
                                        qyVar3.y(i84);
                                        z4 = z8;
                                        i18 = i20;
                                        qyVar = qyVar2;
                                        i16 = 1073741824;
                                        i11 = 2;
                                    }
                                } else {
                                    i20 = mode2;
                                }
                                i21 = 1;
                                int[] iArr42 = qyVar3.c0;
                                i22 = iArr42[0];
                                if (i22 != i21) {
                                }
                                int m32 = qyVar3.m() + n;
                                ku0Var.i.d(m32);
                                va0Var.d(m32 - n);
                                y40Var.g();
                                i23 = iArr42[1];
                                if (i23 != 1) {
                                }
                                int j22 = qyVar3.j() + o;
                                ps1Var.i.d(j22);
                                va0Var2.d(j22 - o);
                                y40Var.g();
                                z7 = true;
                                it = arrayList2.iterator();
                                while (it.hasNext()) {
                                }
                                it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                }
                                z8 = true;
                                qyVar3.x(i83);
                                qyVar3.y(i84);
                                z4 = z8;
                                i18 = i20;
                                qyVar = qyVar2;
                                i16 = 1073741824;
                                i11 = 2;
                            } else {
                                qlVar = qlVar5;
                                gyVar = gyVar5;
                                i8 = size6;
                                i10 = j;
                                i9 = m2;
                                boolean z17 = y40Var.b;
                                qy qyVar4 = y40Var.f737a;
                                if (z17) {
                                    Iterator it5 = qyVar4.d0.iterator();
                                    while (it5.hasNext()) {
                                        py pyVar16 = (py) it5.next();
                                        pyVar16.f477a = false;
                                        ku0 ku0Var2 = pyVar16.d;
                                        ku0Var2.e.j = false;
                                        ku0Var2.g = false;
                                        ku0Var2.n();
                                        ps1 ps1Var2 = pyVar16.e;
                                        ps1Var2.e.j = false;
                                        ps1Var2.g = false;
                                        ps1Var2.m();
                                    }
                                    i15 = 0;
                                    qyVar4.f477a = false;
                                    ku0 ku0Var3 = qyVar4.d;
                                    ku0Var3.e.j = false;
                                    ku0Var3.g = false;
                                    ku0Var3.n();
                                    ps1 ps1Var3 = qyVar4.e;
                                    ps1Var3.e.j = false;
                                    ps1Var3.g = false;
                                    ps1Var3.m();
                                    y40Var.c();
                                } else {
                                    i15 = 0;
                                }
                                y40Var.b(y40Var.d);
                                qyVar4.N = i15;
                                qyVar4.O = i15;
                                qyVar4.d.h.d(i15);
                                qyVar4.e.h.d(i15);
                                i16 = 1073741824;
                                qyVar = qyVar2;
                                if (mode == 1073741824) {
                                    boolean E = qyVar.E(i15, z);
                                    i17 = 1;
                                    boolean z18 = true & E;
                                    i11 = 1;
                                    z6 = z18;
                                    i18 = mode2;
                                } else {
                                    i17 = 1;
                                    z6 = true;
                                    i18 = mode2;
                                    i11 = 0;
                                }
                                if (i18 == 1073741824) {
                                    z4 = z6 & qyVar.E(i17, z);
                                    i11++;
                                } else {
                                    z4 = z6;
                                }
                            }
                            if (z4) {
                                qyVar.A(mode == i16, i18 == i16);
                            }
                        } else {
                            qlVar = qlVar5;
                            qyVar = qyVar2;
                            gyVar = gyVar5;
                            i8 = size6;
                            i9 = m2;
                            i10 = j;
                            i11 = 0;
                            z4 = false;
                        }
                        if (z4 || i11 != 2) {
                            if (i8 > 0) {
                                int size7 = qyVar.d0.size();
                                gy gyVar6 = qyVar.g0;
                                int i85 = 0;
                                while (i85 < size7) {
                                    py pyVar17 = (py) qyVar.d0.get(i85);
                                    if ((pyVar17 instanceof wt0) || (pyVar17.d.e.j && pyVar17.e.e.j)) {
                                        qlVar3 = qlVar;
                                    } else {
                                        int i86 = pyVar17.i(0);
                                        int i87 = pyVar17.i(1);
                                        if (i86 != 3 || pyVar17.j == 1 || i87 != 3 || pyVar17.k == 1) {
                                            qlVar3 = qlVar;
                                            qlVar3.E(gyVar6, pyVar17, false);
                                        } else {
                                            qlVar3 = qlVar;
                                        }
                                    }
                                    i85++;
                                    qlVar = qlVar3;
                                }
                                qlVar2 = qlVar;
                                ConstraintLayout constraintLayout = gyVar6.f200a;
                                int childCount4 = constraintLayout.getChildCount();
                                for (int i88 = 0; i88 < childCount4; i88++) {
                                    constraintLayout.getChildAt(i88);
                                }
                                ArrayList arrayList3 = constraintLayout.d;
                                int size8 = arrayList3.size();
                                if (size8 > 0) {
                                    for (int i89 = 0; i89 < size8; i89++) {
                                        ((dy) arrayList3.get(i89)).getClass();
                                    }
                                }
                            } else {
                                qlVar2 = qlVar;
                            }
                            int i90 = qyVar.p0;
                            size = ((ArrayList) qlVar2.d).size();
                            int i91 = i9;
                            int i92 = i10;
                            if (i8 > 0) {
                                qlVar2.R(qyVar, i91, i92);
                            }
                            if (size > 0) {
                                int[] iArr5 = qyVar.c0;
                                boolean z19 = iArr5[0] == 2;
                                boolean z20 = iArr5[1] == 2;
                                int max7 = Math.max(qyVar.m(), ((qy) qlVar2.f).Q);
                                int max8 = Math.max(qyVar.j(), ((qy) qlVar2.f).R);
                                int i93 = 0;
                                boolean z21 = false;
                                while (i93 < size) {
                                    py pyVar18 = (py) ((ArrayList) qlVar2.d).get(i93);
                                    if (pyVar18 instanceof uk0) {
                                        int m4 = pyVar18.m();
                                        int j3 = pyVar18.j();
                                        i14 = i90;
                                        gyVar3 = gyVar;
                                        boolean E2 = z21 | qlVar2.E(gyVar3, pyVar18, true);
                                        int m5 = pyVar18.m();
                                        boolean z22 = E2;
                                        int j4 = pyVar18.j();
                                        if (m5 != m4) {
                                            pyVar18.z(m5);
                                            if (z19 && pyVar18.n() + pyVar18.J > max7) {
                                                max7 = Math.max(max7, pyVar18.h(4).c() + pyVar18.n() + pyVar18.J);
                                            }
                                            z22 = true;
                                        }
                                        if (j4 != j3) {
                                            pyVar18.w(j4);
                                            if (z20 && pyVar18.o() + pyVar18.K > max8) {
                                                max8 = Math.max(max8, pyVar18.h(5).c() + pyVar18.o() + pyVar18.K);
                                            }
                                            z22 = true;
                                        }
                                        z21 = z22 | ((uk0) pyVar18).l0;
                                    } else {
                                        i14 = i90;
                                        gyVar3 = gyVar;
                                    }
                                    i93++;
                                    gyVar = gyVar3;
                                    i90 = i14;
                                }
                                int i94 = i90;
                                gy gyVar7 = gyVar;
                                int i95 = 0;
                                while (i95 < 2) {
                                    int i96 = max8;
                                    int i97 = max7;
                                    boolean z23 = z21;
                                    int i98 = 0;
                                    while (i98 < size) {
                                        py pyVar19 = (py) ((ArrayList) qlVar2.d).get(i98);
                                        if (((pyVar19 instanceof fu0) && !(pyVar19 instanceof uk0)) || (pyVar19 instanceof wt0) || pyVar19.V == 8 || ((pyVar19.d.e.j && pyVar19.e.e.j) || (pyVar19 instanceof uk0))) {
                                            gyVar2 = gyVar7;
                                            i12 = size;
                                            i13 = i95;
                                        } else {
                                            int m6 = pyVar19.m();
                                            int j5 = pyVar19.j();
                                            i12 = size;
                                            int i99 = pyVar19.P;
                                            i13 = i95;
                                            z23 |= qlVar2.E(gyVar7, pyVar19, true);
                                            int m7 = pyVar19.m();
                                            gyVar2 = gyVar7;
                                            int j6 = pyVar19.j();
                                            if (m7 != m6) {
                                                pyVar19.z(m7);
                                                if (z19 && pyVar19.n() + pyVar19.J > i97) {
                                                    i97 = Math.max(i97, pyVar19.h(4).c() + pyVar19.n() + pyVar19.J);
                                                }
                                                z23 = true;
                                            }
                                            if (j6 != j5) {
                                                pyVar19.w(j6);
                                                if (z20 && pyVar19.o() + pyVar19.K > i96) {
                                                    i96 = Math.max(i96, pyVar19.h(5).c() + pyVar19.o() + pyVar19.K);
                                                }
                                                z23 = true;
                                            }
                                            if (pyVar19.w && i99 != pyVar19.P) {
                                                z23 = true;
                                            }
                                        }
                                        i98++;
                                        size = i12;
                                        i95 = i13;
                                        gyVar7 = gyVar2;
                                    }
                                    gy gyVar8 = gyVar7;
                                    int i100 = size;
                                    int i101 = i95;
                                    if (z23) {
                                        qlVar2.R(qyVar, i91, i92);
                                        z21 = false;
                                    } else {
                                        z21 = z23;
                                    }
                                    i95 = i101 + 1;
                                    max7 = i97;
                                    max8 = i96;
                                    size = i100;
                                    gyVar7 = gyVar8;
                                }
                                if (z21) {
                                    qlVar2.R(qyVar, i91, i92);
                                    if (qyVar.m() < max7) {
                                        qyVar.z(max7);
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (qyVar.j() < max8) {
                                        qyVar.w(max8);
                                    }
                                    qlVar2.R(qyVar, i91, i92);
                                }
                                i90 = i94;
                            }
                            qyVar.p0 = i90;
                            yy0.p = (i90 & 256) == 256;
                        }
                        e(i, i2, qyVar.m(), qyVar.j(), qyVar.q0, qyVar.r0);
                    }
                    max2 = childCount3 == 0 ? Math.max(0, this.g) : 0;
                }
                i4 = 2;
                m = qyVar2.m();
                y40Var = qyVar2.f0;
                if (max == m) {
                }
                y40Var.c = true;
                qyVar2.N = 0;
                qyVar2.O = 0;
                int i812 = this.h - i80;
                int[] iArr22 = qyVar2.u;
                iArr22[0] = i812;
                iArr22[1] = this.i - i79;
                qyVar2.Q = 0;
                qyVar2.R = 0;
                qyVar2.x(i3);
                qyVar2.z(max);
                qyVar2.y(i4);
                qyVar2.w(max2);
                i5 = this.f - i80;
                if (i5 < 0) {
                }
                i6 = this.g - i79;
                if (i6 < 0) {
                }
                qyVar2.j0 = max5;
                qyVar2.k0 = max3;
                ql qlVar52 = qyVar2.e0;
                qlVar52.getClass();
                gy gyVar52 = qyVar2.g0;
                int size62 = qyVar2.d0.size();
                int m22 = qyVar2.m();
                int j7 = qyVar2.j();
                if ((i75 & 128) == 128) {
                }
                if (z) {
                }
                if (z2) {
                }
                z3 = z2;
                i7 = 1073741824;
                if (z3 & ((mode != i7 && mode2 == i7) || z)) {
                }
                if (z4) {
                }
                if (i8 > 0) {
                }
                int i902 = qyVar.p0;
                size = ((ArrayList) qlVar2.d).size();
                int i912 = i9;
                int i922 = i10;
                if (i8 > 0) {
                }
                if (size > 0) {
                }
                qyVar.p0 = i902;
                yy0.p = (i902 & 256) == 256;
                e(i, i2, qyVar.m(), qyVar.j(), qyVar.q0, qyVar.r0);
            }
            max = childCount3 == 0 ? Math.max(0, this.f) : 0;
        }
        i3 = 2;
        if (mode2 != Integer.MIN_VALUE) {
        }
        i4 = 2;
        m = qyVar2.m();
        y40Var = qyVar2.f0;
        if (max == m) {
        }
        y40Var.c = true;
        qyVar2.N = 0;
        qyVar2.O = 0;
        int i8122 = this.h - i80;
        int[] iArr222 = qyVar2.u;
        iArr222[0] = i8122;
        iArr222[1] = this.i - i79;
        qyVar2.Q = 0;
        qyVar2.R = 0;
        qyVar2.x(i3);
        qyVar2.z(max);
        qyVar2.y(i4);
        qyVar2.w(max2);
        i5 = this.f - i80;
        if (i5 < 0) {
        }
        i6 = this.g - i79;
        if (i6 < 0) {
        }
        qyVar2.j0 = max5;
        qyVar2.k0 = max3;
        ql qlVar522 = qyVar2.e0;
        qlVar522.getClass();
        gy gyVar522 = qyVar2.g0;
        int size622 = qyVar2.d0.size();
        int m222 = qyVar2.m();
        int j72 = qyVar2.j();
        if ((i75 & 128) == 128) {
        }
        if (z) {
        }
        if (z2) {
        }
        z3 = z2;
        i7 = 1073741824;
        if (z3 & ((mode != i7 && mode2 == i7) || z)) {
        }
        if (z4) {
        }
        if (i8 > 0) {
        }
        int i9022 = qyVar.p0;
        size = ((ArrayList) qlVar2.d).size();
        int i9122 = i9;
        int i9222 = i10;
        if (i8 > 0) {
        }
        if (size > 0) {
        }
        qyVar.p0 = i9022;
        yy0.p = (i9022 & 256) == 256;
        e(i, i2, qyVar.m(), qyVar.j(), qyVar.q0, qyVar.r0);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        py b = b(view);
        if ((view instanceof vt0) && !(b instanceof wt0)) {
            fy fyVar = (fy) view.getLayoutParams();
            wt0 wt0Var = new wt0();
            fyVar.k0 = wt0Var;
            fyVar.Y = true;
            wt0Var.C(fyVar.R);
        }
        if (view instanceof dy) {
            dy dyVar = (dy) view;
            dyVar.g();
            ((fy) view.getLayoutParams()).Z = true;
            ArrayList arrayList = this.d;
            if (!arrayList.contains(dyVar)) {
                arrayList.add(dyVar);
            }
        }
        this.c.put(view.getId(), view);
        this.j = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view.getId());
        py b = b(view);
        this.e.d0.remove(b);
        b.I = null;
        this.d.remove(view);
        this.j = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.j = true;
        super.requestLayout();
    }

    public void setConstraintSet(oy oyVar) {
        this.l = oyVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.c;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(ry ryVar) {
        iy iyVar = this.m;
        if (iyVar != null) {
            iyVar.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.k = i;
        this.e.p0 = i;
        yy0.p = (i & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
