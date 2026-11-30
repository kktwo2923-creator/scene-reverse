package a;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class p40 extends ll1 {
    public static void i(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (xt1.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                i(arrayList, childAt);
            }
        }
    }

    public static void j(nq nqVar, View view) {
        WeakHashMap weakHashMap = qt1.f501a;
        String k = et1.k(view);
        if (k != null) {
            nqVar.put(k, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    j(nqVar, childAt);
                }
            }
        }
    }

    public static void k(nq nqVar, Collection collection) {
        Iterator it = ((c11) nqVar.entrySet()).iterator();
        while (it.hasNext()) {
            View view = (View) ((Map.Entry) it.next()).getValue();
            WeakHashMap weakHashMap = qt1.f501a;
            if (!collection.contains(et1.k(view))) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x045b  */
    @Override // a.ll1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        HashMap hashMap;
        nq nqVar;
        ArrayList arrayList3;
        p40 p40Var;
        String str;
        boolean z2;
        Iterator it;
        String str2;
        kl1 kl1Var;
        Object obj;
        View view;
        ArrayList arrayList4;
        Rect rect;
        View view2;
        View view3;
        String str3;
        ArrayList arrayList5;
        Rect rect2;
        ArrayList arrayList6;
        ArrayList arrayList7;
        HashMap hashMap2;
        nq nqVar2;
        View view4;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        View view5;
        boolean z3 = z;
        Iterator it2 = arrayList.iterator();
        kl1 kl1Var2 = null;
        kl1 kl1Var3 = null;
        while (it2.hasNext()) {
            kl1 kl1Var4 = (kl1) it2.next();
            int c = wk1.c(kl1Var4.c.H);
            int C = dl1.C(kl1Var4.f319a);
            if (C != 0) {
                if (C != 1) {
                    if (C != 2 && C != 3) {
                    }
                } else if (c != 2) {
                    kl1Var3 = kl1Var4;
                }
            }
            if (c == 2 && kl1Var2 == null) {
                kl1Var2 = kl1Var4;
            }
        }
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList(arrayList);
        Iterator it3 = arrayList.iterator();
        while (true) {
            boolean z4 = false;
            if (!it3.hasNext()) {
                break;
            }
            kl1 kl1Var5 = (kl1) it3.next();
            iu iuVar = new iu();
            kl1Var5.d();
            HashSet hashSet = kl1Var5.e;
            hashSet.add(iuVar);
            n40 n40Var = new n40(kl1Var5, iuVar);
            n40Var.d = false;
            n40Var.c = z3;
            arrayList13.add(n40Var);
            iu iuVar2 = new iu();
            kl1Var5.d();
            hashSet.add(iuVar2);
            if (z3) {
                if (kl1Var5 != kl1Var2) {
                    arrayList14.add(new o40(kl1Var5, iuVar2, z3, z4));
                    kl1Var5.d.add(new tp0(this, arrayList15, kl1Var5));
                }
                z4 = true;
                arrayList14.add(new o40(kl1Var5, iuVar2, z3, z4));
                kl1Var5.d.add(new tp0(this, arrayList15, kl1Var5));
            } else {
                if (kl1Var5 != kl1Var3) {
                    arrayList14.add(new o40(kl1Var5, iuVar2, z3, z4));
                    kl1Var5.d.add(new tp0(this, arrayList15, kl1Var5));
                }
                z4 = true;
                arrayList14.add(new o40(kl1Var5, iuVar2, z3, z4));
                kl1Var5.d.add(new tp0(this, arrayList15, kl1Var5));
            }
        }
        HashMap hashMap3 = new HashMap();
        Iterator it4 = arrayList14.iterator();
        bq0 bq0Var = null;
        while (it4.hasNext()) {
            o40 o40Var = (o40) it4.next();
            if (!o40Var.e()) {
                Object obj2 = o40Var.c;
                bq0 h = o40Var.h(obj2);
                Object obj3 = o40Var.e;
                bq0 h2 = o40Var.h(obj3);
                Iterator it5 = it4;
                if (h != null && h2 != null && h != h2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((kl1) o40Var.f322a).c + " returned Transition " + obj2 + " which uses a different Transition  type than its shared element transition " + obj3);
                }
                if (h == null) {
                    h = h2;
                }
                if (bq0Var == null) {
                    bq0Var = h;
                } else if (h != null && bq0Var != h) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((kl1) o40Var.f322a).c + " returned Transition " + obj2 + " which uses a different Transition  type than other Fragments.");
                }
                it4 = it5;
            }
        }
        ViewGroup viewGroup = this.f351a;
        String str4 = "FragmentManager";
        if (bq0Var == null) {
            Iterator it6 = arrayList14.iterator();
            while (it6.hasNext()) {
                o40 o40Var2 = (o40) it6.next();
                hashMap3.put((kl1) o40Var2.f322a, Boolean.FALSE);
                o40Var2.b();
            }
            arrayList3 = arrayList15;
            p40Var = this;
            hashMap = hashMap3;
            arrayList2 = arrayList13;
            z2 = false;
            str = "FragmentManager";
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList16 = new ArrayList();
            ArrayList arrayList17 = new ArrayList();
            nq nqVar3 = new nq();
            Iterator it7 = arrayList14.iterator();
            Rect rect4 = rect3;
            ArrayList arrayList18 = arrayList15;
            Object obj4 = null;
            View view7 = null;
            boolean z5 = false;
            while (it7.hasNext()) {
                ArrayList arrayList19 = arrayList13;
                Object obj5 = ((o40) it7.next()).e;
                if (obj5 == null || kl1Var2 == null || kl1Var3 == null) {
                    view3 = view7;
                    str3 = str4;
                    arrayList5 = arrayList14;
                    rect2 = rect4;
                    arrayList6 = arrayList18;
                    arrayList7 = arrayList16;
                    hashMap2 = hashMap3;
                    nqVar2 = nqVar3;
                    view4 = view6;
                    arrayList8 = arrayList17;
                } else {
                    Object t = bq0Var.t(bq0Var.f(obj5));
                    tm0 tm0Var = kl1Var3.c;
                    str3 = str4;
                    rm0 rm0Var = tm0Var.K;
                    if (rm0Var == null || (arrayList9 = rm0Var.i) == null) {
                        arrayList9 = new ArrayList();
                    }
                    view3 = view7;
                    tm0 tm0Var2 = kl1Var2.c;
                    rm0 rm0Var2 = tm0Var2.K;
                    if (rm0Var2 == null || (arrayList10 = rm0Var2.i) == null) {
                        arrayList10 = new ArrayList();
                    }
                    arrayList5 = arrayList14;
                    rm0 rm0Var3 = tm0Var2.K;
                    if (rm0Var3 == null || (arrayList11 = rm0Var3.j) == null) {
                        arrayList11 = new ArrayList();
                    }
                    HashMap hashMap4 = hashMap3;
                    View view8 = view6;
                    int i = 0;
                    while (i < arrayList11.size()) {
                        int indexOf = arrayList9.indexOf(arrayList11.get(i));
                        ArrayList arrayList20 = arrayList11;
                        if (indexOf != -1) {
                            arrayList9.set(indexOf, arrayList10.get(i));
                        }
                        i++;
                        arrayList11 = arrayList20;
                    }
                    rm0 rm0Var4 = tm0Var.K;
                    if (rm0Var4 == null || (arrayList12 = rm0Var4.j) == null) {
                        arrayList12 = new ArrayList();
                    }
                    int i2 = 0;
                    for (int size = arrayList9.size(); i2 < size; size = size) {
                        nqVar3.put((String) arrayList9.get(i2), (String) arrayList12.get(i2));
                        i2++;
                    }
                    nq nqVar4 = new nq();
                    j(nqVar4, tm0Var2.H);
                    or.q(nqVar4, arrayList9);
                    or.q(nqVar3, nqVar4.keySet());
                    nq nqVar5 = new nq();
                    j(nqVar5, tm0Var.H);
                    or.q(nqVar5, arrayList12);
                    or.q(nqVar5, nqVar3.values());
                    zp0 zp0Var = up0.f624a;
                    int i3 = nqVar3.e - 1;
                    while (i3 >= 0) {
                        ArrayList arrayList21 = arrayList12;
                        if (!nqVar5.containsKey((String) nqVar3.j(i3))) {
                            nqVar3.i(i3);
                        }
                        i3--;
                        arrayList12 = arrayList21;
                    }
                    ArrayList arrayList22 = arrayList12;
                    k(nqVar4, nqVar3.keySet());
                    k(nqVar5, nqVar3.values());
                    if (nqVar3.isEmpty()) {
                        arrayList16.clear();
                        arrayList17.clear();
                        nqVar2 = nqVar3;
                        arrayList8 = arrayList17;
                        arrayList7 = arrayList16;
                        rect2 = rect4;
                        arrayList6 = arrayList18;
                        view7 = view3;
                        hashMap2 = hashMap4;
                        view4 = view8;
                        obj4 = null;
                        rect4 = rect2;
                        arrayList18 = arrayList6;
                        arrayList17 = arrayList8;
                        arrayList13 = arrayList19;
                        str4 = str3;
                        z3 = z;
                        view6 = view4;
                        nqVar3 = nqVar2;
                        hashMap3 = hashMap2;
                        arrayList16 = arrayList7;
                        arrayList14 = arrayList5;
                    } else {
                        up0.a(tm0Var, tm0Var2, z3);
                        k61.a(viewGroup, new m40(kl1Var3, kl1Var2, z3, nqVar5));
                        arrayList16.addAll(nqVar4.values());
                        if (!arrayList9.isEmpty()) {
                            View view9 = (View) nqVar4.getOrDefault((String) arrayList9.get(0), null);
                            bq0Var.n(view9, t);
                            view3 = view9;
                        }
                        arrayList17.addAll(nqVar5.values());
                        if (arrayList22.isEmpty() || (view5 = (View) nqVar5.getOrDefault((String) arrayList22.get(0), null)) == null) {
                            nqVar2 = nqVar3;
                            arrayList8 = arrayList17;
                            arrayList7 = arrayList16;
                            rect2 = rect4;
                            arrayList6 = arrayList18;
                            view4 = view8;
                            bq0Var = bq0Var;
                        } else {
                            nqVar2 = nqVar3;
                            arrayList8 = arrayList17;
                            arrayList7 = arrayList16;
                            rect2 = rect4;
                            arrayList6 = arrayList18;
                            k61.a(viewGroup, new nu(this, bq0Var, view5, rect2, 1));
                            view4 = view8;
                            bq0Var = bq0Var;
                            z5 = true;
                        }
                        bq0Var.r(t, view4, arrayList7);
                        bq0Var.m(t, null, null, null, null, t, arrayList8);
                        Boolean bool = Boolean.TRUE;
                        hashMap2 = hashMap4;
                        hashMap2.put(kl1Var2, bool);
                        hashMap2.put(kl1Var3, bool);
                        obj4 = t;
                    }
                }
                view7 = view3;
                rect4 = rect2;
                arrayList18 = arrayList6;
                arrayList17 = arrayList8;
                arrayList13 = arrayList19;
                str4 = str3;
                z3 = z;
                view6 = view4;
                nqVar3 = nqVar2;
                hashMap3 = hashMap2;
                arrayList16 = arrayList7;
                arrayList14 = arrayList5;
            }
            View view10 = view7;
            String str5 = str4;
            arrayList2 = arrayList13;
            ArrayList arrayList23 = arrayList14;
            Rect rect5 = rect4;
            ArrayList arrayList24 = arrayList18;
            ArrayList arrayList25 = arrayList16;
            hashMap = hashMap3;
            nq nqVar6 = nqVar3;
            View view11 = view6;
            ArrayList arrayList26 = arrayList17;
            ArrayList arrayList27 = new ArrayList();
            Iterator it8 = arrayList23.iterator();
            Object obj6 = null;
            Object obj7 = null;
            while (true) {
                nqVar = nqVar6;
                if (!it8.hasNext()) {
                    break;
                }
                o40 o40Var3 = (o40) it8.next();
                if (o40Var3.e()) {
                    hashMap.put((kl1) o40Var3.f322a, Boolean.FALSE);
                    o40Var3.b();
                    it8 = it8;
                    nqVar6 = nqVar;
                } else {
                    Iterator it9 = it8;
                    Object f = bq0Var.f(o40Var3.c);
                    kl1 kl1Var6 = (kl1) o40Var3.f322a;
                    boolean z6 = obj4 != null && (kl1Var6 == kl1Var2 || kl1Var6 == kl1Var3);
                    if (f == null) {
                        if (!z6) {
                            hashMap.put(kl1Var6, Boolean.FALSE);
                            o40Var3.b();
                        }
                        view = view11;
                        obj = obj4;
                        arrayList4 = arrayList24;
                        kl1Var = kl1Var3;
                        view2 = view10;
                        rect = rect5;
                    } else {
                        kl1Var = kl1Var3;
                        ArrayList arrayList28 = new ArrayList();
                        obj = obj4;
                        i(arrayList28, kl1Var6.c.H);
                        if (z6) {
                            if (kl1Var6 == kl1Var2) {
                                arrayList28.removeAll(arrayList25);
                            } else {
                                arrayList28.removeAll(arrayList26);
                            }
                        }
                        if (arrayList28.isEmpty()) {
                            bq0Var.a(view11, f);
                            view = view11;
                        } else {
                            bq0Var.b(f, arrayList28);
                            bq0Var.m(f, f, arrayList28, null, null, null, null);
                            view = view11;
                            if (kl1Var6.f319a == 3) {
                                arrayList24.remove(kl1Var6);
                                ArrayList arrayList29 = new ArrayList(arrayList28);
                                tm0 tm0Var3 = kl1Var6.c;
                                arrayList4 = arrayList24;
                                arrayList29.remove(tm0Var3.H);
                                bq0Var.l(f, tm0Var3.H, arrayList29);
                                k61.a(viewGroup, new i2(this, 4, arrayList28));
                                if (kl1Var6.f319a != 2) {
                                    arrayList27.addAll(arrayList28);
                                    rect = rect5;
                                    if (z5) {
                                        bq0Var.o(f, rect);
                                    }
                                    view2 = view10;
                                } else {
                                    rect = rect5;
                                    view2 = view10;
                                    bq0Var.n(view2, f);
                                }
                                hashMap.put(kl1Var6, Boolean.TRUE);
                                if (o40Var3.d) {
                                    obj7 = bq0Var.j(obj7, f, null);
                                } else {
                                    obj6 = bq0Var.j(obj6, f, null);
                                }
                            }
                        }
                        arrayList4 = arrayList24;
                        if (kl1Var6.f319a != 2) {
                        }
                        hashMap.put(kl1Var6, Boolean.TRUE);
                        if (o40Var3.d) {
                        }
                    }
                    it8 = it9;
                    rect5 = rect;
                    view10 = view2;
                    view11 = view;
                    arrayList24 = arrayList4;
                    nqVar6 = nqVar;
                    kl1Var3 = kl1Var;
                    obj4 = obj;
                }
            }
            Object obj8 = obj4;
            arrayList3 = arrayList24;
            kl1 kl1Var7 = kl1Var3;
            p40Var = this;
            Object i4 = bq0Var.i(obj6, obj7, obj8);
            Iterator it10 = arrayList23.iterator();
            while (it10.hasNext()) {
                o40 o40Var4 = (o40) it10.next();
                if (!o40Var4.e()) {
                    kl1 kl1Var8 = (kl1) o40Var4.f322a;
                    kl1 kl1Var9 = kl1Var7;
                    boolean z7 = obj8 != null && (kl1Var8 == kl1Var2 || kl1Var8 == kl1Var9);
                    if (o40Var4.c != null || z7) {
                        WeakHashMap weakHashMap = qt1.f501a;
                        if (bt1.c(viewGroup)) {
                            it = it10;
                            str2 = str5;
                            tm0 tm0Var4 = ((kl1) o40Var4.f322a).c;
                            bq0Var.p(i4, new i2(p40Var, 5, o40Var4));
                        } else {
                            str2 = str5;
                            if (Log.isLoggable(str2, 2)) {
                                it = it10;
                                Log.v(str2, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + kl1Var8);
                            } else {
                                it = it10;
                            }
                            o40Var4.b();
                        }
                    } else {
                        it = it10;
                        str2 = str5;
                    }
                    it10 = it;
                    kl1Var7 = kl1Var9;
                    str5 = str2;
                }
            }
            str = str5;
            WeakHashMap weakHashMap2 = qt1.f501a;
            if (bt1.c(viewGroup)) {
                up0.b(arrayList27, 4);
                ArrayList k = bq0.k(arrayList26);
                bq0Var.c(viewGroup, i4);
                bq0.q(viewGroup, arrayList25, arrayList26, k, nqVar);
                z2 = false;
                up0.b(arrayList27, 0);
                bq0Var.s(obj8, arrayList25, arrayList26);
            } else {
                z2 = false;
            }
        }
        boolean containsValue = hashMap.containsValue(Boolean.TRUE);
        Context context = viewGroup.getContext();
        ArrayList arrayList30 = new ArrayList();
        Iterator it11 = arrayList2.iterator();
        boolean z8 = z2;
        while (it11.hasNext()) {
            n40 n40Var2 = (n40) it11.next();
            if (n40Var2.e()) {
                n40Var2.b();
            } else {
                an0 h3 = n40Var2.h(context);
                if (h3 == null) {
                    n40Var2.b();
                } else {
                    Animator animator = h3.b;
                    if (animator == null) {
                        arrayList30.add(n40Var2);
                    } else {
                        kl1 kl1Var10 = (kl1) n40Var2.f322a;
                        tm0 tm0Var5 = kl1Var10.c;
                        if (Boolean.TRUE.equals(hashMap.get(kl1Var10))) {
                            if (Log.isLoggable(str, 2)) {
                                Log.v(str, "Ignoring Animator set on " + tm0Var5 + " as this Fragment was involved in a Transition.");
                            }
                            n40Var2.b();
                        } else {
                            boolean z9 = kl1Var10.f319a == 3 ? true : z2;
                            ArrayList arrayList31 = arrayList3;
                            if (z9) {
                                arrayList31.remove(kl1Var10);
                            }
                            View view12 = tm0Var5.H;
                            viewGroup.startViewTransition(view12);
                            animator.addListener(new k40(viewGroup, view12, z9, kl1Var10, n40Var2));
                            animator.setTarget(view12);
                            animator.start();
                            ((iu) n40Var2.b).b(new sn(p40Var, animator));
                            arrayList3 = arrayList31;
                            z8 = true;
                        }
                    }
                }
            }
        }
        ArrayList arrayList32 = arrayList3;
        Iterator it12 = arrayList30.iterator();
        while (it12.hasNext()) {
            n40 n40Var3 = (n40) it12.next();
            kl1 kl1Var11 = (kl1) n40Var3.f322a;
            tm0 tm0Var6 = kl1Var11.c;
            if (containsValue) {
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Ignoring Animation set on " + tm0Var6 + " as Animations cannot run alongside Transitions.");
                }
                n40Var3.b();
            } else if (z8) {
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Ignoring Animation set on " + tm0Var6 + " as Animations cannot run alongside Animators.");
                }
                n40Var3.b();
            } else {
                View view13 = tm0Var6.H;
                an0 h4 = n40Var3.h(context);
                h4.getClass();
                Animation animation = h4.f26a;
                animation.getClass();
                if (kl1Var11.f319a != 1) {
                    view13.startAnimation(animation);
                    n40Var3.b();
                } else {
                    viewGroup.startViewTransition(view13);
                    bn0 bn0Var = new bn0(animation, viewGroup, view13);
                    bn0Var.setAnimationListener(new l40(p40Var, viewGroup, view13, n40Var3));
                    view13.startAnimation(bn0Var);
                }
                ((iu) n40Var3.b).b(new hm1(p40Var, view13, viewGroup, n40Var3));
            }
        }
        Iterator it13 = arrayList32.iterator();
        while (it13.hasNext()) {
            kl1 kl1Var12 = (kl1) it13.next();
            wk1.a(kl1Var12.f319a, kl1Var12.c.H);
        }
        arrayList32.clear();
    }
}
