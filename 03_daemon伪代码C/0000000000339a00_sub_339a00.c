// sub_339a00 at 0x339a00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_339a00()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_339e04:
            sub_36d420(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
label_339ac4:
    stack_78 = x28;
    x0 += 0x5a0;
    sub_30b8d0();
    sub_36c7b0();
    x1 = *(uint64_t*)0x6e5630;
    x2 = stack_8;
    stack_40 = x2;
    *(uint64_t*)0x6bd68c = w1;
    x1 = 1;
    x2 += 0x688;
    sub_3446f0(x0, w1);
    x1 = stack_78;
    x2 = *(void*)(x1 + 0x30);
    x2 = *(void*)(x2 + 0xd0);
    x3 = 3;
    *(void*)(x2 + 4) = w3;
    x1 = *(void*)(x1 + 0x30);
    x1 = *(void*)(x1 + 0xd0);
    x27 = *(void*)(x1);
    x2 = stack_40;
    *(void*)(x1 + 0x35d8) = x2;
    x1 = *(uint64_t*)0x6bd68c;
    x1 -= 1;
    *(uint64_t*)0x6bd68c = w1;
    x27 += 0x6d0;
    x1 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    stack_60 = x3;
    stack_90 = x1;
    x0 = xzr;
    while (true) {
        if (x0 >= x3) {
            break;
        } else {
            stack_58 = x0;
            sub_344330(*(void*)(x1 + (x0 << 3)));
            if (((w4 >> 0) & 1) != 0) {
                sub_3444c0(x0, x1, x2, w3);
                w2 = stack_2c;
                sub_338e20(stack_88, x2 | 0x1000);
            }
            x4 = stack_58;
            x0 = x4 + 1;
            x1 = stack_90;
            x2 = stack_40;
            x3 = stack_60;
            continue;
        }
        break;
    }
    sub_36c7b0();
    x0 = stack_8;
    stack_38 = x0;
    while (true) {
        w0 = sub_345240();
        if (x0 != 0) {
            stack_70 = x0;
            x1 = 3;
            sub_36c7b0(x0, w1);
            x0 = stack_8;
            x1 = stack_70;
            *(void*)(x1 + 0x35d8) = x0;
            x0 = *(uint64_t*)0x6bd68c;
            x0 -= 1;
            *(uint64_t*)0x6bd68c = w0;
            x0 = stack_38;
            continue;
        } else {
            break;
        }
        break;
    }
    x1 = *(uint64_t*)0x6bd68c;
    x0 += 0x5a0;
    sub_30bda0(x0, w1);
    x1 = stack_28;
    if (w1 > 0) {
        while (true) {
            x0 += 0x690;
            w0 = sub_30b680(x0, 0x186a0);
            if (((w0 >> 0) & 1) == 0) {
                sub_3446f0();
                continue;
            } else {
                break;
            }
            break;
        }
        *(uint64_t*)0x6bd690 = xzr;
    }
    w0 = stack_a8;
    sub_36c7b0(w0);
    x0 = stack_8;
    stack_30 = x0;
    x1 = stack_40;
    x2 = x0 - x1;
    w3 = stack_2c;
    if (w3 == 1) {
label_339c68:
        x0 += 0xc08;
        sub_3098d0(x0, x2);
    } else {
        if (w3 != 2) {
            x0 += 0x118;
            sub_3098d0(x0, x2);
        } else {
            goto label_339c68;
        }
    }
    x3 = *(uint64_t*)0x6bd68c;
    if (w3 != 0) {
        x0 = xzr;
        x1 = 0x29;
        x2 = "";
    } else {
        x27 += 0x6d0;
        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
        x5 = stack_30;
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x6 = xzr;
label_339d70:
        if (x0 < x4) {
            x7 = *(void*)(x3 + (x0 << 3));
            w8 = *(void*)(x7 + 4);
            x8 = 0x2e;
            __asm("csel x9, x8, x2, ne");
            x10 = "st channel from outside bubbleruntime: name offset base pointer out of rangeruntime: type offset base pointer out of ran...";
            __asm("csel x6, x10, x6, ne");
            x11 = *(void*)(x7 + 0x35d8);
            if (x11 == 0) {
                if (x9 == 0) {
                    x9 = 0x28;
                    x6 = "";
                }
            }
label_339d5c:
            *(void*)(x7 + 0x35d8) = xzr;
            x7 = x5 - x11;
            x1 += x7;
            x0 += 1;
            x2 = x9;
            goto label_339d70;
        }
        x0 = x1;
        x1 = x2;
        x2 = x6;
    }
    stack_48 = x0;
    x3 += 0x5b9;
    w3 = *(uint64_t*)0x6e55b9;
    __asm("ubfx x3, x3, #0x0, #0x8");
    if (w3 != 0) {
        x0 += 0x800;
        sub_30b8d0(x0, x1, x2);
        x0 += 0x800;
        sub_30b8d0();
        x0 = stack_48;
        x1 = stack_50;
        x2 = stack_80;
    }
    if (x1 != 0) {
        sub_365130(x2);
        goto label_339d5c;
    }
    x3 = *(void*)(x28 + 0x30);
    sub_339050(*(void*)(x3 + 0xb8), 4, 2);
    w0 = stack_a8;
    x1 = stack_40;
    x2 = stack_30;
    x3 = stack_48;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = w0;
    x3 = *(void*)(x28 + 0x30);
    sub_339430(*(void*)(x3 + 0xb8), 2, 0x21);
    w3 = *(uint64_t*)0x6bd530;
    if (((w3 >> 0) & 1) != 0) {
        sub_3596d0();
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 != 0) {
        sub_359b80(x0, x1, stack_a8);
        x3 = stack_68;
        w4 = *(void*)(x3 + 0x350);
        if (w4 == 0) {
            x2 = x3 + 0x320;
            *(void*)(x2) = wzr;
        } else {
            x2 = x4 - 1;
            *(void*)(x3 + 0x350) = w2;
        }
        x2 = *(void*)(x3 + 0x108);
        x4 = x2 - 1;
        *(void*)(x3 + 0x108) = w4;
        if (w2 == 1) {
            w2 = *(void*)(x28 + 0xb1);
            if (((w2 >> 0) & 1) != 0) {
                x2 = -0x522;
                *(void*)(x28 + 16) = x2;
            }
        }
    }
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0x108);
    if (w2 > 0) {
        sub_365130("", 0x1b);
        goto label_339e04;
    }
    goto label_339ac4;
}

