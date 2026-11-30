package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class uz0 implements ok1 {
    public static final Method C;
    public static final Method D;
    public boolean A;
    public final xn B;
    public final Context c;
    public ListAdapter d;
    public yb0 e;
    public int h;
    public int i;
    public boolean k;
    public boolean l;
    public boolean m;
    public rz0 p;
    public View q;
    public AdapterView.OnItemClickListener r;
    public AdapterView.OnItemSelectedListener s;
    public final Handler x;
    public Rect z;
    public final int f = -2;
    public int g = -2;
    public final int j = 1002;
    public int n = 0;
    public final int o = Integer.MAX_VALUE;
    public final nz0 t = new nz0(this, 2);
    public final tz0 u = new tz0(this);
    public final sz0 v = new sz0(this);
    public final nz0 w = new nz0(this, 1);
    public final Rect y = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                C = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                D = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public uz0(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.c = context;
        this.x = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mb1.o, i, i2);
        this.h = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.i = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.k = true;
        }
        obtainStyledAttributes.recycle();
        xn xnVar = new xn(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, mb1.s, i, i2);
        if (obtainStyledAttributes2.hasValue(2)) {
            v81.c(xnVar, obtainStyledAttributes2.getBoolean(2, false));
        }
        xnVar.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : q30.V(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.B = xnVar;
        xnVar.setInputMethodMode(1);
    }

    public yb0 a(Context context, boolean z) {
        return new yb0(context, z);
    }

    @Override // a.ok1
    public final boolean b() {
        return this.B.isShowing();
    }

    public final void c(int i) {
        this.h = i;
    }

    public final int d() {
        return this.h;
    }

    @Override // a.ok1
    public final void dismiss() {
        xn xnVar = this.B;
        xnVar.dismiss();
        xnVar.setContentView(null);
        this.e = null;
        this.x.removeCallbacks(this.t);
    }

    @Override // a.ok1
    public final void f() {
        int i;
        int paddingBottom;
        yb0 yb0Var;
        yb0 yb0Var2 = this.e;
        xn xnVar = this.B;
        Context context = this.c;
        if (yb0Var2 == null) {
            yb0 a2 = a(context, !this.A);
            this.e = a2;
            a2.setAdapter(this.d);
            this.e.setOnItemClickListener(this.r);
            this.e.setFocusable(true);
            this.e.setFocusableInTouchMode(true);
            this.e.setOnItemSelectedListener(new oz0(0, this));
            this.e.setOnScrollListener(this.v);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.s;
            if (onItemSelectedListener != null) {
                this.e.setOnItemSelectedListener(onItemSelectedListener);
            }
            xnVar.setContentView(this.e);
        }
        Drawable background = xnVar.getBackground();
        Rect rect = this.y;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.k) {
                this.i = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int a3 = pz0.a(xnVar, this.q, this.i, xnVar.getInputMethodMode() == 2);
        int i3 = this.f;
        if (i3 == -1) {
            paddingBottom = a3 + i;
        } else {
            int i4 = this.g;
            int a4 = this.e.a(i4 != -2 ? i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), a3);
            paddingBottom = a4 + (a4 > 0 ? this.e.getPaddingBottom() + this.e.getPaddingTop() + i : 0);
        }
        boolean z = this.B.getInputMethodMode() == 2;
        v81.d(xnVar, this.j);
        if (xnVar.isShowing()) {
            View view = this.q;
            WeakHashMap weakHashMap = qt1.f501a;
            if (bt1.b(view)) {
                int i5 = this.g;
                if (i5 == -1) {
                    i5 = -1;
                } else if (i5 == -2) {
                    i5 = this.q.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    if (z) {
                        xnVar.setWidth(this.g == -1 ? -1 : 0);
                        xnVar.setHeight(0);
                    } else {
                        xnVar.setWidth(this.g == -1 ? -1 : 0);
                        xnVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                xnVar.setOutsideTouchable(true);
                View view2 = this.q;
                int i6 = this.h;
                int i7 = this.i;
                if (i5 < 0) {
                    i5 = -1;
                }
                xnVar.update(view2, i6, i7, i5, i3 < 0 ? -1 : i3);
                return;
            }
            return;
        }
        int i8 = this.g;
        if (i8 == -1) {
            i8 = -1;
        } else if (i8 == -2) {
            i8 = this.q.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        xnVar.setWidth(i8);
        xnVar.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = C;
            if (method != null) {
                try {
                    method.invoke(xnVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            qz0.b(xnVar, true);
        }
        xnVar.setOutsideTouchable(true);
        xnVar.setTouchInterceptor(this.u);
        if (this.m) {
            v81.c(xnVar, this.l);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = D;
            if (method2 != null) {
                try {
                    method2.invoke(xnVar, this.z);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            qz0.a(xnVar, this.z);
        }
        u81.a(xnVar, this.q, this.h, this.i, this.n);
        this.e.setSelection(-1);
        if ((!this.A || this.e.isInTouchMode()) && (yb0Var = this.e) != null) {
            yb0Var.setListSelectionHidden(true);
            yb0Var.requestLayout();
        }
        if (this.A) {
            return;
        }
        this.x.post(this.w);
    }

    public final int g() {
        if (this.k) {
            return this.i;
        }
        return 0;
    }

    public final Drawable i() {
        return this.B.getBackground();
    }

    @Override // a.ok1
    public final yb0 k() {
        return this.e;
    }

    public final void m(Drawable drawable) {
        this.B.setBackgroundDrawable(drawable);
    }

    public final void n(int i) {
        this.i = i;
        this.k = true;
    }

    public void o(ListAdapter listAdapter) {
        rz0 rz0Var = this.p;
        if (rz0Var == null) {
            this.p = new rz0(0, this);
        } else {
            ListAdapter listAdapter2 = this.d;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(rz0Var);
            }
        }
        this.d = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.p);
        }
        yb0 yb0Var = this.e;
        if (yb0Var != null) {
            yb0Var.setAdapter(this.d);
        }
    }

    public final void r(int i) {
        Drawable background = this.B.getBackground();
        if (background == null) {
            this.g = i;
            return;
        }
        Rect rect = this.y;
        background.getPadding(rect);
        this.g = rect.left + rect.right + i;
    }
}
