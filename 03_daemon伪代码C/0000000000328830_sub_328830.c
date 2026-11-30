// sub_328830 at 0x328830, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_328830()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_328a40:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_3289c8:
    sub_30bda0(stack_40);
    x1 = stack_38;
    x2 = *(void*)(x1 + 0x108);
    x3 = x2 - 1;
    *(void*)(x1 + 0x108) = w3;
    if (w2 == 1) {
        w1 = *(void*)(x28 + 0xb1);
        if (((w1 >> 0) & 1) != 0) {
            x1 = -0x522;
            *(void*)(x28 + 16) = x1;
        }
    }
    w0 = stack_27;
    if (((w0 >> 0) & 1) == 0) {
        x0 = 1;
    } else {
        w0 = stack_68;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    x1 = x0;
    x0 = sub_326510(x1, x1, w2);
    if (x0 == 0) {
label_328a2c:
        sub_365130("", 0x1d);
        goto label_328a40;
    }
    stack_28 = x0;
    x1 = x0 + 0x78;
    stack_40 = x1;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    x1 = *(void*)(x28 + 0x30);
    sub_323ec0(x0, x1, w2);
    x1 = stack_58;
    x2 = stack_28;
    x2 = *(void*)(x2 + 0x18);
    x1 -= x2;
    stack_30 = x1;
    x1 = stack_60;
    w1 = *(void*)(x1 + 16);
    sub_30b8d0(stack_40, w1);
    x1 = stack_28;
    x2 = x1 + 0x80;
    x3 = stack_30;
    w4 = stack_26;
    while (true) {
        x5 = *(void*)(x2);
        if (x5 == 0) {
            goto label_328928;
        } else {
            x6 = *(void*)(x5 + 8);
            if (x6 != x3) {
label_3288fc:
                if (/* Above */ flags) {
                    goto label_328920;
                } else {
                    if (/* Ne */ flags) {
label_3288d0:
                        x2 = x5;
                        continue;
                    } else {
                        x6 = x4;
                        w7 = *(void*)(x5 + 16);
                        if (w6 >= w7 /* unsigned */) {
                            goto label_3288d0;
                        } else {
                            goto label_328914;
                        }
                        break;
                    }
                    break;
                }
                break;
            } else {
                x7 = x4;
                w8 = *(void*)(x5 + 16);
                if (w7 == w8) {
                    goto label_328918;
                } else {
                    goto label_3288fc;
                }
                break;
            }
            break;
        }
        break;
    }
label_32892c:
    stack_27 = w0;
    if (((w0 >> 0) & 1) == 0) {
        w4 = stack_68;
label_328944:
        x5 = stack_60;
        *(void*)(x5 + 8) = x3;
        x3 = *(void*)(x2);
        *(void*)(x5) = x3;
        *(void*)(x2) = x5;
        x2 = *(uint64_t*)0x6d8f78;
        x27 = *(void*)(x2);
        x1 = *(void*)(x1 + 0x18);
        __asm("lsr x3, x1, #0x1a");
        if (x3 >= 0x400000 /* unsigned */) {
            sub_36bea0(0x400000);
            goto label_328a2c;
        } else {
            __asm("ubfx x5, x1, #0xd, #0xd");
            x2 = *(void*)(x2 + (x3 << 3));
            x27 = *(void*)(x2);
            x3 = 0x10800;
            x2 += x3;
            __asm("ubfx x1, x1, #0xd, #0x3");
            x2 += ((uint64_t)x5 >> 3);
            x3 = 1;
            __asm("lsl x1, x3, x1");
            w3 = *(uint64_t*)0x6e55b0;
            if (((w3 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxrb w5, [x2]");
                    x3 = x5 | x1;
                    __asm("stlxrb w27, w3, [x2]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldsetalb w1, w3, [x2]");
            }
        }
    } else {
        w4 = stack_68;
        if (((w4 >> 0) & 1) != 0) {
            goto label_328944;
        } else {
            goto label_32893c;
        }
    }
    goto label_3289c8;
label_328920:
    x0 = xzr;
    goto label_32892c;
label_328918:
    x0 = 1;
    goto label_32892c;
label_328928:
    x0 = xzr;
    goto label_32892c;
}

