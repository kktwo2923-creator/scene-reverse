package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes.dex */
public final class gl extends wb1 {
    public final Context f;
    public final ArrayList g;
    public int h;
    public boolean i;
    public ArrayList j;
    public final SimpleDateFormat k;
    public final SimpleDateFormat l;
    public final up1 m;
    public final mz n;
    public el o;
    public el p;

    public gl(Context context, ArrayList arrayList) {
        xk1.A(context, "context");
        xk1.A(arrayList, "list");
        this.f = context;
        this.g = arrayList;
        this.h = -1;
        this.j = arrayList;
        this.k = new SimpleDateFormat("yyyy-MM-dd");
        this.l = new SimpleDateFormat("HH:mm:ss");
        this.m = new up1(0);
        this.n = new mz();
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
        String substring;
        String str;
        fl flVar = (fl) vc1Var;
        flVar.f642a.setOnClickListener(new aj(this, i, flVar, 3));
        ImageButton imageButton = flVar.F;
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: a.dl
                public final /* synthetic */ gl d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = r3;
                    int i3 = i;
                    gl glVar = this.d;
                    switch (i2) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(glVar, "this$0");
                            glVar.p(-1, false);
                            el elVar = glVar.p;
                            if (elVar != null) {
                                elVar.a(i3);
                                break;
                            }
                            break;
                        default:
                            xk1.A(glVar, "this$0");
                            glVar.p(i3, true);
                            break;
                    }
                }
            });
        }
        ImageButton imageButton2 = flVar.D;
        final int i2 = 1;
        if (imageButton2 != null) {
            imageButton2.setOnClickListener(new View.OnClickListener(this) { // from class: a.dl
                public final /* synthetic */ gl d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i22 = i2;
                    int i3 = i;
                    gl glVar = this.d;
                    switch (i22) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(glVar, "this$0");
                            glVar.p(-1, false);
                            el elVar = glVar.p;
                            if (elVar != null) {
                                elVar.a(i3);
                                break;
                            }
                            break;
                        default:
                            xk1.A(glVar, "this$0");
                            glVar.p(i3, true);
                            break;
                    }
                }
            });
        }
        Object obj = this.j.get(i);
        xk1.z(obj, "filterResult[position]");
        FpsWatchSession fpsWatchSession = (FpsWatchSession) obj;
        TextView textView = flVar.w;
        if (textView != null) {
            if (fpsWatchSession.modifiedFrom > 0) {
                String str2 = fpsWatchSession.appName;
                if (str2 == null) {
                    str2 = "";
                }
                str = "✄".concat(str2);
            } else {
                str = fpsWatchSession.appName;
            }
            textView.setText(str);
        }
        ImageView imageView = flVar.u;
        if (imageView != null) {
            imageView.setImageDrawable(fpsWatchSession.appIcon);
        }
        TextView textView2 = flVar.B;
        if (textView2 != null) {
            dl1.v(new Object[]{Double.valueOf(fpsWatchSession.avgFPS), Double.valueOf(fpsWatchSession.avgPower)}, 2, "%.2f  %.2fW", "format(format, *args)", textView2);
        }
        TextView textView3 = flVar.y;
        if (textView3 != null) {
            this.n.getClass();
            textView3.setText(mz.q(fpsWatchSession.duration / 60.0d));
        }
        View view = flVar.A;
        if (view != null) {
            String str3 = fpsWatchSession.mode;
            if (str3 == null || str3.length() == 0 || am1.e2(str3, "#", false)) {
                view.setAlpha(0.0f);
                view.setBackground(null);
            } else if (am1.d2(str3, "#")) {
                int j2 = am1.j2(str3, "#", 0, false, 6);
                String substring2 = str3.substring(0, j2);
                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                if (am1.w2(str3, new String[]{"#"}, 0, 6).size() > 2) {
                    substring = str3.substring(j2 + 1, am1.n2(str3, "#", 6));
                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    substring = str3.substring(j2 + 1);
                    xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                }
                ql qlVar = a41.c;
                view.setBackground(ga1.m(substring));
                if (xk1.g(substring2, "SOURCE_SCENE_ONLINE")) {
                    view.setAlpha(1.0f);
                } else {
                    view.setAlpha(0.3f);
                }
            } else {
                view.setAlpha(0.0f);
                view.setBackground(null);
            }
        }
        ImageView imageView2 = flVar.E;
        if (imageView2 != null) {
            String str4 = fpsWatchSession.cloudId;
            imageView2.setVisibility((str4 == null || str4.length() == 0) ? 8 : 0);
        }
        String str5 = fpsWatchSession.sessionDesc;
        if (str5 == null || str5.length() == 0) {
            TextView textView4 = flVar.x;
            if (textView4 != null) {
                textView4.setText((CharSequence) null);
                textView4.setVisibility(8);
            }
        } else {
            TextView textView5 = flVar.x;
            if (textView5 != null) {
                textView5.setText(fpsWatchSession.sessionDesc);
                textView5.setVisibility(0);
            }
        }
        Long l = fpsWatchSession.beginTime;
        xk1.z(l, "item.beginTime");
        long longValue = l.longValue();
        this.m.getClass();
        if (up1.d(longValue)) {
            View view2 = flVar.v;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView6 = flVar.z;
            if (textView6 != null) {
                SimpleDateFormat simpleDateFormat = this.l;
                Long l2 = fpsWatchSession.beginTime;
                xk1.z(l2, "item.beginTime");
                textView6.setText(simpleDateFormat.format(new Date(l2.longValue())));
            }
        } else {
            View view3 = flVar.v;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            TextView textView7 = flVar.z;
            if (textView7 != null) {
                SimpleDateFormat simpleDateFormat2 = this.k;
                Long l3 = fpsWatchSession.beginTime;
                xk1.z(l3, "item.beginTime");
                textView7.setText(simpleDateFormat2.format(new Date(l3.longValue())));
            }
        }
        if (i == this.h) {
            View view4 = flVar.C;
            if (view4 != null) {
                view4.setAlpha(0.7f);
            }
        } else {
            View view5 = flVar.C;
            if (view5 != null) {
                view5.setAlpha(0.0f);
            }
        }
        if (this.i && this.h == i) {
            ImageButton imageButton3 = flVar.D;
            if (imageButton3 != null) {
                imageButton3.setVisibility(8);
            }
            ImageButton imageButton4 = flVar.F;
            if (imageButton4 == null) {
                return;
            }
            imageButton4.setVisibility(0);
            return;
        }
        ImageButton imageButton5 = flVar.D;
        if (imageButton5 != null) {
            imageButton5.setVisibility(this.p == null ? 8 : 0);
        }
        ImageButton imageButton6 = flVar.F;
        if (imageButton6 == null) {
            return;
        }
        imageButton6.setVisibility(8);
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_fps, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "convertView");
        fl flVar = new fl(inflate);
        flVar.u = (ImageView) inflate.findViewById(R.id.ItemIcon);
        flVar.v = inflate.findViewById(R.id.NewTag);
        flVar.w = (TextView) inflate.findViewById(R.id.ItemTitle);
        flVar.z = (TextView) inflate.findViewById(R.id.ItemTime);
        flVar.A = inflate.findViewById(R.id.ItemModeDot);
        flVar.B = (TextView) inflate.findViewById(R.id.ItemSummary);
        flVar.x = (TextView) inflate.findViewById(R.id.ItemDesc);
        flVar.y = (TextView) inflate.findViewById(R.id.ItemDuration);
        flVar.D = (ImageButton) inflate.findViewById(R.id.delete);
        flVar.E = (ImageView) inflate.findViewById(R.id.ItemCloud);
        flVar.F = (ImageButton) inflate.findViewById(R.id.confirm);
        flVar.C = inflate.findViewById(R.id.Selected);
        return flVar;
    }

    public final void p(int i, boolean z) {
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
