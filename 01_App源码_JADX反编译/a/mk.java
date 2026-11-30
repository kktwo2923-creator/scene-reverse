package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.PowerStatSession;
import com.omarea.vtools.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class mk extends wb1 {
    public final Context f;
    public final ArrayList g;
    public int h;
    public boolean i;
    public ArrayList j;
    public final SimpleDateFormat k = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    public final SimpleDateFormat l = new SimpleDateFormat("HH:mm:ss");
    public final up1 m = new up1(0);
    public final mz n = new mz();
    public jk o;
    public jk p;

    public mk(Context context, ArrayList arrayList, int i) {
        this.f = context;
        this.g = arrayList;
        this.h = i;
        this.j = arrayList;
    }

    @Override // a.wb1
    public final int c() {
        return this.j.size();
    }

    @Override // a.wb1
    public final long d(int i) {
        return i;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, final int i) {
        String str;
        kk kkVar = (kk) vc1Var;
        kkVar.f642a.setOnClickListener(new aj(this, i, kkVar, 2));
        ImageButton imageButton = kkVar.B;
        final int i2 = 0;
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: a.ik
                public final /* synthetic */ mk d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    int i4 = i;
                    mk mkVar = this.d;
                    switch (i3) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(mkVar, "this$0");
                            mkVar.q(-1, false);
                            jk jkVar = mkVar.p;
                            if (jkVar != null) {
                                ((k60) jkVar).a(i4);
                                break;
                            }
                            break;
                        default:
                            xk1.A(mkVar, "this$0");
                            mkVar.q(i4, true);
                            break;
                    }
                }
            });
        }
        ImageButton imageButton2 = kkVar.A;
        if (imageButton2 != null) {
            final int i3 = 1;
            imageButton2.setOnClickListener(new View.OnClickListener(this) { // from class: a.ik
                public final /* synthetic */ mk d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i3;
                    int i4 = i;
                    mk mkVar = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(mkVar, "this$0");
                            mkVar.q(-1, false);
                            jk jkVar = mkVar.p;
                            if (jkVar != null) {
                                ((k60) jkVar).a(i4);
                                break;
                            }
                            break;
                        default:
                            xk1.A(mkVar, "this$0");
                            mkVar.q(i4, true);
                            break;
                    }
                }
            });
        }
        Object obj = this.j.get(i);
        xk1.z(obj, "filterResult[position]");
        PowerStatSession powerStatSession = (PowerStatSession) obj;
        TextView textView = kkVar.y;
        if (textView != null) {
            Double valueOf = Double.valueOf(powerStatSession.avgPower / (-1000));
            double d = powerStatSession.avgPower * 100.0d;
            ym1 ym1Var = jt0.c;
            dl1.v(new Object[]{valueOf, Double.valueOf(d / jt0.d())}, 2, "%.2fW  %.1f%%/h", "format(format, *args)", textView);
        }
        TextView textView2 = kkVar.w;
        mz mzVar = this.n;
        if (textView2 != null) {
            mzVar.getClass();
            textView2.setText(mz.G((powerStatSession.used * 3000) / 60000.0d) + " / " + mz.G((powerStatSession.endTime - powerStatSession.beginTime) / 60000.0d));
        }
        if (powerStatSession.avgPower < 0.0d) {
            ym1 ym1Var2 = jt0.c;
            double d2 = (jt0.d() / (-powerStatSession.avgPower)) * 60 * 0.9d;
            mzVar.getClass();
            str = mz.G(d2);
        } else {
            str = "--";
        }
        TextView textView3 = kkVar.x;
        if (textView3 != null) {
            textView3.setText(this.f.getString(R.string.power_predict) + ": " + str);
        }
        long j = powerStatSession.beginTime;
        this.m.getClass();
        if (up1.d(j)) {
            View view = kkVar.u;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView4 = kkVar.v;
            if (textView4 != null) {
                textView4.setText(this.l.format(Long.valueOf(powerStatSession.beginTime)));
            }
        } else {
            View view2 = kkVar.u;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            TextView textView5 = kkVar.v;
            if (textView5 != null) {
                textView5.setText(this.k.format(Long.valueOf(powerStatSession.beginTime)));
            }
        }
        if (i == this.h) {
            View view3 = kkVar.z;
            if (view3 != null) {
                view3.setAlpha(0.7f);
            }
        } else {
            View view4 = kkVar.z;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
        }
        if (this.i && this.h == i) {
            ImageButton imageButton3 = kkVar.A;
            if (imageButton3 != null) {
                imageButton3.setVisibility(8);
            }
            ImageButton imageButton4 = kkVar.B;
            if (imageButton4 == null) {
                return;
            }
            imageButton4.setVisibility(0);
            return;
        }
        ImageButton imageButton5 = kkVar.A;
        if (imageButton5 != null) {
            imageButton5.setVisibility(0);
        }
        ImageButton imageButton6 = kkVar.B;
        if (imageButton6 == null) {
            return;
        }
        imageButton6.setVisibility(8);
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_battery, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "convertView");
        kk kkVar = new kk(inflate);
        kkVar.u = inflate.findViewById(R.id.NewTag);
        kkVar.v = (TextView) inflate.findViewById(R.id.ItemTitle);
        kkVar.x = (TextView) inflate.findViewById(R.id.ItemEnd);
        kkVar.y = (TextView) inflate.findViewById(R.id.ItemStart);
        kkVar.w = (TextView) inflate.findViewById(R.id.ItemCenter);
        kkVar.A = (ImageButton) inflate.findViewById(R.id.delete);
        kkVar.B = (ImageButton) inflate.findViewById(R.id.confirm);
        kkVar.z = inflate.findViewById(R.id.ItemSelected);
        return kkVar;
    }

    public final ArrayList p(int i) {
        ArrayList arrayList = this.g;
        if (i != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((PowerStatSession) obj).used * 3000 <= i) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(arrayList2);
        }
        this.j = arrayList;
        f();
        return this.j;
    }

    public final void q(int i, boolean z) {
        int i2 = this.h;
        if (i2 == i && this.i == z) {
            return;
        }
        this.i = z;
        if (i2 != -1) {
            this.h = i;
            g(i2);
        }
        this.h = i;
        g(i);
    }
}
