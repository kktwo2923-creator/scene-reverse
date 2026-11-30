package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import java.util.Timer;

/* loaded from: classes.dex */
public final class bk0 {
    public static final uh0 g = new uh0(6, 0);
    public static View h;
    public static boolean i;
    public static long j;
    public static long k;
    public static Timer l;

    /* renamed from: a, reason: collision with root package name */
    public final Context f50a;
    public final Handler b;
    public final ql c;
    public uk d;
    public final sd1 e;
    public final PackageManager f;

    public bk0(Context context) {
        xk1.A(context, "context");
        int i2 = hk0.t;
        Context a2 = uh0.a(context);
        this.f50a = a2;
        this.b = new Handler(Looper.getMainLooper());
        fq fqVar = Scene.e;
        this.c = new ql(nv1.u(), 14);
        this.e = new sd1(".*\\..*");
        this.f = a2.getPackageManager();
    }

    public final void a(boolean z) {
        Timer timer = l;
        if (timer != null) {
            timer.cancel();
            l = null;
        }
        if (h != null) {
            Object systemService = this.f50a.getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).removeViewImmediate(h);
            h = null;
            this.d = null;
        }
        if (z) {
            fq fqVar = Scene.e;
            nv1.O("monitor_task", false);
        }
    }

    public final void b() {
        ImageView imageView;
        if (h != null) {
            return;
        }
        int i2 = hk0.t;
        Context context = this.f50a;
        if (uh0.d(context)) {
            fq fqVar = Scene.e;
            final int i3 = 1;
            nv1.O("monitor_task", true);
            final int i4 = 0;
            i = false;
            boolean d = to1.d(context);
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.uiMode = (configuration.uiMode & (-49)) | (d ? 32 : 16);
            View inflate = LayoutInflater.from(new ContextThemeWrapper(context.createConfigurationContext(configuration), d ? R.style.AppThemeNoActionBarNight : R.style.AppThemeWhite)).inflate(R.layout.fw_process, (ViewGroup) null);
            h = inflate;
            if (d && inflate != null && (imageView = (ImageView) inflate.findViewById(R.id.fw_float_close)) != null) {
                imageView.setColorFilter(-1);
            }
            View view = h;
            final ListView listView = view != null ? (ListView) view.findViewById(R.id.process_list) : null;
            xk1.x(listView);
            Context context2 = listView.getContext();
            xk1.z(context2, "process_list.context");
            uk ukVar = new uk(context2);
            this.d = ukVar;
            listView.setAdapter((ListAdapter) ukVar);
            listView.setOnTouchListener(new yj0());
            View view2 = h;
            ImageView imageView2 = view2 != null ? (ImageView) view2.findViewById(R.id.fw_float_minimize) : null;
            xk1.x(imageView2);
            View view3 = h;
            TextView textView = view3 != null ? (TextView) view3.findViewById(R.id.process_filter) : null;
            xk1.x(textView);
            View view4 = h;
            View findViewById = view4 != null ? view4.findViewById(R.id.fw_float_pin) : null;
            xk1.x(findViewById);
            cd1 cd1Var = new cd1();
            cd1Var.c = 32;
            textView.setOnClickListener(new d71(cd1Var, listView, textView, this, 12));
            ed1 ed1Var = new ed1();
            listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: a.zj0
                @Override // android.widget.AdapterView.OnItemLongClickListener
                public final boolean onItemLongClick(AdapterView adapterView, View view5, int i5, long j2) {
                    ListView listView2 = listView;
                    xk1.A(listView2, "$process_list");
                    bk0 bk0Var = this;
                    xk1.A(bk0Var, "this$0");
                    ListAdapter adapter = listView2.getAdapter();
                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.procs.AdapterProcessMini");
                    Object obj = ((uk) adapter).l.get(i5);
                    xk1.z(obj, "list[position]");
                    ProcessInfo processInfo = (ProcessInfo) obj;
                    wi0 wi0Var = new wi0(bk0Var.f50a);
                    wi0Var.b();
                    int i6 = processInfo.pid;
                    String str = processInfo.name;
                    xk1.z(str, "processInfo.name");
                    wi0Var.c(str, i6);
                    return true;
                }
            });
            listView.setOnItemClickListener(new t3(listView, this, ed1Var, 2));
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: a.ak0
                public final /* synthetic */ bk0 d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    int i5 = i4;
                    bk0 bk0Var = this.d;
                    switch (i5) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(bk0Var, "this$0");
                            boolean z = !bk0.i;
                            bk0.i = z;
                            if (!z) {
                                view5.setAlpha(0.3f);
                                break;
                            } else {
                                view5.setAlpha(1.0f);
                                Context context3 = bk0Var.f50a;
                                dl1.r(context3, R.string.process_locked, context3, 1);
                                break;
                            }
                        default:
                            xk1.A(bk0Var, "this$0");
                            bk0Var.a(true);
                            break;
                    }
                }
            });
            View view5 = h;
            ImageView imageView3 = view5 != null ? (ImageView) view5.findViewById(R.id.fw_float_close) : null;
            xk1.x(imageView3);
            imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: a.ak0
                public final /* synthetic */ bk0 d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view52) {
                    int i5 = i3;
                    bk0 bk0Var = this.d;
                    switch (i5) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(bk0Var, "this$0");
                            boolean z = !bk0.i;
                            bk0.i = z;
                            if (!z) {
                                view52.setAlpha(0.3f);
                                break;
                            } else {
                                view52.setAlpha(1.0f);
                                Context context3 = bk0Var.f50a;
                                dl1.r(context3, R.string.process_locked, context3, 1);
                                break;
                            }
                        default:
                            xk1.A(bk0Var, "this$0");
                            bk0Var.a(true);
                            break;
                    }
                }
            });
            imageView2.setOnClickListener(new a9(listView, textView, imageView3, imageView2, this, 11));
            SharedPreferences sharedPreferences = context.getSharedPreferences("monitor", 0);
            Object systemService = context.getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            WindowManager.LayoutParams j2 = uh0.j(context, 8388659);
            View view6 = h;
            xk1.x(view6);
            hk0 hk0Var = new hk0(view6, j2, windowManager, sharedPreferences, "process_x", "process_y", lh0.k, lh0.l, 256);
            hk0Var.c();
            windowManager.addView(h, j2);
            hk0Var.a();
            View view7 = h;
            xk1.x(view7);
            view7.setOnTouchListener(new oh0(hk0Var, 3));
            View view8 = h;
            View findViewById2 = view8 != null ? view8.findViewById(R.id.fw_float_pin) : null;
            xk1.x(findViewById2);
            findViewById2.setOnLongClickListener(new qj(j2, 5, windowManager));
            c();
        }
    }

    public final void c() {
        Timer timer = l;
        if (timer != null) {
            timer.cancel();
            l = null;
        }
        if (l == null) {
            Timer timer2 = new Timer("FloatTaskManager");
            l = timer2;
            timer2.schedule(new ms(9, this), 0L, 3000L);
        }
    }
}
