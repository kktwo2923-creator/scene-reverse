// sub_344550 at 0x344550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_344550()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3446b8:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30, w4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            w4 = stack_28;
            continue;
        }
    }
label_344580:
    stack_30 = x2;
    stack_28 = x1;
    w3 = *(uint64_t*)0x6be530;
    if (((w3 >> 0) & 1) != 0) {
        x0 = sub_3596d0(x0, x1, x2, x3, w4);
        x2 = stack_30;
        w4 = stack_68;
        x3 = x0;
        x0 = x1;
        x1 = stack_28;
    } else {
        x0 = xzr;
        x3 = xzr;
    }
    *(void*)(x2 + 0x30) = xzr;
    *(void*)(x1 + 0xd0) = xzr;
    x5 = x2 + 4;
    *(void*)(x5) = w4;
    if (x0 != 0) {
        stack_20 = x3;
        sub_35a860(x3, x0);
        x3 = stack_20;
        w4 = *(void*)(x3 + 0x350);
        if (w4 == 0) {
            x0 = x3 + 0x320;
            *(void*)(x0) = wzr;
        } else {
            x0 = x4 - 1;
            *(void*)(x3 + 0x350) = w0;
        }
        x0 = *(void*)(x3 + 0x108);
        x1 = x0 - 1;
        *(void*)(x3 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
        x1 = stack_28;
        x2 = stack_30;
    }
    w0 = *(void*)(x1 + 0x11a);
    if (((w0 >> 0) & 1) == 0) {
        w0 = *(uint64_t*)0x6e65b0;
        if (((w0 >> 0) & 1) == 0) {
            x0 = 1;
            x1 += 0x5e4;
            while (true) {
                __asm("ldaxr w3, [x1]");
                x3 += x0;
                __asm("stlxr w27, w3, [x1]");
                if (x27 == 0) break;
            }
        } else {
            x0 = 1;
            x1 += 0x5e4;
            __asm("ldaddal w0, w3, [x1]");
            x3 += x0;
        }
    }
    w0 = *(void*)(x2 + 0x14);
    x0 += 1;
    *(void*)(x2 + 0x14) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_50 = x1;
    stack_58 = x2;
    if (w4 != 0) {
        if (w4 != 3) {
            sub_365130("", 0x27);
            goto label_3446b8;
        }
    }
    goto label_344580;
}

