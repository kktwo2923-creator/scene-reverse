// sub_33ec10 at 0x33ec10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33ec10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33ee84:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    sub_33c7c0(x0, stack_1f);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    if (w3 != 0) {
label_33ee70:
        sub_365130("", 0x17);
        goto label_33ee84;
    }
    stack_20 = x2;
    x3 = *(void*)(x2 + 0x180);
    if (x3 != 0) {
        sub_33c4d0();
        x0 = stack_20;
        sub_33c7c0(*(void*)(x0 + 0x180), xzr);
        x2 = stack_20;
    }
    w3 = *(void*)(x2 + 0x118);
    if (((w3 >> 0) & 1) != 0) {
label_33ee60:
        sub_365130("", 16);
        goto label_33ee70;
    }
    while (true) {
label_33ec6c:
        x3 = *(void*)(x2 + 0xd0);
        x27 = *(void*)(x3);
        x27 = x3 + 0x3000;
        *(void*)(x27 + 0x5d0) = wzr;
        w4 = *(void*)(x2 + 0x114);
        if (((w4 >> 0) & 1) != 0) {
            x4 = *(void*)(x3 + 0x998);
            if (x4 != 0) {
                goto label_33ee50;
            } else {
                x27 = x3 + 0x190;
                w3 = *(void*)(x27)[0]; w4 = *(void*)(x27)[1];
                if (w4 != w3) {
                    goto label_33ee50;
                }
            }
        }
    }
    sub_33c7c0(x0, stack_1f);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33ec64:
    sub_33c5e0();
    x2 = stack_20;
    goto label_33ec6c;
    x0 = sub_33c9f0();
    stack_28 = x0;
    stack_1f = w1;
    x0 = stack_20;
    x1 = *(void*)(x0 + 0xd0);
    sub_338b30(x0, x1, w2);
    x0 += 0x960;
    sub_320910(x0, stack_30);
    x0 = *(uint64_t*)0x6e60b4;
    if (w0 > 0) {
        x2 += 0x5b9;
        w2 = *(uint64_t*)0x6e55b9;
        __asm("ubfx x2, x2, #0x0, #0x8");
        if (w2 != 0) {
            x0 += 0x800;
            sub_30b8d0();
            x0 += 0x800;
            sub_30b8d0();
        }
    }
    x2 = stack_20;
    w3 = *(void*)(x2 + 0x114);
    if (((w3 >> 0) & 1) != 0) {
        sub_33e780();
        x2 = stack_20;
    }
    w3 = *(uint64_t*)0x6bd618;
    if (((w3 >> 0) & 1) != 0) {
        x0 = sub_357870(stack_28, 1);
        x2 = x0 ^ 1;
        x0 = x2;
        x2 = stack_20;
    } else {
        x0 = xzr;
    }
    if (((w0 >> 0) & 1) != 0) {
        x0 += 0x5a0;
        sub_30b8d0();
        w1 = *(uint64_t*)0x6bd618;
        if (((w1 >> 0) & 1) != 0) {
            sub_357870(stack_28, 1);
        } else {
            x0 = 1;
        }
        if (((w0 >> 0) & 1) != 0) {
            x0 += 0x5a0;
            sub_30bda0();
            x2 = stack_20;
        } else {
            x1 = stack_28;
            *(void*)(x1 + 0xa0) = xzr;
            x2 = *(uint64_t*)0x6bd628;
            if (x2 == 0) {
                x2 = x1;
                *(uint64_t*)0x6bd620 = x1;
                x3 = x2;
            } else {
                x3 = x1;
                *(void*)(x2 + 0xa0) = x1;
            }
            x1 = *(uint64_t*)0x6bd630;
            x1 += 1;
            x0 += 0x5a0;
            sub_30bda0(x0, w1, x2, x3);
            x2 = stack_20;
            goto label_33ec6c;
        }
    }
    w0 = stack_1e;
    if (((w0 >> 0) & 1) != 0) {
        sub_3652d0();
        x2 = stack_20;
    }
    x0 = stack_28;
    x3 = *(void*)(x0 + 0xd0);
    if (x3 != 0) {
        goto label_33ec64;
    }
    sub_33c7c0(x0, stack_1f);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33ee50:
    sub_365130("ith local workruntime: g is running but p is notinvalid timer channel: no capacitytoo many references: cannot splicebind...", 0x22);
    goto label_33ee60;
}

