package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class fo0 implements LayoutInflater.Factory2 {
    public final oo0 c;

    public fo0(oo0 oo0Var) {
        this.c = oo0Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        androidx.fragment.app.a f;
        View view2;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        oo0 oo0Var = this.c;
        if (equals) {
            FragmentContainerView fragmentContainerView = new FragmentContainerView(context, attributeSet);
            fragmentContainerView.f = true;
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ib1.b);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
            }
            String string = obtainStyledAttributes.getString(1);
            obtainStyledAttributes.recycle();
            int id = fragmentContainerView.getId();
            tm0 w = oo0Var.w(id);
            if (classAttribute != null && w == null) {
                if (id <= 0) {
                    throw new IllegalStateException(dl1.i("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                }
                io0 z = oo0Var.z();
                context.getClassLoader();
                tm0 a2 = z.a(classAttribute);
                a2.F = true;
                wm0 wm0Var = a2.v;
                if ((wm0Var == null ? null : wm0Var.V) != null) {
                    a2.F = true;
                }
                gr grVar = new gr(oo0Var);
                grVar.o = true;
                a2.G = fragmentContainerView;
                grVar.e(fragmentContainerView.getId(), a2, string, 1);
                if (grVar.g) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                oo0 oo0Var2 = grVar.p;
                if (oo0Var2.q != null && !oo0Var2.D) {
                    oo0Var2.t(true);
                    grVar.a(oo0Var2.F, oo0Var2.G);
                    oo0Var2.b = true;
                    try {
                        oo0Var2.L(oo0Var2.F, oo0Var2.G);
                        oo0Var2.d();
                        oo0Var2.V();
                        oo0Var2.q();
                        oo0Var2.c.b.values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        oo0Var2.d();
                        throw th;
                    }
                }
            }
            Iterator it = oo0Var.c.d().iterator();
            while (it.hasNext()) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) it.next();
                tm0 tm0Var = aVar.c;
                if (tm0Var.z == fragmentContainerView.getId() && (view2 = tm0Var.H) != null && view2.getParent() == null) {
                    tm0Var.G = fragmentContainerView;
                    aVar.b();
                }
            }
            return fragmentContainerView;
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ib1.f241a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes2.getString(0);
        }
        int resourceId = obtainStyledAttributes2.getResourceId(1, -1);
        String string2 = obtainStyledAttributes2.getString(2);
        obtainStyledAttributes2.recycle();
        if (attributeValue != null) {
            try {
                if (tm0.class.isAssignableFrom(io0.b(context.getClassLoader(), attributeValue))) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string2 == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    tm0 w2 = resourceId != -1 ? oo0Var.w(resourceId) : null;
                    if (w2 == null && string2 != null) {
                        w2 = oo0Var.x(string2);
                    }
                    if (w2 == null && id2 != -1) {
                        w2 = oo0Var.w(id2);
                    }
                    if (w2 == null) {
                        io0 z2 = oo0Var.z();
                        context.getClassLoader();
                        w2 = z2.a(attributeValue);
                        w2.p = true;
                        w2.y = resourceId != 0 ? resourceId : id2;
                        w2.z = id2;
                        w2.A = string2;
                        w2.q = true;
                        w2.u = oo0Var;
                        wm0 wm0Var2 = oo0Var.q;
                        w2.v = wm0Var2;
                        Context context2 = wm0Var2.W;
                        w2.F = true;
                        if ((wm0Var2 != null ? wm0Var2.V : null) != null) {
                            w2.F = true;
                        }
                        f = oo0Var.a(w2);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "Fragment " + w2 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (w2.q) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        w2.q = true;
                        w2.u = oo0Var;
                        wm0 wm0Var3 = oo0Var.q;
                        w2.v = wm0Var3;
                        Context context3 = wm0Var3.W;
                        w2.F = true;
                        if ((wm0Var3 != null ? wm0Var3.V : null) != null) {
                            w2.F = true;
                        }
                        f = oo0Var.f(w2);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "Retained Fragment " + w2 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    w2.G = (ViewGroup) view;
                    f.k();
                    f.j();
                    View view3 = w2.H;
                    if (view3 == null) {
                        throw new IllegalStateException(dl1.i("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view3.setId(resourceId);
                    }
                    if (w2.H.getTag() == null) {
                        w2.H.setTag(string2);
                    }
                    w2.H.addOnAttachStateChangeListener(new eo0(this, f));
                    return w2.H;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
