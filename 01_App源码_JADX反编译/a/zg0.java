package a;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zg0 {

    /* renamed from: a, reason: collision with root package name */
    public final vg0 f767a;
    public boolean[] b;
    public int[] c;
    public long[] d;
    public long[] e;

    public zg0(vg0 vg0Var) {
        this.f767a = vg0Var;
    }

    public static ArrayList e(List list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        xg0 xg0Var = new xg0();
        xg0Var.g = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(xg0Var);
            }
            arrayList.add((xg0) list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(xg0Var);
            }
        }
        return arrayList;
    }

    public static int[] r(int i, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            yg0 yg0Var = (yg0) it.next();
            int i3 = yg0Var.c;
            iArr[i2] = i3;
            sparseIntArray.append(i3, yg0Var.d);
            i2++;
        }
        return iArr;
    }

    public final void a(List list, xg0 xg0Var, int i, int i2) {
        xg0Var.m = i2;
        this.f767a.c(xg0Var);
        xg0Var.p = i;
        list.add(xg0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x020d, code lost:
    
        if (r8 < (r15 + r22)) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x031a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(wl wlVar, int i, int i2, int i3, int i4, int i5, List list) {
        wl wlVar2;
        int i6;
        int i7;
        List list2;
        int i8;
        int e;
        int i9;
        int i10;
        int i11;
        List list3;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        boolean z;
        int minimumHeight;
        int i16;
        int i17 = i;
        vg0 vg0Var = this.f767a;
        boolean j = vg0Var.j();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List arrayList = list == null ? new ArrayList() : list;
        wlVar.e = arrayList;
        boolean z2 = i5 == -1;
        int paddingStart = j ? vg0Var.getPaddingStart() : vg0Var.getPaddingTop();
        int paddingEnd = j ? vg0Var.getPaddingEnd() : vg0Var.getPaddingBottom();
        int paddingTop = j ? vg0Var.getPaddingTop() : vg0Var.getPaddingStart();
        int paddingBottom = j ? vg0Var.getPaddingBottom() : vg0Var.getPaddingEnd();
        xg0 xg0Var = new xg0();
        int i18 = i4;
        xg0Var.o = i18;
        int i19 = paddingStart + paddingEnd;
        xg0Var.e = i19;
        int flexItemCount = vg0Var.getFlexItemCount();
        boolean z3 = z2;
        int i20 = Integer.MIN_VALUE;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (true) {
            if (i18 >= flexItemCount) {
                wlVar2 = wlVar;
                break;
            }
            View g = vg0Var.g(i18);
            if (g == null) {
                if (i18 == flexItemCount - 1 && xg0Var.a() != 0) {
                    a(arrayList, xg0Var, i18, i22);
                }
                i7 = i21;
                i6 = i23;
            } else {
                i6 = i23;
                i7 = i21;
                if (g.getVisibility() == 8) {
                    xg0Var.i++;
                    xg0Var.h++;
                    if (i18 == flexItemCount - 1 && xg0Var.a() != 0) {
                        a(arrayList, xg0Var, i18, i22);
                    }
                } else {
                    if (g instanceof CompoundButton) {
                        CompoundButton compoundButton = (CompoundButton) g;
                        wg0 wg0Var = (wg0) compoundButton.getLayoutParams();
                        i8 = flexItemCount;
                        int c = wg0Var.c();
                        list2 = arrayList;
                        int b = wg0Var.b();
                        Drawable a2 = wx.a(compoundButton);
                        int minimumWidth = a2 == null ? 0 : a2.getMinimumWidth();
                        if (a2 == null) {
                            i16 = -1;
                            minimumHeight = 0;
                        } else {
                            minimumHeight = a2.getMinimumHeight();
                            i16 = -1;
                        }
                        if (c == i16) {
                            c = minimumWidth;
                        }
                        wg0Var.j(c);
                        if (b == i16) {
                            b = minimumHeight;
                        }
                        wg0Var.d(b);
                    } else {
                        list2 = arrayList;
                        i8 = flexItemCount;
                    }
                    wg0 wg0Var2 = (wg0) g.getLayoutParams();
                    if (wg0Var2.n() == 4) {
                        xg0Var.n.add(Integer.valueOf(i18));
                    }
                    int g2 = j ? wg0Var2.g() : wg0Var2.h();
                    if (wg0Var2.l() != -1.0f && mode == 1073741824) {
                        g2 = Math.round(wg0Var2.l() * size);
                    }
                    if (j) {
                        e = vg0Var.i(i17, wg0Var2.a() + wg0Var2.m() + i19, g2);
                        int e2 = vg0Var.e(i2, wg0Var2.k() + wg0Var2.q() + paddingTop + paddingBottom + i22, wg0Var2.h());
                        g.measure(e, e2);
                        v(g, i18, e, e2);
                    } else {
                        int i24 = vg0Var.i(i2, wg0Var2.a() + wg0Var2.m() + paddingTop + paddingBottom + i22, wg0Var2.g());
                        e = vg0Var.e(i17, wg0Var2.k() + wg0Var2.q() + i19, g2);
                        g.measure(i24, e);
                        v(g, i18, i24, e);
                    }
                    vg0Var.h(g, i18);
                    c(g, i18);
                    int combineMeasuredStates = View.combineMeasuredStates(i7, g.getMeasuredState());
                    int i25 = xg0Var.e;
                    int measuredWidth = (j ? g.getMeasuredWidth() : g.getMeasuredHeight()) + (j ? wg0Var2.m() : wg0Var2.q()) + (j ? wg0Var2.a() : wg0Var2.k());
                    int size2 = list2.size();
                    if (vg0Var.getFlexWrap() != 0) {
                        if (wg0Var2.e()) {
                            i9 = mode;
                            i10 = combineMeasuredStates;
                        } else if (mode != 0) {
                            int maxLine = vg0Var.getMaxLine();
                            i9 = mode;
                            i10 = combineMeasuredStates;
                            if (maxLine == -1 || maxLine > size2 + 1) {
                                i11 = i6;
                                int b2 = vg0Var.b(g, i18, i11);
                                if (b2 > 0) {
                                    measuredWidth += b2;
                                }
                            }
                            i11 = i6;
                            list3 = list2;
                            xg0Var.h++;
                            i23 = i11 + 1;
                            i12 = i20;
                            xg0Var.q |= wg0Var2.f() != 0.0f;
                            xg0Var.r |= wg0Var2.o() != 0.0f;
                            iArr = this.c;
                            if (iArr != null) {
                                iArr[i18] = list3.size();
                            }
                            xg0Var.e = (j ? g.getMeasuredWidth() : g.getMeasuredHeight()) + (j ? wg0Var2.m() : wg0Var2.q()) + (j ? wg0Var2.a() : wg0Var2.k()) + xg0Var.e;
                            xg0Var.j = wg0Var2.f() + xg0Var.j;
                            xg0Var.k = wg0Var2.o() + xg0Var.k;
                            vg0Var.d(g, i18, i23, xg0Var);
                            int max = Math.max(i12, vg0Var.k(g) + (j ? g.getMeasuredHeight() : g.getMeasuredWidth()) + (j ? wg0Var2.q() : wg0Var2.m()) + (j ? wg0Var2.k() : wg0Var2.a()));
                            xg0Var.g = Math.max(xg0Var.g, max);
                            if (j) {
                                if (vg0Var.getFlexWrap() != 2) {
                                    xg0Var.l = Math.max(xg0Var.l, wg0Var2.q() + g.getBaseline());
                                } else {
                                    xg0Var.l = Math.max(xg0Var.l, wg0Var2.k() + (g.getMeasuredHeight() - g.getBaseline()));
                                }
                            }
                            if (i18 == i8 - 1 && xg0Var.a() != 0) {
                                a(list3, xg0Var, i18, i22);
                                i22 += xg0Var.g;
                            }
                            i14 = i5;
                            if (i14 == -1 && list3.size() > 0) {
                                if (((xg0) list3.get(list3.size() - 1)).p >= i14 && i18 >= i14 && !z3) {
                                    i15 = i3;
                                    i22 = -xg0Var.g;
                                    z = true;
                                    if (i22 <= i15 && z) {
                                        wlVar2 = wlVar;
                                        i21 = i10;
                                        break;
                                    }
                                    i20 = max;
                                    i18++;
                                    i17 = i;
                                    z3 = z;
                                    flexItemCount = i8;
                                    i21 = i10;
                                    arrayList = list3;
                                    mode = i9;
                                }
                            }
                            i15 = i3;
                            z = z3;
                            if (i22 <= i15) {
                            }
                            i20 = max;
                            i18++;
                            i17 = i;
                            z3 = z;
                            flexItemCount = i8;
                            i21 = i10;
                            arrayList = list3;
                            mode = i9;
                        }
                        if (xg0Var.a() > 0) {
                            if (i18 > 0) {
                                i13 = i18 - 1;
                                list3 = list2;
                            } else {
                                list3 = list2;
                                i13 = 0;
                            }
                            a(list3, xg0Var, i13, i22);
                            i22 += xg0Var.g;
                        } else {
                            list3 = list2;
                        }
                        if (j) {
                            if (wg0Var2.h() == -1) {
                                g.measure(e, vg0Var.e(i2, wg0Var2.k() + wg0Var2.q() + vg0Var.getPaddingBottom() + vg0Var.getPaddingTop() + i22, wg0Var2.h()));
                                c(g, i18);
                            }
                        } else if (wg0Var2.g() == -1) {
                            g.measure(vg0Var.i(i2, wg0Var2.a() + wg0Var2.m() + vg0Var.getPaddingRight() + vg0Var.getPaddingLeft() + i22, wg0Var2.g()), e);
                            c(g, i18);
                        }
                        xg0Var = new xg0();
                        xg0Var.h = 1;
                        xg0Var.e = i19;
                        xg0Var.o = i18;
                        i12 = Integer.MIN_VALUE;
                        i23 = 0;
                        xg0Var.q |= wg0Var2.f() != 0.0f;
                        xg0Var.r |= wg0Var2.o() != 0.0f;
                        iArr = this.c;
                        if (iArr != null) {
                        }
                        xg0Var.e = (j ? g.getMeasuredWidth() : g.getMeasuredHeight()) + (j ? wg0Var2.m() : wg0Var2.q()) + (j ? wg0Var2.a() : wg0Var2.k()) + xg0Var.e;
                        xg0Var.j = wg0Var2.f() + xg0Var.j;
                        xg0Var.k = wg0Var2.o() + xg0Var.k;
                        vg0Var.d(g, i18, i23, xg0Var);
                        int max2 = Math.max(i12, vg0Var.k(g) + (j ? g.getMeasuredHeight() : g.getMeasuredWidth()) + (j ? wg0Var2.q() : wg0Var2.m()) + (j ? wg0Var2.k() : wg0Var2.a()));
                        xg0Var.g = Math.max(xg0Var.g, max2);
                        if (j) {
                        }
                        if (i18 == i8 - 1) {
                            a(list3, xg0Var, i18, i22);
                            i22 += xg0Var.g;
                        }
                        i14 = i5;
                        if (i14 == -1) {
                        }
                        i15 = i3;
                        z = z3;
                        if (i22 <= i15) {
                        }
                        i20 = max2;
                        i18++;
                        i17 = i;
                        z3 = z;
                        flexItemCount = i8;
                        i21 = i10;
                        arrayList = list3;
                        mode = i9;
                    }
                    i9 = mode;
                    i10 = combineMeasuredStates;
                    i11 = i6;
                    list3 = list2;
                    xg0Var.h++;
                    i23 = i11 + 1;
                    i12 = i20;
                    xg0Var.q |= wg0Var2.f() != 0.0f;
                    xg0Var.r |= wg0Var2.o() != 0.0f;
                    iArr = this.c;
                    if (iArr != null) {
                    }
                    xg0Var.e = (j ? g.getMeasuredWidth() : g.getMeasuredHeight()) + (j ? wg0Var2.m() : wg0Var2.q()) + (j ? wg0Var2.a() : wg0Var2.k()) + xg0Var.e;
                    xg0Var.j = wg0Var2.f() + xg0Var.j;
                    xg0Var.k = wg0Var2.o() + xg0Var.k;
                    vg0Var.d(g, i18, i23, xg0Var);
                    int max22 = Math.max(i12, vg0Var.k(g) + (j ? g.getMeasuredHeight() : g.getMeasuredWidth()) + (j ? wg0Var2.q() : wg0Var2.m()) + (j ? wg0Var2.k() : wg0Var2.a()));
                    xg0Var.g = Math.max(xg0Var.g, max22);
                    if (j) {
                    }
                    if (i18 == i8 - 1) {
                    }
                    i14 = i5;
                    if (i14 == -1) {
                    }
                    i15 = i3;
                    z = z3;
                    if (i22 <= i15) {
                    }
                    i20 = max22;
                    i18++;
                    i17 = i;
                    z3 = z;
                    flexItemCount = i8;
                    i21 = i10;
                    arrayList = list3;
                    mode = i9;
                }
            }
            i14 = i5;
            i9 = mode;
            list3 = arrayList;
            i8 = flexItemCount;
            i23 = i6;
            i10 = i7;
            z = z3;
            i18++;
            i17 = i;
            z3 = z;
            flexItemCount = i8;
            i21 = i10;
            arrayList = list3;
            mode = i9;
        }
        wlVar2.d = i21;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(View view, int i) {
        boolean z;
        wg0 wg0Var = (wg0) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < wg0Var.c()) {
            measuredWidth = wg0Var.c();
        } else {
            if (measuredWidth <= wg0Var.p()) {
                z = false;
                if (measuredHeight >= wg0Var.b()) {
                    measuredHeight = wg0Var.b();
                } else if (measuredHeight > wg0Var.i()) {
                    measuredHeight = wg0Var.i();
                } else {
                    z2 = z;
                }
                if (z2) {
                    return;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(makeMeasureSpec, makeMeasureSpec2);
                v(view, i, makeMeasureSpec, makeMeasureSpec2);
                this.f767a.h(view, i);
                return;
            }
            measuredWidth = wg0Var.p();
        }
        z = true;
        if (measuredHeight >= wg0Var.b()) {
        }
        if (z2) {
        }
    }

    public final void d(List list, int i) {
        int i2 = this.c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    public final ArrayList f(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            wg0 wg0Var = (wg0) this.f767a.a(i2).getLayoutParams();
            yg0 yg0Var = new yg0();
            yg0Var.d = wg0Var.getOrder();
            yg0Var.c = i2;
            arrayList.add(yg0Var);
        }
        return arrayList;
    }

    public final void g(int i, int i2, int i3) {
        int mode;
        int size;
        vg0 vg0Var = this.f767a;
        int flexDirection = vg0Var.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(wk1.d("Invalid flex direction: ", flexDirection));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        }
        List<xg0> flexLinesInternal = vg0Var.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = vg0Var.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                ((xg0) flexLinesInternal.get(0)).g = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = vg0Var.getAlignContent();
                if (alignContent == 1) {
                    xg0 xg0Var = new xg0();
                    xg0Var.g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, xg0Var);
                    return;
                }
                if (alignContent == 2) {
                    vg0Var.setFlexLines(e(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size2 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size3 = flexLinesInternal.size();
                    float f = 0.0f;
                    while (i4 < size3) {
                        arrayList.add((xg0) flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            xg0 xg0Var2 = new xg0();
                            if (i4 == flexLinesInternal.size() - 2) {
                                xg0Var2.g = Math.round(f + size2);
                                f = 0.0f;
                            } else {
                                xg0Var2.g = Math.round(size2);
                            }
                            int i5 = xg0Var2.g;
                            float f2 = (size2 - i5) + f;
                            if (f2 > 1.0f) {
                                xg0Var2.g = i5 + 1;
                                f2 -= 1.0f;
                            } else if (f2 < -1.0f) {
                                xg0Var2.g = i5 - 1;
                                f2 += 1.0f;
                            }
                            f = f2;
                            arrayList.add(xg0Var2);
                        }
                        i4++;
                    }
                    vg0Var.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        vg0Var.setFlexLines(e(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size4 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    xg0 xg0Var3 = new xg0();
                    xg0Var3.g = size4;
                    for (xg0 xg0Var4 : flexLinesInternal) {
                        arrayList2.add(xg0Var3);
                        arrayList2.add(xg0Var4);
                        arrayList2.add(xg0Var3);
                    }
                    vg0Var.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size5 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size6 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i4 < size6) {
                        xg0 xg0Var5 = (xg0) flexLinesInternal.get(i4);
                        float f4 = xg0Var5.g + size5;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f4 += f3;
                            f3 = 0.0f;
                        }
                        int round = Math.round(f4);
                        float f5 = (f4 - round) + f3;
                        if (f5 > 1.0f) {
                            round++;
                            f5 -= 1.0f;
                        } else if (f5 < -1.0f) {
                            round--;
                            f5 += 1.0f;
                        }
                        f3 = f5;
                        xg0Var5.g = round;
                        i4++;
                    }
                }
            }
        }
    }

    public final void h(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        vg0 vg0Var = this.f767a;
        int flexItemCount = vg0Var.getFlexItemCount();
        boolean[] zArr = this.b;
        if (zArr == null) {
            this.b = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i3 >= vg0Var.getFlexItemCount()) {
            return;
        }
        int flexDirection = vg0Var.getFlexDirection();
        int flexDirection2 = vg0Var.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = vg0Var.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = vg0Var.getPaddingLeft();
            paddingRight = vg0Var.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(wk1.d("Invalid flex direction: ", flexDirection));
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = vg0Var.getLargestMainSize();
            }
            paddingLeft = vg0Var.getPaddingTop();
            paddingRight = vg0Var.getPaddingBottom();
        }
        int i4 = paddingRight + paddingLeft;
        int[] iArr = this.c;
        List flexLinesInternal = vg0Var.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i5 = iArr != null ? iArr[i3] : 0; i5 < size2; i5++) {
            xg0 xg0Var = (xg0) flexLinesInternal.get(i5);
            int i6 = xg0Var.e;
            if (i6 < size && xg0Var.q) {
                l(i, i2, xg0Var, size, i4, false);
            } else if (i6 > size && xg0Var.r) {
                q(i, i2, xg0Var, size, i4, false);
            }
        }
    }

    public final void i(int i) {
        int[] iArr = this.c;
        if (iArr == null) {
            this.c = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.c = Arrays.copyOf(this.c, Math.max(iArr.length * 2, i));
        }
    }

    public final void j(int i) {
        long[] jArr = this.d;
        if (jArr == null) {
            this.d = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.d = Arrays.copyOf(this.d, Math.max(jArr.length * 2, i));
        }
    }

    public final void k(int i) {
        long[] jArr = this.e;
        if (jArr == null) {
            this.e = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.e = Arrays.copyOf(this.e, Math.max(jArr.length * 2, i));
        }
    }

    public final void l(int i, int i2, xg0 xg0Var, int i3, int i4, boolean z) {
        int i5;
        int i6;
        vg0 vg0Var;
        View view;
        View view2;
        int i7;
        wg0 wg0Var;
        double d;
        double d2;
        float f = xg0Var.j;
        if (f <= 0.0f || i3 < (i5 = xg0Var.e)) {
            return;
        }
        float f2 = (i3 - i5) / f;
        xg0Var.e = i4 + xg0Var.f;
        if (!z) {
            xg0Var.g = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f3 = 0.0f;
        while (i8 < xg0Var.h) {
            int i10 = xg0Var.o + i8;
            vg0 vg0Var2 = this.f767a;
            View g = vg0Var2.g(i10);
            if (g == null || g.getVisibility() == 8) {
                i6 = i5;
            } else {
                wg0 wg0Var2 = (wg0) g.getLayoutParams();
                int flexDirection = vg0Var2.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i6 = i5;
                    int measuredWidth = g.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i10];
                    }
                    int measuredHeight = g.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        long j = jArr2[i10];
                        vg0Var = vg0Var2;
                        view = g;
                        measuredHeight = (int) (j >> 32);
                    } else {
                        vg0Var = vg0Var2;
                        view = g;
                    }
                    if (this.b[i10] || wg0Var2.f() <= 0.0f) {
                        view2 = view;
                    } else {
                        float f4 = (wg0Var2.f() * f2) + measuredWidth;
                        if (i8 == xg0Var.h - 1) {
                            f4 += f3;
                            f3 = 0.0f;
                        }
                        int round = Math.round(f4);
                        if (round > wg0Var2.p()) {
                            round = wg0Var2.p();
                            this.b[i10] = true;
                            xg0Var.j -= wg0Var2.f();
                            wg0Var = wg0Var2;
                            z2 = true;
                        } else {
                            float f5 = (f4 - round) + f3;
                            wg0Var = wg0Var2;
                            double d3 = f5;
                            if (d3 > 1.0d) {
                                round++;
                                d = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    round--;
                                    d = d3 + 1.0d;
                                }
                                f3 = f5;
                            }
                            f5 = (float) d;
                            f3 = f5;
                        }
                        wg0Var2 = wg0Var;
                        int m = m(i2, wg0Var2, xg0Var.m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        view2 = view;
                        view2.measure(makeMeasureSpec, m);
                        int measuredWidth2 = view2.getMeasuredWidth();
                        int measuredHeight2 = view2.getMeasuredHeight();
                        v(view2, i10, makeMeasureSpec, m);
                        vg0Var.h(view2, i10);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i9, vg0Var.k(view2) + wg0Var2.k() + wg0Var2.q() + measuredHeight);
                    xg0Var.e = wg0Var2.a() + wg0Var2.m() + measuredWidth + xg0Var.e;
                    i7 = max;
                } else {
                    int measuredHeight3 = g.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        i6 = i5;
                        measuredHeight3 = (int) (jArr3[i10] >> 32);
                    } else {
                        i6 = i5;
                    }
                    int measuredWidth3 = g.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i10];
                    }
                    if (!this.b[i10] && wg0Var2.f() > 0.0f) {
                        float f6 = (wg0Var2.f() * f2) + measuredHeight3;
                        if (i8 == xg0Var.h - 1) {
                            f6 += f3;
                            f3 = 0.0f;
                        }
                        int round2 = Math.round(f6);
                        if (round2 > wg0Var2.i()) {
                            round2 = wg0Var2.i();
                            this.b[i10] = true;
                            xg0Var.j -= wg0Var2.f();
                            z2 = true;
                        } else {
                            float f7 = (f6 - round2) + f3;
                            double d4 = f7;
                            if (d4 > 1.0d) {
                                round2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    round2--;
                                    d2 = d4 + 1.0d;
                                }
                                f3 = f7;
                            }
                            f7 = (float) d2;
                            f3 = f7;
                        }
                        int n = n(i, wg0Var2, xg0Var.m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        g.measure(n, makeMeasureSpec2);
                        int measuredWidth4 = g.getMeasuredWidth();
                        int measuredHeight4 = g.getMeasuredHeight();
                        v(g, i10, n, makeMeasureSpec2);
                        vg0Var2.h(g, i10);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i9, vg0Var2.k(g) + wg0Var2.a() + wg0Var2.m() + measuredWidth3);
                    xg0Var.e = wg0Var2.k() + wg0Var2.q() + measuredHeight3 + xg0Var.e;
                }
                xg0Var.g = Math.max(xg0Var.g, i7);
                i9 = i7;
            }
            i8++;
            i5 = i6;
        }
        int i11 = i5;
        if (!z2 || i11 == xg0Var.e) {
            return;
        }
        l(i, i2, xg0Var, i3, i4, true);
    }

    public final int m(int i, wg0 wg0Var, int i2) {
        vg0 vg0Var = this.f767a;
        int e = vg0Var.e(i, wg0Var.k() + wg0Var.q() + vg0Var.getPaddingBottom() + vg0Var.getPaddingTop() + i2, wg0Var.h());
        int size = View.MeasureSpec.getSize(e);
        return size > wg0Var.i() ? View.MeasureSpec.makeMeasureSpec(wg0Var.i(), View.MeasureSpec.getMode(e)) : size < wg0Var.b() ? View.MeasureSpec.makeMeasureSpec(wg0Var.b(), View.MeasureSpec.getMode(e)) : e;
    }

    public final int n(int i, wg0 wg0Var, int i2) {
        vg0 vg0Var = this.f767a;
        int i3 = vg0Var.i(i, wg0Var.a() + wg0Var.m() + vg0Var.getPaddingRight() + vg0Var.getPaddingLeft() + i2, wg0Var.g());
        int size = View.MeasureSpec.getSize(i3);
        return size > wg0Var.p() ? View.MeasureSpec.makeMeasureSpec(wg0Var.p(), View.MeasureSpec.getMode(i3)) : size < wg0Var.c() ? View.MeasureSpec.makeMeasureSpec(wg0Var.c(), View.MeasureSpec.getMode(i3)) : i3;
    }

    public final void o(View view, xg0 xg0Var, int i, int i2, int i3, int i4) {
        wg0 wg0Var = (wg0) view.getLayoutParams();
        vg0 vg0Var = this.f767a;
        int alignItems = vg0Var.getAlignItems();
        if (wg0Var.n() != -1) {
            alignItems = wg0Var.n();
        }
        int i5 = xg0Var.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (vg0Var.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - wg0Var.k(), i3, i6 - wg0Var.k());
                    return;
                }
                view.layout(i, wg0Var.q() + view.getMeasuredHeight() + (i2 - i5), i3, wg0Var.q() + view.getMeasuredHeight() + (i4 - i5));
                return;
            }
            if (alignItems == 2) {
                int q = ((wg0Var.q() + (i5 - view.getMeasuredHeight())) - wg0Var.k()) / 2;
                if (vg0Var.getFlexWrap() != 2) {
                    int i7 = i2 + q;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - q;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (vg0Var.getFlexWrap() != 2) {
                    int max = Math.max(xg0Var.l - view.getBaseline(), wg0Var.q());
                    view.layout(i, i2 + max, i3, i4 + max);
                    return;
                } else {
                    int max2 = Math.max(view.getBaseline() + (xg0Var.l - view.getMeasuredHeight()), wg0Var.k());
                    view.layout(i, i2 - max2, i3, i4 - max2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (vg0Var.getFlexWrap() != 2) {
            view.layout(i, wg0Var.q() + i2, i3, wg0Var.q() + i4);
        } else {
            view.layout(i, i2 - wg0Var.k(), i3, i4 - wg0Var.k());
        }
    }

    public final void p(View view, xg0 xg0Var, boolean z, int i, int i2, int i3, int i4) {
        wg0 wg0Var = (wg0) view.getLayoutParams();
        int alignItems = this.f767a.getAlignItems();
        if (wg0Var.n() != -1) {
            alignItems = wg0Var.n();
        }
        int i5 = xg0Var.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - wg0Var.a(), i2, ((i3 + i5) - view.getMeasuredWidth()) - wg0Var.a(), i4);
                    return;
                }
                view.layout(wg0Var.m() + view.getMeasuredWidth() + (i - i5), i2, wg0Var.m() + view.getMeasuredWidth() + (i3 - i5), i4);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int c = ((f11.c(marginLayoutParams) + (i5 - view.getMeasuredWidth())) - f11.b(marginLayoutParams)) / 2;
                if (z) {
                    view.layout(i - c, i2, i3 - c, i4);
                    return;
                } else {
                    view.layout(i + c, i2, i3 + c, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i - wg0Var.a(), i2, i3 - wg0Var.a(), i4);
        } else {
            view.layout(wg0Var.m() + i, i2, wg0Var.m() + i3, i4);
        }
    }

    public final void q(int i, int i2, xg0 xg0Var, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8;
        float f;
        int i9;
        float f2;
        float f3;
        int i10 = xg0Var.e;
        float f4 = xg0Var.k;
        if (f4 <= 0.0f || i3 > i10) {
            return;
        }
        float f5 = (i10 - i3) / f4;
        xg0Var.e = i4 + xg0Var.f;
        if (!z) {
            xg0Var.g = Integer.MIN_VALUE;
        }
        int i11 = 0;
        boolean z2 = false;
        int i12 = 0;
        float f6 = 0.0f;
        while (i11 < xg0Var.h) {
            int i13 = xg0Var.o + i11;
            vg0 vg0Var = this.f767a;
            View g = vg0Var.g(i13);
            if (g == null || g.getVisibility() == 8) {
                i5 = i10;
                i6 = i11;
                i7 = i12;
                f6 = f6;
            } else {
                wg0 wg0Var = (wg0) g.getLayoutParams();
                int flexDirection = vg0Var.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i6 = i11;
                    int i14 = i12;
                    float f7 = f6;
                    int i15 = i10;
                    int measuredWidth = g.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i13];
                    }
                    int measuredHeight = g.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        i5 = i15;
                        measuredHeight = (int) (jArr2[i13] >> 32);
                    } else {
                        i5 = i15;
                    }
                    if (this.b[i13] || wg0Var.o() <= 0.0f) {
                        f6 = f7;
                    } else {
                        float o = measuredWidth - (wg0Var.o() * f5);
                        if (i6 == xg0Var.h - 1) {
                            o += f7;
                            f7 = 0.0f;
                        }
                        int round = Math.round(o);
                        if (round < wg0Var.c()) {
                            round = wg0Var.c();
                            this.b[i13] = true;
                            xg0Var.k -= wg0Var.o();
                            z2 = true;
                            f6 = f7;
                        } else {
                            float f8 = (o - round) + f7;
                            double d = f8;
                            if (d > 1.0d) {
                                round++;
                                f8 -= 1.0f;
                            } else if (d < -1.0d) {
                                round--;
                                f8 += 1.0f;
                            }
                            f6 = f8;
                        }
                        int m = m(i2, wg0Var, xg0Var.m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        g.measure(makeMeasureSpec, m);
                        int measuredWidth2 = g.getMeasuredWidth();
                        int measuredHeight2 = g.getMeasuredHeight();
                        v(g, i13, makeMeasureSpec, m);
                        vg0Var.h(g, i13);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i14, vg0Var.k(g) + wg0Var.k() + wg0Var.q() + measuredHeight);
                    xg0Var.e = wg0Var.a() + wg0Var.m() + measuredWidth + xg0Var.e;
                    i7 = max;
                } else {
                    int measuredHeight3 = g.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        long j = jArr3[i13];
                        i8 = i12;
                        f = f6;
                        measuredHeight3 = (int) (j >> 32);
                    } else {
                        i8 = i12;
                        f = f6;
                    }
                    int measuredWidth3 = g.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i13];
                    }
                    if (this.b[i13] || wg0Var.o() <= 0.0f) {
                        i9 = i10;
                        i6 = i11;
                    } else {
                        float o2 = measuredHeight3 - (wg0Var.o() * f5);
                        if (i11 == xg0Var.h - 1) {
                            o2 += f;
                            f2 = 0.0f;
                        } else {
                            f2 = f;
                        }
                        int round2 = Math.round(o2);
                        if (round2 < wg0Var.b()) {
                            round2 = wg0Var.b();
                            this.b[i13] = true;
                            xg0Var.k -= wg0Var.o();
                            i6 = i11;
                            f3 = f2;
                            z2 = true;
                            i9 = i10;
                        } else {
                            f3 = (o2 - round2) + f2;
                            i9 = i10;
                            i6 = i11;
                            double d2 = f3;
                            if (d2 > 1.0d) {
                                round2++;
                                f3 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                round2--;
                                f3 += 1.0f;
                            }
                        }
                        int n = n(i, wg0Var, xg0Var.m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        g.measure(n, makeMeasureSpec2);
                        int measuredWidth4 = g.getMeasuredWidth();
                        int measuredHeight4 = g.getMeasuredHeight();
                        v(g, i13, n, makeMeasureSpec2);
                        vg0Var.h(g, i13);
                        f = f3;
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i8, vg0Var.k(g) + wg0Var.a() + wg0Var.m() + measuredWidth3);
                    xg0Var.e = wg0Var.k() + wg0Var.q() + measuredHeight3 + xg0Var.e;
                    i5 = i9;
                    f6 = f;
                }
                xg0Var.g = Math.max(xg0Var.g, i7);
            }
            i11 = i6 + 1;
            i12 = i7;
            i10 = i5;
        }
        int i16 = i10;
        if (!z2 || i16 == xg0Var.e) {
            return;
        }
        q(i, i2, xg0Var, i3, i4, true);
    }

    public final void s(View view, int i, int i2) {
        wg0 wg0Var = (wg0) view.getLayoutParams();
        int m = (i - wg0Var.m()) - wg0Var.a();
        vg0 vg0Var = this.f767a;
        int min = Math.min(Math.max(m - vg0Var.k(view), wg0Var.c()), wg0Var.p());
        long[] jArr = this.e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i2] >> 32) : view.getMeasuredHeight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        v(view, i2, makeMeasureSpec2, makeMeasureSpec);
        vg0Var.h(view, i2);
    }

    public final void t(View view, int i, int i2) {
        wg0 wg0Var = (wg0) view.getLayoutParams();
        int q = (i - wg0Var.q()) - wg0Var.k();
        vg0 vg0Var = this.f767a;
        int min = Math.min(Math.max(q - vg0Var.k(view), wg0Var.b()), wg0Var.i());
        long[] jArr = this.e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i2] : view.getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        v(view, i2, makeMeasureSpec, makeMeasureSpec2);
        vg0Var.h(view, i2);
    }

    public final void u(int i) {
        View g;
        vg0 vg0Var = this.f767a;
        if (i >= vg0Var.getFlexItemCount()) {
            return;
        }
        int flexDirection = vg0Var.getFlexDirection();
        if (vg0Var.getAlignItems() != 4) {
            for (xg0 xg0Var : vg0Var.getFlexLinesInternal()) {
                Iterator it = xg0Var.n.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    View g2 = vg0Var.g(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        t(g2, xg0Var.g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(wk1.d("Invalid flex direction: ", flexDirection));
                        }
                        s(g2, xg0Var.g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.c;
        List flexLinesInternal = vg0Var.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            xg0 xg0Var2 = (xg0) flexLinesInternal.get(i2);
            int i3 = xg0Var2.h;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = xg0Var2.o + i4;
                if (i4 < vg0Var.getFlexItemCount() && (g = vg0Var.g(i5)) != null && g.getVisibility() != 8) {
                    wg0 wg0Var = (wg0) g.getLayoutParams();
                    if (wg0Var.n() == -1 || wg0Var.n() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            t(g, xg0Var2.g, i5);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException(wk1.d("Invalid flex direction: ", flexDirection));
                            }
                            s(g, xg0Var2.g, i5);
                        }
                    }
                }
            }
        }
    }

    public final void v(View view, int i, int i2, int i3) {
        long[] jArr = this.d;
        if (jArr != null) {
            jArr[i] = (i2 & 4294967295L) | (i3 << 32);
        }
        long[] jArr2 = this.e;
        if (jArr2 != null) {
            jArr2[i] = (view.getMeasuredWidth() & 4294967295L) | (view.getMeasuredHeight() << 32);
        }
    }
}
