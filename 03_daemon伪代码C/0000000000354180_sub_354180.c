// sub_354180 at 0x354180, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_354180()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3543c4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3541c8:
    x1 = x3 + 8;
label_3541e0:
    stack_38 = x1;
    sub_30b8d0(x1);
    sub_3543e0(stack_38);
    sub_30b8d0(stack_58);
    x0 = stack_58;
    w1 = *(void*)(x0 + 9);
    if (((w1 >> 0) & 1) != 0) {
label_354248:
        x2 = xzr;
    } else {
        x2 = *(void*)(x0 + 0x18);
        if (x2 <= 0) {
            goto label_354248;
        } else {
            w2 = *(void*)(x0 + 10);
            if (((w2 >> 0) & 1) == 0) {
                x2 = 1;
            } else {
                w2 = *(void*)(x0 + 12);
                __asm("cset x2, ne");
            }
        }
    }
    if (((w2 >> 0) & 1) == 0) {
        x1 = xzr;
        x2 = xzr;
    } else {
        w2 = *(void*)(x0 + 11);
        if (((w2 >> 0) & 1) != 0) {
            x2 = *(void*)(x28 + 0x30);
            x3 = *(void*)(x2 + 0x668);
            x4 = 0x5f89e29b87429bd1;
            x3 -= x4;
            x4 = -0x18fc812e5f4bd725;
            x4 ^= x3;
            __asm("umulh x5, x3, x4");
            x4 = x3 * x4;
            x4 ^= x5;
            *(void*)(x2 + 0x668) = x3;
            *(void*)(x0 + 16) = w4;
        }
        w2 = *(void*)(x0 + 9);
        x2 |= 1;
        *(void*)(x0 + 9) = w2;
        x2 = stack_38;
        x3 = x2 + 0x38;
        x4 = x2 + 0x30;
        x5 = *(void*)(x0 + 0x18);
        x3 = *(void*)(x3);
        x4 = *(void*)(x4);
        if (x4 != 0) {
            if (x3 == 0) {
label_3542d8:
                x3 = x4;
            } else {
                if (x4 <= x3) {
                    goto label_3542d8;
                }
            }
        }
        stack_28 = x5;
        if (x3 != 0) {
            __asm("cset x3, gt");
        } else {
            x3 = 1;
        }
        sub_3537c0(x2, x0, x2, w3);
        x0 = stack_58;
        w1 = stack_27;
        x2 = stack_28;
    }
    stack_28 = x2;
    stack_27 = w1;
    w1 = *(void*)(x0 + 9);
    x2 = x0 + 8;
    x3 = stack_38;
    x3 += 0x20;
    sub_30bda0(x0, w1, x2, x3);
    x0 = stack_38;
    x1 = *(void*)(x0 + 16);
    x2 = stack_40;
    sub_30bda0(x0, w1);
    x1 = stack_30;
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
    if (((w0 >> 0) & 1) != 0) {
        sub_33e710(stack_28);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    x3 += 1;
    *(void*)(x2 + 0x108) = w3;
    x2 = *(void*)(x28 + 0x30);
    stack_30 = x2;
    w3 = *(void*)(x0 + 11);
    if (((w3 >> 0) & 1) == 0) {
        x3 = *(void*)(x2 + 0xd0);
        x27 = *(void*)(x3);
        x4 = 0x3568;
        x1 = x3 + x4;
    } else {
        x3 = *(void*)(x28 + 0x188);
        if (x3 == 0) {
            sub_365130("", 0x29);
            goto label_3543c4;
        } else {
            goto label_3541c8;
        }
    }
    goto label_3541e0;
}

