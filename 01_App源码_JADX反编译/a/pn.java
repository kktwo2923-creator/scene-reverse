package a;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.krscript.model.ActionNode;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.GroupNode;
import com.omarea.krscript.model.KrScriptActionHandler;
import com.omarea.krscript.model.NodeInfoBase;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.PickerNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.krscript.model.SwitchNode;
import com.omarea.krscript.model.TextNode;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class pn {

    /* renamed from: a, reason: collision with root package name */
    public Object f467a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
    public Object b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
    public Object c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
    public Object d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
    public Object e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
    public Object f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

    public static final void a(pn pnVar, NodeInfoBase nodeInfoBase, cz0 cz0Var) {
        ArrayList<ActionParamInfo> params;
        pnVar.getClass();
        final int i = 0;
        if (nodeInfoBase instanceof PageNode) {
            r61 r61Var = (r61) pnVar.c;
            PageNode pageNode = (PageNode) nodeInfoBase;
            pnVar.e(nodeInfoBase, cz0Var);
            c2 c2Var = (c2) r61Var;
            c2Var.getClass();
            if (c2Var.W(pageNode)) {
                if (c2Var.f() == null || pageNode.getLink().length() <= 0) {
                    if (c2Var.f() != null && pageNode.getActivity().length() > 0) {
                        new w51(c2Var.M(), pageNode.getActivity()).k();
                        return;
                    }
                    KrScriptActionHandler krScriptActionHandler = c2Var.Y;
                    if (krScriptActionHandler != null) {
                        krScriptActionHandler.onSubPageClick(pageNode);
                        return;
                    }
                    return;
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(pageNode.getLink()));
                    intent.addFlags(268435456);
                    Context f = c2Var.f();
                    if (f != null) {
                        f.startActivity(intent);
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    Context f2 = c2Var.f();
                    Context f3 = c2Var.f();
                    Toast.makeText(f2, f3 != null ? f3.getString(R.string.kr_slice_activity_fail) : null, 0).show();
                    return;
                }
            }
            return;
        }
        final int i2 = 1;
        if (nodeInfoBase instanceof ActionNode) {
            r61 r61Var2 = (r61) pnVar.c;
            final ActionNode actionNode = (ActionNode) nodeInfoBase;
            final w1 e = pnVar.e(nodeInfoBase, cz0Var);
            final c2 c2Var2 = (c2) r61Var2;
            c2Var2.getClass();
            if (c2Var2.W(actionNode)) {
                if (actionNode.getConfirm()) {
                    int i3 = w80.f674a;
                    nv1.a0(c2Var2.L(), actionNode.getTitle(), actionNode.getDesc(), new Runnable() { // from class: a.o1
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i;
                            Runnable runnable = e;
                            ActionNode actionNode2 = actionNode;
                            c2 c2Var3 = c2Var2;
                            switch (i4) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i5 = c2.d0;
                                    xk1.A(c2Var3, "this$0");
                                    xk1.A(actionNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var3.T(actionNode2, runnable);
                                    break;
                                default:
                                    int i6 = c2.d0;
                                    xk1.A(c2Var3, "this$0");
                                    xk1.A(actionNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var3.T(actionNode2, runnable);
                                    break;
                            }
                        }
                    }, null, 16);
                    return;
                } else if (actionNode.getWarning().length() <= 0 || (actionNode.getParams() != null && ((params = actionNode.getParams()) == null || params.size() != 0))) {
                    c2Var2.T(actionNode, e);
                    return;
                } else {
                    int i4 = w80.f674a;
                    nv1.a0(c2Var2.L(), actionNode.getTitle(), actionNode.getWarning(), new Runnable() { // from class: a.o1
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i42 = i2;
                            Runnable runnable = e;
                            ActionNode actionNode2 = actionNode;
                            c2 c2Var3 = c2Var2;
                            switch (i42) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i5 = c2.d0;
                                    xk1.A(c2Var3, "this$0");
                                    xk1.A(actionNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var3.T(actionNode2, runnable);
                                    break;
                                default:
                                    int i6 = c2.d0;
                                    xk1.A(c2Var3, "this$0");
                                    xk1.A(actionNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var3.T(actionNode2, runnable);
                                    break;
                            }
                        }
                    }, null, 16);
                    return;
                }
            }
            return;
        }
        if (nodeInfoBase instanceof PickerNode) {
            r61 r61Var3 = (r61) pnVar.c;
            final PickerNode pickerNode = (PickerNode) nodeInfoBase;
            final w1 e2 = pnVar.e(nodeInfoBase, cz0Var);
            final c2 c2Var3 = (c2) r61Var3;
            c2Var3.getClass();
            if (c2Var3.W(pickerNode)) {
                if (pickerNode.getConfirm()) {
                    int i5 = w80.f674a;
                    nv1.a0(c2Var3.L(), pickerNode.getTitle(), pickerNode.getDesc(), new Runnable() { // from class: a.p1
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i6 = i;
                            Runnable runnable = e2;
                            PickerNode pickerNode2 = pickerNode;
                            c2 c2Var4 = c2Var3;
                            switch (i6) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i7 = c2.d0;
                                    xk1.A(c2Var4, "this$0");
                                    xk1.A(pickerNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var4.X(pickerNode2, runnable);
                                    break;
                                default:
                                    int i8 = c2.d0;
                                    xk1.A(c2Var4, "this$0");
                                    xk1.A(pickerNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var4.X(pickerNode2, runnable);
                                    break;
                            }
                        }
                    }, null, 16);
                    return;
                } else if (pickerNode.getWarning().length() <= 0) {
                    c2Var3.X(pickerNode, e2);
                    return;
                } else {
                    int i6 = w80.f674a;
                    nv1.a0(c2Var3.L(), pickerNode.getTitle(), pickerNode.getWarning(), new Runnable() { // from class: a.p1
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i62 = i2;
                            Runnable runnable = e2;
                            PickerNode pickerNode2 = pickerNode;
                            c2 c2Var4 = c2Var3;
                            switch (i62) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i7 = c2.d0;
                                    xk1.A(c2Var4, "this$0");
                                    xk1.A(pickerNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var4.X(pickerNode2, runnable);
                                    break;
                                default:
                                    int i8 = c2.d0;
                                    xk1.A(c2Var4, "this$0");
                                    xk1.A(pickerNode2, "$item");
                                    xk1.A(runnable, "$onCompleted");
                                    c2Var4.X(pickerNode2, runnable);
                                    break;
                            }
                        }
                    }, null, 16);
                    return;
                }
            }
            return;
        }
        if (nodeInfoBase instanceof SwitchNode) {
            r61 r61Var4 = (r61) pnVar.c;
            SwitchNode switchNode = (SwitchNode) nodeInfoBase;
            w1 e3 = pnVar.e(nodeInfoBase, cz0Var);
            c2 c2Var4 = (c2) r61Var4;
            c2Var4.getClass();
            if (c2Var4.W(switchNode)) {
                boolean z = !switchNode.getChecked();
                if (switchNode.getConfirm()) {
                    int i7 = w80.f674a;
                    nv1.a0(c2Var4.L(), switchNode.getTitle(), switchNode.getDesc(), new q1(c2Var4, switchNode, z, e3, 0), null, 16);
                } else if (switchNode.getWarning().length() > 0) {
                    int i8 = w80.f674a;
                    nv1.a0(c2Var4.L(), switchNode.getTitle(), switchNode.getWarning(), new q1(c2Var4, switchNode, z, e3, 1), null, 16);
                } else {
                    String setState = switchNode.getSetState();
                    if (setState == null) {
                        return;
                    }
                    c2Var4.U(switchNode, setState, e3, new b2(z));
                }
            }
        }
    }

    public static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList c(Context context, int i) {
        int c = uo1.c(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{uo1.b, uo1.d, uo1.c, uo1.f}, new int[]{uo1.b(context, R.attr.colorButtonNormal), yw.b(c, i), yw.b(c, i), i});
    }

    public static NodeInfoBase d(String str, ArrayList arrayList) {
        NodeInfoBase d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NodeInfoBase nodeInfoBase = (NodeInfoBase) it.next();
            if (xk1.g(nodeInfoBase.getIndex(), str)) {
                return nodeInfoBase;
            }
            if (nodeInfoBase instanceof GroupNode) {
                GroupNode groupNode = (GroupNode) nodeInfoBase;
                if (groupNode.getChildren().size() > 0 && (d = d(str, groupNode.getChildren())) != null) {
                    return d;
                }
            }
        }
        return null;
    }

    public static LayerDrawable f(de1 de1Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable f = de1Var.f(context, R.drawable.abc_star_black_48dp);
        Drawable f2 = de1Var.f(context, R.drawable.abc_star_half_black_48dp);
        if ((f instanceof BitmapDrawable) && f.getIntrinsicWidth() == dimensionPixelSize && f.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) f;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            f.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((f2 instanceof BitmapDrawable) && f2.getIntrinsicWidth() == dimensionPixelSize && f2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) f2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            f2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void i(Drawable drawable, int i, PorterDuff.Mode mode) {
        int[] iArr = mb0.f371a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = qn.b;
        }
        mutate.setColorFilter(qn.c(i, mode));
    }

    public final w1 e(NodeInfoBase nodeInfoBase, cz0 cz0Var) {
        return new w1(new Handler(Looper.getMainLooper()), cz0Var, nodeInfoBase, this, 1);
    }

    public final ColorStateList g(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return gz.b(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return gz.b(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return c(context, uo1.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return c(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return c(context, uo1.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return gz.b(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return uo1.d(context, R.attr.colorControlNormal);
            }
            if (b((int[]) this.e, i)) {
                return gz.b(context, R.color.abc_tint_default);
            }
            if (b((int[]) this.f, i)) {
                return gz.b(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return gz.b(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = uo1.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = uo1.b;
            iArr2[0] = uo1.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = uo1.e;
            iArr2[1] = uo1.c(context, R.attr.colorControlActivated);
            iArr[2] = uo1.f;
            iArr2[2] = uo1.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = uo1.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = uo1.e;
            iArr2[1] = uo1.c(context, R.attr.colorControlActivated);
            iArr[2] = uo1.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void h(dz0 dz0Var, ArrayList arrayList) {
        kz0 kz0Var;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            xk1.z(obj, "actionInfos[index]");
            NodeInfoBase nodeInfoBase = (NodeInfoBase) obj;
            try {
                if (nodeInfoBase instanceof PageNode) {
                    kz0Var = new az0((Context) this.f467a, (PageNode) nodeInfoBase);
                } else if (nodeInfoBase instanceof SwitchNode) {
                    kz0Var = new ez0((Context) this.f467a, (SwitchNode) nodeInfoBase);
                } else if (nodeInfoBase instanceof ActionNode) {
                    kz0Var = new az0((Context) this.f467a, (ActionNode) nodeInfoBase);
                } else if (nodeInfoBase instanceof PickerNode) {
                    kz0Var = new az0((Context) this.f467a, (PickerNode) nodeInfoBase);
                } else if (!(nodeInfoBase instanceof TextNode)) {
                    if (nodeInfoBase instanceof GroupNode) {
                        dz0 dz0Var2 = new dz0((Context) this.f467a, false, (GroupNode) nodeInfoBase);
                        if (((GroupNode) nodeInfoBase).getChildren().size() > 0) {
                            ViewGroup viewGroup = (ViewGroup) dz0Var.c.findViewById(android.R.id.content);
                            View view = dz0Var2.c;
                            xk1.z(view, "layout");
                            viewGroup.addView(view);
                            dz0Var.h.add(dz0Var2);
                            h(dz0Var2, ((GroupNode) nodeInfoBase).getChildren());
                        }
                    }
                    kz0Var = null;
                } else if (dz0Var.g) {
                    kz0Var = new jz0((Context) this.f467a, R.layout.kr_text_list_item, (TextNode) nodeInfoBase);
                } else {
                    kz0Var = new jz0((Context) this.f467a, R.layout.kr_text_list_item_white, (TextNode) nodeInfoBase);
                }
                if (kz0Var != null) {
                    if (kz0Var instanceof cz0) {
                        s61 s61Var = (s61) this.e;
                        xk1.A(s61Var, "onClickListener");
                        ((cz0) kz0Var).g = s61Var;
                        s61 s61Var2 = (s61) this.f;
                        xk1.A(s61Var2, "onLongClickListener");
                        ((cz0) kz0Var).h = s61Var2;
                    }
                    ViewGroup viewGroup2 = (ViewGroup) dz0Var.c.findViewById(android.R.id.content);
                    View view2 = kz0Var.c;
                    xk1.z(view2, "layout");
                    viewGroup2.addView(view2);
                    dz0Var.h.add(kz0Var);
                }
            } catch (Exception e) {
                Toast.makeText((Context) this.f467a, nodeInfoBase.getTitle() + "界面渲染异常" + e.getMessage(), 0).show();
            }
        }
    }

    public final void j(TextView textView, TextView textView2, TextView textView3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = ((boolean[]) this.d).length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (((boolean[]) this.d)[i2]) {
                String str = ((String[]) this.f)[i2];
                if (str != null) {
                    arrayList.add(str);
                }
                String str2 = ((String[]) this.e)[i2];
                if (str2 != null) {
                    arrayList2.add(str2);
                }
                i++;
            }
        }
        String B2 = ww.B2(arrayList, ((ActionParamInfo) this.f467a).getSeparator(), null, null, null, 62);
        textView.setText(arrayList2.size() > 0 ? ww.B2(arrayList2, "，", null, null, null, 62) : "");
        textView2.setText(B2);
        textView3.setText(String.valueOf(i));
    }
}
