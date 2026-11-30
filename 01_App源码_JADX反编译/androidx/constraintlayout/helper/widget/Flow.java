package androidx.constraintlayout.helper.widget;

import a.ay;
import a.cs;
import a.eb1;
import a.gy;
import a.py;
import a.qv1;
import a.qy;
import a.tk0;
import a.uk0;
import a.wt0;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Flow extends qv1 {
    public uk0 k;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // a.qv1, a.dy
    public final void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        uk0 uk0Var = new uk0();
        uk0Var.f0 = 0;
        uk0Var.g0 = 0;
        uk0Var.h0 = 0;
        uk0Var.i0 = 0;
        uk0Var.j0 = 0;
        uk0Var.k0 = 0;
        uk0Var.l0 = false;
        uk0Var.m0 = 0;
        uk0Var.n0 = 0;
        uk0Var.o0 = new cs();
        uk0Var.p0 = null;
        uk0Var.q0 = -1;
        uk0Var.r0 = -1;
        uk0Var.s0 = -1;
        uk0Var.t0 = -1;
        uk0Var.u0 = -1;
        uk0Var.v0 = -1;
        uk0Var.w0 = 0.5f;
        uk0Var.x0 = 0.5f;
        uk0Var.y0 = 0.5f;
        uk0Var.z0 = 0.5f;
        uk0Var.A0 = 0.5f;
        uk0Var.B0 = 0.5f;
        uk0Var.C0 = 0;
        uk0Var.D0 = 0;
        uk0Var.E0 = 2;
        uk0Var.F0 = 2;
        uk0Var.G0 = 0;
        uk0Var.H0 = -1;
        uk0Var.I0 = 0;
        uk0Var.J0 = new ArrayList();
        uk0Var.K0 = null;
        uk0Var.L0 = null;
        uk0Var.M0 = null;
        uk0Var.O0 = 0;
        this.k = uk0Var;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, eb1.b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.k.I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    uk0 uk0Var2 = this.k;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    uk0Var2.f0 = dimensionPixelSize;
                    uk0Var2.g0 = dimensionPixelSize;
                    uk0Var2.h0 = dimensionPixelSize;
                    uk0Var2.i0 = dimensionPixelSize;
                } else if (index == 11) {
                    uk0 uk0Var3 = this.k;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    uk0Var3.h0 = dimensionPixelSize2;
                    uk0Var3.j0 = dimensionPixelSize2;
                    uk0Var3.k0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.k.i0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.k.j0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.k.f0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.k.k0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.k.g0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 37) {
                    this.k.G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.k.q0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 36) {
                    this.k.r0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 21) {
                    this.k.s0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 29) {
                    this.k.u0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 23) {
                    this.k.t0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 31) {
                    this.k.v0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 25) {
                    this.k.w0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 20) {
                    this.k.y0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 28) {
                    this.k.A0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 22) {
                    this.k.z0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 30) {
                    this.k.B0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 34) {
                    this.k.x0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 24) {
                    this.k.E0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 33) {
                    this.k.F0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 26) {
                    this.k.C0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 35) {
                    this.k.D0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 32) {
                    this.k.H0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.f = this.k;
        g();
    }

    @Override // a.dy
    public final void f(py pyVar, boolean z) {
        uk0 uk0Var = this.k;
        int i = uk0Var.h0;
        if (i > 0 || uk0Var.i0 > 0) {
            if (z) {
                uk0Var.j0 = uk0Var.i0;
                uk0Var.k0 = i;
            } else {
                uk0Var.j0 = i;
                uk0Var.k0 = uk0Var.i0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x05a6  */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r35v5 */
    /* JADX WARN: Type inference failed for: r35v6 */
    /* JADX WARN: Type inference failed for: r35v7 */
    @Override // a.qv1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(uk0 uk0Var, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z;
        tk0 tk0Var;
        char c;
        ?? r35;
        int i15;
        int i16;
        int i17;
        boolean z2;
        int i18;
        int i19;
        int i20;
        py[] pyVarArr;
        int i21;
        ay ayVar;
        int i22;
        int i23;
        py pyVar;
        int i24;
        int i25;
        int i26;
        boolean z3;
        py pyVar2;
        int i27;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (uk0Var == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (uk0Var.e0 > 0) {
            py pyVar3 = uk0Var.I;
            gy gyVar = pyVar3 != null ? ((qy) pyVar3).g0 : null;
            if (gyVar == null) {
                uk0Var.m0 = 0;
                uk0Var.n0 = 0;
                uk0Var.l0 = false;
                setMeasuredDimension(uk0Var.m0, uk0Var.n0);
            }
            for (int i28 = 0; i28 < uk0Var.e0; i28++) {
                py pyVar4 = uk0Var.d0[i28];
                if (pyVar4 != null && !(pyVar4 instanceof wt0)) {
                    int i29 = pyVar4.i(0);
                    int i30 = pyVar4.i(1);
                    if (i29 != 3 || pyVar4.j == 1 || i30 != 3 || pyVar4.k == 1) {
                        if (i29 == 3) {
                            i29 = 2;
                        }
                        if (i30 == 3) {
                            i30 = 2;
                        }
                        cs csVar = uk0Var.o0;
                        csVar.f85a = i29;
                        csVar.b = i30;
                        csVar.c = pyVar4.m();
                        uk0Var.o0.d = pyVar4.j();
                        gyVar.a(pyVar4, uk0Var.o0);
                        pyVar4.z(uk0Var.o0.e);
                        pyVar4.w(uk0Var.o0.f);
                        int i31 = uk0Var.o0.g;
                        pyVar4.P = i31;
                        pyVar4.w = i31 > 0;
                    }
                }
            }
        }
        int i32 = uk0Var.j0;
        int i33 = uk0Var.k0;
        int i34 = uk0Var.f0;
        int i35 = uk0Var.g0;
        int[] iArr2 = new int[2];
        int i36 = (size - i32) - i33;
        int i37 = uk0Var.I0;
        if (i37 == 1) {
            i36 = (size2 - i34) - i35;
        }
        if (i37 == 0) {
            if (uk0Var.q0 == -1) {
                uk0Var.q0 = 0;
            }
            if (uk0Var.r0 == -1) {
                uk0Var.r0 = 0;
            }
        } else {
            if (uk0Var.q0 == -1) {
                uk0Var.q0 = 0;
            }
            if (uk0Var.r0 == -1) {
                uk0Var.r0 = 0;
            }
        }
        py[] pyVarArr2 = uk0Var.d0;
        int i38 = 0;
        int i39 = 0;
        while (true) {
            i3 = uk0Var.e0;
            if (i38 >= i3) {
                break;
            }
            if (uk0Var.d0[i38].V == 8) {
                i39++;
            }
            i38++;
        }
        if (i39 > 0) {
            pyVarArr2 = new py[i3 - i39];
            int i40 = 0;
            i6 = 0;
            while (i40 < uk0Var.e0) {
                py pyVar5 = uk0Var.d0[i40];
                int i41 = i35;
                int i42 = i34;
                if (pyVar5.V != 8) {
                    pyVarArr2[i6] = pyVar5;
                    i6++;
                }
                i40++;
                i35 = i41;
                i34 = i42;
            }
            i4 = i35;
            i5 = i34;
        } else {
            i4 = i35;
            i5 = i34;
            i6 = i3;
        }
        py[] pyVarArr3 = pyVarArr2;
        uk0Var.N0 = pyVarArr3;
        uk0Var.O0 = i6;
        int i43 = uk0Var.G0;
        ArrayList arrayList = uk0Var.J0;
        if (i43 != 0) {
            if (i43 == 1) {
                z2 = true;
                i18 = i33;
                i19 = i32;
                i12 = size2;
                int i44 = uk0Var.I0;
                if (i6 != 0) {
                    arrayList.clear();
                    int i45 = i36;
                    iArr = iArr2;
                    i13 = i4;
                    i14 = i5;
                    i7 = i18;
                    i8 = i19;
                    i11 = mode2;
                    z = true;
                    tk0 tk0Var2 = new tk0(uk0Var, i44, uk0Var.x, uk0Var.y, uk0Var.z, uk0Var.A, i45);
                    arrayList.add(tk0Var2);
                    if (i44 == 0) {
                        tk0 tk0Var3 = tk0Var2;
                        int i46 = 0;
                        i20 = 0;
                        int i47 = 0;
                        while (i46 < i6) {
                            py pyVar6 = pyVarArr3[i46];
                            int i48 = i45;
                            int D = uk0Var.D(pyVar6, i48);
                            if (pyVar6.c0[0] == 3) {
                                i20++;
                            }
                            int i49 = i20;
                            boolean z4 = (i47 == i48 || (uk0Var.C0 + i47) + D > i48) && tk0Var3.b != null;
                            if ((z4 || i46 <= 0 || (i24 = uk0Var.H0) <= 0 || i46 % i24 != 0) && !z4) {
                                i45 = i48;
                                i22 = mode;
                                i23 = size;
                                pyVar = pyVar6;
                                if (i46 > 0) {
                                    i47 = uk0Var.C0 + D + i47;
                                    tk0Var3.a(pyVar);
                                    i46++;
                                    i20 = i49;
                                    size = i23;
                                    mode = i22;
                                }
                            } else {
                                i45 = i48;
                                i23 = size;
                                i22 = mode;
                                pyVar = pyVar6;
                                tk0 tk0Var4 = new tk0(uk0Var, i44, uk0Var.x, uk0Var.y, uk0Var.z, uk0Var.A, i45);
                                tk0Var4.n = i46;
                                arrayList.add(tk0Var4);
                                tk0Var3 = tk0Var4;
                            }
                            i47 = D;
                            tk0Var3.a(pyVar);
                            i46++;
                            i20 = i49;
                            size = i23;
                            mode = i22;
                        }
                        i9 = mode;
                        i10 = size;
                    } else {
                        i9 = mode;
                        i10 = size;
                        tk0 tk0Var5 = tk0Var2;
                        int i50 = 0;
                        i20 = 0;
                        int i51 = 0;
                        while (i50 < i6) {
                            py pyVar7 = pyVarArr3[i50];
                            int i52 = i45;
                            int C = uk0Var.C(pyVar7, i52);
                            if (pyVar7.c0[1] == 3) {
                                i20++;
                            }
                            int i53 = i20;
                            boolean z5 = (i51 == i52 || (uk0Var.D0 + i51) + C > i52) && tk0Var5.b != null;
                            if ((z5 || i50 <= 0 || (i21 = uk0Var.H0) <= 0 || i50 % i21 != 0) && !z5) {
                                pyVarArr = pyVarArr3;
                                if (i50 > 0) {
                                    i51 = uk0Var.D0 + C + i51;
                                    tk0Var5.a(pyVar7);
                                    i50++;
                                    i20 = i53;
                                    pyVarArr3 = pyVarArr;
                                    i45 = i52;
                                }
                            } else {
                                pyVarArr = pyVarArr3;
                                tk0 tk0Var6 = new tk0(uk0Var, i44, uk0Var.x, uk0Var.y, uk0Var.z, uk0Var.A, i52);
                                tk0Var6.n = i50;
                                arrayList.add(tk0Var6);
                                tk0Var5 = tk0Var6;
                            }
                            i51 = C;
                            tk0Var5.a(pyVar7);
                            i50++;
                            i20 = i53;
                            pyVarArr3 = pyVarArr;
                            i45 = i52;
                        }
                    }
                    int i54 = i45;
                    int size3 = arrayList.size();
                    int i55 = uk0Var.j0;
                    int i56 = uk0Var.f0;
                    int i57 = uk0Var.k0;
                    int i58 = uk0Var.g0;
                    int[] iArr3 = uk0Var.c0;
                    boolean z6 = iArr3[0] == 2 || iArr3[1] == 2;
                    if (i20 > 0 && z6) {
                        for (int i59 = 0; i59 < size3; i59++) {
                            tk0 tk0Var7 = (tk0) arrayList.get(i59);
                            if (i44 == 0) {
                                tk0Var7.e(i54 - tk0Var7.d());
                            } else {
                                tk0Var7.e(i54 - tk0Var7.c());
                            }
                        }
                    }
                    ay ayVar2 = uk0Var.A;
                    ay ayVar3 = uk0Var.z;
                    ay ayVar4 = uk0Var.x;
                    ay ayVar5 = uk0Var.y;
                    ay ayVar6 = ayVar2;
                    ay ayVar7 = ayVar3;
                    int i60 = 0;
                    int i61 = 0;
                    int i62 = 0;
                    while (i60 < size3) {
                        ay ayVar8 = ayVar2;
                        tk0 tk0Var8 = (tk0) arrayList.get(i60);
                        if (i44 == 0) {
                            if (i60 < size3 - 1) {
                                ayVar6 = ((tk0) arrayList.get(i60 + 1)).b.y;
                                ayVar = ayVar3;
                                i58 = 0;
                            } else {
                                i58 = uk0Var.g0;
                                ayVar6 = ayVar8;
                                ayVar = ayVar3;
                            }
                            ay ayVar9 = tk0Var8.b.A;
                            tk0Var8.f(i44, ayVar4, ayVar5, ayVar7, ayVar6, i55, i56, i57, i58, i54);
                            int max = Math.max(i61, tk0Var8.d());
                            int c2 = tk0Var8.c() + i62;
                            if (i60 > 0) {
                                c2 += uk0Var.D0;
                            }
                            i62 = c2;
                            i61 = max;
                            ayVar5 = ayVar9;
                            i56 = 0;
                        } else {
                            ayVar = ayVar3;
                            if (i60 < size3 - 1) {
                                ayVar7 = ((tk0) arrayList.get(i60 + 1)).b.x;
                                i57 = 0;
                            } else {
                                i57 = uk0Var.k0;
                                ayVar7 = ayVar;
                            }
                            ay ayVar10 = tk0Var8.b.z;
                            tk0Var8.f(i44, ayVar4, ayVar5, ayVar7, ayVar6, i55, i56, i57, i58, i54);
                            int d = tk0Var8.d() + i61;
                            int max2 = Math.max(i62, tk0Var8.c());
                            if (i60 > 0) {
                                d += uk0Var.C0;
                            }
                            i62 = max2;
                            i61 = d;
                            ayVar4 = ayVar10;
                            i55 = 0;
                        }
                        i60++;
                        ayVar2 = ayVar8;
                        ayVar3 = ayVar;
                    }
                    iArr[0] = i61;
                    iArr[1] = i62;
                    c = 0;
                    r35 = z;
                    int i63 = iArr[c] + i8 + i7;
                    int i64 = iArr[r35] + i14 + i13;
                    i15 = i9;
                    if (i15 == 1073741824) {
                    }
                    if (i16 == 1073741824) {
                    }
                    uk0Var.m0 = i17;
                    uk0Var.n0 = r13;
                    uk0Var.z(i17);
                    uk0Var.w(r13);
                    uk0Var.l0 = uk0Var.e0 > 0 ? r35 : false;
                }
            } else if (i43 != 2) {
                iArr = iArr2;
                i7 = i33;
                i8 = i32;
                i9 = mode;
                i10 = size;
                i11 = mode2;
                i12 = size2;
                i13 = i4;
                i14 = i5;
                c = 0;
                r35 = 1;
                int i632 = iArr[c] + i8 + i7;
                int i642 = iArr[r35] + i14 + i13;
                i15 = i9;
                if (i15 == 1073741824) {
                    i16 = i11;
                    i17 = i10;
                } else {
                    if (i15 == Integer.MIN_VALUE) {
                        i17 = Math.min(i632, i10);
                    } else if (i15 == 0) {
                        i17 = i632;
                    } else {
                        i16 = i11;
                        i17 = 0;
                    }
                    i16 = i11;
                }
                int min = i16 == 1073741824 ? i12 : i16 == Integer.MIN_VALUE ? Math.min(i642, i12) : i16 == 0 ? i642 : 0;
                uk0Var.m0 = i17;
                uk0Var.n0 = min;
                uk0Var.z(i17);
                uk0Var.w(min);
                uk0Var.l0 = uk0Var.e0 > 0 ? r35 : false;
            } else {
                int i65 = uk0Var.I0;
                if (i65 == 0) {
                    int i66 = uk0Var.H0;
                    if (i66 <= 0) {
                        int i67 = 0;
                        int i68 = 0;
                        i26 = 0;
                        while (true) {
                            i18 = i33;
                            if (i67 >= i6) {
                                break;
                            }
                            if (i67 > 0) {
                                i68 += uk0Var.C0;
                            }
                            py pyVar8 = pyVarArr3[i67];
                            if (pyVar8 != null) {
                                int D2 = uk0Var.D(pyVar8, i36) + i68;
                                if (D2 > i36) {
                                    break;
                                }
                                i26++;
                                i68 = D2;
                            }
                            i67++;
                            i33 = i18;
                        }
                    } else {
                        i18 = i33;
                        i26 = i66;
                    }
                    i25 = 0;
                } else {
                    i18 = i33;
                    i25 = uk0Var.H0;
                    if (i25 <= 0) {
                        int i69 = 0;
                        int i70 = 0;
                        for (int i71 = 0; i71 < i6; i71++) {
                            if (i71 > 0) {
                                i69 += uk0Var.D0;
                            }
                            py pyVar9 = pyVarArr3[i71];
                            if (pyVar9 != null) {
                                int C2 = uk0Var.C(pyVar9, i36) + i69;
                                if (C2 > i36) {
                                    break;
                                }
                                i70++;
                                i69 = C2;
                            }
                        }
                        i25 = i70;
                    }
                    i26 = 0;
                }
                if (uk0Var.M0 == null) {
                    uk0Var.M0 = new int[2];
                }
                boolean z7 = (i25 == 0 && i65 == 1) || (i26 == 0 && i65 == 0);
                while (!z7) {
                    if (i65 == 0) {
                        z3 = z7;
                        i25 = (int) Math.ceil(i6 / i26);
                    } else {
                        z3 = z7;
                        i26 = (int) Math.ceil(i6 / i25);
                    }
                    py[] pyVarArr4 = uk0Var.L0;
                    if (pyVarArr4 == null || pyVarArr4.length < i26) {
                        uk0Var.L0 = new py[i26];
                    } else {
                        Arrays.fill(pyVarArr4, (Object) null);
                    }
                    py[] pyVarArr5 = uk0Var.K0;
                    if (pyVarArr5 == null || pyVarArr5.length < i25) {
                        uk0Var.K0 = new py[i25];
                    } else {
                        Arrays.fill(pyVarArr5, (Object) null);
                    }
                    for (int i72 = 0; i72 < i26; i72++) {
                        int i73 = 0;
                        while (i73 < i25) {
                            int i74 = (i73 * i26) + i72;
                            int i75 = i32;
                            if (i65 == 1) {
                                i74 = (i72 * i25) + i73;
                            }
                            int i76 = i74;
                            if (i76 < pyVarArr3.length && (pyVar2 = pyVarArr3[i76]) != null) {
                                int D3 = uk0Var.D(pyVar2, i36);
                                i27 = size2;
                                py pyVar10 = uk0Var.L0[i72];
                                if (pyVar10 == null || pyVar10.m() < D3) {
                                    uk0Var.L0[i72] = pyVar2;
                                }
                                int C3 = uk0Var.C(pyVar2, i36);
                                py pyVar11 = uk0Var.K0[i73];
                                if (pyVar11 == null || pyVar11.j() < C3) {
                                    uk0Var.K0[i73] = pyVar2;
                                }
                            } else {
                                i27 = size2;
                            }
                            i73++;
                            i32 = i75;
                            size2 = i27;
                        }
                    }
                    int i77 = i32;
                    int i78 = size2;
                    int i79 = 0;
                    for (int i80 = 0; i80 < i26; i80++) {
                        py pyVar12 = uk0Var.L0[i80];
                        if (pyVar12 != null) {
                            if (i80 > 0) {
                                i79 += uk0Var.C0;
                            }
                            i79 = uk0Var.D(pyVar12, i36) + i79;
                        }
                    }
                    int i81 = 0;
                    for (int i82 = 0; i82 < i25; i82++) {
                        py pyVar13 = uk0Var.K0[i82];
                        if (pyVar13 != null) {
                            if (i82 > 0) {
                                i81 += uk0Var.D0;
                            }
                            i81 = uk0Var.C(pyVar13, i36) + i81;
                        }
                    }
                    iArr2[0] = i79;
                    iArr2[1] = i81;
                    if (i65 == 0) {
                        if (i79 > i36 && i26 > 1) {
                            i26--;
                            z7 = z3;
                        }
                        z7 = true;
                    } else {
                        if (i81 > i36 && i25 > 1) {
                            i25--;
                            z7 = z3;
                        }
                        z7 = true;
                    }
                    i32 = i77;
                    size2 = i78;
                }
                i19 = i32;
                i12 = size2;
                z2 = true;
                int[] iArr4 = uk0Var.M0;
                iArr4[0] = i26;
                iArr4[1] = i25;
            }
            z = z2;
            iArr = iArr2;
            i9 = mode;
            i10 = size;
            i11 = mode2;
            i7 = i18;
            i13 = i4;
            i14 = i5;
            i8 = i19;
            c = 0;
            r35 = z;
            int i6322 = iArr[c] + i8 + i7;
            int i6422 = iArr[r35] + i14 + i13;
            i15 = i9;
            if (i15 == 1073741824) {
            }
            if (i16 == 1073741824) {
            }
            uk0Var.m0 = i17;
            uk0Var.n0 = min;
            uk0Var.z(i17);
            uk0Var.w(min);
            uk0Var.l0 = uk0Var.e0 > 0 ? r35 : false;
        } else {
            iArr = iArr2;
            i7 = i33;
            i8 = i32;
            i9 = mode;
            i10 = size;
            i11 = mode2;
            i12 = size2;
            i13 = i4;
            i14 = i5;
            z = true;
            r35 = 1;
            int i83 = i36;
            int i84 = uk0Var.I0;
            if (i6 != 0) {
                if (arrayList.size() == 0) {
                    tk0Var = new tk0(uk0Var, i84, uk0Var.x, uk0Var.y, uk0Var.z, uk0Var.A, i83);
                    arrayList.add(tk0Var);
                } else {
                    tk0Var = (tk0) arrayList.get(0);
                    tk0Var.c = 0;
                    tk0Var.b = null;
                    tk0Var.l = 0;
                    tk0Var.m = 0;
                    tk0Var.n = 0;
                    tk0Var.o = 0;
                    tk0Var.p = 0;
                    tk0Var.f(i84, uk0Var.x, uk0Var.y, uk0Var.z, uk0Var.A, uk0Var.j0, uk0Var.f0, uk0Var.k0, uk0Var.g0, i83);
                }
                for (int i85 = 0; i85 < i6; i85++) {
                    tk0Var.a(pyVarArr3[i85]);
                }
                c = 0;
                iArr[0] = tk0Var.d();
                iArr[1] = tk0Var.c();
                int i63222 = iArr[c] + i8 + i7;
                int i64222 = iArr[r35] + i14 + i13;
                i15 = i9;
                if (i15 == 1073741824) {
                }
                if (i16 == 1073741824) {
                }
                uk0Var.m0 = i17;
                uk0Var.n0 = min;
                uk0Var.z(i17);
                uk0Var.w(min);
                uk0Var.l0 = uk0Var.e0 > 0 ? r35 : false;
            }
            c = 0;
            r35 = z;
            int i632222 = iArr[c] + i8 + i7;
            int i642222 = iArr[r35] + i14 + i13;
            i15 = i9;
            if (i15 == 1073741824) {
            }
            if (i16 == 1073741824) {
            }
            uk0Var.m0 = i17;
            uk0Var.n0 = min;
            uk0Var.z(i17);
            uk0Var.w(min);
            uk0Var.l0 = uk0Var.e0 > 0 ? r35 : false;
        }
        setMeasuredDimension(uk0Var.m0, uk0Var.n0);
    }

    @Override // a.dy, android.view.View
    public final void onMeasure(int i, int i2) {
        h(this.k, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.k.y0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.k.s0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.k.z0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.k.t0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.k.E0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.k.w0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.k.C0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.k.q0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.k.H0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.k.I0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        uk0 uk0Var = this.k;
        uk0Var.f0 = i;
        uk0Var.g0 = i;
        uk0Var.h0 = i;
        uk0Var.i0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.k.g0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.k.j0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.k.k0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.k.f0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.k.F0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.k.x0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.k.D0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.k.r0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.k.G0 = i;
        requestLayout();
    }
}
