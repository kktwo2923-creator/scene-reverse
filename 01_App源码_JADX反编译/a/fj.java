package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ChargeStatSession;
import com.omarea.vtools.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fj extends wb1 {
    public final Context f;
    public final ArrayList g;
    public int h;
    public boolean i;
    public ArrayList j;
    public final SimpleDateFormat k = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    public final SimpleDateFormat l = new SimpleDateFormat("HH:mm:ss");
    public final up1 m = new up1(0);
    public final mz n = new mz();
    public cj o;
    public cj p;

    public fj(Context context, ArrayList arrayList, int i) {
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
        dj djVar = (dj) vc1Var;
        final int i2 = 0;
        djVar.f642a.setOnClickListener(new aj(this, i, djVar, i2));
        ImageButton imageButton = djVar.A;
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: a.bj
                public final /* synthetic */ fj d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    int i4 = i;
                    fj fjVar = this.d;
                    switch (i3) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(fjVar, "this$0");
                            fjVar.q(-1, false);
                            cj cjVar = fjVar.p;
                            if (cjVar != null) {
                                ((m60) cjVar).a(i4);
                                break;
                            }
                            break;
                        default:
                            xk1.A(fjVar, "this$0");
                            fjVar.q(i4, true);
                            break;
                    }
                }
            });
        }
        ImageButton imageButton2 = djVar.z;
        if (imageButton2 != null) {
            final int i3 = 1;
            imageButton2.setOnClickListener(new View.OnClickListener(this) { // from class: a.bj
                public final /* synthetic */ fj d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i3;
                    int i4 = i;
                    fj fjVar = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(fjVar, "this$0");
                            fjVar.q(-1, false);
                            cj cjVar = fjVar.p;
                            if (cjVar != null) {
                                ((m60) cjVar).a(i4);
                                break;
                            }
                            break;
                        default:
                            xk1.A(fjVar, "this$0");
                            fjVar.q(i4, true);
                            break;
                    }
                }
            });
        }
        Object obj = this.j.get(i);
        xk1.z(obj, "filterResult[position]");
        ChargeStatSession chargeStatSession = (ChargeStatSession) obj;
        TextView textView = djVar.x;
        if (textView != null) {
            int i4 = chargeStatSession.capacityRatio;
            textView.setText((i4 >= 0 ? "+" : "") + i4 + "%");
        }
        TextView textView2 = djVar.w;
        if (textView2 != null) {
            this.n.getClass();
            textView2.setText(mz.q((chargeStatSession.endTime - chargeStatSession.beginTime) / 60000.0d));
        }
        long j = chargeStatSession.beginTime;
        this.m.getClass();
        if (up1.d(j)) {
            View view = djVar.u;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView3 = djVar.v;
            if (textView3 != null) {
                textView3.setText(this.l.format(Long.valueOf(chargeStatSession.beginTime)));
            }
        } else {
            View view2 = djVar.u;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            TextView textView4 = djVar.v;
            if (textView4 != null) {
                textView4.setText(this.k.format(Long.valueOf(chargeStatSession.beginTime)));
            }
        }
        if (i == this.h) {
            View view3 = djVar.y;
            if (view3 != null) {
                view3.setAlpha(0.7f);
            }
        } else {
            View view4 = djVar.y;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
        }
        if (this.i && this.h == i) {
            ImageButton imageButton3 = djVar.z;
            if (imageButton3 != null) {
                imageButton3.setVisibility(8);
            }
            ImageButton imageButton4 = djVar.A;
            if (imageButton4 == null) {
                return;
            }
            imageButton4.setVisibility(0);
            return;
        }
        ImageButton imageButton5 = djVar.z;
        if (imageButton5 != null) {
            imageButton5.setVisibility(0);
        }
        ImageButton imageButton6 = djVar.A;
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
        dj djVar = new dj(inflate);
        djVar.u = inflate.findViewById(R.id.NewTag);
        djVar.v = (TextView) inflate.findViewById(R.id.ItemTitle);
        djVar.x = (TextView) inflate.findViewById(R.id.ItemStart);
        djVar.w = (TextView) inflate.findViewById(R.id.ItemCenter);
        djVar.z = (ImageButton) inflate.findViewById(R.id.delete);
        djVar.A = (ImageButton) inflate.findViewById(R.id.confirm);
        djVar.y = inflate.findViewById(R.id.ItemSelected);
        return djVar;
    }

    public final ArrayList p(int i) {
        ArrayList arrayList = this.g;
        if (i != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((ChargeStatSession) obj).capacityRatio <= i) {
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
