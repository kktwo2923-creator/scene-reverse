// sub_3654d0 at 0x3654d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3654d0()
{
    stack_b0 = x30;
    stack_8 = x29;
    stack_48 = x28;
    x0 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x0 + 0x108);
    x1 += 1;
    *(void*)(x0 + 0x108) = w1;
    x0 = 1;
    *(void*)(x28 + 0xb7) = w0;
    x0 = -0x522;
    *(void*)(x28 + 16) = x0;
    x0 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x0 + 0xd0);
    w1 = *(void*)(x1 + 0x14);
    *(void*)(x0 + 0x314) = w1;
    x0 = *(void*)(x28 + 0x30);
    x0 = *(void*)(x0 + 0xd0);
    w1 = *(void*)(x0 + 0x14);
    x1 += 1;
    *(void*)(x0 + 0x14) = w1;
    x0 = *(void*)(x28 + 0x30);
    w0 = *(void*)(x0 + 0x11a);
    if (((w0 >> 0) & 1) == 0) {
        w0 = *(uint64_t*)0x6e65b0;
        if (((w0 >> 0) & 1) == 0) {
            x0 = 1;
            x1 += 0x5e4;
            while (true) {
                __asm("ldaxr w2, [x1]");
                x2 += x0;
                __asm("stlxr w27, w2, [x1]");
                if (x27 == 0) break;
            }
        } else {
            x0 = 1;
            x1 += 0x5e4;
            __asm("ldaddal w0, w2, [x1]");
            x2 += x0;
        }
    }
    x0 = sp + 0xb0;
    x0 = sub_348810(x0);
    stack_30 = x0;
    sub_33fbd0(stack_0, stack_28, x0);
    x0 = stack_48;
    x1 = *(void*)(x0 + 0x38);
    *(void*)(x0 + 0x68) = x1;
    x2 = *(void*)(x0 + 0x40);
    *(void*)(x0 + 0x70) = x2;
    x2 = *(void*)(x0 + 0x60);
    *(void*)(x0 + 0x78) = x2;
    x2 = *(void*)(x0);
    if (x2 > x1 /* unsigned */) {
label_3655c8:
        x2 = *(void*)(x0 + 0x38);
        x3 = &sub_340390;
        stack_80 = x3;
        x3 = stack_28;
        stack_88[0] = x3; stack_88[1] = x2;
        stack_98[0] = x1; stack_98[1] = x0;
        x0 = sp + 0x80;
        sub_3699f0(x0);
        x0 = stack_48;
    } else {
        x2 = *(void*)(x0 + 8);
        if (x2 < x1 /* unsigned */) {
            goto label_3655c8;
        }
    }
    w1 = *(uint64_t*)0x6be530;
    if (((w1 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x2 = x0;
    } else {
        x1 = xzr;
        x2 = xzr;
    }
    stack_20 = x1;
    stack_40 = x2;
    x0 = &sub_340340;
    stack_68 = x0;
    stack_70[0] = x2; stack_70[1] = x1;
    x0 = sp + 0x68;
    sub_3699f0(x0);
    sub_339050(stack_48, 2, 3);
    x0 = stack_48;
    x1 = *(void*)(x0 + 0x68);
    x2 = *(void*)(x0);
    if (x2 > x1 /* unsigned */) {
label_365668:
        x1 = &sub_340300;
        stack_50 = x1;
        x1 = stack_28;
        stack_58[0] = x1; stack_58[1] = x0;
        x0 = sp + 0x50;
        sub_3699f0(x0);
        x0 = stack_48;
    } else {
        x2 = *(void*)(x0 + 8);
        if (x2 < x1 /* unsigned */) {
            goto label_365668;
        }
    }
    x1 = *(void*)(x0 + 0x78);
    if (x1 == 0) {
label_3656a0:
        x2 = *(void*)(x0 + 8);
        if (x2 < x1 /* unsigned */) {
label_3656ac:
            x1 = &sub_3402c0;
            stack_50 = x1;
            x1 = stack_30;
            stack_58[0] = x1; stack_58[1] = x0;
            x0 = sp + 0x50;
            sub_3699f0(x0);
            x0 = stack_48;
        }
    } else {
        x2 = *(void*)(x0);
        if (x2 > x1 /* unsigned */) {
            goto label_3656ac;
        } else {
            goto label_3656a0;
        }
    }
    x1 = stack_20;
    if (x1 != 0) {
        x0 = &sub_340260;
        stack_68 = x0;
        x0 = stack_40;
        stack_70[0] = x0; stack_70[1] = x1;
        x0 = sp + 0x68;
        sub_3699f0(x0);
    }
    x0 = sp + 0xb0;
    x0 = sub_348810(x0);
    sub_33fbd0(stack_0, stack_38, x0);
    x0 = stack_48;
    x0 = *(void*)(x0 + 0x30);
    x1 = *(void*)(x0 + 0x108);
    x1 -= 1;
    *(void*)(x0 + 0x108) = w1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

