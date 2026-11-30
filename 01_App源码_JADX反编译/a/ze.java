package a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final class ze extends om1 implements as0 {
    public final /* synthetic */ ProcessInfo g;
    public final /* synthetic */ ActivityProcess h;
    public final /* synthetic */ ImageView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(ProcessInfo processInfo, ActivityProcess activityProcess, ImageView imageView, kz kzVar) {
        super(2, kzVar);
        this.g = processInfo;
        this.h = activityProcess;
        this.i = imageView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ze(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Runnable runnable;
        Runnable runnable2;
        final int i;
        Drawable loadIcon;
        final ActivityProcess activityProcess = this.h;
        final ImageView imageView = this.i;
        xk1.B1(obj);
        final ed1 ed1Var = new ed1();
        final int i2 = 1;
        try {
            String str = this.g.name;
            xk1.z(str, "item.name");
            i = 0;
            String str2 = (String) ww.w2(am1.w2(str, new String[]{":"}, 0, 6));
            ex0[] ex0VarArr = ActivityProcess.x;
            ApplicationInfo applicationInfo = activityProcess.s().getPackageInfo(str2, 0).applicationInfo;
            loadIcon = applicationInfo != null ? applicationInfo.loadIcon(activityProcess.s()) : null;
            ed1Var.c = loadIcon;
        } catch (Exception unused) {
            if (ed1Var.c != null) {
                runnable2 = new Runnable() { // from class: a.xe
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        ed1 ed1Var2 = ed1Var;
                        ImageView imageView2 = imageView;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                imageView2.setImageDrawable((Drawable) ed1Var2.c);
                                break;
                            case 1:
                                imageView2.setImageDrawable((Drawable) ed1Var2.c);
                                break;
                            default:
                                imageView2.setImageDrawable((Drawable) ed1Var2.c);
                                break;
                        }
                    }
                };
            } else {
                runnable = new Runnable() { // from class: a.ye
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        ActivityProcess activityProcess2 = activityProcess;
                        ImageView imageView2 = imageView;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                Context context = activityProcess2.getContext();
                                Object obj2 = gz.f201a;
                                imageView2.setImageDrawable(ez.b(context, R.drawable.process_android));
                                break;
                            case 1:
                                Context context2 = activityProcess2.getContext();
                                Object obj3 = gz.f201a;
                                imageView2.setImageDrawable(ez.b(context2, R.drawable.process_android));
                                break;
                            default:
                                Context context3 = activityProcess2.getContext();
                                Object obj4 = gz.f201a;
                                imageView2.setImageDrawable(ez.b(context3, R.drawable.process_android));
                                break;
                        }
                    }
                };
            }
        } catch (Throwable th) {
            final int i3 = 2;
            if (ed1Var.c != null) {
                imageView.post(new Runnable() { // from class: a.xe
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i32 = i3;
                        ed1 ed1Var2 = ed1Var;
                        ImageView imageView2 = imageView;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                imageView2.setImageDrawable((Drawable) ed1Var2.c);
                                break;
                            case 1:
                                imageView2.setImageDrawable((Drawable) ed1Var2.c);
                                break;
                            default:
                                imageView2.setImageDrawable((Drawable) ed1Var2.c);
                                break;
                        }
                    }
                });
            } else {
                imageView.post(new Runnable() { // from class: a.ye
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i32 = i3;
                        ActivityProcess activityProcess2 = activityProcess;
                        ImageView imageView2 = imageView;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                Context context = activityProcess2.getContext();
                                Object obj2 = gz.f201a;
                                imageView2.setImageDrawable(ez.b(context, R.drawable.process_android));
                                break;
                            case 1:
                                Context context2 = activityProcess2.getContext();
                                Object obj3 = gz.f201a;
                                imageView2.setImageDrawable(ez.b(context2, R.drawable.process_android));
                                break;
                            default:
                                Context context3 = activityProcess2.getContext();
                                Object obj4 = gz.f201a;
                                imageView2.setImageDrawable(ez.b(context3, R.drawable.process_android));
                                break;
                        }
                    }
                });
            }
            throw th;
        }
        if (loadIcon != null) {
            runnable2 = new Runnable() { // from class: a.xe
                @Override // java.lang.Runnable
                public final void run() {
                    int i32 = i;
                    ed1 ed1Var2 = ed1Var;
                    ImageView imageView2 = imageView;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            imageView2.setImageDrawable((Drawable) ed1Var2.c);
                            break;
                        case 1:
                            imageView2.setImageDrawable((Drawable) ed1Var2.c);
                            break;
                        default:
                            imageView2.setImageDrawable((Drawable) ed1Var2.c);
                            break;
                    }
                }
            };
            imageView.post(runnable2);
            return ur1.f627a;
        }
        runnable = new Runnable() { // from class: a.ye
            @Override // java.lang.Runnable
            public final void run() {
                int i32 = i;
                ActivityProcess activityProcess2 = activityProcess;
                ImageView imageView2 = imageView;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        Context context = activityProcess2.getContext();
                        Object obj2 = gz.f201a;
                        imageView2.setImageDrawable(ez.b(context, R.drawable.process_android));
                        break;
                    case 1:
                        Context context2 = activityProcess2.getContext();
                        Object obj3 = gz.f201a;
                        imageView2.setImageDrawable(ez.b(context2, R.drawable.process_android));
                        break;
                    default:
                        Context context3 = activityProcess2.getContext();
                        Object obj4 = gz.f201a;
                        imageView2.setImageDrawable(ez.b(context3, R.drawable.process_android));
                        break;
                }
            }
        };
        imageView.post(runnable);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ze zeVar = (ze) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        zeVar.e(ur1Var);
        return ur1Var;
    }
}
