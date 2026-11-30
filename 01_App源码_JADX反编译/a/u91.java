package a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.model.ProcessInfo;
import com.omarea.ui.procs.ProcessGroupView;
import com.omarea.vtools.R;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class u91 extends wb1 {
    public ArrayList f = new ArrayList();
    public final /* synthetic */ ProcessGroupView g;

    public u91(ProcessGroupView processGroupView) {
        this.g = processGroupView;
        o();
    }

    @Override // a.wb1
    public final int c() {
        return this.f.size();
    }

    @Override // a.wb1
    public final long d(int i) {
        q91 q91Var = (q91) this.f.get(i);
        if (q91Var.f482a) {
            return (q91Var.b.hashCode() & 2147483647L) | 4611686018427387904L;
        }
        xk1.x(q91Var.e);
        return r5.pid;
    }

    @Override // a.wb1
    public final int e(int i) {
        return !((q91) this.f.get(i)).f482a ? 1 : 0;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        Object obj = this.f.get(i);
        xk1.z(obj, "rows[position]");
        q91 q91Var = (q91) obj;
        Drawable drawable = null;
        if (vc1Var instanceof s91) {
            s91 s91Var = (s91) vc1Var;
            s91Var.u.setRotation(q91Var.i ? 0.0f : -90.0f);
            TextView textView = s91Var.w;
            ProcessGroupView processGroupView = s91Var.A.g;
            textView.setText(ProcessGroupView.d(processGroupView, ProcessGroupView.c(processGroupView, q91Var)));
            s91Var.x.setVisibility(8);
            ProcessGroupView processGroupView2 = s91Var.A.g;
            ImageView imageView = s91Var.v;
            String str = q91Var.d;
            processGroupView2.getClass();
            if (str == null || str.length() == 0) {
                imageView.setImageResource(R.drawable.app_user);
            } else {
                try {
                    drawable = processGroupView2.m.b2(str);
                } catch (Exception unused) {
                }
                if (drawable == null) {
                    Context context = processGroupView2.getContext();
                    Object obj2 = gz.f201a;
                    drawable = ez.b(context, R.drawable.app_user);
                }
                imageView.setImageDrawable(drawable);
            }
            s91Var.u(q91Var);
            return;
        }
        if (vc1Var instanceof t91) {
            t91 t91Var = (t91) vc1Var;
            ProcessInfo processInfo = q91Var.e;
            xk1.x(processInfo);
            boolean g = xk1.g(processInfo.friendlyName, processInfo.name);
            TextView textView2 = t91Var.v;
            TextView textView3 = t91Var.w;
            u91 u91Var = t91Var.A;
            if (g) {
                ProcessGroupView processGroupView3 = u91Var.g;
                String str2 = processInfo.friendlyName;
                if (str2 == null) {
                    str2 = "";
                }
                textView2.setText(ProcessGroupView.d(processGroupView3, str2));
                textView3.setVisibility(8);
                textView3.setText("");
            } else {
                ProcessGroupView processGroupView4 = u91Var.g;
                String str3 = processInfo.friendlyName;
                if (str3 == null) {
                    str3 = "";
                }
                textView2.setText(ProcessGroupView.d(processGroupView4, str3));
                textView3.setVisibility(0);
                ProcessGroupView processGroupView5 = u91Var.g;
                String str4 = processInfo.name;
                textView3.setText(ProcessGroupView.d(processGroupView5, str4 != null ? str4 : ""));
            }
            t91Var.x.setText(ProcessGroupView.d(u91Var.g, String.valueOf(processInfo.pid)));
            t91Var.u(processInfo);
            ProcessGroupView processGroupView6 = u91Var.g;
            if (processGroupView6.e(processInfo)) {
                try {
                    pp ppVar = processGroupView6.m;
                    String str5 = processInfo.name;
                    xk1.z(str5, "item.name");
                    drawable = ppVar.b2((String) ww.w2(am1.w2(str5, new String[]{":"}, 0, 6)));
                } catch (Exception unused2) {
                }
                if (drawable == null) {
                    drawable = processGroupView6.n;
                }
            } else {
                drawable = processGroupView6.o;
            }
            t91Var.u.setImageDrawable(drawable);
        }
    }

    @Override // a.wb1
    public final void j(vc1 vc1Var, int i, List list) {
        xk1.A(list, "payloads");
        if (!list.contains(1)) {
            i(vc1Var, i);
            return;
        }
        Object obj = this.f.get(i);
        xk1.z(obj, "rows[position]");
        q91 q91Var = (q91) obj;
        if (vc1Var instanceof s91) {
            ((s91) vc1Var).u(q91Var);
        } else if (vc1Var instanceof t91) {
            ProcessInfo processInfo = q91Var.e;
            xk1.x(processInfo);
            ((t91) vc1Var).u(processInfo);
        }
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        LayoutInflater from = LayoutInflater.from(recyclerView.getContext());
        ProcessGroupView processGroupView = this.g;
        if (i == 0) {
            View inflate = from.inflate(R.layout.list_item_process_group, (ViewGroup) recyclerView, false);
            xk1.z(inflate, "view");
            s91 s91Var = new s91(this, inflate);
            inflate.setOnClickListener(new vh(s91Var, processGroupView, this, 7));
            return s91Var;
        }
        View inflate2 = from.inflate(R.layout.list_item_process_group_child, (ViewGroup) recyclerView, false);
        xk1.z(inflate2, "view");
        t91 t91Var = new t91(this, inflate2);
        inflate2.setOnClickListener(new vh(t91Var, this, processGroupView, 8));
        return t91Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b8, code lost:
    
        if (r9[(r7 + 1) + r10] > r9[(r7 - 1) + r10]) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(ArrayList arrayList) {
        int[] iArr;
        v91 v91Var;
        ra0 ra0Var;
        ArrayList arrayList2;
        int i;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ta0 ta0Var;
        ua0 ua0Var;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ta0 ta0Var2;
        int i2;
        ua0 ua0Var2;
        ua0 ua0Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList7 = this.f;
        if (arrayList7.isEmpty()) {
            this.f = arrayList;
            f();
            return;
        }
        v91 v91Var2 = new v91(arrayList7, arrayList);
        int size = arrayList7.size();
        int size2 = arrayList.size();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ta0 ta0Var3 = new ta0();
        int i10 = 0;
        ta0Var3.f578a = 0;
        ta0Var3.b = size;
        ta0Var3.c = 0;
        ta0Var3.d = size2;
        arrayList9.add(ta0Var3);
        int i11 = size + size2;
        int i12 = 1;
        int i13 = 2;
        int i14 = (((i11 + 1) / 2) * 2) + 1;
        int[] iArr2 = new int[i14];
        int i15 = i14 / 2;
        int[] iArr3 = new int[i14];
        ArrayList arrayList10 = new ArrayList();
        while (!arrayList9.isEmpty()) {
            ta0 ta0Var4 = (ta0) arrayList9.remove(arrayList9.size() - i12);
            if (ta0Var4.b() >= i12 && ta0Var4.a() >= i12) {
                int a2 = ((ta0Var4.a() + ta0Var4.b()) + i12) / i13;
                int i16 = i12 + i15;
                iArr2[i16] = ta0Var4.f578a;
                iArr3[i16] = ta0Var4.b;
                int i17 = i10;
                while (i17 < a2) {
                    int i18 = Math.abs(ta0Var4.b() - ta0Var4.a()) % 2 == i12 ? i12 : i10;
                    int b = ta0Var4.b() - ta0Var4.a();
                    int i19 = -i17;
                    int i20 = i19;
                    while (true) {
                        if (i20 > i17) {
                            arrayList3 = arrayList9;
                            i2 = a2;
                            ua0Var2 = null;
                            break;
                        }
                        if (i20 != i19) {
                            if (i20 != i17) {
                                i2 = a2;
                            } else {
                                i2 = a2;
                            }
                            i6 = iArr2[(i20 - 1) + i15];
                            i7 = i6 + 1;
                            i8 = ((i7 - ta0Var4.f578a) + ta0Var4.c) - i20;
                            int i21 = (i17 == 0 && i7 == i6) ? i8 - 1 : i8;
                            arrayList3 = arrayList9;
                            while (i7 < ta0Var4.b && i8 < ta0Var4.d && v91Var2.b(i7, i8)) {
                                i7++;
                                i8++;
                            }
                            iArr2[i20 + i15] = i7;
                            if (i18 == 0) {
                                int i22 = b - i20;
                                i9 = i18;
                                if (i22 >= i19 + 1 && i22 <= i17 - 1 && iArr3[i22 + i15] <= i7) {
                                    ua0Var2 = new ua0();
                                    ua0Var2.f611a = i6;
                                    ua0Var2.b = i21;
                                    ua0Var2.c = i7;
                                    ua0Var2.d = i8;
                                    ua0Var2.e = false;
                                    break;
                                }
                            } else {
                                i9 = i18;
                            }
                            i20 += 2;
                            arrayList9 = arrayList3;
                            a2 = i2;
                            i18 = i9;
                        } else {
                            i2 = a2;
                        }
                        i6 = iArr2[i20 + 1 + i15];
                        i7 = i6;
                        i8 = ((i7 - ta0Var4.f578a) + ta0Var4.c) - i20;
                        if (i17 == 0) {
                        }
                        arrayList3 = arrayList9;
                        while (i7 < ta0Var4.b) {
                            i7++;
                            i8++;
                        }
                        iArr2[i20 + i15] = i7;
                        if (i18 == 0) {
                        }
                        i20 += 2;
                        arrayList9 = arrayList3;
                        a2 = i2;
                        i18 = i9;
                    }
                    if (ua0Var2 != null) {
                        ua0Var = ua0Var2;
                        arrayList4 = arrayList10;
                        ta0Var = ta0Var4;
                        break;
                    }
                    boolean z = (ta0Var4.b() - ta0Var4.a()) % 2 == 0;
                    int b2 = ta0Var4.b() - ta0Var4.a();
                    int i23 = i19;
                    while (true) {
                        if (i23 > i17) {
                            arrayList4 = arrayList10;
                            ta0Var = ta0Var4;
                            ua0Var3 = null;
                            break;
                        }
                        if (i23 == i19 || (i23 != i17 && iArr3[i23 + 1 + i15] < iArr3[(i23 - 1) + i15])) {
                            i3 = iArr3[i23 + 1 + i15];
                            i4 = i3;
                        } else {
                            i3 = iArr3[(i23 - 1) + i15];
                            i4 = i3 - 1;
                        }
                        int i24 = ta0Var4.d - ((ta0Var4.b - i4) - i23);
                        int i25 = (i17 == 0 || i4 != i3) ? i24 : i24 + 1;
                        arrayList4 = arrayList10;
                        while (i4 > ta0Var4.f578a && i24 > ta0Var4.c) {
                            ta0Var = ta0Var4;
                            if (!v91Var2.b(i4 - 1, i24 - 1)) {
                                break;
                            }
                            i4--;
                            i24--;
                            ta0Var4 = ta0Var;
                        }
                        ta0Var = ta0Var4;
                        iArr3[i23 + i15] = i4;
                        if (z && (i5 = b2 - i23) >= i19 && i5 <= i17 && iArr2[i5 + i15] >= i4) {
                            ua0Var3 = new ua0();
                            ua0Var3.f611a = i4;
                            ua0Var3.b = i24;
                            ua0Var3.c = i3;
                            ua0Var3.d = i25;
                            ua0Var3.e = true;
                            break;
                        }
                        i23 += 2;
                        arrayList10 = arrayList4;
                        ta0Var4 = ta0Var;
                    }
                    if (ua0Var3 != null) {
                        ua0Var = ua0Var3;
                        break;
                    }
                    i17++;
                    arrayList10 = arrayList4;
                    arrayList9 = arrayList3;
                    a2 = i2;
                    ta0Var4 = ta0Var;
                    i12 = 1;
                    i10 = 0;
                }
            }
            arrayList3 = arrayList9;
            arrayList4 = arrayList10;
            ta0Var = ta0Var4;
            ua0Var = null;
            if (ua0Var != null) {
                if (ua0Var.a() > 0) {
                    int i26 = ua0Var.d;
                    int i27 = ua0Var.b;
                    int i28 = i26 - i27;
                    int i29 = ua0Var.c;
                    int i30 = ua0Var.f611a;
                    int i31 = i29 - i30;
                    arrayList8.add(i28 != i31 ? ua0Var.e ? new qa0(i30, i27, ua0Var.a()) : i28 > i31 ? new qa0(i30, i27 + 1, ua0Var.a()) : new qa0(i30 + 1, i27, ua0Var.a()) : new qa0(i30, i27, i31));
                }
                if (arrayList4.isEmpty()) {
                    ta0Var2 = new ta0();
                    arrayList5 = arrayList4;
                } else {
                    arrayList5 = arrayList4;
                    ta0Var2 = (ta0) arrayList5.remove(arrayList4.size() - 1);
                }
                ta0 ta0Var5 = ta0Var;
                ta0Var2.f578a = ta0Var5.f578a;
                ta0Var2.c = ta0Var5.c;
                ta0Var2.b = ua0Var.f611a;
                ta0Var2.d = ua0Var.b;
                arrayList6 = arrayList3;
                arrayList6.add(ta0Var2);
                ta0Var5.b = ta0Var5.b;
                ta0Var5.d = ta0Var5.d;
                ta0Var5.f578a = ua0Var.c;
                ta0Var5.c = ua0Var.d;
                arrayList6.add(ta0Var5);
            } else {
                arrayList5 = arrayList4;
                arrayList6 = arrayList3;
                arrayList5.add(ta0Var);
            }
            arrayList10 = arrayList5;
            arrayList9 = arrayList6;
            i12 = 1;
            i13 = 2;
            i10 = 0;
        }
        Collections.sort(arrayList8, q30.n);
        ra0 ra0Var2 = new ra0(v91Var2, arrayList8, iArr2, iArr3);
        this.f = arrayList;
        of ofVar = new of(this);
        ds dsVar = ofVar instanceof ds ? (ds) ofVar : new ds(ofVar);
        ArrayDeque arrayDeque = new ArrayDeque();
        int size3 = arrayList8.size() - 1;
        int i32 = ra0Var2.d;
        int i33 = ra0Var2.e;
        int i34 = i32;
        while (size3 >= 0) {
            qa0 qa0Var = (qa0) arrayList8.get(size3);
            int i35 = qa0Var.f483a;
            int i36 = qa0Var.c;
            int i37 = i35 + i36;
            int i38 = qa0Var.b;
            int i39 = i38 + i36;
            while (true) {
                iArr = ra0Var2.f505a;
                v91Var = ra0Var2.c;
                if (i34 <= i37) {
                    break;
                }
                i34--;
                int i40 = iArr[i34];
                if ((i40 & 12) != 0) {
                    int i41 = i40 >> 4;
                    arrayList2 = arrayList8;
                    i = i33;
                    sa0 a3 = ra0.a(arrayDeque, i41, false);
                    if (a3 != null) {
                        int i42 = (i32 - a3.b) - 1;
                        dsVar.c(i34, i42);
                        if ((i40 & 4) != 0) {
                            dsVar.e(i42, 1, v91Var.c(i34, i41));
                        }
                    } else {
                        arrayDeque.add(new sa0(i34, (i32 - i34) - 1, true));
                    }
                } else {
                    arrayList2 = arrayList8;
                    i = i33;
                    dsVar.a(i34, 1);
                    i32--;
                }
                i33 = i;
                arrayList8 = arrayList2;
            }
            ArrayList arrayList11 = arrayList8;
            while (i33 > i39) {
                i33--;
                int i43 = ra0Var2.b[i33];
                if ((i43 & 12) != 0) {
                    int i44 = i43 >> 4;
                    ra0Var = ra0Var2;
                    sa0 a4 = ra0.a(arrayDeque, i44, true);
                    if (a4 == null) {
                        arrayDeque.add(new sa0(i33, i32 - i34, false));
                    } else {
                        dsVar.c((i32 - a4.b) - 1, i34);
                        if ((i43 & 4) != 0) {
                            dsVar.e(i34, 1, v91Var.c(i44, i33));
                        }
                    }
                } else {
                    ra0Var = ra0Var2;
                    dsVar.b(i34, 1);
                    i32++;
                }
                ra0Var2 = ra0Var;
            }
            ra0 ra0Var3 = ra0Var2;
            i34 = qa0Var.f483a;
            int i45 = i34;
            int i46 = i38;
            for (int i47 = 0; i47 < i36; i47++) {
                if ((iArr[i45] & 15) == 2) {
                    dsVar.e(i45, 1, v91Var.c(i45, i46));
                }
                i45++;
                i46++;
            }
            size3--;
            i33 = i38;
            arrayList8 = arrayList11;
            ra0Var2 = ra0Var3;
        }
        dsVar.d();
    }
}
