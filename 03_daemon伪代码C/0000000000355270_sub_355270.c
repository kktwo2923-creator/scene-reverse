// sub_355270 at 0x355270, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355270()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35539c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_355324:
    x0 = x2 + (x1 << 4);
    x1 = *(void*)(x0);
    if (x1 != x4) {
        *(void*)(x0 + 8) = x5;
        w1 = *(uint64_t*)0x6e6aa0;
        if (w1 != 0) {
            sub_36bbd0(x0, *(void*)(x0));
            *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x1;
        }
        *(void*)(x0) = x4;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
    if (x1 >= x3) {
label_355384:
        sub_365130("rro.product.manufacturercom.tencent.mm:appbrand/mali0/dvfs_utilizationrsa1024min=0,cgocheck=01024 ~ 49151, default: /dat...", 0x15);
        goto label_35539c;
    }
    if (/* AboveEq */ flags) {
label_355380:
        sub_36bea0();
        goto label_355384;
    }
    x4 = x2 + (x1 << 4);
    x4 = *(void*)(x4)[0]; x5 = *(void*)(x4)[1];
    if (x5 <= 0) {
label_35536c:
        sub_365130("rro.product.manufacturercom.tencent.mm:appbrand/mali0/dvfs_utilizationrsa1024min=0,cgocheck=01024 ~ 49151, default: /dat...", 0x15);
        goto label_355380;
    }
    while (true) {
        if (x1 <= 0) {
            break;
        } else {
            x0 = x1 - 1;
            __asm("lsr x6, x0, #0x2");
            if (x3 <= ((uint64_t)x0 >> 2) /* unsigned */) {
                goto label_355368;
            } else {
                x0 = x2 + (x6 << 4);
                x0 = *(void*)(x0)[0]; x7 = *(void*)(x0)[1];
                if (x7 > x5) {
label_3552f0:
                    if (x1 >= x3 /* unsigned */) {
                        goto label_355364;
                    } else {
                        x1 = x2 + (x1 << 4);
                        *(void*)(x1 + 8) = x7;
                        w7 = *(uint64_t*)0x6e6aa0;
                        if (w7 != 0) {
                            x0 = sub_36bbd0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x1));
                            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x7;
                        }
                        *(void*)(x1) = x0;
                        x1 = x6;
                        continue;
                    }
                } else {
                    if (/* Lt */ flags) {
                        break;
                    } else {
                        w8 = *(void*)(x4 + 16);
                        w9 = *(void*)(x0 + 16);
                        if (w9 <= w8 /* unsigned */) {
                            break;
                        } else {
                            goto label_3552f0;
                        }
                        break;
                    }
                    break;
                }
                break;
            }
            break;
        }
        break;
    }
    if (x1 >= x3 /* unsigned */) {
        sub_36bea0();
label_355364:
        sub_36bea0();
label_355368:
        sub_36bea0();
        goto label_35536c;
    }
    goto label_355324;
}

