// sub_353550 at 0x353550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_353550()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35367c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_35358c:
    x1 = x3 & -8;
    *(void*)(x0 + 9) = w1;
    x1 = x2 + 0x24;
    w3 = *(uint64_t*)0x6e65b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = -1;
        while (true) {
            __asm("ldaxr w4, [x1]");
            x4 += x3;
            __asm("stlxr w27, w4, [x1]");
            if (x27 == 0) break;
        }
    } else {
        x3 = -1;
        __asm("ldaddal w3, w4, [x1]");
        x4 += x3;
    }
    sub_353bd0(x2);
    x0 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0x48);
    if (x2 == 0) {
label_353660:
        sub_365130("rro.product.manufacturercom.tencent.mm:appbrand/mali0/dvfs_utilizationrsa1024min=0,cgocheck=01024 ~ 49151, default: /dat...", 0x15);
label_353674:
        sub_36bea0();
        goto label_35367c;
    }
    x3 = *(void*)(x2 + 8)[0]; x4 = *(void*)(x2 + 8)[1];
    if (x4 == 0) {
        goto label_353674;
    }
    x3 = *(void*)(x3);
    if (x0 != x3) {
        goto label_353660;
    }
    w3 = *(void*)(x0 + 9);
    if (((w3 >> 2) & 1) == 0) {
        if (((w3 >> 1) & 1) == 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 &= -3;
            *(void*)(x0 + 9) = w3;
            x3 = *(void*)(x2 + 8)[0]; x4 = *(void*)(x2 + 8)[1];
            if (x4 == 0) {
                sub_36bea0();
                goto label_353660;
            } else {
                stack_20 = x2;
                x4 = *(void*)(x0 + 0x18);
                sub_3553b0(x2, xzr, x2, x3, x4);
                x2 = stack_20;
                x3 = *(void*)(x2 + 8)[0]; x4 = *(void*)(x2 + 8)[1];
                if (x4 != 0) {
                    x1 = *(void*)(x3 + 8);
                    x2 += 0x30;
                    *(void*)(x2) = x1;
                } else {
                    x1 = x2 + 0x30;
                    *(void*)(x1) = xzr;
                }
                x0 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    } else {
        goto label_35358c;
    }
}

