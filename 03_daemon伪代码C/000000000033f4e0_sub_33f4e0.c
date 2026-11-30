// sub_33f4e0 at 0x33f4e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33f4e0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_33f684:
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_33f534:
    x0 = stack_48;
label_33f538:
    sub_3394c0(x0, 2, 0x1009);
    w3 = *(uint64_t*)0x6be530;
    if (((w3 >> 0) & 1) != 0) {
        sub_3596d0();
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    stack_28 = x1;
    stack_30 = x0;
    if (x1 != 0) {
        sub_35a3b0(x0, x1, 11, xzr);
    }
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xb8);
    x4 = xzr;
    *(void*)(x3 + 0x30) = x4;
    x3 = *(void*)(x28 + 0x30);
    x4 = xzr;
    sub_338e20(stack_48, 0x1009, 9, x3, x4);
    x0 = stack_28;
    if (x0 != 0) {
        x0 = stack_30;
        w1 = *(void*)(x0 + 0x350);
        if (w1 == 0) {
            x1 = x0 + 0x320;
            *(void*)(x1) = wzr;
        } else {
            x1 -= 1;
            *(void*)(x0 + 0x350) = w1;
        }
        x1 = *(void*)(x0 + 0x108);
        x2 = x1 - 1;
        *(void*)(x0 + 0x108) = w2;
        if (w1 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
    }
    sub_33ec10();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x3 = x0 + 0x90;
    w4 = *(void*)(x3);
    x4 &= -0x1001;
    if (w4 != 2) {
label_33f650:
        w2 = *(void*)(x3);
        x27 = *(void*)(x28);
        x2 = x28 + 0x90;
        sub_365130("", 12, *(void*)(x2));
        goto label_33f684;
    }
    stack_48 = x0;
    w3 = *(void*)(x0 + 0xb4);
    if (((w3 >> 0) & 1) != 0) {
        x0 = sub_367bd0(*(void*)(x0 + 0x40));
        if (x0 == 0) {
label_33f640:
            sub_365130("icrosoft.emmx.betacom.miui.touchassistantcom.miui.securitycenterro.product.manufacturercom.tencent.mm:appbrand/mali0/dvf...", 0x15);
            goto label_33f650;
        } else {
            w3 = *(void*)(x0 + 0x29);
            if (((w3 >> 1) & 1) != 0) {
                x2 = *(void*)(x0 + 4);
                sub_352000(x1, x2);
                sub_365130("", 15);
                goto label_33f640;
            } else {
                goto label_33f534;
            }
        }
    }
    goto label_33f538;
}

