package a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.model.PowerStatAVG;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zi extends wb1 {
    public final Context f;
    public final List g;
    public final long h;
    public final int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public List o;
    public final pp p;
    public final bk q;
    public final HashMap r;
    public final long s;
    public final mz t;

    public zi(Context context, ArrayList arrayList, long j, int i) {
        xk1.A(context, "context");
        this.f = context;
        this.g = arrayList;
        this.h = j;
        this.i = i;
        this.j = true;
        fq fqVar = Scene.e;
        int i2 = 0;
        this.m = nv1.t("pu_group_games_collapsed", false);
        this.n = nv1.t("pu_group_apps_collapsed", false);
        this.o = ud0.c;
        this.p = new pp(context, i2, 6, i2);
        this.q = new bk(context);
        this.r = new HashMap();
        this.s = 3L;
        this.t = new mz();
        s();
    }

    public static PowerStatAVG r(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double d = 0.0d;
        int i = 0;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            PowerStatAVG powerStatAVG = (PowerStatAVG) it.next();
            int i6 = powerStatAVG.count;
            i += i6;
            d += i6 * powerStatAVG.power;
            i2 = Math.max(powerStatAVG.maxTemperature, i2);
            i3 = Math.max(powerStatAVG.minTemperature, i3);
            int i7 = powerStatAVG.current;
            int i8 = powerStatAVG.count;
            i5 += i7 * i8;
            i4 += i8 * powerStatAVG.avgTemperature;
        }
        PowerStatAVG powerStatAVG2 = new PowerStatAVG();
        powerStatAVG2.packageName = "Others";
        powerStatAVG2.count = i;
        powerStatAVG2.power = d / i;
        powerStatAVG2.maxTemperature = i2;
        powerStatAVG2.minTemperature = i3;
        powerStatAVG2.avgTemperature = i4 / i;
        powerStatAVG2.mode = "";
        powerStatAVG2.current = i5 / i;
        return powerStatAVG2;
    }

    @Override // a.wb1
    public final int c() {
        return this.o.size();
    }

    @Override // a.wb1
    public final long d(int i) {
        return i;
    }

    @Override // a.wb1
    public final int e(int i) {
        return this.o.get(i) instanceof wi ? 1 : 0;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        yi yiVar = (yi) this.o.get(i);
        if (yiVar instanceof wi) {
            si siVar = (si) vc1Var;
            wi wiVar = (wi) yiVar;
            xk1.A(wiVar, "row");
            siVar.v.setText(wiVar.b);
            siVar.w.setText(wiVar.c);
            siVar.x.setText(wiVar.d);
            int i2 = (wiVar.f || !wiVar.g) ? 4 : 0;
            ImageView imageView = siVar.u;
            imageView.setVisibility(i2);
            imageView.setRotation(wiVar.e ? -90.0f : 0.0f);
            return;
        }
        if (yiVar instanceof xi) {
            vi viVar = (vi) vc1Var;
            PowerStatAVG powerStatAVG = ((xi) yiVar).f713a;
            xk1.A(powerStatAVG, "batteryStats");
            View view = viVar.y;
            if (view == null) {
                xk1.C1("itemModeDot");
                throw null;
            }
            String str = powerStatAVG.mode;
            xk1.z(str, "batteryStats.mode");
            view.setVisibility(str.length() == 0 ? 8 : 0);
            View view2 = viVar.y;
            if (view2 == null) {
                xk1.C1("itemModeDot");
                throw null;
            }
            ql qlVar = a41.c;
            String str2 = powerStatAVG.mode;
            xk1.z(str2, "batteryStats.mode");
            view2.setBackground(ga1.m(str2));
            zi ziVar = viVar.B;
            if (ziVar.k) {
                TextView textView = viVar.w;
                if (textView == null) {
                    xk1.C1("itemAvg");
                    throw null;
                }
                dl1.v(new Object[]{Double.valueOf((-powerStatAVG.power) / 1000), Integer.valueOf(powerStatAVG.avgTemperature)}, 2, "%.2fW, %d℃", "format(format, *args)", textView);
            } else {
                TextView textView2 = viVar.w;
                if (textView2 == null) {
                    xk1.C1("itemAvg");
                    throw null;
                }
                dl1.v(new Object[]{Integer.valueOf(-powerStatAVG.current), Integer.valueOf(powerStatAVG.avgTemperature)}, 2, "%dmA, %d℃", "format(format, *args)", textView2);
            }
            TextView textView3 = viVar.x;
            if (textView3 == null) {
                xk1.C1("itemMax");
                throw null;
            }
            dl1.v(new Object[]{Integer.valueOf(powerStatAVG.maxTemperature)}, 1, "%d℃", "format(format, *args)", textView3);
            TextView textView4 = viVar.z;
            if (textView4 == null) {
                xk1.C1("itemTimes");
                throw null;
            }
            ziVar.t.getClass();
            textView4.setText(mz.q((ziVar.s * powerStatAVG.count) / 60.0d));
            String str3 = powerStatAVG.packageName;
            xk1.z(str3, "app");
            if (str3.length() > 0) {
                viVar.A = str3;
                q30.K0(q30.b(za0.b), null, new ui(ziVar, str3, viVar, null), 3);
                return;
            }
            TextView textView5 = viVar.u;
            if (textView5 == null) {
                xk1.C1("itemTitle");
                throw null;
            }
            textView5.setText("???");
            ImageView imageView2 = viVar.v;
            if (imageView2 != null) {
                imageView2.setImageDrawable((Drawable) ziVar.p.G.a());
            } else {
                xk1.C1("itemIcon");
                throw null;
            }
        }
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        LayoutInflater from = LayoutInflater.from(this.f);
        if (i == 1) {
            View inflate = from.inflate(R.layout.list_item_battery_group, (ViewGroup) recyclerView, false);
            xk1.z(inflate, "inflater.inflate(R.layou…ery_group, parent, false)");
            return new si(this, inflate);
        }
        View inflate2 = from.inflate(R.layout.list_item_battery_record, (ViewGroup) recyclerView, false);
        xk1.z(inflate2, "convertView");
        vi viVar = new vi(this, inflate2);
        View findViewById = inflate2.findViewById(R.id.itemAvgIO);
        xk1.z(findViewById, "convertView.findViewById(R.id.itemAvgIO)");
        viVar.w = (TextView) findViewById;
        View findViewById2 = inflate2.findViewById(R.id.itemModeDot);
        xk1.z(findViewById2, "convertView.findViewById(R.id.itemModeDot)");
        viVar.y = findViewById2;
        View findViewById3 = inflate2.findViewById(R.id.itemTemperature);
        xk1.z(findViewById3, "convertView.findViewById(R.id.itemTemperature)");
        viVar.x = (TextView) findViewById3;
        View findViewById4 = inflate2.findViewById(R.id.itemCounts);
        xk1.z(findViewById4, "convertView.findViewById(R.id.itemCounts)");
        viVar.z = (TextView) findViewById4;
        View findViewById5 = inflate2.findViewById(R.id.itemTitle);
        xk1.z(findViewById5, "convertView.findViewById(R.id.itemTitle)");
        viVar.u = (TextView) findViewById5;
        View findViewById6 = inflate2.findViewById(R.id.itemIcon);
        xk1.z(findViewById6, "convertView.findViewById(R.id.itemIcon)");
        viVar.v = (ImageView) findViewById6;
        return viVar;
    }

    public final void p(ArrayList arrayList, boolean z, ArrayList arrayList2, boolean z2) {
        String m;
        long j = 0;
        while (arrayList2.iterator().hasNext()) {
            j += ((PowerStatAVG) r2.next()).count;
        }
        this.t.getClass();
        String q = mz.q((this.s * j) / 60.0d);
        if (j <= 0) {
            m = this.k ? "--W" : "--mA";
        } else {
            double d = 0.0d;
            if (this.k) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    d += ((PowerStatAVG) it.next()).power * r9.count;
                }
                m = dl1.m(new Object[]{Double.valueOf((-(d / j)) / 1000)}, 1, "%.2fW", "format(format, *args)");
            } else {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    PowerStatAVG powerStatAVG = (PowerStatAVG) it2.next();
                    d += powerStatAVG.current * powerStatAVG.count;
                }
                m = dl1.m(new Object[]{Integer.valueOf(-((int) (d / j)))}, 1, "%dmA", "format(format, *args)");
            }
        }
        String str = m;
        String string = this.f.getString(z ? R.string.power_group_games : R.string.power_group_apps);
        xk1.z(string, "context.getString(\n     …up_apps\n                )");
        arrayList.add(new wi(z, string, str, q, z2, false, !arrayList2.isEmpty(), 32));
        if (z2) {
            return;
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList.add(new xi((PowerStatAVG) it3.next()));
        }
    }

    public final boolean q(String str) {
        HashMap hashMap = this.r;
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = Boolean.valueOf(xk1.g(this.q.c(str), Boolean.TRUE));
            hashMap.put(str, obj);
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void s() {
        ArrayList arrayList;
        boolean z = this.j;
        int i = 20;
        List list = this.g;
        List<PowerStatAVG> L2 = z ? ww.L2(list, new vz(18)) : this.k ? ww.L2(list, new vz(19)) : ww.L2(list, new vz(i));
        if (this.l) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (PowerStatAVG powerStatAVG : L2) {
                String str = powerStatAVG.packageName;
                xk1.z(str, "item.packageName");
                if (q(str)) {
                    if (powerStatAVG.count >= 20) {
                        arrayList2.add(powerStatAVG);
                    } else {
                        arrayList4.add(powerStatAVG);
                    }
                } else if (powerStatAVG.count >= 20) {
                    arrayList3.add(powerStatAVG);
                } else {
                    arrayList5.add(powerStatAVG);
                }
            }
            if (arrayList5.size() == 1) {
                arrayList3.add(arrayList5.get(0));
            } else if (arrayList5.size() > 1) {
                arrayList3.add(r(arrayList5));
            }
            if (arrayList4.size() == 1) {
                arrayList2.add(arrayList4.get(0));
            } else if (arrayList4.size() > 1) {
                arrayList2.add(r(arrayList4));
            }
            arrayList = new ArrayList(L2.size() + 3);
            p(arrayList, true, arrayList2, this.m);
            p(arrayList, false, arrayList3, this.n);
            long j = this.h;
            if (j > 0) {
                double d = j;
                double d2 = d / 3600000.0d;
                double d3 = d2 > 0.0d ? this.i / d2 : 0.0d;
                String string = this.f.getString(R.string.power_group_standby);
                xk1.z(string, "context.getString(R.string.power_group_standby)");
                String m = dl1.m(new Object[]{Double.valueOf(d3)}, 1, "%.1f%%/h", "format(format, *args)");
                this.t.getClass();
                arrayList.add(new wi(false, string, m, mz.q(d / 60000.0d), false, true, false, 64));
            }
        } else {
            arrayList = new ArrayList(sq.Y1(L2, 10));
            Iterator it = L2.iterator();
            while (it.hasNext()) {
                arrayList.add(new xi((PowerStatAVG) it.next()));
            }
        }
        this.o = arrayList;
    }
}
