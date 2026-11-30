package a;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class gy {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f200a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public gy(ConstraintLayout constraintLayout) {
        this.f200a = constraintLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0147 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f4 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(py pyVar, cs csVar) {
        int i;
        boolean z;
        int C;
        int i2;
        int makeMeasureSpec;
        boolean z2;
        boolean z3;
        boolean z4;
        fy fyVar;
        int measuredWidth;
        int measuredHeight;
        int i3;
        int max;
        int i4;
        int max2;
        int i5;
        int i6;
        int i7;
        int baseline;
        boolean z5;
        if (pyVar == null) {
            return;
        }
        if (pyVar.V == 8) {
            csVar.e = 0;
            csVar.f = 0;
            csVar.g = 0;
            return;
        }
        int i8 = csVar.f85a;
        int i9 = csVar.b;
        int i10 = csVar.c;
        int i11 = csVar.d;
        int i12 = this.b + this.c;
        int i13 = this.d;
        View view = (View) pyVar.U;
        int C2 = dl1.C(i8);
        ay ayVar = pyVar.z;
        ay ayVar2 = pyVar.x;
        int[] iArr = pyVar.g;
        if (C2 != 0) {
            if (C2 == 1) {
                i = ViewGroup.getChildMeasureSpec(this.f, i13, -2);
                iArr[2] = -2;
            } else if (C2 == 2) {
                i = ViewGroup.getChildMeasureSpec(this.f, i13, -2);
                boolean z6 = pyVar.j == 1;
                iArr[2] = 0;
                if (csVar.j) {
                    boolean z7 = (!z6 || iArr[3] == 0 || iArr[0] == pyVar.m()) ? false : true;
                    if (!z6 || z7) {
                        i = View.MeasureSpec.makeMeasureSpec(pyVar.m(), 1073741824);
                    }
                }
            } else if (C2 != 3) {
                i = 0;
            } else {
                int i14 = this.f;
                int i15 = ayVar2 != null ? ayVar2.e : 0;
                if (ayVar != null) {
                    i15 += ayVar.e;
                }
                i = ViewGroup.getChildMeasureSpec(i14, i13 + i15, -1);
                iArr[2] = -1;
            }
            z = true;
            C = dl1.C(i9);
            if (C == 0) {
                if (C == 1) {
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.g, i12, -2);
                    i2 = 3;
                    iArr[3] = -2;
                    makeMeasureSpec = childMeasureSpec;
                    z2 = true;
                } else if (C == 2) {
                    makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.g, i12, -2);
                    boolean z8 = pyVar.k == 1;
                    iArr[3] = 0;
                    if (csVar.j) {
                        boolean z9 = (!z8 || iArr[2] == 0 || iArr[1] == pyVar.j()) ? false : true;
                        if (!z8 || z9) {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pyVar.j(), 1073741824);
                            z2 = false;
                            i2 = 3;
                        }
                    }
                    z2 = true;
                    i2 = 3;
                } else if (C != 3) {
                    i2 = 3;
                    z2 = false;
                    makeMeasureSpec = 0;
                } else {
                    int i16 = this.g;
                    int i17 = ayVar2 != null ? pyVar.y.e : 0;
                    if (ayVar != null) {
                        i17 += pyVar.A.e;
                    }
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i16, i12 + i17, -1);
                    iArr[3] = -1;
                    makeMeasureSpec = childMeasureSpec2;
                    i2 = 3;
                }
                boolean z10 = i8 == i2;
                boolean z11 = i9 == i2;
                boolean z12 = i9 != 4 || i9 == 1;
                boolean z13 = i8 != 4 || i8 == 1;
                z3 = !z10 && pyVar.L > 0.0f;
                z4 = !z11 && pyVar.L > 0.0f;
                fyVar = (fy) view.getLayoutParams();
                if (csVar.j && z10 && pyVar.j == 0 && z11 && pyVar.k == 0) {
                    i7 = -1;
                    max = 0;
                    baseline = 0;
                    max2 = 0;
                } else {
                    if ((view instanceof qv1) || !(pyVar instanceof uk0)) {
                        view.measure(i, makeMeasureSpec);
                    } else {
                        ((qv1) view).h((uk0) pyVar, i, makeMeasureSpec);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline2 = view.getBaseline();
                    if (z) {
                        i3 = 0;
                        iArr[0] = measuredWidth;
                        iArr[2] = measuredHeight;
                    } else {
                        i3 = 0;
                        iArr[0] = 0;
                        iArr[2] = 0;
                    }
                    if (z2) {
                        iArr[1] = measuredHeight;
                        iArr[3] = measuredWidth;
                    } else {
                        iArr[1] = i3;
                        iArr[3] = i3;
                    }
                    int i18 = pyVar.m;
                    max = i18 > 0 ? Math.max(i18, measuredWidth) : measuredWidth;
                    i4 = pyVar.n;
                    if (i4 > 0) {
                        max = Math.min(i4, max);
                    }
                    int i19 = pyVar.p;
                    max2 = i19 > 0 ? Math.max(i19, measuredHeight) : measuredHeight;
                    i5 = pyVar.q;
                    if (i5 > 0) {
                        max2 = Math.min(i5, max2);
                    }
                    if (!z3 && z12) {
                        max = (int) ((max2 * pyVar.L) + 0.5f);
                    } else if (z4 && z13) {
                        max2 = (int) ((max / pyVar.L) + 0.5f);
                    }
                    if (measuredWidth == max || measuredHeight != max2) {
                        if (measuredWidth != max) {
                            i6 = 1073741824;
                            i = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
                        } else {
                            i6 = 1073741824;
                        }
                        if (measuredHeight != max2) {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max2, i6);
                        }
                        view.measure(i, makeMeasureSpec);
                        int measuredWidth2 = view.getMeasuredWidth();
                        max2 = view.getMeasuredHeight();
                        max = measuredWidth2;
                        i7 = -1;
                        baseline = view.getBaseline();
                    } else {
                        baseline = baseline2;
                        i7 = -1;
                    }
                }
                z5 = baseline != i7;
                csVar.i = max == csVar.c || max2 != csVar.d;
                if (fyVar.X) {
                    z5 = true;
                }
                if (z5 && baseline != -1 && pyVar.P != baseline) {
                    csVar.i = true;
                }
                csVar.e = max;
                csVar.f = max2;
                csVar.h = z5;
                csVar.g = baseline;
            }
            i2 = 3;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            iArr[3] = i11;
            z2 = false;
            if (i8 == i2) {
            }
            if (i9 == i2) {
            }
            if (i9 != 4) {
            }
            if (i8 != 4) {
            }
            if (z10) {
            }
            if (z11) {
            }
            fyVar = (fy) view.getLayoutParams();
            if (csVar.j) {
            }
            if (view instanceof qv1) {
            }
            view.measure(i, makeMeasureSpec);
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline22 = view.getBaseline();
            if (z) {
            }
            if (z2) {
            }
            int i182 = pyVar.m;
            if (i182 > 0) {
            }
            i4 = pyVar.n;
            if (i4 > 0) {
            }
            int i192 = pyVar.p;
            if (i192 > 0) {
            }
            i5 = pyVar.q;
            if (i5 > 0) {
            }
            if (!z3) {
            }
            if (z4) {
                max2 = (int) ((max / pyVar.L) + 0.5f);
            }
            if (measuredWidth == max) {
            }
            if (measuredWidth != max) {
            }
            if (measuredHeight != max2) {
            }
            view.measure(i, makeMeasureSpec);
            int measuredWidth22 = view.getMeasuredWidth();
            max2 = view.getMeasuredHeight();
            max = measuredWidth22;
            i7 = -1;
            baseline = view.getBaseline();
            if (baseline != i7) {
            }
            csVar.i = max == csVar.c || max2 != csVar.d;
            if (fyVar.X) {
            }
            if (z5) {
                csVar.i = true;
            }
            csVar.e = max;
            csVar.f = max2;
            csVar.h = z5;
            csVar.g = baseline;
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        iArr[2] = i10;
        i = makeMeasureSpec2;
        z = false;
        C = dl1.C(i9);
        if (C == 0) {
        }
        z2 = false;
        if (i8 == i2) {
        }
        if (i9 == i2) {
        }
        if (i9 != 4) {
        }
        if (i8 != 4) {
        }
        if (z10) {
        }
        if (z11) {
        }
        fyVar = (fy) view.getLayoutParams();
        if (csVar.j) {
        }
        if (view instanceof qv1) {
        }
        view.measure(i, makeMeasureSpec);
        measuredWidth = view.getMeasuredWidth();
        measuredHeight = view.getMeasuredHeight();
        int baseline222 = view.getBaseline();
        if (z) {
        }
        if (z2) {
        }
        int i1822 = pyVar.m;
        if (i1822 > 0) {
        }
        i4 = pyVar.n;
        if (i4 > 0) {
        }
        int i1922 = pyVar.p;
        if (i1922 > 0) {
        }
        i5 = pyVar.q;
        if (i5 > 0) {
        }
        if (!z3) {
        }
        if (z4) {
        }
        if (measuredWidth == max) {
        }
        if (measuredWidth != max) {
        }
        if (measuredHeight != max2) {
        }
        view.measure(i, makeMeasureSpec);
        int measuredWidth222 = view.getMeasuredWidth();
        max2 = view.getMeasuredHeight();
        max = measuredWidth222;
        i7 = -1;
        baseline = view.getBaseline();
        if (baseline != i7) {
        }
        csVar.i = max == csVar.c || max2 != csVar.d;
        if (fyVar.X) {
        }
        if (z5) {
        }
        csVar.e = max;
        csVar.f = max2;
        csVar.h = z5;
        csVar.g = baseline;
    }
}
