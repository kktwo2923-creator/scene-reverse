package a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class pu extends d31 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public ViewTreeObserver A;
    public PopupWindow.OnDismissListener B;
    public boolean C;
    public final Context d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final Handler i;
    public View q;
    public View r;
    public int s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public boolean y;
    public m31 z;
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final lu l = new lu(0, this);
    public final mu m = new mu(0, this);
    public final ux0 n = new ux0(2, this);
    public int o = 0;
    public int p = 0;
    public boolean x = false;

    public pu(Context context, View view, int i, int i2, boolean z) {
        this.d = context;
        this.q = view;
        this.f = i;
        this.g = i2;
        this.h = z;
        WeakHashMap weakHashMap = qt1.f501a;
        this.s = zs1.d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.e = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.i = new Handler();
    }

    @Override // a.n31
    public final void a(o21 o21Var, boolean z) {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (o21Var == ((ou) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((ou) arrayList.get(i2)).b.c(false);
        }
        ou ouVar = (ou) arrayList.remove(i);
        ouVar.b.r(this);
        boolean z2 = this.C;
        l31 l31Var = ouVar.f446a;
        if (z2) {
            h31.b(l31Var.B, null);
            l31Var.B.setAnimationStyle(0);
        }
        l31Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.s = ((ou) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.q;
            WeakHashMap weakHashMap = qt1.f501a;
            this.s = zs1.d(view) == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((ou) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        m31 m31Var = this.z;
        if (m31Var != null) {
            m31Var.a(o21Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.A;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.A.removeGlobalOnLayoutListener(this.l);
            }
            this.A = null;
        }
        this.r.removeOnAttachStateChangeListener(this.m);
        this.B.onDismiss();
    }

    @Override // a.ok1
    public final boolean b() {
        ArrayList arrayList = this.k;
        return arrayList.size() > 0 && ((ou) arrayList.get(0)).f446a.B.isShowing();
    }

    @Override // a.n31
    public final boolean c(cm1 cm1Var) {
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ou ouVar = (ou) it.next();
            if (cm1Var == ouVar.b) {
                ouVar.f446a.e.requestFocus();
                return true;
            }
        }
        if (!cm1Var.hasVisibleItems()) {
            return false;
        }
        l(cm1Var);
        m31 m31Var = this.z;
        if (m31Var != null) {
            m31Var.o(cm1Var);
        }
        return true;
    }

    @Override // a.n31
    public final boolean d() {
        return false;
    }

    @Override // a.ok1
    public final void dismiss() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        if (size > 0) {
            ou[] ouVarArr = (ou[]) arrayList.toArray(new ou[size]);
            for (int i = size - 1; i >= 0; i--) {
                ou ouVar = ouVarArr[i];
                if (ouVar.f446a.B.isShowing()) {
                    ouVar.f446a.dismiss();
                }
            }
        }
    }

    @Override // a.n31
    public final void e(m31 m31Var) {
        this.z = m31Var;
    }

    @Override // a.ok1
    public final void f() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.j;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((o21) it.next());
        }
        arrayList.clear();
        View view = this.q;
        this.r = view;
        if (view != null) {
            boolean z = this.A == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.A = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.l);
            }
            this.r.addOnAttachStateChangeListener(this.m);
        }
    }

    @Override // a.n31
    public final void g() {
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((ou) it.next()).f446a.e.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((l21) adapter).notifyDataSetChanged();
        }
    }

    @Override // a.ok1
    public final yb0 k() {
        ArrayList arrayList = this.k;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ou) arrayList.get(arrayList.size() - 1)).f446a.e;
    }

    @Override // a.d31
    public final void l(o21 o21Var) {
        o21Var.b(this, this.d);
        if (b()) {
            v(o21Var);
        } else {
            this.j.add(o21Var);
        }
    }

    @Override // a.d31
    public final void n(View view) {
        if (this.q != view) {
            this.q = view;
            int i = this.o;
            WeakHashMap weakHashMap = qt1.f501a;
            this.p = Gravity.getAbsoluteGravity(i, zs1.d(view));
        }
    }

    @Override // a.d31
    public final void o(boolean z) {
        this.x = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ou ouVar;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ouVar = null;
                break;
            }
            ouVar = (ou) arrayList.get(i);
            if (!ouVar.f446a.B.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (ouVar != null) {
            ouVar.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // a.d31
    public final void p(int i) {
        if (this.o != i) {
            this.o = i;
            View view = this.q;
            WeakHashMap weakHashMap = qt1.f501a;
            this.p = Gravity.getAbsoluteGravity(i, zs1.d(view));
        }
    }

    @Override // a.d31
    public final void q(int i) {
        this.t = true;
        this.v = i;
    }

    @Override // a.d31
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.B = onDismissListener;
    }

    @Override // a.d31
    public final void s(boolean z) {
        this.y = z;
    }

    @Override // a.d31
    public final void t(int i) {
        this.u = true;
        this.w = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(o21 o21Var) {
        ou ouVar;
        View view;
        int i;
        MenuItem menuItem;
        l21 l21Var;
        int i2;
        int firstVisiblePosition;
        Context context = this.d;
        LayoutInflater from = LayoutInflater.from(context);
        l21 l21Var2 = new l21(o21Var, from, this.h, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.x) {
            l21Var2.e = true;
        } else if (b()) {
            l21Var2.e = d31.u(o21Var);
        }
        int m = d31.m(l21Var2, context, this.e);
        l31 l31Var = new l31(context, null, this.f, this.g);
        l31Var.E = this.n;
        l31Var.r = this;
        l31Var.B.setOnDismissListener(this);
        l31Var.q = this.q;
        l31Var.n = this.p;
        l31Var.A = true;
        l31Var.B.setFocusable(true);
        l31Var.B.setInputMethodMode(2);
        l31Var.o(l21Var2);
        l31Var.r(m);
        l31Var.n = this.p;
        ArrayList arrayList = this.k;
        if (arrayList.size() > 0) {
            ouVar = (ou) arrayList.get(arrayList.size() - 1);
            o21 o21Var2 = ouVar.b;
            int size = o21Var2.f.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    menuItem = null;
                    break;
                }
                menuItem = o21Var2.getItem(i3);
                if (menuItem.hasSubMenu() && o21Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (menuItem == null) {
                view = null;
            } else {
                yb0 yb0Var = ouVar.f446a.e;
                ListAdapter adapter = yb0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i2 = headerViewListAdapter.getHeadersCount();
                    l21Var = (l21) headerViewListAdapter.getWrappedAdapter();
                } else {
                    l21Var = (l21) adapter;
                    i2 = 0;
                }
                int count = l21Var.getCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= count) {
                        i4 = -1;
                        break;
                    } else if (menuItem == l21Var.getItem(i4)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 != -1 && (firstVisiblePosition = (i4 + i2) - yb0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < yb0Var.getChildCount()) {
                    view = yb0Var.getChildAt(firstVisiblePosition);
                }
            }
            if (view == null) {
                int i5 = Build.VERSION.SDK_INT;
                xn xnVar = l31Var.B;
                if (i5 <= 28) {
                    Method method = l31.F;
                    if (method != null) {
                        try {
                            method.invoke(xnVar, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    i31.a(xnVar, false);
                }
                h31.a(l31Var.B, null);
                yb0 yb0Var2 = ((ou) arrayList.get(arrayList.size() - 1)).f446a.e;
                int[] iArr = new int[2];
                yb0Var2.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                this.r.getWindowVisibleDisplayFrame(rect);
                if (this.s == 1) {
                    if (yb0Var2.getWidth() + iArr[0] + m > rect.right) {
                        i = 0;
                        boolean z = i != 1;
                        this.s = i;
                        l31Var.q = view;
                        if ((this.p & 5) == 5) {
                            m = z ? view.getWidth() : 0 - m;
                        } else if (!z) {
                            m = 0 - view.getWidth();
                        }
                        l31Var.h = m;
                        l31Var.m = true;
                        l31Var.l = true;
                        l31Var.n(0);
                    }
                    i = 1;
                    if (i != 1) {
                    }
                    this.s = i;
                    l31Var.q = view;
                    if ((this.p & 5) == 5) {
                    }
                    l31Var.h = m;
                    l31Var.m = true;
                    l31Var.l = true;
                    l31Var.n(0);
                } else {
                    if (iArr[0] - m >= 0) {
                        i = 0;
                        if (i != 1) {
                        }
                        this.s = i;
                        l31Var.q = view;
                        if ((this.p & 5) == 5) {
                        }
                        l31Var.h = m;
                        l31Var.m = true;
                        l31Var.l = true;
                        l31Var.n(0);
                    }
                    i = 1;
                    if (i != 1) {
                    }
                    this.s = i;
                    l31Var.q = view;
                    if ((this.p & 5) == 5) {
                    }
                    l31Var.h = m;
                    l31Var.m = true;
                    l31Var.l = true;
                    l31Var.n(0);
                }
            } else {
                if (this.t) {
                    l31Var.h = this.v;
                }
                if (this.u) {
                    l31Var.n(this.w);
                }
                Rect rect2 = this.c;
                l31Var.z = rect2 != null ? new Rect(rect2) : null;
            }
            arrayList.add(new ou(l31Var, o21Var, this.s));
            l31Var.f();
            yb0 yb0Var3 = l31Var.e;
            yb0Var3.setOnKeyListener(this);
            if (ouVar == null || !this.y || o21Var.m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) yb0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(o21Var.m);
            yb0Var3.addHeaderView(frameLayout, null, false);
            l31Var.f();
            return;
        }
        ouVar = null;
        view = null;
        if (view == null) {
        }
        arrayList.add(new ou(l31Var, o21Var, this.s));
        l31Var.f();
        yb0 yb0Var32 = l31Var.e;
        yb0Var32.setOnKeyListener(this);
        if (ouVar == null) {
        }
    }
}
